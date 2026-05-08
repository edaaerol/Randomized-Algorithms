# Monte Carlo Algoritması Analizi

## Proje Hakkında

Bu proje Java programlama dili kullanılarak geliştirilmiş bir Monte Carlo algoritması analiz uygulamasıdır. Program büyük bir veri seti üzerinde belirli bir koşulu sağlayan elemanları rastgele örnekleme yöntemiyle bulmaya çalışır ve algoritmanın performansını analiz eder.

Bu uygulamada hedef koşul:
- Bir sayının 7 ile tam bölünüp bölünmediğinin kontrol edilmesidir.

Program ayrıca:
- Ortalama çalışma süresi
- Standart sapma
- Deneysel hata oranı
- Teorik hata olasılığı

gibi analiz sonuçlarını hesaplamaktadır.

---

# Kullanılan Teknolojiler

- Java
- Random sınıfı
- ArrayList veri yapısı
- Monte Carlo algoritması

---

# Algoritmanın Çalışma Mantığı

## 1. Veri Seti Oluşturma

Program ilk olarak:
- 100000 adet rastgele sayı üretir.
- Sayılar 0 ile 999999 arasında oluşturulur.
- 7 ile tam bölünebilen elemanların sayısı hesaplanır.

```java
data[i] = mainRandom.nextInt(1000000);
```

---

## 2. Monte Carlo Yaklaşımı

Monte Carlo algoritması:
- Veri setinin tamamını taramaz.
- Rastgele seçilen indeksler üzerinden kontrol yapar.
- Eğer seçilen eleman 7 ile bölünüyorsa algoritma başarılı olur.

```java
if (array[randomIndex] % 7 == 0)
```

Bu yöntem:
- Daha hızlıdır
- Ancak hata yapma ihtimali vardır

---

## 3. Deney Tekrarları

Algoritma:
- 100 kez çalıştırılır
- Her çalıştırmanın süresi ölçülür
- Başarısız sonuçlar hata olarak kaydedilir

```java
long startTime = System.nanoTime();
```

---

# Sabitler ve Parametreler

| Parametre | Açıklama |
|---|---|
| STUDENT_ID | Rastgele üretim için seed değeri |
| N | Veri seti boyutu |
| ITERATIONS | Deney tekrar sayısı |
| K | Rastgele örnekleme sayısı |

---

# Kullanılan Formüller

## Başarı Olasılığı

```math
p = \frac{\text{Kosulu saglayan eleman sayisi}}{n}
```

---

## Teorik Hata Olasılığı

Monte Carlo algoritmasının başarısız olma olasılığı:

```math
P(error) = (1-p)^k
```

Burada:
- p → başarı olasılığı
- k → örnekleme sayısı

---

# Program Çıktıları

Program aşağıdaki analiz sonuçlarını ekrana yazdırır:

- Ortalama çalışma süresi
- Süre standart sapması
- Deneysel hata oranı
- Teorik hata olasılığı
- Teorik ve deneysel sonuç farkı

---

# Örnek Çalışma Mantığı

Eğer veri setinde:
- 7 ile bölünebilen çok fazla sayı varsa
- Monte Carlo algoritması hedefi hızlı bulur
- Hata olasılığı düşer

Ancak:
- Rastgele seçim yapıldığı için
- Bazı çalışmalarda hedef bulunamayabilir

Bu durum Monte Carlo algoritmalarının temel mantığını göstermektedir.

---

# Programın Avantajları

- Büyük veri setlerinde hızlı çalışır
- Tam tarama yapmadığı için zaman kazandırır
- Olasılıksal yaklaşım kullanır
- Performans analizi yapılabilir

---

# Programın Dezavantajları

- Kesin sonuç garantisi vermez
- Rastgeleliğe bağlı hata oluşabilir
- Her çalıştırmada farklı sonuçlar üretilebilir

---

# Nasıl Çalıştırılır

## Derleme

```bash
javac Main.java
```

## Çalıştırma

```bash
java Main
```

---

# Proje Amacı

Bu projenin amacı:
- Monte Carlo algoritmasının çalışma mantığını anlamak
- Rastgele örnekleme yöntemlerini incelemek
- Teorik ve deneysel hata analizlerini karşılaştırmak
- Algoritma performans ölçümü yapmaktır.

---

# Geliştirici

**Eda Erol**  
