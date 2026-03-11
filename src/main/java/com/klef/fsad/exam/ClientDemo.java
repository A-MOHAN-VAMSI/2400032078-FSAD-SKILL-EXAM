package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{

Configuration cfg=new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf=cfg.buildSessionFactory();
Session session=sf.openSession();

Transaction tx=session.beginTransaction();


// INSERT RECORD USING PERSISTENT OBJECT

Payment p=new Payment();
p.setId(101);
p.setName("Babblu");
p.setDate(new Date());
p.setStatus("Completed");
p.setAmount(5000);

session.save(p);

System.out.println("Record Inserted");


// DELETE RECORD USING HQL WITH NAMED PARAMETER

String hql="delete from Payment where id=:pid";

Query q=session.createQuery(hql);
q.setParameter("pid",101);

int result=q.executeUpdate();

System.out.println("Record Deleted : "+result);

tx.commit();

session.close();
sf.close();

}
}