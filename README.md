# \# HyperLogLog (HLL) - Cardinality Estimation in Java

# 

# Büyük veri setleriyle çalışırken "Bu veritabanında kaç farklı (unique) eleman var?" sorusu kulağa basit gelse de, geleneksel yöntemlerle (`HashSet`, `COUNT(DISTINCT)`) Gigabaytlarca RAM tüketebilir. Bu proje, bu problemi zarif bir matematiksel yaklaşımla çözen olasılıksal veri yapısı \*\*HyperLogLog\*\*'un sıfırdan ve bağımlılıksız (dependency-free) bir Java uyarlamasıdır.

# 

# Milyarlarca veriyi %1-2 gibi düşük bir hata payıyla, sadece birkaç Kilobayt bellek kullanarak saymanızı sağlar.

# 

# \## Özellikler

# 

# \* \*\*MurmurHash3 Entegrasyonu:\*\* Verilerin kovalara (buckets) kusursuz ve homojen dağılması için 32-bit MurmurHash3 algoritması entegre edilmiştir. Kriptografik olmayan bu algoritma sayesinde yüksek performans sağlanır.

# \* \*\*Dinamik Kova (Bucket) Boyutu:\*\* Adresleme için kullanılacak bit sayısını (`b`) belirleyerek bellek kapasitesi ve hata payı arasındaki ödünleşimi (trade-off) tamamen siz kontrol edersiniz.

# \* \*\*Harmonik Ortalama \& Düzeltmeler:\*\* Aşırı uç değerlerin tahmini bozmasını engellemek için Harmonik Ortalama kullanılır. Ayrıca küçük veri setleri için \*\*Linear Counting\*\* logaritmik düzeltmesi ve büyük veri setleri için 32-bit sınır (hash çakışması) düzeltmeleri koda dahildir.

# \* \*\*Kayıpsız Birleştirme (Merge):\*\* Dağıtık sistemlerde veya farklı veri kümelerinde hesaplanan HLL yapılarını, veri kaybı yaşamadan ve ortak elemanları mükemmel filtreleyerek tek bir yapıda birleştirebilirsiniz (`merge` metodu).

# 

# \## Matematiksel Arka Plan

# 

# Algoritmanın hata payı, kullandığınız kova sayısına ($m$) doğrudan bağlıdır. Standart hata (SE) şu formülle ifade edilir:

# 

# $$SE \\approx \\frac{1.04}{\\sqrt{m}}$$

# 

# Örneğin, `b = 14` seçerseniz 16.384 kova oluşturulur. Sistem sadece ~16 KB bellek harcar ve hata payınız %0.81'in altına düşer.

# 

# \## Kurulum \& Kullanım

# 

# Harici bir kütüphaneye veya Maven/Gradle bağımlılığına ihtiyacınız yok. Sınıfları projenize doğrudan dahil etmeniz yeterli.

# 

# ```java

# // 10-bit adresleme ile (1024 kova, ~1 KB bellek, %3.25 Hata Payı) bir HLL oluşturun

# HyperLogLog hll = new HyperLogLog(10);

# 

# // Verilerinizi ekleyin

# for (int i = 0; i < 10000; i++) {

# &nbsp;   hll.add("kullanici\_id\_" + i);

# }

# 

# // Tahmini kardinaliteyi alın

# System.out.println("Tahmini Benzersiz Eleman Sayısı: " + hll.count());

