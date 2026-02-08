package org.example.flyweight;

public class StyleFlyweight {
    String fontName;
    int fontSize;
    boolean isBold,isItalic;

    public StyleFlyweight(String fontName,int fontSize,boolean isBold,boolean isItalic){
        this.fontName=fontName;
        this.fontSize=fontSize;
        this.isBold=isBold;
        this.isItalic=isItalic;
    }

    public String getStyle(){
        StringBuilder sb=new StringBuilder();
        sb.append(fontName).append('-').append(fontSize);
        if(isBold) sb.append("-b");
        if(isItalic) sb.append("-i");
        return sb.toString();
    }

}
