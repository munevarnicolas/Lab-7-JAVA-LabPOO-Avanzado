package App;
import Model.Reserva;
import Service.SistemaReservas;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("SISTEMA DE RESERVAS: \n");

        SistemaReservas sistema = new SistemaReservas();

        System.out.println("Creando reservas: ");
        Reserva reserva1 = new Reserva(1, "Nicolas Munevar", "2018/12/07", 2);
        Reserva reserva2 = new Reserva(2, "Laura Garcia", "2023/06/24", 3);
        Reserva reserva3 = new Reserva(3, "Eric Muñoz", "2012/12/16", 1);

        sistema.agregarReserva(reserva1);
        sistema.agregarReserva(reserva2);
        sistema.agregarReserva(reserva3);

        System.out.println("\nModificando reserva: ");
        System.out.println("Antes: " + reserva2.getDuracionHoras() + " horas");

        try
        {
            reserva2.setDuracionHoras(5);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("Después: " + reserva2.getDuracionHoras() + " horas");

        sistema.listarReservas();
        System.out.println("Total de reservas: " + sistema.contarReservas());

        System.out.println("\nEliminando reserva: ");
        try
        {
            sistema.eliminarReserva(2);
        }
        catch (RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("Si ven, si sigue funcionando");


        System.out.println("\nIntentando eliminar reserva inexistente");
        try
        {
            sistema.eliminarReserva(99);
        }
        catch (RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("El programa continua sin problemas");

        sistema.listarReservas();
        System.out.println("Total de reservas: " + sistema.contarReservas());

        System.out.println("\nProbando setter con valor invalido");
        Reserva reserva4 = new Reserva(4, "Test Usuario", "2024/12/10", 1);
        try
        {
            reserva4.setDuracionHoras(-5);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("Duracion actual de reserva 4: " + reserva4.getDuracionHoras() + " horas");

        System.out.println("\n_____________________________");
    }
}