package gado;

public class CabecaGado {
    private int codigo;
    private int leite;
    private int alim;
    private int mesNasc;
    private int anoNasc;
    private boolean abate;

    public CabecaGado(int codigo, int leite, int alim, int mesNasc, int anoNasc) {
        this.abate = false;
        this.alim = alim;
        this.anoNasc = anoNasc;
        this.codigo = codigo;
        this.leite = leite;
        this.mesNasc = mesNasc;
    }

    public boolean getAbate() {
        return this.abate;
    }

    public void setAbate(boolean abate) {
        this.abate = abate;
    }

    public int getAlim() {
        return this.alim;
    }

    public void setAlim(int alim) {
        this.alim = alim;
    }

    public int getAnoNasc() {
        return this.anoNasc;
    }

    public void setAnoNasc(int anoNasc) {
        this.anoNasc = anoNasc;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getLeite() {
        return this.leite;
    }

    public void setLeite(int leite) {
        this.leite = leite;
    }

    public int getMesNasc() {
        return this.mesNasc;
    }

    public void setMesNasc(int mesNasc) {
        this.mesNasc = mesNasc;
    }

    @Override
    public String toString() {
        return "CabecaGado {" +
                "anoNasc = " + anoNasc +
                ", codigo = " + codigo +
                ", mesNasc = " + mesNasc +
                "}";
    }
}
