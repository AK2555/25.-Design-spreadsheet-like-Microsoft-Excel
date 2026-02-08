package org.example.models;

import org.example.flyweight.StyleFlyweight;

public class Cell {
    private String data;
    private StyleFlyweight style;

    public Cell(String data,StyleFlyweight style){
        this.data=data;
        this.style=style;
    }


    public String getCellEntry(){
        return data+'-'+style.getStyle();
    }
}
