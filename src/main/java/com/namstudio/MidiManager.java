package com.namstudio;
import javax.sound.midi.*;import java.util.function.IntConsumer;
public final class MidiManager {
 private Transmitter tx; private IntConsumer program=p->{};private IntConsumer cc=v->{};
 public MidiDevice.Info[] devices(){return MidiSystem.getMidiDeviceInfo();}
 public void open(int i)throws Exception{close();MidiDevice d=MidiSystem.getMidiDevice(devices()[i]);d.open();tx=d.getTransmitter();tx.setReceiver(new Receiver(){public void send(MidiMessage m,long t){if(m instanceof ShortMessage s){if(s.getCommand()==ShortMessage.PROGRAM_CHANGE)program.accept(s.getData1());if(s.getCommand()==ShortMessage.CONTROL_CHANGE)cc.accept((s.getData1()<<8)|s.getData2());}}public void close(){}});}
 public void onProgram(IntConsumer c){program=c;}public void onCC(IntConsumer c){cc=c;}public void close(){if(tx!=null)tx.close();tx=null;}
}
