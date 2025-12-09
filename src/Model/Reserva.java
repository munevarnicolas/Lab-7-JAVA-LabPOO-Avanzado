package Model;

public class Reserva
{
    private int idReserva;
    private String cliente;
    private String fecha;
    private int duracionHoras;

    public Reserva(int idReserva, String cliente, String fecha, int duracionHoras)
    {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
    }

    public int getIdReserva()
    {
        return idReserva;
    }

    public String getCliente()
    {
        return cliente;
    }

    public String getFecha()
    {
        return fecha;
    }

    public int getDuracionHoras()
    {
        return duracionHoras;
    }

    public void setIdReserva(int idReserva)
    {
        if (idReserva <= 0)
        {
            throw new IllegalArgumentException("Error: El ID debe ser mayor a 0");
        }
        this.idReserva = idReserva;
    }

    public void setCliente(String cliente)
    {
        if (cliente == null || cliente.isEmpty())
        {
            throw new IllegalArgumentException("Error: El cliente no puede estar vacio");
        }
        this.cliente = cliente;
    }

    public void setFecha(String fecha)
    {
        if (fecha == null || fecha.isEmpty())
        {
            throw new IllegalArgumentException("Error: La fecha no puede estar vacia");
        }
        this.fecha = fecha;
    }

    public void setDuracionHoras(int duracionHoras)
    {
        if (duracionHoras <= 0)
        {
            throw new IllegalArgumentException("Error: La duracion debe ser mayor a 0 horas");
        }
        this.duracionHoras = duracionHoras;
    }

    public void mostrarInfo()
    {
        System.out.println("ID Reserva: " + idReserva);
        System.out.println("Cliente: " + cliente);
        System.out.println("Fecha: " + fecha);
        System.out.println("Duracion: " + duracionHoras + " horas");
        System.out.println("_____________________________");
    }
}