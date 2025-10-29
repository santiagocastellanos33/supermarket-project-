package caja_registradora;
import java.util.Scanner;
public class caja {

	public static void main(String[] args) {
	
		Scanner entrada= new Scanner (System.in);
	 
		int opcion;
		
		double compratotal = 0;
		do {
		
		System.out.println("Hola apreciado cliente, sea bienvenido a supermercado La despensa colombiana 😁😉");
		System.out.println("¿Que desea comprar el dia de hoy?");
		System.out.println("1. Productos de limpieza");
		System.out.println("2. Productos de amoblado");
		System.out.println("3. Productos alimentarios");
		System.out.println("4. Otros");
		System.out.println("5.Total de toda su compra");
	    opcion = entrada.nextInt();
	
	    
	    
	    switch (opcion) {
	    
	    
	    case 1: 
	    	double totalcompra1 = 0;
	    	int respuesta = 0;
	do {
		
		
	    	System.out.println(" Selecione de la siguiente lista que productos desea llevar ");
	    	System.out.println("1.Jabon en polvo");
	    	System.out.println("2.Limpiavidrios");
	    	System.out.println("3. Limpiador de pisos");
	    	System.out.println("4.Toallas");
	    	System.out.println("5.Desengrasante");
	    	System.out.println("6.Quitamanchas");
	    System.out.println("7.suavizante");
	    System.out.println("8.Escoba");
	    System.out.println("9.Trapeador");
	    System.out.println("10.Plumero");
	    System.out.println("11.Total");
	    System.out.println("12.Volver al menu");
	    int opcion3 = entrada.nextInt();
	    
	    switch(opcion3) {
	    case 1:
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	 respuesta = entrada.nextInt();
cliente l = new cliente();	  
double totala = respuesta*l.getJabonenpolvo();
 totalcompra1 += totala;
 System.out.println("El total de este producto es:"+totala+"$");
 break;
 
	    case 2: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta1 = entrada.nextDouble();
	    	cliente o = new cliente();
	    	double totalb = respuesta1* o.getLimpiavidrios();
	    	totalcompra1 += totalb;
	    	System.out.println("El total de este producto es:"+totalb+"$");
	    	break;
	    	
	    case 3: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta2 = entrada.nextDouble();
	    	cliente q = new cliente();
	    	double totalc = respuesta2*q.getLimpiadordepisos();
	    	totalcompra1 += totalc;
	    	System.out.println("El total de este producto es:"+totalc+"$");
	    	break;
	    	
	    case 4: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta3 = entrada.nextDouble();
	    	cliente g = new cliente();
	    	double totalñ = respuesta3*g.getTelevisor();
	    	totalcompra1 += totalñ;
	    	System.out.println("El total de este producto es:"+totalñ+"$");
break;

	    case 5: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta4 = entrada.nextDouble();
	    	cliente r = new cliente();
	    	double totalk = respuesta4*r.getDesengrasante();
	    	totalcompra1 += totalk;
	    	System.out.println("El total de este producto es:"+totalk+"$");
	    	break; 
	    	
	    case 6: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta5 = entrada.nextDouble();
	    	cliente t = new cliente();
	    	double totalz = respuesta5*t.getQuitamanchas();
	    	totalcompra1 += totalz;
	    	System.out.println("El total de este producto es:"+totalz+"$");
	    	break;
	    	
	    case 7: 
	    	
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta6 = entrada.nextDouble();
	    	cliente m = new cliente();
	    	double totale = respuesta6*m.getSuavizante();
	    	totalcompra1+= totale;
	    	System.out.println("El total de este producton es:"+totale+"$");
	    	
	    	break;
	    	
	    	
	    case 8: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta7 = entrada.nextDouble();
	    	cliente p = new cliente();
	    	double totali = respuesta7*p.getEscobatrapeador();
	    	totalcompra1 += totali;
	    	System.out.println("El total de esta compra es:"+totali+"$");
	    	break;
	    	
	    case 9:
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta8 =entrada.nextDouble();
	    	cliente u = new cliente();
	    	double totalu = respuesta8*u.getEscobatrapeador();
	    	totalcompra1 += totalu;
	    	break; 
	    	
	    case 10: 
	    	
	    	System.out.println("Indique la cantidadn de producto que desea llevar:");
	    	double respuesta9 = entrada.nextDouble();
	    	cliente x = new cliente ();
	    	double totaly = respuesta9*x.getPlumero();
	    	totalcompra1 += totaly;
	    	break; 
	    	
	    case 11: 
	    	System.out.println("El total de su compra es:"+totalcompra1+"$");
	    	compratotal += totalcompra1;
	    	break; 
	    	
	    	default:
	    		System.out.println("Ninguna respuesta guardada");
	    		break; 
	    		
	   }
	} while (respuesta != 12);
	    break;
	     
	    
	    case 2: 
	    	int opcion5;
	    	double totalcompra2 = 0;
	    	int respuesta2 = 0;
	    	do {
	    	System.out.println(" Selecione de la siguiente lista que productos desea llevar ");
	    	System.out.println("1.Armario");
	    	System.out.println("2.Cama");
	    	System.out.println("3.Televisor");
	    	System.out.println("4.Alfombra");
	    	System.out.println("5.Escritorio");
	    System.out.println("6.Lampara");
	    System.out.println("7.Total");
	     opcion5 = entrada.nextInt();
	    
	    switch(opcion5) {
	    
	   
	    case 1: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	 respuesta2 = entrada.nextInt();
	    	cliente y = new cliente();
	    	double totalz = respuesta2*y.getArmario();
	    	totalcompra2 += totalz;
	    	System.out.println("El total de este producto es:"+totalz+"$");
	    	break;
	    	
	    case 2: 
	    	System.out.println("Indique la cantidad de producto que desea llevar");
	    	double respuesta1 = entrada.nextDouble();
	    	cliente u = new cliente();
	    	double total3 = respuesta1*u.getCama();
	    	totalcompra2 += total3;
	    	System.out.println("El total de este producto es:"+total3+"$");
	    
	    break;
	    
	    case 3: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    double respuesta23 = entrada.nextDouble();
	    cliente i = new cliente();
	    double total9 = respuesta23*i.getTelevisor();
	    totalcompra2 = total9;
	    System.out.println("El total de este producto es:"+total9+"$");
	    break;
	    
	    case 4: 
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    double respuesta7 = entrada.nextDouble();
	    cliente clien = new cliente();
	    double total12 = respuesta7*clien.getAlfombra();
	    totalcompra2 += total12;
	    System.out.println("El total de este producto es:"+total12+"$");
	    break;
	    
	    case 5: 
	    	
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta9 = entrada.nextDouble();
	    	cliente re = new cliente();
	    	double total32 = respuesta9*re.getEscitorio();
	    	totalcompra2 += respuesta9; 
	    	System.out.println("El total de este producto es:"+total32+"$");
	    	break; 
	    	
	    case 6: 
	    	
	    	System.out.println("Indique la cantidad de producto que desea llevar:");
	    	double respuesta10 = entrada.nextDouble();
	    	cliente o = new cliente();
	    	double total88 = respuesta10*o.getLampara();
	    	totalcompra2 += total88;
	    	System.out.println("El total de este producto es:"+total88+"$");
	  
	    	break; 
	    	
	    case 7:
	    	System.out.println("El total de la compra es:"+totalcompra2+"$");
	    	compratotal += totalcompra2;
	    	break;
	    	
	    	default:
	    		System.out.println("Respuesta no encontrada");
	    		break;
	    
	    }
	    
	    
	    	}while(opcion5 !=0);
	    
	    
	    	break;
	    
	    
	    case 3: 
	    	double totalCompra = 0;
	    	int opcion2 = 0;
	    	do {
	    	System.out.println(" Selecione de la siguiente lista que productos desea llevar ");
	    	System.out.println("1.Harina");
	    	System.out.println("2.Cajas de leche");
System.out.println("3.Huevos");
	    	System.out.println("4. Aceite");
	    	System.out.println("5.Total");
	    	opcion2 = entrada.nextInt();
	    	
	    	
	    	double total=0;
	    	
	    	switch(opcion2) {
	    	
	    	case 1: 
	    		System.out.println("Ingrese la catidad:");
	    		double cantidad = entrada.nextDouble();
	    		cliente c = new cliente();
	    		double total0 = cantidad * c.getHarina();
	    		totalCompra += total0;
	    	System.out.println("La respuesta es:"+total0);
	    	break; 
	    	
	    	case 2: 
	    		
	    		System.out.println("Ingrese la cantidad:");
	    		double cantidad1 = entrada.nextDouble();
	    		cliente a = new cliente();
	    		double total1 = cantidad1 * a.getLeche();
	    		totalCompra += total1;
	    		System.out.println("El total es:"+total1);
	    		break;
	    		
	    	case 3: 
	    		
	    		System.out.println("Ingrese la cantidad:");
	    		double huevos= entrada.nextDouble();
	    		cliente f = new cliente();
	    		double total3 = huevos* f.getHuevos();
	    		totalCompra += total3;
	    		System.out.println("El total es:"+total3);
	    		break;
	    		
	    	case 4: 
	    		
	    		System.out.println("Ingrese la cantidad:");
	    	double aceite = entrada.nextDouble();
	    	cliente t = new cliente();
	    	double total4 = aceite* t.getAceite();
	    	totalCompra += total4;
	    	System.out.println("El total es: "+total4);
	    	
	    	break;
	    	
	    	
	    	case 5: 
	    		
	    		
	    		System.out.println("El total es:"+totalCompra+"$");
	    		compratotal += totalCompra;
	    		break;
	    	default: 
	    		System.out.println("Respuesta no encontrada");
	    		break;
	    	
	    	
	    	}
	    	
	    	}while(opcion2!=0);
	  break;
	    	
	    
	    	
	    
	    	
	    case 4: 
	    	
	    	System.out.println("Por favor indique que producto le interesa llevar:");
	    	String producto = entrada.nextLine();
	    	System.out.println("El producto que usted ha indicado en este momento no se encuentra disponible:(");
	    	break;
	    	
	    	
	    case 5: 
	    	String pagar = "";
	    	do  {
	    	System.out.println("Su total es:"+compratotal+"$");
	    	System.out.println("¿Desea pagar en tarjeta o en efectivo?. Por favor escriba abajo PAGAR CON TARJETA o de lo contrario PAGAR EN EFECTIVO");
	    	System.out.println("(Por favor digite la respuesta en mayuscula)");
	    	pagar = entrada.nextLine();
	    	entrada.nextLine();
	    	if(pagar.equalsIgnoreCase("PAGAR CON TARJETA")) {
	    		
	    		System.out.println("Ingrese el numero de la tarjeta:");
	    		double tarjeta = entrada.nextDouble();
	    		entrada.nextLine();
	    		System.out.println("Ingrese el nombre del titular de la tarjeta:");
	    		String nombre = entrada.nextLine();
	    		System.out.println("Ingrese la fecha de vencimiento:");
	    		double fecha = entrada.nextDouble();
	    		entrada.nextLine();
	    		System.out.println("Codifo CVV o CVC");
	    		double codigo = entrada.nextDouble();
	    		entrada.nextLine();
	    		System.out.println("Procesando el pago. Esto puede tardar unos minutos");
	    		for (int carga = 0; carga <= 100; carga ++) {
	    			
	    		System.out.print("\rCargando:"+carga+"%");
	    		
	    		try {
	    			Thread.sleep(50);
	    			
	    		}catch (InterruptedException error) {
	    			 
	    			error.printStackTrace();
	    		}
	    		
	    		
	    		}
	    			System.out.println("PAGO REALIZADO CON EXITO");
	    			System.out.println("Vuelva pronto😃");
	    					
	    	}else if(pagar.equalsIgnoreCase("PAGAR EN EFECTIVO")) {
	    		System.out.println("Espere mientras el cajero procesa la compra...");
	    		
	    		for (int compra = 0; compra<= 100; compra ++) {
	    			System.out.print("\rProcesando compra:"+compra+"%");
	    			
	    			try {
	    				Thread.sleep(50);
	    				
	    			}catch (InterruptedException error1) {
	    				error1.printStackTrace();
	    			}
	    			
	    		}
	    		
	    	}
	    		System.out.println("Pago exitoso!!");
	    		System.out.println("Vuelva pronto!!");
	    	}while(!pagar.equalsIgnoreCase("SALIR"));
	    	
	    	
	    	
	    	
	    	
	    	default: 
	    		
	    		System.out.println("Respuesta no encontrada😢");
	    		break;
	    }
	    
	    	
	    
	    
	    
	    
	   
	    	
	    	
	    
	    
	    
		}while(opcion!=0) ;
}
	
	
}