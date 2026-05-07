# Büyük Veri Setlerinde Randomize Algoritmalar - Final Ödevi

Bu proje, bir veri seti içerisinde belirli bir koşulu sağlayan elemanların tespit edilmesi için **Monte Carlo** randomize algoritma yaklaşımını kullanmaktadır.

- **Algoritma Tipi:** Monte Carlo
- **Veri Boyutu (n):** 10^5 (100.000)

## Problem Tanımı
Rastgele üretilmiş 100.000 elemanlı bir dizide, `x % 7 == 0` koşulunu sağlayan elemanların varlığı k=20 iterasyonlu bir Monte Carlo yaklaşımı ile test edilmiştir.

## Deney Sonuçları (Örnek Çıktı)
Algoritmanın 100 kez çalıştırılması sonucu elde edilen veriler:
- **Ortalama Çalışma Süresi:** 4.04 mikrosaniye
- **Deneysel Hata Oranı:** %8
- **Teorik Hata Olasılığı:** %4.61
- **Standart Sapma:** 6.96 mikrosaniye

## Çalıştırma
`Main.java` dosyasını herhangi bir Java IDE'sinde (IntelliJ, Eclipse, VS Code) çalıştırabilirsiniz. Seed olarak öğrenci numarası tanımlanmıştır.
