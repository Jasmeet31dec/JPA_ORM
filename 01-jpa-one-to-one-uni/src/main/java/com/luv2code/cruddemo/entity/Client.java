package com.luv2code.cruddemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="client")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "client_name")
    private String name;

    @Column(name = "detail")
    private String detail;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "financial_advisor_id")
    private FinancialAdvisors financialAdvisors;

    public Client() {
    }

    public Client(String name, String detail, FinancialAdvisors financialAdvisors) {
        this.name = name;
        this.detail = detail;
        this.financialAdvisors = financialAdvisors;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public FinancialAdvisors getFinancialAdvisors() {
        return financialAdvisors;
    }

    public void setFinancialAdvisors(FinancialAdvisors financialAdvisors) {
        this.financialAdvisors = financialAdvisors;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", detail='" + detail + '\'' +
                ", financialAdvisors=" + financialAdvisors +
                '}';
    }
}
