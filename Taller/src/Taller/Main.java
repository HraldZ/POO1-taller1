package Taller;



import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;


public class Main {

	
	// no terminado
	public static void mod( String nombreIngresado) {
		
		String ruta2 = "src/registros.txt";
		
		
		
		String[]  nombres = new String[300];
	
		String[] fechas = new String[300];
		String[] horas = new String[300];
		String[] actividades = new String[300];
		
		try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
			String linea;
			int cont = 1;
			int contadorLinea = 1;
			while ((linea = lector2.readLine()) != null) {
				
				String[] partes = linea.split(";");
				String usuario = partes[0];
				String fecha = partes[1];
				int hora = Integer.valueOf(partes[2]);
				String actividad = partes[3];
				
				
				if (linea.contains(nombreIngresado)) {			
					
					nombres[cont] = usuario;
					
					System.out.println(cont + ")" + linea);
					System.out.println(contadorLinea);
					cont++;
					contadorLinea++;
				}else {
					contadorLinea++;
				}
			
									
		
			}
		}catch(IOException e) {
			System.out.println("error");
		}
	}
	
	
	public static String fechaControlError(int dia, int mes, int año) {
		Scanner sc2 = new Scanner(System.in);
		
		
		do{
			System.out.print("Dia: ");
			dia = sc2.nextInt();
			if (dia >31 || dia <1) {
				System.out.println("Dia no valido, ingrese nuevamente.");
			}
		}while(dia >31 || dia <1);
		
		//Mes
		do{
			System.out.print("Mes: ");
			mes = sc2.nextInt();
			if (mes >12 || mes <1) {
				System.out.println("Mes no valido, ingrese nuevamente.");
			}
		}while(mes >12 || mes <1);
		//Año
		do{
			System.out.print("Año: ");
			año = sc2.nextInt();
			if (año >2026 || año <2000) {
				System.out.println("Año no valido, ingrese nuevamente.");
			}
		}while(año >2026 || año <2000);
		
		String fechaNueva = dia + "/" + mes + "/" + año;
		
		
		sc2.close();
	
		return fechaNueva;
	}
	


	public static void main(String[] args) {
		
		//listas
		String[] nombres = new String[300];
		String[] fechas = new String[300];
		int[] horas = new int[300];
		String[] actividades = new String[300];
		
		String[] usuarios = new String[100];
		String[] contraseans = new String[100];
		
		int dia = 0;
		int mes = 0;
		int año = 0;
		
		int hora3 = 0;
		boolean valido = true;
		
		//ruta registros .txt
		String ruta2 = "src/registros.txt";
		Scanner sc = new Scanner(System.in);
		
		
		try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
			String linea;
			int cont = 0;
			int contadorLinea = 1;
			while ((linea = lector2.readLine()) != null) {
				
				String[] partes = linea.split(";");
				
				String usuario2 = partes[0];
				String fecha = partes[1];
				int hora = Integer.valueOf(partes[2]);
				String actividad = partes[3];
				
				nombres[cont] = usuario2;
				fechas[cont] = fecha;
				horas[cont] = hora;
				actividades[cont] = actividad;
				
				
				cont ++;		
			}									
		}catch (IOException e) {
			System.out.println("ERROR" + e.getMessage());
		}	
			
		
		for (int i = 0 ; i < 300; i++) {	
			System.out.println("linea");
			System.out.println(nombres[i]);	
			System.out.println(fechas[i]);
			System.out.println(horas[i]);
			System.out.println(actividades[i]);
			System.out.println("  ");
		}
		
		
		

		// Menu 1
		System.out.println("1) Menu de usuarios. ");
		System.out.println("2) Menu de anailis. ");
		System.out.println("3) Salir.");
		
		
		int intro = sc.nextInt();
		sc.nextLine();
		switch(intro) {
		
		case 1:
			//Preguntar al usuario nombre y contraseña
			// estoy haciendo el while para que lea el usuario correctamente 			
			//////			
			String nombreIngresado ;
			String contraseñaIngresada ;

			do{	
				System.out.print("Usuario: ");
				nombreIngresado = sc.nextLine();
				
				System.out.print("Contraseña: ");
				contraseñaIngresada = sc.nextLine();
				System.out.println(" ");
				String ruta = "src/usuarios.txt";
				valido = false;
				
				try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
					String linea;
					while ((linea = lector.readLine()) != null) {
						
						String[] partes = linea.split(";");
						String usuario = partes[0];
						String contrasena = partes[1];
						
						
						if (usuario.equals(nombreIngresado) && contrasena.equals(contraseñaIngresada)) {
							valido = true;
							break;
						}else {
							System.out.println("Incorrecto");
							break;
						}	
					}
				}catch (IOException e) {
					System.out.println("ERROR" + e.getMessage());
				}	
			}while (!valido);
			

			if (valido) {
				int intro2 = 0;
				
				try {
					while (intro2 != 5) {
						
						//menu 2
						System.out.printf("Bienvenido %s",nombreIngresado);
						System.out.println(" ");
						System.out.println("1) Registrar actividad.");
						System.out.println("2) Modificar actividad.");
						System.out.println("3) Eliminar actividad");
						System.out.println("4) Cambiar contraseña");
						System.out.println("5) Salir.");
						
						intro2 = sc.nextInt();
						
						sc.nextLine();
						
						switch (intro2) {
							
						
						case 0:
							break;
						
						case 1:
							//registrar actividad
							
							System.out.println("Ingrese nuevo registro de actividad: ");
							//falta perfeccionar la fecha completa
							System.out.println("Ingrese fecha.... ");
							//Dia
							
							do{
								System.out.print("Dia: ");
								dia = sc.nextInt();
								if (dia >31 || dia <1) {
									System.out.println("Dia no valido, ingrese nuevamente.");
								}
							}while(dia >31 || dia <1);
							
							//Mes
							do{
								System.out.print("Mes: ");
								mes = sc.nextInt();
								if (mes >12 || mes <1) {
									System.out.println("Mes no valido, ingrese nuevamente.");
								}
							}while(mes >12 || mes <1);
							//Año
							do{
								System.out.print("Año: ");
								año = sc.nextInt();
								if (año >2026 || año <2000) {
									System.out.println("Año no valido, ingrese nuevamente.");
								}
							}while(año >2026 || año <2000);
							
							String fechaNueva = dia + "/" + mes + "/" + año;
							

							//Horas
							do{
								System.out.print("Duracion (Horas): ");
								hora3 = sc.nextInt();
								if (hora3 >24 || hora3 <1) {
									System.out.println("Hora no valida, ingrese nuevamente.");
								}
							}while(hora3 >24 || hora3 <1);
							
							
							sc.nextLine();
							System.out.print("Ingrese tipo de actividad: ");
							String actividad1 = sc.nextLine();
							
							try(BufferedWriter bw  = new BufferedWriter(new FileWriter(ruta2, true))) {
								
								String lineaNueva = nombreIngresado +";" + fechaNueva + ";" + hora3 + ";" + actividad1 ; 
								bw.newLine();
								bw.write(lineaNueva);	
							}
							System.out.println("Actividad registrada con exito");
							System.out.println(" ");
							break;										

							
						case 2:
							// modificar actividad
							// funcion para que busque todas las lineas que comienzan con el usuario ingresado al principio
							System.out.println("Cual actividad deseas modificar? ");
							System.out.println("0) Regresar.");
							try (BufferedReader lector2 = new BufferedReader(new FileReader(ruta2))) {
								String linea;
								int cont = 1;
								int contadorLinea = 1;
								while ((linea = lector2.readLine()) != null) {
									
									if (linea.contains(nombreIngresado)) {										
										System.out.println(cont + ")" + linea);
										
										cont++;
										contadorLinea++;
									}else {
										contadorLinea++;
									}
								}
							}catch (IOException e) {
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
								sc.nextLine(); 
								switch(opcionModificar) {
									
								// regresar
								case 0:
									//devuelve al menu 2
									intro3 = 0;
									break;
										
									
								// fecha
								case 1:
									System.out.print("Ingrese fecha nueva formato dia/mes/año: ");
									String fechaNueva2 = sc.nextLine();
									System.out.println("Fecha modificada con exito!");	
										
									try {
										BufferedWriter bw = new BufferedWriter(new FileWriter(ruta2, true));
										bw.newLine();
										bw.write("q;" + fechaNueva2+ ";1;2");
										bw.close();
									}catch (IOException e) {
											System.out.println(e.getMessage());
									}
									intro2 = 0;
									;
									break;
										
										
										
								//duracion
								case 2:
									int horaNueva;
									// falta control de error para negativos 
									System.out.print("Ingrese nueva duracion de la actividad: ");
									do {
										horaNueva = sc.nextInt();
											if (horaNueva <= 0) {
												System.out.print("Hora invalida, ingrese nuevamente :");
											}
									}while (horaNueva <= 0);
										
									System.out.println("hora cambiada exitosamente");
									System.out.println(" ");
									intro3 = 0;
									break;
										
										
										
								//tipo de actividad
								case 3:
									System.out.print("Ingrese nuevo tipo de actividad: ");
									String actividadNueva = sc.nextLine();
									System.out.println("actividad  modificada con exito!");	
										
									intro3 = 0;
									break;
										
								default:
									System.out.println("Opcion invalida.");			
								}
							}									
						intro2 = 0;
						break;
						//3) eliminar actividad	
						case 3:
							break;
							
							
						// cambiar contraseña	
						case 4:
							sc.nextLine();
							System.out.print("Ingrese nueva contraseña: ");
							String nuevaContraseña = sc.nextLine();
							
							break;
							
						case 5:
							valido = false;
							break;
						// cualquier otra opcion
						default:
							System.out.println("Opcion Invalida");				
						}					
					}
				}catch (Exception e) {
					
					System.out.println(e.getMessage());
				}			 
			}
			
			
		// menu analitico		
		case 2:
			System.out.println("");
							System.out.println("");
			// llamar a la funcion
			System.out.println("Bienvenido al menu de analisis!");
			System.out.println("");
			System.out.println("1) Actividad más realizada");
			System.out.println("2) Actividad más realizada por cada usuario");
			System.out.println("3) Usuario con mayor procastinacion");
			System.out.println("4) Ver todas las actividades");
			System.out.println("5) Salir");
			int intro4 = sc.nextInt() ;
			while(intro4 <1 ||intro4>4 ) {
				System.out.println("ERROR NUMERO NO VALIDO");
				System.out.println("");
				
				System.out.println("Bienvenido al menu de analisis!");
				System.out.println("");
				System.out.println("1) Actividad más realizada");
				System.out.println("2) Actividad más realizada por cada usuario");
				System.out.println("3) Usuario con mayor procastinacion");
				System.out.println("4) Ver todas las actividades");
				System.out.println("5) Salir");
				
				 intro4 = sc.nextInt() ;
				
			}
			
			switch (intro4) {
			case 1: {
				
				
				
				
				
				
			}
			case 2: 
				
			
			case 3: 
			
			
			case 4: 
				
				
			
			}
			//llamar a la funcion
			
			
			
			
			
			
			
			
			
			
			
		case 3:
			System.out.println("Terminando.");
			// terminar todo
			break;
		default:
			System.out.println("ERROR NUMERO NO VALIDO");
			System.out.println("");
			System.out.println("1) Menu de usuarios. ");
			System.out.println("2) Menu de analisis. ");
			System.out.println("3) Salir. ");

			 intro = sc.nextInt();
		}
		sc.close();			
	}
}
