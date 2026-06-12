package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    static void main(){
        List<Person> myFamily = new ArrayList<>();
        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );
        List<String> firstNames = new ArrayList<>();
        List<String> lastNames = new ArrayList<>();
        for(Person p : myFamily){
            firstNames.add(p.getFirstName());
            lastNames.add((p.getLastName()));
        }
        Collections.sort(myFamily);
        System.out.println(myFamily.get(2).getLastName());
    }
}
