package main;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Employees;

public class Main {

	// Atributo estatico para deshabilitar el logger de hibernate
	private static final Logger LOG_HIBERNATE = Logger.getLogger("org.hibernate");

	// Hay ~120.000 empleadas: mostramos solo las primeras. Pon Integer.MAX_VALUE para verlas todas
	private static final int LIMITE_LISTADO = 20;

	public static void main(String[] args) {
		LOG_HIBERNATE.setLevel(Level.SEVERE);

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("clasePU");
		EntityManager em = emf.createEntityManager();

		try {
			empleadosFemeninos(em);
			System.out.println();
			managersDeDepartamento(em, "Sales");
			System.out.println();
			salariosDeEmpleado(em, 10001);
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		em.close();
		emf.close();
	}

	/** 1. Nombre y apellidos de los empleados de sexo femenino */
	public static void empleadosFemeninos(EntityManager em) {
		String jpql = "SELECT e.firstName, e.lastName FROM Employees e "
				+ "WHERE e.gender = 'F' ORDER BY e.lastName, e.firstName";
		List<Object[]> filas = em.createQuery(jpql, Object[].class).getResultList();

		System.out.println("--- Empleadas (sexo femenino) ---");
		int mostradas = 0;
		for (Object[] fila : filas) {
			if (mostradas++ >= LIMITE_LISTADO)
				break;
			System.out.println(fila[0] + " " + fila[1]);
		}
		if (filas.size() > LIMITE_LISTADO)
			System.out.println("... (mostradas " + LIMITE_LISTADO + " de " + filas.size() + ")");
		System.out.println("Total de empleadas: " + filas.size());
	}

	/** 2. Dado el nombre de un departamento, todos sus managers y entre que fechas lo fueron */
	public static void managersDeDepartamento(EntityManager em, String departamento) {
		String jpql = "SELECT e.empNo, e.firstName, e.lastName, dm.fromDate, dm.toDate "
				+ "FROM DeptManager dm "
				+ "JOIN dm.employees e "
				+ "JOIN dm.departments d "
				+ "WHERE d.deptName = :departamento "
				+ "ORDER BY dm.fromDate";
		List<Object[]> filas = em.createQuery(jpql, Object[].class)
				.setParameter("departamento", departamento)
				.getResultList();

		if (filas.isEmpty()) {
			System.out.println("No hay managers para el departamento '" + departamento
					+ "' (o el departamento no existe)");
			return;
		}
		System.out.println("--- Managers del departamento " + departamento + " ---");
		for (Object[] fila : filas) {
			System.out.println("#" + fila[0] + " " + fila[1] + " " + fila[2]
					+ " | desde " + fecha((Date) fila[3]) + " hasta " + fecha((Date) fila[4]));
		}
	}

	/** 3. Dado un empleado (emp_no), todos sus salarios y entre que fechas los tuvo */
	public static void salariosDeEmpleado(EntityManager em, int empNo) {
		Employees emp = em.find(Employees.class, empNo);
		if (emp == null) {
			System.out.println("No existe el empleado " + empNo);
			return;
		}

		String jpql = "SELECT s.id.fromDate, s.toDate, s.salary "
				+ "FROM Salaries s "
				+ "WHERE s.employees.empNo = :empNo "
				+ "ORDER BY s.id.fromDate";
		List<Object[]> filas = em.createQuery(jpql, Object[].class)
				.setParameter("empNo", empNo)
				.getResultList();

		System.out.println("--- Salarios de " + emp.getFirstName() + " " + emp.getLastName()
				+ " (#" + empNo + ") ---");
		for (Object[] fila : filas) {
			System.out.println(fecha((Date) fila[0]) + " -> " + fecha((Date) fila[1])
					+ " | " + fila[2] + "$");
		}
		System.out.println("Total de salarios registrados: " + filas.size());
	}

	/** En la BD, 9999-01-01 significa "sin fecha de fin" (cargo/salario vigente) */
	private static String fecha(Date d) {
		String s = new SimpleDateFormat("yyyy-MM-dd").format(d);
		return s.startsWith("9999") ? "actualidad" : s;
	}
}
