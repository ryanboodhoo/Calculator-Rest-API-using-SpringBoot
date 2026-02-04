package net.Calculator.springboot.Calculator.service;

import net.Calculator.springboot.Calculator.model.Calculator;
import net.Calculator.springboot.Calculator.model.Constants;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImp implements CalculatorService {

    @Override
    public Calculator addition(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstInput());
        int sv = Integer.parseInt(calculator.getSecondInput());
        int result = fv + sv;

        return new Calculator(
                calculator.getFirstInput(),
                calculator.getSecondInput(),
                String.valueOf(result),
                Constants.ADD
        );
    }

    @Override
    public Calculator subtraction(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstInput());
        int sv = Integer.parseInt(calculator.getSecondInput());
        int result = fv - sv;

        return new Calculator(
                calculator.getFirstInput(),
                calculator.getSecondInput(),
                String.valueOf(result),
                Constants.SUB
        );
    }

    @Override
    public Calculator multiplication(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstInput());
        int sv = Integer.parseInt(calculator.getSecondInput());
        int result = fv * sv;

        return new Calculator(
                calculator.getFirstInput(),
                calculator.getSecondInput(),
                String.valueOf(result),
                Constants.MUT
        );
    }

    @Override
    public Calculator division(Calculator calculator) {
            int fv = Integer.parseInt(calculator.getFirstInput());
            int sv = Integer.parseInt(calculator.getSecondInput());
            int result = fv > sv ? fv/sv : sv/fv;

        return new Calculator(
                calculator.getFirstInput(),
                calculator.getSecondInput(),
                String.valueOf(result),
                Constants.DIV
        );
    }

    @Override
    public Calculator modulo(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstInput());
        int sv = Integer.parseInt(calculator.getSecondInput());
        int result = fv % sv;

        return new Calculator(
                calculator.getFirstInput(),
                calculator.getSecondInput(),
                String.valueOf(result),
                Constants.MOD
        );
    }
}
