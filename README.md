# Haber Uygulaması

Güncel haberleri kategorilere göre gösteren, arama ve favoriler özelliği olan Android uygulaması. Kotlin ve Jetpack Compose ile yazıldı.

Hazır bir eğitim projesini temel alarak geliştirdim. Temel projede haber listesi, kategoriler, arama ve haberi uygulama içinde açma vardı.

## Eklenen özellikler

- **Favoriler:** Haberler kalbe dokunarak kaydedilir, uygulama kapansa da silinmez.
- **Paylaşma:** Haber, telefondaki diğer uygulamalarla paylaşılır.
- **Türkçe arayüz:** Menüler, kategoriler ve uyarılar Türkçedir. Haberler İngilizce gelir.
- **Durum ekranları:** Yükleniyor, haber bulunamadı ve bağlantı hatası ekranları, tekrar deneme düğmesi.
- **Gizli API anahtarı:** Anahtar kodda durmaz, `local.properties` dosyasından okunur.

## Dosyalar

`app/src/main/java/com/example/mynewsapp/` klasöründe:

| Dosya | Ne yapar? |
|---|---|
| `MainActivity.kt`, `Route.kt` | Sayfalar arası geçiş |
| `HomePage.kt` | Haber listesi, kategoriler ve arama |
| `FavoritesPage.kt` | Favori haberler |
| `NewsArticlePage.kt` | Haberin kendisi |
| `NewsComponents.kt` | Haber kartı, favori ve paylaş düğmeleri |
| `NewsViewModel.kt` | Haberleri getirir, ekranın durumunu tutar |
| `FavoritesStore.kt` | Favorileri telefonda saklar |

## Kullanılan teknolojiler

Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel, LiveData, Coil, kotlinx.serialization, [NewsAPI](https://newsapi.org)

## Çalıştırma

1. Projeyi Android Studio ile açın.
2. [newsapi.org](https://newsapi.org) adresinden ücretsiz bir API anahtarı alın.
3. Proje klasöründeki `local.properties` dosyasına şu satırı ekleyin:

   ```
   NEWS_API_KEY=anahtarınız
   ```

4. Uygulamayı Android 8.0 veya üstü bir telefonda ya da emülatörde çalıştırın.
