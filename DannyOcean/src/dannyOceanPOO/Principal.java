package dannyOceanPOO;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Principal {

	    public static void main(String[] args) throws IOException {
	        BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
	        Conciertos[] gira = new Conciertos[5];
	        int total = 0;
	        int opcion = 0;

	        do {
	            System.out.println("\n--- 🌊 DANNY OCEAN: EURO-TOUR 2026 ---");
	            System.out.println("1. Registrar Concierto");
	            System.out.println("2. Buscar por Zona");
	            System.out.println("3. Añadir Canción al Setlist");
	            System.out.println("4. Salir");
	            System.out.print("Selecciona una opción: ");

	            try {
	                opcion = Integer.parseInt(leer.readLine());

	                switch (opcion) {
	                    case 1:
	                        if (total < 5) {
	                            // Validación de ID Único
	                            int id;
	                            while (true) {
	                                System.out.print("ID (1-1025): ");
	                                id = Integer.parseInt(leer.readLine());
	                                boolean repetido = false;
	                                for (int i = 0; i < total; i++) {
	                                    if (gira[i].getId() == id) repetido = true;
	                                }
	                                if (id >= 1 && id <= 1025 && !repetido) break;
	                                System.out.println("ID no válido o ya registrado.");
	                            }

	                            System.out.print("Ciudad: ");
	                            String ciudad = leer.readLine();
	                            System.out.print("País: ");
	                            String pais = leer.readLine();
	                            
	                            // Validación de Zona
	                            String zona;
	                            while (true) {
	                                System.out.print("Zona (Front Stage, Pista, Bloque 1, 2, 3): ");
	                                zona = leer.readLine();
	                                if (zona.equalsIgnoreCase("front stage") || zona.equalsIgnoreCase("pista") ||
	                                    zona.equalsIgnoreCase("bloque 1") || zona.equalsIgnoreCase("bloque 2") ||
	                                    zona.equalsIgnoreCase("bloque 3")) break;
	                                System.out.println("Zona no válida.");
	                            }

	                            gira[total] = new Conciertos(id, ciudad, pais, zona);
	                            total++;
	                        } else {
	                            System.out.println("Tour lleno.");
	                        }
	                        break;

	                    case 2:
	                        System.out.print("Introduce zona a buscar: ");
	                        String buscarZona = leer.readLine();
	                        boolean hayResultados = false;
	                        for (int i = 0; i < total; i++) {
	                            if (gira[i].getZona().equalsIgnoreCase(buscarZona)) {
	                                gira[i].mostrarDatos();
	                                hayResultados = true;
	                            }
	                        }
	                        if (!hayResultados) System.out.println("Sin resultados.");
	                        break;

	                    case 3:
	                        System.out.print("ID del concierto: ");
	                        int busqId = Integer.parseInt(leer.readLine());
	                        int index = -1;
	                        for (int i = 0; i < total; i++) {
	                            if (gira[i].getId() == busqId) index = i;
	                        }

	                        if (index != -1) {
	                            System.out.print("Nombre de la canción: ");
	                            String cancion = leer.readLine();
	                            if (gira[index].agregarCancion(cancion)) System.out.println("¡Añadida!");
	                            else System.out.println("Máximo 4 canciones alcanzado.");
	                        } else {
	                            System.out.println("No existe ese ID.");
	                        }
	                        break;
	                }
	            } catch (Exception e) {
	                System.out.println("Entrada incorrecta.");
	            }
	        } while (opcion != 4);

	        // Comentario de salida del programa
	        System.out.println("\n🌊 ¡El Euro-Tour 2026 ha finalizado! ¡Nos vemos en Babylón!");
	    }
	}
		
	


