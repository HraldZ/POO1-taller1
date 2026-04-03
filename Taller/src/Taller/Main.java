package Taller;

//Joan Zambra- 21.886.975-0 - ICCI.
//Fernando Herrera- 22.057.550-0 - ICCI.

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;


public class Main {

	public static void mod(String ruta2, int linea, String nuevoContenido) throws IOException {
		List<String> lineas = Files.readAllLines(Path.of(ruta2));
		lineas.set(linea - 1, nuevoContenido);
		Files.write(Path.of(ruta2), lineas);
		System.out.println("Línea " + linea + " actualizada correctamente.");
	}

	public static void modContraseña(String ruta, int linea, String nuevaContraseña) throws IOException {
		List<String> lineas = Files.readAllLines(Path.of(ruta));
		lineas.set(linea - 1, nuevaContraseña);
		Files.write(Path.of(ruta), lineas);
		System.out.println("Contraseña actualizada correctamente.");
	}

	public static String fechan(int dia, int mes, int año) {
		Scanner sc2 = new Scanner(System.in);
		// dia
		do {
			System.out.print("Dia: ");
			dia = sc2.nextInt();
			if (dia > 31 || dia < 1) {
				System.out.println("Dia no valido, ingrese nuevamente.");
			}
		} while (dia > 31 || dia < 1);
		// Mes
		do {
			System.out.print("Mes: ");
			mes = sc2.nextInt();
			if (mes > 12 || mes < 1) {
				System.out.println("Mes no valido, ingrese nuevamente.");
			}
		} while (mes > 12 || mes < 1);
		// Año
		do {
			System.out.print("Año: ");
			año = sc2.nextInt();
			if (año < 2026 || año > 2028) {
				System.out.println("Año no valido, ingrese nuevamente.");
			}
		} while (año > 2026 || año < 2000);

		String fechaNueva = dia + "/" + mes + "/" + año;
		sc2.close(); // Del Doc 2
		return fechaNueva;
	}

	// Método burbuja del Doc 1
	public static void burbuja(String[] nombres, int[] horas, int total) {
		for (int i = 0; i < total - 1; i++) {
			for (int j = 0; j < total - 1 - i; j++) {
				if (horas[j] < horas[j + 1]) {
					// Intercambiar horas
					int tempHora = horas[j];
					horas[j] = horas[j + 1];
					horas[j + 1] = tempHora;

					// Intercambiar nombres (mantener listas sincronizadas)
					String tempNombre = nombres[j];
					nombres[j] = nombres[j + 1];
					nombres[j + 1] = tempNombre;
				}
			}
		}
	}

	public static void main(String[] args) {
		// listas
		String[] nombres = new String[300];
		String[] fechas = new String[300];
		int[] horas = new int[300];
		String[] actividades = new String[300];

		String[] usuariosTotales = new String[3];
		String[] contraseñasTotales = new String[3];

		int[] contadorUsuario = new int[300];
		int contadorLinea = 1;

		int dia = 0;
		int mes = 0;
		int año = 0;

		int hora3 = 0;
		boolean valido = false;

		// ruta registros .txt
		String ruta2 = "src/registros.txt";
		Scanner sc = new Scanner(System.in);

		// Arrays para actividades únicas y horas acumuladas
		String[] actunicas0 = new String[300];
		int[] horasacumuladas0 = new int[300];
		int totalunicos0 = 0;

		// Lectura inicial del archivo de registros
		try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
			String linea;
			int cont = 0;
			while ((linea = lector2.readLine()) != null) {

				String disp = "Disponible";
				String[] partes = linea.split(";");
				String usuario2 = partes[0];
				String fecha = partes[1];
				int hora = Integer.valueOf(partes[2]);
				String actividad = partes[3];

				nombres[cont] = usuario2;
				fechas[cont] = fecha;
				horas[cont] = hora;
				actividades[cont] = actividad;
				
				
				

				if (!usuario2.equals(disp)) {
					boolean encontrado = false;
					for (int i = 0; i < totalunicos0; i++) {
						if (actunicas0[i].equals(actividad)) {
							horasacumuladas0[i] += hora;
							encontrado = true;
							break;
						}
					}
					if (!encontrado) {
						actunicas0[totalunicos0] = actividad;
						horasacumuladas0[totalunicos0] = hora;
						totalunicos0++;
					}
				}
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				

				cont++;
			}
		} catch (IOException e) {
			System.out.println("ERROR" + e.getMessage());
		}

		// Menu principal
		System.out.println("1) Menu de usuarios. ");
		System.out.println("2) Menu de analisis. ");
		System.out.println("3) Salir.");

