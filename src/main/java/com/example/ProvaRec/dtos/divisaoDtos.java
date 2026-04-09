package com.example.ProvaRec.dtos;

public class divisaoDtos {

    private double divisor;
    private double resultadoCalculo;

    public divisaoDtos(double divisor, double resultadoCalculo) {
        this.divisor = divisor;
        this.resultadoCalculo = resultadoCalculo;
    }

    public double getDivisor() {
        return divisor;
    }

    public void setDivisor(double divisor) {
        this.divisor = divisor;
    }

    public double getResultadoCalculo() {
        return resultadoCalculo;
    }

    public void setResultadoCalculo(double resultadoCalculo) {
        this.resultadoCalculo = resultadoCalculo;
    }
}
