import numpy as np
import sounddevice as sd
import matplotlib.pyplot as plt
from scipy.fft import fft
from sklearn.neighbors import KNeighborsClassifier

# -------------------------
# PARAMETERS
# -------------------------
FS = 44100          # Sampling rate
DURATION = 1.0      # seconds
LOW_FREQ = 500      # Binary 0
HIGH_FREQ = 1500    # Binary 1

# -------------------------
# PLAY SOUND (WRITE DATA)
# -------------------------
def play_tone(freq):
    t = np.linspace(0, DURATION, int(FS * DURATION), False)
    tone = np.sin(2 * np.pi * freq * t)
    print(f"Playing tone: {freq} Hz")
    sd.play(tone, FS)
    sd.wait()

# -------------------------
# RECORD SOUND (READ DATA)
# -------------------------
def record_sound():
    print("Recording reflected sound...")
    recording = sd.rec(int(DURATION * FS), samplerate=FS, channels=1)
    sd.wait()
    return recording.flatten()

# -------------------------
# FEATURE EXTRACTION
# -------------------------
def extract_features(signal):
    spectrum = np.abs(fft(signal))
    mean_energy = np.mean(spectrum)
    std_energy = np.std(spectrum)
    return [mean_energy, std_energy]

# -------------------------
# TRAIN ML MODEL
# -------------------------
def train_model():
    # Example training data (you can improve by recording real samples)
    X_train = [
        [100, 25], [110, 28], [120, 30],   # reflections for 0
        [280, 75], [300, 80], [320, 85]    # reflections for 1
    ]
    y_train = [0, 0, 0, 1, 1, 1]

    model = KNeighborsClassifier(n_neighbors=1)
    model.fit(X_train, y_train)
    return model

# -------------------------
# MAIN EXECUTION
# -------------------------
if __name__ == "__main__":

    print("\n--- ROCKS 2.0 DATA STORAGE DEMO ---")
    print("Enter bit to store (0 or 1): ")
    bit = int(input())

    # Write data
    if bit == 0:
        play_tone(LOW_FREQ)
    else:
        play_tone(HIGH_FREQ)

    # Read data
    signal = record_sound()

    # Feature extraction
    features = extract_features(signal)
    print("Extracted Features:", features)

    # Train and predict
    model = train_model()
    decoded_bit = model.predict([features])[0]

    print("\n✅ STORED BIT:", bit)
    print("🔍 DECODED BIT:", decoded_bit)

    # Visualization
    plt.figure()
    plt.plot(signal)
    plt.title("Reflected Wave Pattern (Geological Layer Simulation)")
    plt.xlabel("Time")
    plt.ylabel("Amplitude")
    plt.show()