package gado;

public class Res extends CabecaGado {

    public Res(int codigo, int leite, int alim, int mesNasc, int anoNasc) {
        super(codigo, leite, alim, mesNasc, anoNasc);
    }

    public void preencheAbate() {
        if ((getAnoNasc() <= 2020) || (getLeite() < 40) || ((getLeite() >= 50) && (getLeite() <= 70) && (getAlim() > 50))) {
            setAbate(true);
        }
    }
}
