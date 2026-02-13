package dannyOceanPOO;

public class Conciertos {	

	    private int id;
	    private String ciudad;
	    private String pais;
	    private String zona;
	    private double precio;
	    private String[] canciones;
	    private int numCanciones;

	    public Conciertos(int id, String ciudad, String pais, String zona) {
	        this.id = id;
	        this.ciudad = ciudad;
	        this.pais = pais;
	        this.zona = zona;
	        this.precio = asignarPrecio(zona);
	        this.canciones = new String[4];
	        this.numCanciones = 0;
	    }

	    private double asignarPrecio(String zona) {
	        switch (zona.toLowerCase()) {
	            case "front stage": return 90;
	            case "pista": return 60;
	            case "bloque 1": return 100;
	            case "bloque 2": return 70;
	            case "bloque 3": return 63;
	            default: return 0;
	        }
	    }

	    public boolean agregarCancion(String cancion) {
	        if (numCanciones < 4) {
	            canciones[numCanciones] = cancion;
	            numCanciones++;
	            return true;
	        }
	        return false;
	    }

	    public boolean esZonaPremium() {
	        return zona.equalsIgnoreCase("front stage") ||
	               zona.equalsIgnoreCase("bloque 1");
	    }

	    public void mostrarDatos() {
	        System.out.println("\nID: " + id);
	        System.out.println("Ciudad: " + ciudad);
	        System.out.println("País: " + pais);
	        System.out.println("Zona: " + zona);
	        System.out.println("Precio: " + precio + "€");

	        if (numCanciones == 0) {
	            System.out.println("No tiene canciones asignadas.");
	        } else {
	            System.out.println("Canciones:");
	            for (int i = 0; i < numCanciones; i++) {
	                System.out.println("- " + canciones[i]);
	            }
	        }

	        if (esZonaPremium()) {
	            System.out.println("Zona Premium");
	        }

	        System.out.println("----------------------------");
	    }

	    public int getId() {
	        return id;
	    }

	    public String getZona() {
	        return zona;
	    }
	}


