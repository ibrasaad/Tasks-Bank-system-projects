package com.example.bankmangmentsystem.controller;

import com.example.bankmangmentsystem.apiresponse.ApiResponse;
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
    public ApiResponse addcustoumers(@RequestBody Customers customers){
        customersarr.add(customers);
        return new ApiResponse("add suuccefuly");
    }
    @PutMapping("/updatecustomers/{index}")
        public ApiResponse updatecustomers(@PathVariable int index ,@RequestBody Customers customers ){
        customersarr.set(index,customers);
        return new ApiResponse("update succfully");
       }
       @DeleteMapping("/removecustomers/{index}")
       public ApiResponse removecustomers(@PathVariable int index){
        customersarr.remove(index);
        return new ApiResponse("remove secccfully");
       }
       @PutMapping("/deposite/{index}")
       public ApiResponse deposte(@PathVariable int index ,@RequestBody Customers customers  ){
        for(Customers c : customersarr){
            if(c.getId()==index && customers.getBalance() > 0){
                c.setBalance(c.getBalance()+customers.getBalance());
                return new ApiResponse("deposite seccfully ");
            }

        }
           return new ApiResponse( "Deposite must be over 0 riyals  ");
       }
       @PutMapping("/withdraw/{index}")
       public ApiResponse withdraw(@PathVariable int index , @RequestBody Customers customers){
        for(Customers c : customersarr){
         if( c.getId() == index && customers.getBalance() <= c.getBalance() ){
             c.setBalance(c.getBalance() - customers.getBalance());
             return new ApiResponse("withdraw succfuly");
         }
        }
           return new ApiResponse(" the number is bigeer than balance");
       }










}
