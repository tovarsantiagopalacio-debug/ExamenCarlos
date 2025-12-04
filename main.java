import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionPedidos gestionPedidos = new GestionPedidos(2);
        gestionPedidos.AñadirBebida(2);

        PlatoComida p1 = new PlatoComida("1","pollo",12000,false);
        PlatoComida p2 = new PlatoComida("1","Carne",10000,false);
        Bebida b1 = new Bebida("1","agua",2000,200);
        Bebida b2 = new Bebida("1","Jugo",4000,200);
        
        gestionPedidos.AñadirPedido(p1);
        gestionPedidos.AñadirPedido(p2);
        gestionPedidos.AñadirBebida(b1);
        gestionPedidos.AñadirBebida(b2);

        for (int i = 0; i < gestionPedidos.getMispedidos().length; i++) {
            System.out.println(gestionPedidos.getMispedidos()[i].MostrarDetalles());
        }
        for (int i = 0; i < gestionPedidos.getMisbebidas().length; i++) {
            System.out.println(gestionPedidos.getMisbebidas()[i].MostrarDetalles());
        }

        System.out.println("El precio total es: " + gestionPedidos.PrecioTotal());


        
    }
}
