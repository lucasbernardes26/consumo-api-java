package model.dto;

public record ViacepDTO(String cep,
                        String logadouro,
                        String bairro,
                        String localidade,
                        String uf,
                        String estado) {
}
