package ejbs;

import javax.ejb.Stateless;

@Stateless
public class Calculadora implements CalculadoraLocal {

    @Override
    public int somar(int a, int b) {
        return a + b;
    }
}