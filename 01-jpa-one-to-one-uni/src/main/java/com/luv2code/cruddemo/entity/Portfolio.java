package com.luv2code.cruddemo.entity;

import jakarta.persistence.*;


@Entity
@Table(name="portfolio")
public class Portfolio {

        @Id
        @GeneratedValue(strategy= GenerationType.IDENTITY)
        @Column(name="id")
        private int id;

        @Column(name="portfolio_detail")
        private String portfolioDetail;

        @ManyToOne(cascade =CascadeType.ALL )
        @JoinColumn(name="client_id")
        private Client client;

        public Portfolio(){

        }

    public Portfolio(String portfolioDetail, Client client) {
        this.portfolioDetail = portfolioDetail;
        this.client = client;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPortfolioDetail() {
        return portfolioDetail;
    }

    public void setPortfolioDetail(String portfolioDetail) {
        this.portfolioDetail = portfolioDetail;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "Portfolio{" +
                "id=" + id +
                ", portfolioDetail='" + portfolioDetail + '\'' +
                ", client=" + client +
                '}';
    }
}
