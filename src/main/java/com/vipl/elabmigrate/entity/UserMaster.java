package com.vipl.elabmigrate.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "usermaster", schema = "elab")
@Data
public class UserMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer numid;
    private Integer nelid;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "roleid", nullable = false)
    private RoleMaster role;

   
    private String tusername;
    private String tpwd;
    private String tmobileno;
    private LocalDate dtvalidity;
    private String tmodifyby;
    private String tenteredby;
    private Integer nlocationid;
    private String tfieldname;
    private LocalDate dtenter;
    
    private Integer norgid;
    private LocalDate dtstamp;
    private String trecheck;
    private String tlabelployee;
    private String tdstrpx;
    private Integer login_attempt;
    private String secretkey;
    private LocalDateTime expirytime;
    private String tdeletestatus;
}
