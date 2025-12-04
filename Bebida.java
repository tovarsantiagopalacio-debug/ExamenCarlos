public class Bebida extends ItemMenu {
    private int VolumenML;

    public Bebida(String id, String nombre, double precio, int VolumenML) {
        super(id, nombre, precio);
        this.VolumenML = VolumenML;
    }

    public int getVolumenML() {
        return VolumenML;
    }

    public void setVolumenML(int VolumenML) {
        this.VolumenML = VolumenML;
    }

     @Override
    public String MostrarDetalles() {
        // Llama a la versión del padre y agrega el dato específico
        return super.MostrarDetalles()+" VolumenML: " + VolumenML;
    }

}
