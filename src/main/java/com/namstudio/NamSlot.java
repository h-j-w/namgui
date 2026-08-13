package com.namstudio;
public final class NamSlot {
 private long h; private String path="",name="EMPTY"; private boolean on=true; private double gain,level,mix=1,quality=1;
 public void load(String p,double sr,int block){clear();h=NamNative.createModel(p,sr,block);if(h==0)throw new IllegalStateException("NAM load failed: "+p);path=p;int x=Math.max(p.lastIndexOf('/'),p.lastIndexOf('\\\\'));name=p.substring(x+1).replaceFirst("\\.[^.]+$","");}
 public void clear(){if(h!=0)NamNative.destroyModel(h);h=0;path="";name="EMPTY";}
 public boolean loaded(){return h!=0;} public String path(){return path;} public String name(){return name;}
 public boolean enabled(){return on;} public void enabled(boolean v){on=v;} public double gainDb(){return gain;} public void gainDb(double v){gain=v;} public double outputDb(){return level;} public void outputDb(double v){level=v;} public double mix(){return mix;} public void mix(double v){mix=v;} public double quality(){return quality;} public void quality(double v){quality=v;}
 public void process(float[] x){if(h==0||!on)return;float[] dry=x.clone(),wet=new float[x.length];double in=Math.pow(10,gain/20),out=Math.pow(10,level/20);for(int i=0;i<x.length;i++)x[i]*=in;NamNative.process(h,x,wet,x.length);for(int i=0;i<x.length;i++)x[i]=(float)((dry[i]*(1-mix)+wet[i]*mix)*out);}
}
