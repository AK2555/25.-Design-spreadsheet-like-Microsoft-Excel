package org.example.models;

import org.example.flyweight.StyleFlyweight;

import java.util.ArrayList;
import java.util.List;

public class TextRow {
    private List<Cell> row;
    public TextRow(){
        this.row=new ArrayList<>();
    }

    public void addColumn(){
        row.add(null);
    }

    public void addColumn(int col){
        row.add(null);
        int index=row.size()-1;
        while(index>0 && index>col){
            Cell temp=row.get(index-1);
            row.set(index-1,row.get(index));
            row.set(index,temp);
            index--;
        }
    }

    public void addEntry(int col, String text, StyleFlyweight style){
        row.set(col,new Cell(text,style));
    }

    public String getEntry(int col){
        if(row.get(col)==null){
            return "";
        }
        return row.get(col).getCellEntry();
    }
}
