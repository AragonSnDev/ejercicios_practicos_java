package com.aragonsndev;

import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Clase Basica
       /* Persona p = new Persona("Daniel",29);
        p.saludar();
        // Herencia
        Gerente g = new Gerente("Luis",1000, 2);
        g.aprobarProyecto();
        Gerente g2 = new Gerente("Jesus",1000, 2);
        g2.aprobarProyecto();
        // Polimorfismo
        Animal a1 = new Perro();
        Animal a2 = new Gato();

        a1.hacerSonido();
        a2.hacerSonido();

        // Manejo de errores
        Division d = new Division();
        int res = d.dividir(2,1);
        System.out.println(res);

        // Interfaces
        Pagable tc = new TargetaCredito();
        Pagable pp = new Paypal();

        tc.procesarPago(200.00);
        pp.procesarPago(300.00);

        // Lists
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Ana"); // Duplicado permitido.

        System.out.println(nombres);

        // Sets
        Set<String> frutas = new HashSet<>();
        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Manzana"); //No se agrega
        System.out.println(frutas);

        //Maps
        Map<Integer,String> empleados = new HashMap<>();
        empleados.put(1,"Daniel");
        empleados.put(2,"Maria");
        empleados.put(3,"Daniel"); // Valor duplicado permitido pero con clave unica.

        // Streams
        // Filtrar nombres que comiencen con L, transformalos a UpperCase, ordenarlos y regresarlos

        List<String> nombres2 = List.of("Ana","Luis","Carlos","Luisa");

        List<String> filtrados = nombres2.stream()
                .filter(n -> n.startsWith("L"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(filtrados);


        // Reducir una lista de numeros a la suma de los numeros pares eliminado lo demas
        List<Integer> numeros = List.of(1,2,3,4,5);

        int suma = numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(suma);

        // ejemplo con Map y Streams
        Map<String,Integer> productos = Map.of(
                "Laptop",1500,
                "Mouse",30,
                "Teclado",50
        );

        int total = productos.values().stream().reduce(0,Integer::sum);
        System.out.println(total);

        System.out.println(compareTriplets(List.of(5, 6, 7),List.of(3, 6, 10)));*/

        List<Integer> params = List.of(3, 2, 4, 4);
        /*miniMaxSum(params);*/
        //System.out.println(diagonalDifference(params));
        //plusMinus(params);
        // staircase(6);
        // System.out.println(birthdayCakeCandles(params));
        System.out.println(timeConversion("12:45:54PM"));
    }

    public static String timeConversion(String s) {
        // Write your code here
        StringBuilder sb = new StringBuilder(s);
        int hourInt = Integer.parseInt(sb.substring(0,2));
        String hour =  sb.substring(0,2);
        String minute = sb.substring(3,5);
        String second = sb.substring(6,8);
        String meridian = s.substring(8,10);
        String resp = hour+":"+minute+":"+second;
        if(meridian.equals("PM") && hourInt < 12) {
            hourInt = hourInt+12;
            resp=hourInt+":"+minute+":"+second;
        }
        if(meridian.equals("AM") && hourInt == 12){
            hourInt = 0;
            resp="0"+hourInt+":"+minute+":"+second;
        }

        return resp;
    }

    public static int birthdayCakeCandles(List<Integer> candles) {
        // Write your code here

        int maxUnit = candles.stream().sorted().collect(Collectors.toList()).get(candles.size() - 1);
        int numCandles = candles.stream().filter(candleHigh -> candleHigh == maxUnit).collect(Collectors.toList()).size();

        return numCandles;
    }

    public static void miniMaxSum(List<Long> arr) {
        // Write your code here
        List<Long> sortedArr = arr.stream().sorted().collect(Collectors.toList());
        Long sumA = 0L,sumB = 0L;
        for (int i = 0; i < sortedArr.size()-1; i++) {
            sumA += sortedArr.get(i);
        }

        for (int i = sortedArr.size(); i > 1; i--) {
            sumB += sortedArr.get(i-1);
        }

        System.out.println(sumA +" "+sumB);

    }

    public static void staircase(int n) {
        // Write your code here
        String stair = "";

        for (int i=0; i<n;i++){
            stair += " ";
        }

        StringBuilder sb = new StringBuilder(stair);

        for (int i=n-1; i>=0;i--){
            sb.setCharAt(i, '#');
            System.out.println(sb);
        }
    }



    public static void plusMinus(List<Integer> arr) {
        List<Double> plusMinusList =  new ArrayList<>(List.of(0.0,0.0,0.0));
        DecimalFormat df = new DecimalFormat("0.000000");
        for(int i = 0; i<arr.size(); i++){


            if(arr.get(i) > 0){
                plusMinusList.set(0,plusMinusList.get(0)+1);
            }
            if(arr.get(i) < 0){
                plusMinusList.set(1,plusMinusList.get(1)+1);
            }
            if(arr.get(i) == 0){
                plusMinusList.set(2,plusMinusList.get(2)+1);
            }
        }

        plusMinusList.forEach(n -> System.out.println(n/arr.size()));

    }

    public static int diagonalDifference(List<List<Integer>> arr) {
        // Write your code here
        int ltr = 0;
        int rtl = 0;
        int elem1 = 0;
        int elem2 = arr.get(0).size()-1;
        for(int i = 0; i<arr.size();i++){
            System.out.println("arr.get("+i+").get(elem1) "+arr.get(i).get(elem1));
            System.out.println("arr.get("+i+").get(elem2) "+arr.get(i).get(elem2));
            ltr += arr.get(i).get(elem1);
            rtl += arr.get(i).get(elem2);
            elem1++;
            elem2--;
        }

        return Math.abs(ltr-rtl);
    }

    public static List<Integer> compareTriplets(List<Integer> a, List<Integer> b) {
        List<Integer> pointsAB = new ArrayList<>(Arrays.asList(0,0));
        for (int i = 0; i<3;i++ ){
            if(a.get(i) > b.get(i)){
                pointsAB.set(0, pointsAB.get(0) + 1);
            }
            if(a.get(i) < b.get(i)){
                pointsAB.set(1, pointsAB.get(1) + 1);
            }
        }

        return pointsAB;
    }
}

class Persona{
    private String nombre;
    private int edad;

    public Persona (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public void saludar(){
        System.out.println("Hola, Soy " + this.nombre);
    }


}

class Empleado{
    protected String nombre;
    protected double salario;

    public Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }
}

class Gerente extends Empleado{
    private double bono;

    public Gerente(String nombre, double salario, double bono){
        super(nombre, salario);
        this.bono = bono;
    }

    public void aprobarProyecto(){
        System.out.println(nombre+" aprobo un proyecto");
    }
}

class Animal{
    public void hacerSonido(){
        System.out.println("Sonido generico");
    }
}

class Perro extends Animal{
    @Override
    public void hacerSonido(){
        System.out.println("Guau!");
    }
}

class Gato extends Animal{
    @Override
    public void hacerSonido(){
        System.out.println("Miau!!");
    }
}

class Division {
    public static int dividir(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: Division entre cero no esta permitido");
            return 0;
        } finally {
            System.out.println("Operacion Finalizada");

        }
    }
}

interface Pagable{
    void procesarPago(double cantidad);
}

class TargetaCredito implements Pagable{

    @Override
    public void procesarPago(double cantidad) {
        System.out.println("Pago procesado con targeta: $"+cantidad);
    }
}

class Paypal implements Pagable{

    @Override
    public void procesarPago(double cantidad) {
        System.out.println("Pago procesado con Paypal: $"+cantidad);
    }
}


