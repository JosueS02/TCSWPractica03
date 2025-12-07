package org.uv.tcswpractica03;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author josue
 */
public class TCSWPractica03 {

    public static void main(String[] args) {

        System.out.println("Hello World!");
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();

        Empleados emp = new Empleados();
        emp.setDireccion("Chocaman");
        emp.setNombre("Aricita");
        emp.setTelefono("2711217890");
        session.save(emp);

        t.commit();
        session.close();
    }
}
