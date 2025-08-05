package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Employee1;

public class Register {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		List<Employee1> list = new ArrayList<>();
		
		System.out.print("Digite quantos funcionários serão registrados: ");
		int N = sc.nextInt();
		
		for (int i=0; i<N; i++) {
			
			System.out.println("\nFuncionário #" + (i + 1));
			System.out.print("Id: ");
			Integer id = sc.nextInt();
			while (hasId(list, id)) {
				System.out.println("Id already taken! Try again: ");
				id = sc.nextInt();
			}
			
			System.out.print("Nome: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Salário: R$");
			Double salary = sc.nextDouble();
			
			Employee1 emp = new Employee1(id, name, salary);
			
			list.add(emp);
		}
		
		System.out.println();
		System.out.print("Digite o id do funcionário que receberá aumento de salário: ");
		int idsalary = sc.nextInt();

		// Integer pos = position(list, idsalary);
		
		Employee1 emp = list.stream().filter(x -> x.getId() == idsalary).findFirst().orElse(null);
		
		// if (pos == null) {
		if (emp == null) {
			System.out.println("Este id não existe!");
		}
		else {
			System.out.print("Digite a porcentagem: %");
			double percent = sc.nextDouble();
			//list.get(pos).increaseSalary(percent);
			emp.increaseSalary(percent);
		}
		
		System.out.println();
		System.out.println("Lista de funcionários:");
		for (Employee1 e : list) {
			System.out.println(e);
		}		
		
		sc.close();
	}

	public static Integer position(List<Employee1> list, int id) {
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getId() == id) {
				return i;
			}
		}
		return null;
	}
	
	public static boolean hasId(List<Employee1> list, int id) {
		Employee1 emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		return emp != null;
	}
}
