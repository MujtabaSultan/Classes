package com.hw.classes;

import java.util.*;

public class MBTA {
String[] r = {
        "South Station",
        "Park Street",
        "Kendall",
        "Central",
        "Harvard",
        "Porter",
        "Davis",
        "Alewife"
};
String[] g = {
        "Government Center",
        "Park Street",
        "Boylston",
        "Arlington",
        "Copley",
        "Hynes",
        "Kenmore"
};
String[] o = {
        "North Station",
        "Haymarket",
        "Park Street",
        "State",
        "Downtown Crossing",
        "Chinatown",
        "Back Bay",
        "Forest Hills"
};
    ArrayList<String> red = new ArrayList<>(Arrays.stream(r).toList()) ;
    ArrayList<String> green = new ArrayList<>(Arrays.stream(g).toList()) ;
    ArrayList<String> orange = new ArrayList<>(Arrays.stream(o).toList()) ;


    HashMap<String , ArrayList<String>> mymap = new HashMap<>() ;

    public int train(String a1 ,String s1,String a2 ,String s2){

        if(a1.equals(a2)){
           return Math.abs(mymap.get(a1).indexOf(s1)-mymap.get(a1).indexOf(s2)) ;
        }

        else{

            int d1 =Math.abs(mymap.get(a1).indexOf(s1)-mymap.get(a1).indexOf("Park Street")) ;
            int d2=Math.abs(mymap.get(a2).indexOf(s2)-mymap.get(a2).indexOf("Park Street")) ;;

            return d1+d2;
        }



    };

    public static void main(String[] args) {


         MBTA mytrain = new MBTA();

         mytrain.mymap.put("Red" , mytrain.red);
        mytrain.mymap.put("Green" , mytrain.green);
        mytrain.mymap.put("Orange" , mytrain.orange);

        System.out.println(mytrain.train("Red", "Alewife", "Red", "Alewife")) ; // 0 stops
        System.out.println( mytrain.train("Red", "Alewife", "Red", "South Station")); // 7 stops
        System.out.println(mytrain.train("Red", "South Station", "Green", "Kenmore"));  // 6 stops




    }

}
