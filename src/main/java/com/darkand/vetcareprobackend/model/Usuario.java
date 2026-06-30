package com.darkand.vetcareprobackend.model;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, length = 50, unique = true)
    private String usuario;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(name ="password_hash", nullable = false, length = 70)
    private String passwordHash;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, length = 50)
    private String nombre;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, length = 50)
    private String apellido;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, length = 50)
    private String tipoDocumento;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, unique = true, length = 50)
    private String numeroDocumento;

    @NotBlank(message = "El campo no puede estar vacio")
    @Column(nullable = false, length = 50)
    private String rol;


    private boolean enable;

    private boolean accountLocked;

    private int failedLoginAttempts;


    private LocalDateTime lastLoginAt;

    @Column(nullable = false, length = 50, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false, length = 50)
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        LocalDateTime ahora = LocalDateTime.now();
        createdAt = ahora;
        updatedAt = ahora;
        enable = true;
        accountLocked = false;
        failedLoginAttempts = 0;

    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    //Contructor Vacio

    public Usuario(){}


    //Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public boolean isAccountLocked() {
        return accountLocked;
    }

    public void setAccountLocked(boolean accountLocked) {
        this.accountLocked = accountLocked;
    }

    public int getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public void setFailedLoginAttempts(int failedLoginAttempts) {
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(LocalDateTime lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}