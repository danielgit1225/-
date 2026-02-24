package org.example;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicates {
    public static List<String> removeDuplicates(List<String> input){
        List<String> list = new ArrayList<>(input);
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j)) ) {
                    list.remove(j);
                }
            }
        }
       return list;
    }
}
