package in.project.main;

import in.project.model.CustomerInfo;
import in.project.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class SelectOps{
    public static void main(String[] args) throws Exception{

        Session session=null;
        Transaction transaction=null;
        try{
            session= HibernateUtil.getSession();
            transaction= session.beginTransaction();

            CustomerInfo customerInfo=new CustomerInfo();
            if(customerInfo==null){
                System.out.println("No data present");
                return;
            }
            customerInfo=session.get(CustomerInfo.class,1);
            System.out.println("Loading the object :: " + customerInfo);

            customerInfo.setRingTone("Agli baar Pakka!!!");

            transaction.commit();
            System.out.println("Object is successfully updated into the database");
            System.out.println("After updation Object details are: "+customerInfo);

        }catch (HibernateException he){
            he.printStackTrace();
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
                System.out.println("Object is not updated into the database");
            }
            e.printStackTrace();
        }
        finally {
            HibernateUtil.closeSession(session);
            HibernateUtil.closeSessionFactory();
        }

    }
}
