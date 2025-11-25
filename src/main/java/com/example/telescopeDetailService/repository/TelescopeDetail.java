package com.example.telescopeDetailService.repository;

import jakarta.persistence.*;

@Entity
@Table(name = "t_telescope_detail")
public class TelescopeDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_telescope_detail")
    private Long id;
    @Column(name = "name_detail")
    private String name;
    @Column(name = "id_type_detail")
    private Long idTypeDetail;
    private String description;

    public TelescopeDetail(Long id, String name, Long idTypeDetail, String description) {
        this.id = id;
        this.name = name;
        this.idTypeDetail = idTypeDetail;
        this.description = description;
    }

    public TelescopeDetail() {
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

    public Long getIdTypeDetail() {
        return idTypeDetail;
    }

    public void setIdTypeDetail(Long idTypeDetail) {
        this.idTypeDetail = idTypeDetail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
