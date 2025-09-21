package com.example.propertyservice.config;

import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class HighestElement {
    public static void main(String[] args){

        List<Integer> a1= Arrays.asList(1,2,3,4,4);
        Optional<Integer> max = a1.stream().max(Comparator.naturalOrder());
        if(max.isPresent()){

            System.out.println(max.get());
        }else {

            System.out.println("empty");
        }
    }
}
