package net.Calculator.springboot.Calculator.service;

import net.Calculator.springboot.Calculator.model.Calculator;

public interface CalculatorService {

    Calculator addition(Calculator calculator);

    Calculator subtraction(Calculator calculator);

    Calculator multiplication(Calculator calculator);

    Calculator division (Calculator calculator);

    Calculator modulo(Calculator calculator);
}
