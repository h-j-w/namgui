// Build this shared library against NeuralAudio.
// NeuralAudio provides NeuralModelLoader::CreateFromFile and NeuralModel::Process.
// The Java application isolates all NAM inference behind this native boundary.
//
// Typical adapter implementation:
//   NeuralAudio::NeuralModelLoader loader;
//   loader.SetExternalSampleRate((int)sampleRate);
//   loader.SetDefaultMaxAudioBufferSize(block);
//   return loader.CreateFromFile(path, true);
//   model->Process(input, output, frames);
//
// Export three C functions compatible with the declarations in NamNative.java,
// or generate the corresponding JNI wrappers. Keep load/destroy off the real-time
// thread and use immutable model handles during audio processing.
