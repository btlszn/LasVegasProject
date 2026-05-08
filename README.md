Las Vegas Algoritması – Randomize Arama
 Proje Hakkında
Bu proje, büyük bir veri kümesi içinde belirli bir koşulu sağlayan elemanı bulmak için Las Vegas randomize algoritması kullanır.

100.000 elemanlı rastgele üretilmiş bir dizide, mod 7 = 0 koşulunu sağlayan eleman aranır.
Algoritma her zaman doğru sonucu döndürür; çalışma süresi rastgeleliğe bağlı olarak değişir.
Rastgele sayı üreticisi, tekrar edilebilirlik için öğrenci numarası (43) ile tohumlanmıştır.

 Parametreler
SabitDeğerAçıklamaN100_000Dizinin eleman sayısı (n = 10⁵)TEST_COUNT100Algoritmanın çalıştırılacağı test sayısıseed43Rastgele sayı üreticisi için başlangıç değeri (öğrenci no)

 Algoritma Mantığı
1. Öğrenci numarası (43) ile Random nesnesi oluştur
2. 100.000 elemanlı rastgele dizi üret
3. Döngüye gir:
   a. Rastgele bir indeks seç (0 – 99.999)
   b. O indeksteki elemanın mod 7 = 0 olup olmadığını kontrol et
   c. Koşul sağlanıyorsa → elemanı kaydet, döngüden çık
   d. Koşul sağlanmıyorsa → tekrar dön
4. Adım sayısını ve çalışma süresini kaydet
5. 100 test için tekrarla, ortalamaları hesapla

📊 Örnek Çıktı
Test 99
Bulunan değer: 737982
Bulunan index: 42695
Adım sayısı: 1
Çalışma süresi (ns): 100
-----------------------------
Test 100
Bulunan değer: 804076
Bulunan index: 16277
Adım sayısı: 3
Çalışma süresi (ns): 200
-----------------------------
===== GENEL SONUÇLAR =====
Ortalama çalışma süresi (ns): 788.0
Ortalama adım sayısı: 6.21
Teorik beklenen adım sayısı: 7

Teorik Analiz
Bir sayının mod 7 = 0 olma olasılığı:
p = 1/7 ≈ 0.143
Las Vegas algoritmasında beklenen deneme sayısı (Geometrik Dağılım):
E[X] = 1/p = 1/(1/7) = 7
Deneysel vs. Teorik Karşılaştırma
ÖlçümDeğerTeorik beklenen adım sayısı7.00Deneysel ortalama adım sayısı6.21Sapma~%11 (100 test için normal)Doğruluk oranı%100

100 test sınırlı bir örneklem olduğundan teorik değerden küçük bir sapma beklenir. Test sayısı artırıldıkça ortalama, Büyük Sayılar Yasası gereği 7'ye yaklaşır.

 Las Vegas vs Monte Carlo
ÖzellikLas VegasMonte CarloSonuç doğruluğuHer zaman doğru Bazen hatalı olabilir Çalışma süresiDeğişken (rastgele)Sabit (k iterasyon)Bitme garantisiOlasılıksalHer zaman biterKullanıldığı durumDoğruluk kritikHız kritik

 Öğrenci Bilgisi

Ödev: Final Değerlendirme Ödevi – 4
Algoritma Tipi: Las Vegas (son iki hane 43 → tek sayı)
Veri Boyutu: n = 10⁵ = 100.000 (son rakam 3 < 5)
Problem: mod 7 = 0 koşulunu sağlayan eleman bulma

