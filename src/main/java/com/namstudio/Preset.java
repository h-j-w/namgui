package com.namstudio;
import java.util.*;
public final class Preset {
 public int format=1; public String name="New Preset",category="Clean"; public boolean favorite; public int midiProgram=-1;
 public double inputDb,masterDb=-3,mix=1; public boolean cabEnabled=true; public String cabPath="";
 public List<Slot> slots=new ArrayList<>();
 public static final class Slot { public boolean enabled=true; public String modelPath="",displayName="EMPTY"; public double gainDb,outputDb,mix=1,quality=1; }
}
