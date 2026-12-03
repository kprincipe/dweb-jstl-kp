package edu.ifam.tads.dweb.servidor;
import edu.ifam.tads.dweb.servlet.PessoaServlet;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class IniciaServidor {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8081);

        tomcat.getConnector(); // Inicializa o conector HTTP

        // Aponta a raiz da aplicação web para src/main/webapp
        String webapp = new File("src/main/webapp").getAbsolutePath();

        Context context = tomcat.addWebapp("", webapp);

        String nomeServlet = "PessoaServlet";
        Tomcat.addServlet(context, nomeServlet, new PessoaServlet());
        context.addServletMappingDecoded("/pessoa", nomeServlet);

        // Nos próximos tópicos, registraremos a PessoaServlet aqui
        System.out.println("Servidor rodando em: http://localhost:8081/");
        tomcat.start();
        tomcat.getServer().await();
    }
}