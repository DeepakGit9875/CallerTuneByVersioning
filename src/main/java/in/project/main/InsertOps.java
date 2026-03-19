package in.project.main;

import in.project.model.CustomerInfo;
import in.project.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertOps {
    public static void main(String[] args){
        Session session=null;
        Transaction transaction=null;
        Integer id=null;
        boolean flag=false;
        try{
            session= HibernateUtil.getSession();
            if(session!=null){
                transaction=session.beginTransaction();
            }

            if(transaction!=null){
                CustomerInfo customerInfo=new CustomerInfo();
                customerInfo.setcName("Smriti mandhana");
                customerInfo.setMobileNum(9988877755L);
                customerInfo.setRingTone("EE Sala Cup Namde!!...");

                session.persist(customerInfo);
                flag=true;
            }

        }catch (HibernateException he){
            he.printStackTrace();
        }catch (Exception e){
            e.printStackTrace();
        }
        finally {
            if(flag){
                transaction.commit();
                System.out.println("Object is successfully inserted into the database");
            }
            else{
                transaction.rollback();
                System.out.println("Object is not inserted into the database");
            }
            HibernateUtil.closeSession(session);
            HibernateUtil.closeSessionFactory();
        }

    }
}
