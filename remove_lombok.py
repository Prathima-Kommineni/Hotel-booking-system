import os
import re

def process_file(filepath):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()

    original_content = content
    has_lombok = False

    # Check for lombok annotations
    lombok_annotations = ['@Data', '@Getter', '@Setter', '@NoArgsConstructor', '@AllArgsConstructor', '@Builder', '@RequiredArgsConstructor']
    for ann in lombok_annotations:
        if ann in content:
            has_lombok = True
            break
            
    if not has_lombok and 'import lombok' not in content:
        return

    print(f"Processing {filepath}...")

    # Find class name
    class_match = re.search(r'public class (\w+)', content)
    if not class_match:
        return
    class_name = class_match.group(1)

    # Find fields
    # Matches private/protected/public [final] type name [= value];
    field_pattern = re.compile(r'^\s*(?:private|protected|public)\s+(?:final\s+)?([\w<>,\s]+)\s+(\w+)\s*(?:=.*?)?;', re.MULTILINE)
    
    # We also need to differentiate final vs non-final fields for RequiredArgsConstructor
    fields = []
    final_fields = []
    
    for match in field_pattern.finditer(content):
        line = match.group(0)
        field_type = match.group(1).strip()
        field_name = match.group(2).strip()
        fields.append((field_type, field_name))
        if 'final ' in line:
            final_fields.append((field_type, field_name))

    # Add components
    added_code = []

    # RequiredArgsConstructor
    if '@RequiredArgsConstructor' in content and final_fields:
        args = ", ".join([f"{ft} {fn}" for ft, fn in final_fields])
        assigns = "\n".join([f"        this.{fn} = {fn};" for ft, fn in final_fields])
        constructor = f"\n    public {class_name}({args}) {{\n{assigns}\n    }}\n"
        added_code.append(constructor)

    # NoArgsConstructor
    if '@NoArgsConstructor' in content or ('@Data' in content and not final_fields) or '@Builder' in content:
        if f"public {class_name}()" not in content:
            constructor = f"\n    public {class_name}() {{\n    }}\n"
            added_code.append(constructor)

    # AllArgsConstructor
    if '@AllArgsConstructor' in content or '@Builder' in content:
        args = ", ".join([f"{ft} {fn}" for ft, fn in fields])
        assigns = "\n".join([f"        this.{fn} = {fn};" for ft, fn in fields])
        constructor = f"\n    public {class_name}({args}) {{\n{assigns}\n    }}\n"
        added_code.append(constructor)

    # Getter / Setter
    if '@Data' in content or '@Getter' in content or '@Setter' in content:
        for ft, fn in fields:
            cap_fn = fn[0].upper() + fn[1:]
            if ('@Data' in content or '@Getter' in content) and f"get{cap_fn}()" not in content:
                getter = f"\n    public {ft} get{cap_fn}() {{\n        return {fn};\n    }}\n"
                added_code.append(getter)
            if ('@Data' in content or '@Setter' in content) and not ('final ' in content and f" {fn}" in [f[1] for f in final_fields]):
                if f"set{cap_fn}(" not in content:
                    setter = f"\n    public void set{cap_fn}({ft} {fn}) {{\n        this.{fn} = {fn};\n    }}\n"
                    added_code.append(setter)

    # Builder
    if '@Builder' in content:
        builder_class = f"\n    public static {class_name}Builder builder() {{\n        return new {class_name}Builder();\n    }}\n"
        builder_class += f"\n    public static class {class_name}Builder {{\n"
        
        for ft, fn in fields:
            builder_class += f"        private {ft} {fn};\n"
            
        for ft, fn in fields:
            builder_class += f"\n        public {class_name}Builder {fn}({ft} {fn}) {{\n            this.{fn} = {fn};\n            return this;\n        }}\n"
            
        build_args = ", ".join([fn for ft, fn in fields])
        builder_class += f"\n        public {class_name} build() {{\n            return new {class_name}({build_args});\n        }}\n"
        builder_class += "    }\n"
        added_code.append(builder_class)

    # Remove Lombok annotations and imports
    content = re.sub(r'import lombok\..*?;\n', '', content)
    for ann in lombok_annotations:
        content = re.sub(r'@lombok\.Builder\.Default\s*\n', '', content)
        content = content.replace(ann, '')

    # Insert added code before the last closing brace
    if added_code:
        last_brace_idx = content.rfind('}')
        if last_brace_idx != -1:
            content = content[:last_brace_idx] + "\n" + "".join(added_code) + content[last_brace_idx:]

    if content != original_content:
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(content)

def walk_directory(directory):
    for root, dirs, files in os.walk(directory):
        for file in files:
            if file.endswith(".java"):
                process_file(os.path.join(root, file))

if __name__ == "__main__":
    walk_directory(r"c:\Users\prath\OneDrive\Desktop\hotel_booking\backend\src\main\java")
