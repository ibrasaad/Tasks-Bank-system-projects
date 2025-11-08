package com.example.bankmangmentsystem.controller;

import com.example.bankmangmentsystem.moudle.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/banksystem")
public class Customerscontroller {

    ArrayList<Customers> customersarr = new ArrayList<>();
    @GetMapping("/getcustomers")
    public ArrayList<Customers> getcustomers(){
        return customersarr;
    }
    @PostMapping("/addcustomers")
    public String addcustoumers(@RequestBody Customers customers){
        customersarr.add(customers);
        return "add suuccefuly";
    }
    @PutMapping("/updatecustomers/{index}")
        public String updatecustomers(@PathVariable int index ,@RequestBody Customers customers ){
        customersarr.set(index,customers);
        return "update succfully";
       }
       @DeleteMapping("/removecustomers/{index}")
       public String removecustomers(@PathVariable int index){
        customersarr.remove(index);
        return "remove secccfully";
       }
       @PutMapping("/deposite/{index}")
       public String deposte(@PathVariable int index ,@RequestBody Customers customers  ){
        for(Customers c : customersarr){
            if(c.getId()==index){
                c.setBalance(c.getBalance()+customers.getBalance());
            }

        }
           return "deposite seccfuly ";
       }
       @PutMapping("/withdraw/{index}")
       public String withdraw(@PathVariable int index , @RequestBody Customers customers){
        for(Customers c : customersarr){
         if( c.getId() == index && customers.getBalance() <= c.getBalance() ){
             c.setBalance(c.getBalance() - customers.getBalance());
             return "withdraw succfuly";
         }
        }
           return " the number is bigeer than balance";
       }










}
