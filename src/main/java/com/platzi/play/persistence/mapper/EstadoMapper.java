package com.platzi.play.persistence.mapper;

import org.mapstruct.Named;

public class EstadoMapper {

    @Named("stringToBoolean")
    static public Boolean stringToBoolean(String estado){
        if(estado==null) return null;

        return switch (estado.toUpperCase()){
            case "D" ->  true;
            case "N"-> false;
            default -> null;
        };
    }

    @Named("booleanToString")
    static public String booleanToString(Boolean state){
        if(state==null) return null;
        return state ?"D":"N";
    }
}