		int intro = sc.nextInt();
		sc.nextLine();
		switch (intro) {

		case 1:
			String nombreIngresado;
			String contraseñaIngresada;
			String ruta = "src/usuarios.txt";

			// Lectura de usuarios ANTES del do-while (del Doc 2)
			try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
				String linea;
				int i = 0;
				while ((linea = lector.readLine()) != null) {
					String[] partes = linea.split(";");
					String usuario = partes[0];
					String contrasena = partes[1];
					usuariosTotales[i] = usuario;
					contraseñasTotales[i] = contrasena;
					i++;
				}
			} catch (IOException e) {
				System.out.println("ERROR" + e.getMessage());
			}

			// Validación de login con comparación correcta (del Doc 2)
			do {
				System.out.print("Usuario: ");
				nombreIngresado = sc.nextLine();

				System.out.print("Contraseña: ");
				contraseñaIngresada = sc.nextLine();
				System.out.println(" ");

				for (int a = 0; a <= 2; a++) {
					if (usuariosTotales[a] != null &&
						usuariosTotales[a].equals(nombreIngresado) &&
						contraseñasTotales[a].equals(contraseñaIngresada)) {
						valido = true;
						break;
					}

				}
			} while (!valido);

			if (valido) {
				int intro2 = 0;
				while (intro2 != 5) {
					System.out.printf("Bienvenido %s", nombreIngresado);
					System.out.println(" ");
					System.out.println("1) Registrar actividad.");
					System.out.println("2) Modificar actividad.");
					System.out.println("3) Eliminar actividad");
					System.out.println("4) Cambiar contraseña");
					System.out.println("5) Salir.");

					intro2 = sc.nextInt();
					sc.nextLine();
					switch (intro2) {

					case 1:
						// registrar actividad
						System.out.println("Ingrese nuevo registro de actividad: ");
						System.out.println("Ingrese fecha.... ");
						String fechaNueva = fechan(dia, mes, año);
						do {
							System.out.print("Duracion (Horas): ");
							hora3 = sc.nextInt();
							if (hora3 > 24 || hora3 < 1) {
								System.out.println("Hora no valida, ingrese nuevamente.");
							}
						} while (hora3 > 24 || hora3 < 1);

						sc.nextLine();
						System.out.print("Ingrese tipo de actividad: ");
						String actividad1 = sc.nextLine();

						try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta2, true))) {
							String lineaNueva = nombreIngresado + ";" + fechaNueva + ";" + hora3 + ";" + actividad1;
							bw.newLine();
							bw.write(lineaNueva);
						} catch (IOException e) {
							System.out.println("ERROR" + e.getMessage());
						}
						System.out.println("Actividad registrada con exito");
						System.out.println(" ");
						break;

					case 2:
						System.out.println("Cual actividad deseas modificar? ");
						System.out.println("0) Regresar.");

