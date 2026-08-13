# NAM Studio Java

Java 21 + JavaFX NAM desktop rig.

Features:
- 8 simultaneous NAM profile slots
- AmpliTube-inspired pedalboard/rack UI
- JSON settings and user patches
- Cabinet IR loader hook
- Preset browser/search/categories/favourites
- Input/output meters
- Waveform scope
- MIDI footswitch support
- Program Change + CC mappings
- Chromatic tuner
- Native bridge isolated in `native/`

NAM inference is native C++: NeuralAudio exposes `NeuralModelLoader` and `NeuralModel::Process`, and supports NAM WaveNet/LSTM A1/A2 models.
https://github.com/mikeoliphant/NeuralAudio

Build:
1. JDK 21 + Gradle 8+
2. Build the native bridge against NeuralAudio.
3. Place the shared library where `java.library.path` can find it.
4. `gradle run`

JSON patches: `~/.namstudio-java/patches/`
