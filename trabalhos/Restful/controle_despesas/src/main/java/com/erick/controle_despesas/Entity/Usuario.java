package com.erick.controle_despesas.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 100)
    private String nome;
    // unique = true: o banco recusa dois usuários com o mesmo email
    @Column(nullable = false, unique = true)
    private String email;
    // WRITE_ONLY: a senha pode ser recebida no cadastro, mas não aparece nas respostas
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    private String senha;
    // EnumType.STRING guarda o texto (ADMIN, COMUM) no banco, e não a posição
    // assim, mudar a ordem do enum não bagunça os dados antigos
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Perfil perfil = Perfil.COMUM;

    // lado um da relação: um usuário tem várias despesas
    // mappedBy = "usuario" aponta para o atributo da classe Despesas que guarda o dono
    // @JsonIgnore evita loop infinito no JSON (usuário mostra despesas, que mostram usuário)
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private Set<Despesas> despesas = new HashSet<>();

    public Usuario (){}

    public Usuario(Integer id, String nome, String email, String senha, Perfil perfil){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;

    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Set<Despesas> getDespesas() {
        return despesas;
    }

    public void setDespesas(Set<Despesas> despesas) {
        this.despesas = despesas;
    }


}
