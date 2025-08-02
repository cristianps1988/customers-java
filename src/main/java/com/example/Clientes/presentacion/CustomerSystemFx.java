package com.example.Clientes.presentacion;

import com.example.Clientes.CustomersApplication;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class CustomerSystemFx extends Application {
    private ConfigurableApplicationContext applicationContext;

public void  init(){
    this.applicationContext=new SpringApplication(CustomersApplication.class).run();
}

    @Override
    public void start(Stage stage) throws Exception{
        FXMLLoader loader = new FXMLLoader(CustomersApplication.class.getResource("/templates/index.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        Scene escena = new Scene(loader.load());
        stage.setScene(escena);
        stage.show();

    }
    @Override
    public void stop(){
        applicationContext.close();
        Platform.exit();
    }

}
