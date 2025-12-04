
public class GestionPedidos {
    private PlatoComida[] mispedidos;
    private Bebida[] misbebidas;
    private int posActualpedidos;
    private int posActualBebidas;

    public GestionPedidos(int tamaño) {
        mispedidos = new PlatoComida[tamaño];

        posActualpedidos = 0;

    }

    public void AñadirBebida(int medida) {
        misbebidas = new Bebida[medida];
        posActualBebidas = 0;
    }

    public void AñadirPedido(PlatoComida pedido) {
        mispedidos[posActualpedidos] = pedido;
        posActualpedidos++;
    }

    public void AñadirBebida(Bebida pedido) {
        misbebidas[posActualBebidas] = pedido;
        posActualBebidas++;
    }

    public PlatoComida[] getMispedidos() {
        return mispedidos;
    }

    public Bebida[] getMisbebidas() {
        return misbebidas;
    }

    public String PrecioTotal() {
        double precioTotal = 0;
        for (int i = 0; i < mispedidos.length; i++) {
            precioTotal += mispedidos[i].getPrecio();
        }
        for (int i = 0; i < misbebidas.length; i++) {
            precioTotal += misbebidas[i].getPrecio();
        }
        return "El precio total es: " + precioTotal;
    }
}