						try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
							String linea;
							int cont = 1;
							while ((linea = lector2.readLine()) != null) {
								if (linea.contains(nombreIngresado) || linea.contains("Disponible")) {
									System.out.println(cont + ")" + linea);
									contadorUsuario[cont] = contadorLinea;
									cont++;
									contadorLinea++;
								} else {
									contadorLinea++;
								}
							}
						} catch (IOException e) {
							System.out.println("ERROR" + e.getMessage());
						}

						int intro3 = sc.nextInt();
						while (intro3 != 0) {

							// menu 3
							System.out.println("Que deseas modificar?");
							System.out.println("0) Regresar.");
							System.out.println("1) Fecha");
							System.out.println("2) Duracion");
							System.out.println("3) Tipo de actividad");

							int opcionModificar = sc.nextInt();

							int lineaTxt = contadorUsuario[intro3];
							sc.nextLine();
							switch (opcionModificar) {

							// regresar
							case 0:
								intro3 = 0;
								break;

							// fecha
							case 1:
								System.out.println("Ingrese fecha nueva formato dia/mes/año: ");
								fechaNueva = fechan(dia, mes, año);
								System.out.println("Fecha modificada con exito!");
								String nuevoContenido = nombreIngresado + ";" + fechaNueva + ";" + horas[lineaTxt - 1] + ";" + actividades[lineaTxt - 1];
								fechas[lineaTxt - 1] = fechaNueva;
								try {
									mod(ruta2, contadorUsuario[intro3], nuevoContenido);
								} catch (IOException e) {
									System.out.println("ERROR" + e.getMessage());
								}
								intro3 = 0;
								break;

							// duracion
							case 2:
								int horaNueva;
								System.out.print("Ingrese nueva duracion de la actividad: ");
								do {
									horaNueva = sc.nextInt();
									if (horaNueva <= 0 || horaNueva > 24) {
										System.out.print("Hora invalida, ingrese nuevamente :");
									}
								} while (horaNueva <= 0 || horaNueva > 24);

								nuevoContenido = nombreIngresado + ";" + fechas[lineaTxt - 1] + ";" + horaNueva + ";" + actividades[lineaTxt - 1];
								horas[lineaTxt - 1] = horaNueva;
								try {
									mod(ruta2, contadorUsuario[intro3], nuevoContenido);
								} catch (IOException e) {
									System.out.println("ERROR" + e.getMessage());
								}
								System.out.println("Hora cambiada exitosamente");
								System.out.println(" ");
								intro3 = 0;
								break;

							// tipo de actividad
							case 3:
								System.out.print("Ingrese nuevo tipo de actividad: ");
								String actividadNueva = sc.nextLine();
								nuevoContenido = nombreIngresado + ";" + fechas[lineaTxt - 1] + ";" + horas[lineaTxt - 1] + ";" + actividadNueva;
								actividades[lineaTxt - 1] = actividadNueva;
								try {
									mod(ruta2, contadorUsuario[intro3], nuevoContenido);
								} catch (IOException e) {
									System.out.println("ERROR" + e.getMessage());
								}
								System.out.println("Actividad modificada con exito!");
								intro3 = 0;
								break;

							default:
								System.out.println("Opcion invalida.");
							}
						}
						intro2 = 0;
						break;

					// 3) eliminar actividad
					case 3:
						contadorUsuario = new int[300];
						contadorLinea = 1;

						try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
							String linea;
							int cont = 1;
							while ((linea = lector2.readLine()) != null) {
								if (linea.contains(nombreIngresado)) {
									System.out.println(cont + ")" + linea);
									contadorUsuario[cont] = contadorLinea;
									cont++;
									contadorLinea++;
								} else {
									contadorLinea++;
								}
							}
						} catch (IOException e) {
							System.out.println("ERROR" + e.getMessage());
						}
						System.out.println("Que linea desea eliminar?...");
						int lineaEliminar = sc.nextInt();
						int lineaTxt = contadorUsuario[lineaEliminar];
						String nuevoContenido = "Disponible;...;0;....";
						actividades[lineaTxt - 1] = "....";
						try {
							mod(ruta2, contadorUsuario[lineaEliminar], nuevoContenido);
						} catch (IOException e) {
							System.out.println("ERROR" + e.getMessage());
						}
						break;

					// cambiar contraseña
					case 4:
						System.out.print("Ingrese nueva contraseña: ");
						String nuevaContraseña = sc.nextLine();
						String nuevaContraseñaUsuario = nombreIngresado + ";" + nuevaContraseña;
						try {
							modContraseña(ruta, 1, nuevaContraseñaUsuario);
						} catch (IOException e) {
							System.out.println("ERROR" + e.getMessage());
						}
						break;

					case 5:
						valido = false;
						break;

					// cualquier otra opcion
					default:
						System.out.println("Opcion Invalida");
					}
				}
			}
			break;

		case 2:
			// Menu analítico (estructura del Doc 2 con while, contenido funcional del Doc 1)
			System.out.println("");
			System.out.println("Bienvenido al menu de analisis!");
			System.out.println("");
			System.out.println("1) Actividad más realizada");
			System.out.println("2) Actividad más realizada por cada usuario");
			System.out.println("3) Usuario con mayor procastinacion");
			System.out.println("4) Ver todas las actividades");
			System.out.println("5) Salir");

			int intro4 = sc.nextInt();

			while (intro4 != 5) {
				switch (intro4) {
				case 1:
					// Actividad más realizada usando burbuja (del Doc 1)
					burbuja(actunicas0, horasacumuladas0, totalunicos0);
					if (actunicas0[0] != null) {
					System.out.println("Actividad más realizada: " + actunicas0[0] + " -> " + horasacumuladas0[0] + " horas");
					}else {
						System.out.println("Archivo de texto vacio");
					}
					break;

				case 2:
					

					
					System.out.println("Actividad más realizada por cada usuario: ");
					
					
					ruta = "src/usuarios.txt";

					try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
						String linea;
						int i = 0;
						while ((linea = lector.readLine()) != null) {
							String[] partes = linea.split(";");
							String usuario = partes[0];
							usuariosTotales[i] = usuario;
							i++;
						}
					} catch (IOException e) {
						System.out.println("ERROR" + e.getMessage());
					}
					
					
					
					
					
					
					int lineastot = 0 ;
					String[] actotal = new String[300];
					String[] Nombreact = new String[300];
					int[] Horastot = new int[300];
					try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
						String linea;

						int cont = 0;
						while ((linea = lector2.readLine()) != null) {

							String[] partes = linea.split(";");
							String usuario2 = partes[0];
							String actividad = partes[3];
							int horas1 = Integer.valueOf(partes[2]);
							actotal[cont] = actividad;
							Nombreact[cont] = usuario2;
							Horastot[cont] = horas1;
							cont++;
							lineastot = cont;

						}
					}catch (Exception e) {
						System.out.println("ERROR" + e.getMessage());
					}
					int Usutotal= usuariosTotales.length;
					for (int u = 0; u<Usutotal;u++) {
						String[] actunicas1 = new String[300];
						int[] horasacumuladas1 = new int[300];
						int totalunicos1=0;


						for(int l=0;l<lineastot;l++) {
							if(usuariosTotales[u].equals(Nombreact[l])) {
								boolean encontrado = false;
								
								for (int i = 0; i < totalunicos1; i++) {

									if (actunicas1[i].equals(actotal[l])) {
										horasacumuladas1[i] += Horastot[l];
										encontrado = true;
										break;
									
									
									}

								}
								if (!encontrado) {
									actunicas1[totalunicos1] = actotal[l];
									horasacumuladas1[totalunicos1] = Horastot[l];
									totalunicos1++;
								}
							}
							
						}
						burbuja(actunicas1, horasacumuladas1, totalunicos1);
						if( actunicas1[0] != null) {
							System.out.println(usuariosTotales[u] + "----> " +actunicas1[0] + "-----> " + horasacumuladas1[0]);
						} else {
							System.out.println("No hay archivo de texto ");
						}

					}
					break;

				case 3:
					//lectura para sacar usuarios totales
					 ruta = "src/usuarios.txt";
					try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
						String linea;
						int i = 0;
						while ((linea = lector.readLine()) != null) {
							String[] partes = linea.split(";");
							String usuario = partes[0];
							usuariosTotales[i] = usuario;
							i++;
						}
					}catch(Exception e) {
						System.out.println("Error" + e.getMessage());
					}
					
					
					
					int[] horastotAn = new int[300] ;
					String[] actotAn = new String[300]; 
					String[] nombretotAn = new String[300]; 
					String[] nombreacumulado = new String[300];
					int[] horasacumuladas = new int[300];
					 lineastot = 0;
					
					System.out.println("Usuario con mayor procastinacion");
					//lectura de archivos para ver el usuario con mayor procrastinacion
					try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
						String linea;

						int cont = 0;
						while ((linea = lector2.readLine()) != null) {
							String[] partes = linea.split(";") ;
							String nombreAn = partes[0];
							String actvAn = partes[3];
							int horasAn = Integer.valueOf(partes[2]);
							horastotAn[cont] = horasAn ;
							nombretotAn[cont] = nombreAn ;
							actotAn[cont] = actvAn;
							cont++;
							lineastot=cont;
						}
							int usuarioscant = usuariosTotales.length;
							
							for(int i = 0 ; i < usuarioscant;i++ ) {
								for(int l = 0 ; l < lineastot ; l++) {
									if(usuariosTotales[i].equals(nombretotAn[l])) {
										nombreacumulado[i] = usuariosTotales[i] ;
										horasacumuladas[i] += horastotAn[l];
										
										
									
									}
									
								}
							}
							burbuja(nombreacumulado, horasacumuladas, usuarioscant);
							if (nombreacumulado[0] != null) {
								System.out.println("La persona que mas procrastino fue " + nombreacumulado[0] + " Con " + horasacumuladas[0] + " Horas ");
							}else {
								System.out.println("la lista de texto esta vacia");
							}
					
						
					}catch (Exception e) {
						System.out.println("error" + e.getMessage());
					}

					break;

				case 4:
					System.out.println("Ver todas las actividades");
					// actividades sin repetir 
					for (int i = 0; i < totalunicos0; i++) {
						
						System.out.println((i + 1) + ") " + actunicas0[i]);
					}
					break;

				default:
					System.out.println("Opcion Invalida");
					break;
				}

				// Volver a mostrar menú analítico
				System.out.println("");
				System.out.println("1) Actividad más realizada");
				System.out.println("2) Actividad más realizada por cada usuario");
				System.out.println("3) Usuario con mayor procastinacion");
				System.out.println("4) Ver todas las actividades");
				System.out.println("5) Salir");
				intro4 = sc.nextInt();
			}
			System.out.println("Saliendo....");
			break;

		case 3:
			System.out.println("Terminando.");
			break;

		default:
			System.out.println("Opcion Invalida.....");
			break;
		}
		sc.close();
	}
}
