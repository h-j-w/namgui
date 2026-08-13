package com.namstudio;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public final class Main extends Application {
  public void start(Stage s){ MainView v=new MainView(); Scene sc=new Scene(v,1500,920); sc.getStylesheets().add(getClass().getResource("/theme.css").toExternalForm()); s.setTitle("NAM Studio"); s.setScene(sc); s.show(); }
  public static void main(String[] a){launch(a);}
}
