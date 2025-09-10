(ns clj-pdf-template.pdf.qr
  (:import [com.google.zxing BarcodeFormat]
           [com.google.zxing.qrcode QRCodeWriter]
           [com.google.zxing.client.j2se MatrixToImageWriter]
           [java.nio.file Paths]))

(defn generate-qr [data filepath]
  (let [width 300
        height 300
        writer (QRCodeWriter.)
        bit-matrix (.encode writer data BarcodeFormat/QR_CODE width height)
        path (Paths/get filepath (into-array String []))]
    (MatrixToImageWriter/writeToPath bit-matrix "PNG" path)
    (println "QR Code saved at:" (.toAbsolutePath path))))

;; Example usage:
(generate-qr "https://example.com" "qrcode.png")
