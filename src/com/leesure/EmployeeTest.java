package com.leesure;

interface Employee{
    public double calculateSalary();
    public String getInfo();
}

class HourlyWorker implements Employee {
    private String name;
    private String id;
    private double hoursWorked;
    private double hourlyRate;
    public HourlyWorker (String name, String id, double hoursWorked, double hourlyRate) {
        this. name = name;
        this. id = id;
        this. hoursWorked = hoursWorked;
        this. hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary() {return hoursWorked*hourlyRate;}
    @Override
    public String getInfo() { return "小时工："+name+"（"+id+"），总工资为"+ calculateSalary()+"元";}
}

class SalariedEmployee implements Employee{
    private String name;
    private String id;
    private double monthlySalary;
    public SalariedEmployee(String name, String id, double monthlySalary) {
        this.name = name;
        this.id = id;
        this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary() {return monthlySalary;}
    @Override
    public String getInfo() { return "固定员工："+name+"（"+id+"），每月工资为"+monthlySalary+"元"; }
}

class EmployeeTest {
    public static void main(String[] args) {
        Employee e1=new HourlyWorker("张三","001",50.0,2.0);
        Employee e2=new SalariedEmployee("李四","002",200.0);
        System.out.println(e1.getInfo());
        System.out.println(e2.getInfo());
    }
}
