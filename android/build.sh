#!/usr/bin/env bash
# Gera o APK do protótipo Alfinete (WebView com o HTML embutido).
# Requisitos (Ubuntu/Debian):
#   sudo apt install openjdk-17-jdk-headless aapt dalvik-exchange apksigner zipalign android-sdk-platform-23
# Uso:
#   ALF_KEYSTORE=/caminho/k.jks ALF_KS_PASS=... ./android/build.sh
# Variáveis opcionais: ALF_KEY_ALIAS (padrão: alf).
set -euo pipefail
cd "$(dirname "$0")"
: "${ALF_KEYSTORE:?Informe ALF_KEYSTORE com o caminho da chave de assinatura (.jks)}"
: "${ALF_KS_PASS:?Informe ALF_KS_PASS com a senha da chave}"
ALIAS="${ALF_KEY_ALIAS:-alf}"
ANDROID_JAR="${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}"
B=build
rm -rf "$B" && mkdir -p "$B/gen" "$B/classes" "$B/assets"
cp ../prototipo/prototipo-alfinete.html "$B/assets/index.html"

aapt package -f -m -J "$B/gen" -M AndroidManifest.xml -S res -I "$ANDROID_JAR"
javac -source 8 -target 8 -nowarn -bootclasspath "$ANDROID_JAR" -d "$B/classes" \
  $(find src "$B/gen" -name '*.java') 2>&1 | grep -v '^warning' || true
dalvik-exchange --dex --output="$B/classes.dex" "$B/classes"

aapt package -f -M AndroidManifest.xml -S res -A "$B/assets" -I "$ANDROID_JAR" -F "$B/unsigned.apk"
(cd "$B" && aapt add unsigned.apk classes.dex >/dev/null)
zipalign -f 4 "$B/unsigned.apk" "$B/aligned.apk"
apksigner sign --ks "$ALF_KEYSTORE" --ks-pass env:ALF_KS_PASS --ks-key-alias "$ALIAS" \
  --out ../apk/Alfinete-prototipo.apk "$B/aligned.apk"
apksigner verify ../apk/Alfinete-prototipo.apk && echo "OK: apk/Alfinete-prototipo.apk"
