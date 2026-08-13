package com.namstudio;
import javax.sound.sampled.*; import java.util.*; import java.util.concurrent.atomic.AtomicBoolean;
public final class AudioEngine {
 public static final int SLOTS=8; public final NamSlot[] slots=new NamSlot[SLOTS]; private final AtomicBoolean run=new AtomicBoolean(); private TargetDataLine in; private SourceDataLine out; private volatile float inPeak,outPeak; private volatile float[] scope=new float[1024]; private double sr=48000;
 public AudioEngine(){for(int i=0;i<SLOTS;i++)slots[i]=new NamSlot();}
 public void start()throws Exception{AudioFormat f=new AudioFormat((float)sr,32,1,true,false);in=AudioSystem.getTargetDataLine(f);out=AudioSystem.getSourceDataLine(f);in.open(f,4096);out.open(f,4096);in.start();out.start();run.set(true);new Thread(()->loop(),"NAM-Audio").start();}
 private void loop(){byte[] b=new byte[4096];float[] x=new float[1024];while(run.get()){int n=in.read(b,0,b.length),frames=n/4;for(int i=0;i<frames;i++){int q=i*4;int v=(b[q]&255)|((b[q+1]&255)<<8)|((b[q+2]&255)<<16)|(b[q+3]<<24);x[i]=v/2147483648f;}inPeak=peak(x,frames);for(NamSlot s:slots)s.process(x);outPeak=peak(x,frames);scope=Arrays.copyOf(x,Math.min(frames,x.length));for(int i=0;i<frames;i++){int v=(int)(x[i]*2147483647);int q=i*4;b[q]=(byte)v;b[q+1]=(byte)(v>>8);b[q+2]=(byte)(v>>16);b[q+3]=(byte)(v>>24);}out.write(b,0,n);}}
 private static float peak(float[]x,int n){float p=0;for(int i=0;i<n;i++)p=Math.max(p,Math.abs(x[i]));return p;}
 public float inputPeak(){return inPeak;}public float outputPeak(){return outPeak;}public float[] scope(){return scope.clone();}public double sampleRate(){return sr;}public void stop(){run.set(false);if(in!=null)in.stop();if(out!=null)out.stop();}
}
