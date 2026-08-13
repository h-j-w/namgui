package com.namstudio;
import com.fasterxml.jackson.databind.*; import java.nio.file.*;
public final class JsonStore {
 private final ObjectMapper mapper=new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
 private final Path dir=Paths.get(System.getProperty("user.home"),".namstudio-java","patches");
 public JsonStore(){try{Files.createDirectories(dir);}catch(Exception e){throw new RuntimeException(e);}}
 public void save(String name,Preset p)throws Exception{mapper.writeValue(dir.resolve(name.replaceAll("[\\\\/:*?\"<>|]","_")+".json").toFile(),p);}
 public Preset load(Path p)throws Exception{return mapper.readValue(p.toFile(),Preset.class);}
 public Path dir(){return dir;}
}
