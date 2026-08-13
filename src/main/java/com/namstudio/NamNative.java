package com.namstudio;
public final class NamNative {
 static { System.loadLibrary("nambridge"); }
 public static native long createModel(String path,double sampleRate,int block);
 public static native void destroyModel(long handle);
 public static native void process(long handle,float[] input,float[] output,int frames);
 private NamNative(){}
}
