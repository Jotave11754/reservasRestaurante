package com.dest1.reserva.entities;


import com.dest1.reserva.entities.enums.StatusReserva;
import jakarta.persistence.*;

@Entity
@Table (name = "Reserva")

public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    @Column(name = "nomeCliente", nullable = false, length = 100)
    private String nomeCliente;

    @Column(name = "telefone", nullable = false, length = 20)
    private String telefone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "data", nullable = false, length = 10)
    private String data;

    @Column(name = "horario", nullable = false, length = 5)
    private String horario;

    @Column(name = "quantidadePessoas", nullable = false)
    private int quantidadePessoas;

    @Column(name = "numeroMesa", nullable = false)
    private int numeroMesa;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusReserva status;

    @Column(name = "observacoes", length = 255)
    private String observacoes;

    @Column(name = "dataCriacao", length = 16)
    private String dataCriacao;


    public Reserva(){

    }
    public Reserva(int id, String nomeCliente, String telefone, String email, String data, String horario, int quantidadePessoas, int numeroMesa, StatusReserva status, String observacoes, String dataCriacao) {
        this.nomeCliente = nomeCliente;
        this.telefone = telefone;
        this.email = email;
        this.data = data;
        this.horario = horario;
        this.quantidadePessoas = quantidadePessoas;
        this.numeroMesa = numeroMesa;
        this.status = status;
        this.observacoes = observacoes;
        this.dataCriacao = dataCriacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public void setQuantidadePessoas(int quantidadePessoas) {
        this.quantidadePessoas = quantidadePessoas;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
