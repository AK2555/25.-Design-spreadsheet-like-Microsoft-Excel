package org.example.flyweight;

import java.util.HashMap;
import java.util.Map;

public class FlyweightFactory {
    Map<String,StyleFlyweight> map;
    public FlyweightFactory(){
        this.map=new HashMap<>();
    }

    public StyleFlyweight getStyleFlyweight(String fontName,int fontSize,boolean isBold,boolean isItalic){
        StringBuilder sb=new StringBuilder();
        sb.append(fontName).append('-').append(fontSize);
        if(isBold) sb.append("-b");
        if(isItalic) sb.append("-i");
        String key=sb.toString();
        if(!map.containsKey(key)){
            map.put(key,new StyleFlyweight(fontName,fontSize,isBold,isItalic));
        }
        return map.get(key);
    }
}
