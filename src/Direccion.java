public class Direccion {
    private String Calle;
    private String Col;

    public Direccion(String calle, String col) {
        Calle = calle;
        Col = col;
    }

    public String getCalle() {
        return Calle;
    }

    public void setCalle(String calle) {
        Calle = calle;
    }

    public String getCol() {
        return Col;
    }

    public void setCol(String col) {
        Col = col;
    }
}
