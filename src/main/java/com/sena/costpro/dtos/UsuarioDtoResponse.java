package com.sena.costpro.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
public class UsuarioDtoResponse {

    private Long id;

    private String nomb;

    private String apell;

    private String direc;

    private String tele;

    private  String fechNaci;

    private String tipoDoc;

    private String numeDoc;

}
