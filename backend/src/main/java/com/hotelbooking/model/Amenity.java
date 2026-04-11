package com.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "amenities")
    
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String icon;


    public Amenity() {
    }

    public Amenity(Long id, String name, String icon) {
        this.id = id;
        this.name = name;
        this.icon = icon;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public static AmenityBuilder builder() {
        return new AmenityBuilder();
    }

    public static class AmenityBuilder {
        private Long id;
        private String name;
        private String icon;

        public AmenityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AmenityBuilder name(String name) {
            this.name = name;
            return this;
        }

        public AmenityBuilder icon(String icon) {
            this.icon = icon;
            return this;
        }

        public Amenity build() {
            return new Amenity(id, name, icon);
        }
    }
}
