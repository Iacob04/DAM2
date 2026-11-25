package main;

import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;



import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.*;

public class Main {

	private static final Logger LOG_HIBERNATE = Logger.getLogger("org.hibernate");

	public static void main(String[] args) {

		LOG_HIBERNATE.setLevel(Level.SEVERE);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("clasePU");
		EntityManager em = emf.createEntityManager();
		try {
			// listadoNombresEmpleados(em);
			// encuentraLineaProducto(em, "motorcycles");
			// encuentraOrderDetail(em, 10425, "S32_2509");
			// listaProductosVendedor(em,"Autoart Studio Design");
			listarEmpleadosOficina(em, "France", "75017");
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		em.close();
		emf.close();

	}

	public static void listadoNombresEmpleados(EntityManager em) {
		String jpql = "SELECT e FROM Employees e";
		List<Employees> listaNombres = em.createQuery(jpql, Employees.class).getResultList();

		for (Employees e : listaNombres) {
			System.out.printf("%9s | %8s | %s\n", e.getLastName(), e.getFirstName(), e.getEmail());
		}
	}

	public static void encuentraLineaProducto(EntityManager em, String linea) throws Exception {
		Productlines elemento = em.find(Productlines.class, linea);
		if (elemento == null) {
			System.out.println("No existe esa línea de producto");

		} else {
			System.out.println(elemento.getTextDescription());
		}
	}

	public static void encuentraOrderDetail(EntityManager em, int orden, String producto) throws Exception {

		OrderdetailsId id = new OrderdetailsId(orden, producto);
		Orderdetails elemento = em.find(Orderdetails.class, id);

		if (elemento == null) {
			System.out.println("No existe esa línea de producto");

		} else {
			System.out.println("Nombre: " + elemento.getProducts().getProductName());
			System.out.println("Cantidad: " + elemento.getQuantityOrdered());
			System.out.println("Precio: " + elemento.getPriceEach() + "€");
		}

	}

	public static void listaProductosVendedor(EntityManager em, String vendedor) throws Exception {
		String jpql = "FROM Products WHERE productVendor = :vendedor";

		List<Products> lista = em.createQuery(jpql, Products.class).setParameter("vendedor", vendedor).getResultList();

		if (lista.isEmpty()) {
			System.out.println("Ese vendeor no tiene productos en la lista");

		}

		else {
			for (Products p : lista) {
				System.out.println("- " + p.getProductName());
			}
		}
	}

	public static void listarEmpleadosOficina(EntityManager em, String pais, String codpostal) throws Exception {

		String jpql = "FROM Offices WHERE country = :pais AND postalCode = :codpostal";

		List<Offices> lista = em.createQuery(jpql, Offices.class).setParameter("pais", pais).setParameter("codpostal", codpostal).getResultList();

		if (lista.isEmpty()) {
			System.out.println("Esa Oficina no existe");

		}

		else {
			for (Offices o : lista) {
				Set<Employees> empleados = o.getEmployeeses();
				for(Employees emp:empleados) {
					System.out.println("- "+ emp.getFirstName()+ " " + emp.getLastName());
				}
			}
		}

	}

}
