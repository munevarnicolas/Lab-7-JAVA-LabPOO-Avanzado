package Service;
import Model.Reserva;
import java.util.ArrayList;

public class SistemaReservas
{
    private ArrayList<Reserva> reservas;

    public SistemaReservas()
    {
        reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva reserva)
    {
        reservas.add(reserva);
        System.out.println("Reserva agregada: " + reserva.getCliente());
    }

    public void eliminarReserva(int idReserva)
    {
        boolean encontrada = false;

        for (int i = 0; i < reservas.size(); i++)
        {
            if (reservas.get(i).getIdReserva() == idReserva)
            {
                encontrada = true;
                reservas.remove(i);
                System.out.println("Reserva eliminada con ID: " + idReserva);
                break;
            }
        }

        if (encontrada == false)
        {
            throw new RuntimeException("Error, no existe reserva con ID " + idReserva);
        }
    }

    public void listarReservas()
    {
        System.out.println("\nLista de Reservas: ");

        for (int i = 0; i < reservas.size(); i++)
        {
            reservas.get(i).mostrarInfo();
        }
    }

    public int contarReservas()
    {
        int total = reservas.size();
        return total;
    }
}
