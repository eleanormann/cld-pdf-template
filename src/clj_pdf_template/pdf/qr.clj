(ns clj-pdf-template.pdf.qr
  (:import [com.google.zxing BarcodeFormat]
           [com.google.zxing.qrcode QRCodeWriter]
           [com.google.zxing.client.j2se MatrixToImageWriter]))

(defn generate-qr [data size]
  (let [writer (QRCodeWriter.)
        matrix (.encode writer data BarcodeFormat/QR_CODE size size)]
    (MatrixToImageWriter/toBufferedImage matrix)))


(comment
  
  "Encode short URLs if possible (use a redirect/shortener if you can control it, in this case I can't).
  Generate QR at ≥300 px square.
  Print size ≥20 mm (0.8 in) on the page.
  Test by scanning on at least 2–3 phones before mass printing."

  (generate-qr "https://example.com" 300)
 )