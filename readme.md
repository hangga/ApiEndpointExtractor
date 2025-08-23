Siap 🚀
Aku bikinkan draft **README.md** yang rapi dan informatif untuk tool `APK API Endpoint Extractor` kita.
Formatnya standard GitHub (ada badge, screenshot placeholder, cara pakai, dll).

---

````markdown
# 📦 APK API Endpoint Extractor

> A lightweight desktop tool to extract **API endpoints** from decompiled APK files.  
> Built with **Java Swing** + [JADX](https://github.com/skylot/jadx).

---

## ✨ Features

- 🔍 Extracts API endpoints from APKs (HTTP/HTTPS URLs, domains, endpoints).
- 📂 Supports drag & drop or file picker for APK selection.
- 📝 Results shown in real-time with monospace formatting.
- 💾 Export results to file.
- ♻️ Reset and start fresh anytime.
- ℹ️ Simple About dialog.

---

## 📸 Screenshot

![screenshot](docs/screenshot.png)

*(replace with real screenshot of the app UI)*

---

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/apk-endpoint-extractor.git
cd apk-endpoint-extractor
````

### 2. Build the Fat JAR

We use [Gradle Shadow](https://github.com/johnrengelman/shadow) to package all dependencies:

```bash
./gradlew shadowJar
```

The runnable JAR will be in:

```
build/libs/EndpointExtractorGUI-1.0-SNAPSHOT-all.jar
```

### 3. Run the Tool

```bash
java -jar build/libs/EndpointExtractorGUI-1.0-SNAPSHOT-all.jar
```

---

## ⚙️ Requirements

* Java 17+ (recommended)
* Gradle 8+
* Internet (for first-time dependency download)

---

## 📖 Usage

1. Launch the app (`java -jar ...`).
2. Click **Browse** to select an `.apk` file.
3. Wait until decompilation + scanning finishes.
4. View extracted endpoints in the result area.
5. Use **Export** to save results to text file.

---

## 🏗️ Project Structure

```
src/main/java/id/web/hangga/
 ├── ApiEndpointExtractor.java   # Main GUI
 ├── ApkAnalyzer.java            # APK analysis & Jadx integration
 └── utils/                      # (optional future utilities)
```

---

## 🧩 Tech Stack

* Java 17
* Swing (UI)
* Jadx (APK decompilation)
* Gradle + ShadowJar

---

## 📜 License

MIT License © 2025 \[Your Name]

---

## 🙌 Acknowledgements

* [JADX](https://github.com/skylot/jadx) for the decompiler engine
* Inspired by the need for simple **mobile security analysis tools**

---