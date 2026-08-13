package com.namstudio;
public final class Tuner {
 public record Result(boolean valid,String note,double frequency,double cents){}
 private static final String[] N={"C","C#","D","D#","E","F","F#","G","G#","A","A#","B"};
 public Result analyse(float[]x,double sr){if(x.length<512)return new Result(false,"--",0,0);double rms=0;for(float v:x)rms+=v*v;if(Math.sqrt(rms/x.length)<.008)return new Result(false,"--",0,0);int lo=(int)(sr/1000),hi=Math.min((int)(sr/70),x.length-2),bestLag=0;double best=-1;for(int lag=lo;lag<=hi;lag++){double a=0,b=0,c=0;for(int i=0;i<x.length-lag;i++){a+=x[i]*x[i];b+=x[i+lag]*x[i+lag];c+=x[i]*x[i+lag];}double r=c/(Math.sqrt(a*b)+1e-12);if(r>best){best=r;bestLag=lag;}}if(best<.8)return new Result(false,"--",0,0);double hz=sr/bestLag;int m=(int)Math.round(69+12*Math.log(hz/440)/Math.log(2)),pc=(m%12+12)%12;double target=440*Math.pow(2,(m-69)/12.0);return new Result(true,N[pc]+(m/12-1),hz,1200*Math.log(hz/target)/Math.log(2));}
}
