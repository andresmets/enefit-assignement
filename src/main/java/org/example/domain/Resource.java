package org.example.domain;

import jakarta.persistence.*;
import org.example.type.ResourceType;

import java.util.List;

@Entity
@NamedQuery(name="loadResources", query = "from Resource order by id")
@NamedQuery(name="loadTotalCount", query="select count(*) from Resource")
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private ResourceType type;
    @Column(name = "country_code")
    private String countryCode;
    @OneToOne(cascade = CascadeType.ALL)
    private Location location;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Characteristic> characteristics;

    public List<Characteristic> getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(List<Characteristic> characteristics) {
        this.characteristics = characteristics;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public ResourceType getType() {
        return type;
    }

    public void setType(ResourceType type) {
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
