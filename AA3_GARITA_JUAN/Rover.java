import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class Rover {
  private double potenciaInicial;
  private double potenciaDisponible;
  private int recargasRestantes;
  private int cantidadDeteccionesCalor;
  private String nombrePropio;
  private int posicionInicialX;
  private int posicionActualX;
  private int posicionInicialY;
  private int posicionActualY;
  private String codigoRover;
  private List<List<String>> mandatosExitosos;
  private List<List<String>> mandatosFallidos;

  public Rover(String nombrePropioP, double potenciaP) {
    nombrePropio = nombrePropioP;
    potenciaInicial = potenciaP;
    potenciaDisponible = potenciaP;
    posicionInicialX = 0;
    posicionActualX = 0;
    posicionInicialY = 0;
    posicionActualY = 0;
    recargasRestantes = 5;
    cantidadDeteccionesCalor = 0;
    codigoRover = "RVR-" + System.currentTimeMillis() % 1000;
    mandatosExitosos = new ArrayList<>();
    mandatosFallidos = new ArrayList<>();
  }

  public Rover(String nombrePropioP) {
    this(nombrePropioP, 100.0);
  }

  public void moverIzquierda() {
    if (validarPotenciaMovimiento()) {
      if (detectarFuga()) {
        registrarMandato("Desplazamiento Izquierda", "Fallido: fuga detectada");
      } else {
        posicionActualX -= 1;
        potenciaDisponible -= 0.5;
        registrarMandato("Desplazamiento Izquierda", "Exitoso");
      }
    } else {
      registrarMandato("Desplazamiento Izquierda", "Fallido: potencia insuficiente");
    }
  }

  public void moverDerecha() {
    if (validarPotenciaMovimiento()) {
      if (detectarFuga()) {
        registrarMandato("Desplazamiento Derecha", "Fallido: fuga detectada");
      } else {
        posicionActualX += 1;
        potenciaDisponible -= 0.5;
        registrarMandato("Desplazamiento Derecha", "Exitoso");
      }
    } else {
      registrarMandato("Desplazamiento Derecha", "Fallido: potencia insuficiente");
    }
  }

  public void moverArriba() {
    if (validarPotenciaMovimiento()) {
      if (detectarFuga()) {
        registrarMandato("Desplazamiento Arriba", "Fallido: fuga detectada");
      } else {
        posicionActualY += 1;
        potenciaDisponible -= 0.5;
        registrarMandato("Desplazamiento Arriba", "Exitoso");
      }
    } else {
      registrarMandato("Desplazamiento Arriba", "Fallido: potencia insuficiente");
    }
  }

  public void moverAbajo() {
    if (validarPotenciaMovimiento()) {
      if (detectarFuga()) {
        registrarMandato("Desplazamiento Abajo", "Fallido: fuga detectada");
      } else {
        posicionActualY -= 1;
        potenciaDisponible -= 0.5;
        registrarMandato("Desplazamiento Abajo", "Exitoso");
      }
    } else {
      registrarMandato("Desplazamiento Abajo", "Fallido: potencia insuficiente");
    }
  }

  public String consultarEstado() {
    String estado = "";
    estado += "Código: " + codigoRover + "\n";
    estado += "Nombre: " + nombrePropio + "\n";
    estado += "Potencia inicial: " + potenciaInicial + "\n";
    estado += "Potencia disponible: " + potenciaDisponible + "\n";
    estado += "Recargas restantes: " + recargasRestantes + "\n";
    estado += "Posición inicial: (" + posicionInicialX + ", " + posicionInicialY + ")\n";
    estado += "Posición actual: (" + posicionActualX + ", " + posicionActualY + ")\n";
    estado += "Detecciones de calor realizadas: " + cantidadDeteccionesCalor + "\n";
    estado += "Mandatos exitosos: " + mandatosExitosos + "\n";
    estado += "Mandatos fallidos: " + mandatosFallidos + "\n";
    return estado;
  }

  public void recargarPotencia(double potenciaP) {
    if (validarRecargaDisponible()) {
      potenciaDisponible += potenciaP;
      recargasRestantes -= 1;
      registrarMandato("Recarga Potencia", "Exitoso");
    } else {
      registrarMandato("Recarga Potencia", "Fallido: cargas agotadas");
    }
  }

  private boolean validarPotenciaMovimiento() {
    return potenciaDisponible >= 0.75;
  }

  private boolean validarRecargaDisponible() {
    return recargasRestantes > 0;
  }

  private boolean detectarFuga() {
    potenciaDisponible -= 0.25;
    cantidadDeteccionesCalor += 1;
    Random generador = new Random();
    double deteccion = generador.nextDouble();
    return deteccion >= 0.5;
  }

  private void registrarMandato(String tipo, String estado) {
    List<String> mandato = new ArrayList<>();
    mandato.add(tipo);
    mandato.add(estado);
    mandato.add(obtenerFechaHoraActual());
    if (estado.equals("Exitoso")) {
      mandatosExitosos.add(mandato);
    } else {
      mandatosFallidos.add(mandato);
    }
  }

  private String obtenerFechaHoraActual() {
    Date fecha = new Date();
    SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
    return formatoFecha.format(fecha);
  }
}