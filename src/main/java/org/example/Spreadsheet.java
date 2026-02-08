package org.example;

import org.example.flyweight.FlyweightFactory;
import org.example.models.TextRow;

import java.util.ArrayList;
import java.util.List;

public class Spreadsheet {

    List<TextRow> sheet;
    int row;
    int col;
    FlyweightFactory factory;

    public Spreadsheet() {
      sheet=new ArrayList<>();
      for(int i=0;i<5;i++){
          TextRow tr=new TextRow();
              for(int j=0;j<5;j++){
                  tr.addColumn();
              }
              sheet.add(tr);
      }
      row=5;
      col=5;
      factory=new FlyweightFactory();
    }

    public void addRow(int index) {
      sheet.add(index,new TextRow());
      TextRow tr=sheet.get(index);
      for(int i=0;i<col;i++){
          tr.addColumn();
      }
      row++;
    }

    public void addColumn(int index) {
        for(int i=0;i<sheet.size();i++){
            TextRow currRow=sheet.get(i);
            currRow.addColumn(index);
        }
        col++;
    }

    public void addEntry(int row, int column, String text, String fontName, int fontSize, boolean isBold, boolean isItalic) {
        TextRow currRow=sheet.get(row);
        currRow.addEntry(column,text,factory.getStyleFlyweight(fontName,fontSize,isBold,isItalic));
    }

    public String getEntry(int row, int column) {
        TextRow currRow=sheet.get(row);
       return  currRow.getEntry(column);
    }
}