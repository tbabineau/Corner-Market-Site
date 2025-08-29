package com.example.springboot;
class MyDataDTO{
    private String name;
    private double price;
    private String type;
    private String desc;

    public MyDataDTO(String name, double price, String type, String desc){
        this.name = name;
        this.price = price;
        this.type = type;
        this.desc = desc;
    }

    public String getName(){
        return this.name;
    }

    public double getPrice(){
        return this.price;
    }

    public String getType(){
        return this.type;
    }

    public String getDesc(){
        return this.desc;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPrice(double price){
        this.price = price;
    }
    
    public void setType(String type){
        this.type = type;
    }

    public void setDesc(String desc){
        this.desc = desc;
    }
}