package net.Calculator.springboot.Calculator.Contorller;

import net.Calculator.springboot.Calculator.model.Calculator;
import net.Calculator.springboot.Calculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculator/api")
public class CalculatorController {
    @Autowired
    private CalculatorService calculatorService;

    @PostMapping("/addition")
    public ResponseEntity<Calculator> addition(@RequestBody Calculator calculator){
        return new ResponseEntity<Calculator> (calculatorService.addition(calculator), HttpStatus.CREATED);
    }

    @PostMapping("/subtraction")
    public ResponseEntity<Calculator> subtraction(@RequestBody Calculator calculator){
        return new ResponseEntity<Calculator> (calculatorService.subtraction(calculator), HttpStatus.CREATED);
    }
    @PostMapping("/multiplication")
    public ResponseEntity<Calculator> multiply(@RequestBody Calculator calculator){
        return new ResponseEntity<Calculator> (calculatorService.multiplication(calculator), HttpStatus.CREATED);
    }
    @PostMapping("/division")
    public ResponseEntity<Calculator> division(@RequestBody Calculator calculator){
        return new ResponseEntity<Calculator> (calculatorService.division(calculator), HttpStatus.CREATED);
    }
    @PostMapping("/modulo")
    public ResponseEntity<Calculator> modulo(@RequestBody Calculator calculator){
        return new ResponseEntity<Calculator> (calculatorService.modulo(calculator), HttpStatus.CREATED);
    }


}
