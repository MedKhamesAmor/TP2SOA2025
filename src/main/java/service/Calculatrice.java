package service;

import jakarta.jws.WebService;

@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice {

    @Override
    public double somme(double a, double b) {
        System.out.println("Opération somme: " + a + " + " + b);
        return a + b;
    }

    @Override
    public double multiplication(double a, double b) {
        System.out.println("Opération multiplication: " + a + " * " + b);
        return a * b;
    }

    @Override
    public double soustraction(double a, double b) {
        System.out.println("Opération soustraction: " + a + " - " + b);
        return a - b;
    }

    @Override
    public double division(double a, double b) throws IllegalArgumentException {
        System.out.println("Opération division: " + a + " / " + b);
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro n'est pas autorisée");
        }
        return a / b;
    }
}