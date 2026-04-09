package model.entities;

import model.dto.ViacepDTO;

public class InfoCep {
    private String cep;
    private String uf;
    private String municipio;
    private String bairro;
    private String rua;

    public InfoCep() {
    }

    public InfoCep(String cep, String uf, String municipio, String bairro, String rua) {
        this.cep = cep;
        this.uf = uf;
        this.municipio = municipio;
        this.bairro = bairro;
        this.rua = rua;
    }

    public InfoCep(ViacepDTO viacepDTO){
        this.cep = viacepDTO.cep();
        this.uf = viacepDTO.uf();
        this.municipio = viacepDTO.localidade();
        this.bairro = viacepDTO.bairro();
        this.rua = viacepDTO.logadouro();
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

}
