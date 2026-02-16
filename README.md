# 🧪 Insider One QA Automation Case

Bu proje, Insider tarafından iletilen teknik case çalışması kapsamında geliştirilmiştir.

Amaç, Insider One web sitesinin işe alım sürecine yönelik uçtan uca (E2E) test otomasyonunun geliştirilmesidir.

Test senaryosu, kariyer sayfasındaki filtreleme ve başvuru akışının doğru çalıştığını doğrulamaktadır.

## 🎯 Case Objective
Aşağıdaki adımların otomasyon ile doğrulanması hedeflenmiştir:

1. Insider ana sayfasının açıldığını doğrulama  
2. “We’re hiring” linkine tıklayarak Career sayfasına yönlenildiğini kontrol etme  
3. “Explore open roles” butonunun bulunduğunu doğrulama  
4. Software Development bloğundaki açık pozisyonlara gitme  
5. Location filtresini **Istanbul, Turkiye** olarak seçme  
6. Team filtresini **Quality Assurance** olarak seçme  
7. Listelenen tüm ilanların:  
   - Pozisyon bilgisinde **“Quality Assurance”** içerdiğini  
   - Location alanında **“Istanbul, Turkiye”** içerdiğini doğrulama  
8. “Apply” butonuna tıklayarak Lever Application Form sayfasına yönlendirildiğini doğrulama 


## 🏗️ Kullanılan Teknolojiler

| Java | Selenium WebDriver | JUnit


## 🧱 Proje Mimarisi
Proje, **Page Object Model (POM)** prensiplerine uygun olarak tasarlanmıştır.
```bash
src
 ├── main
 │    └── java
 │         └── insiderone.pages
 │              ├── BasePage.java
 │              ├── Homepage.java
 │              ├── CareersPage.java
 │              ├── OpenPositionsPage.java
 │              └── PositionDetailPage.java
 │
 └── test
      └── java
           └── InsiderOneTests
                ├── BaseTest.java
                └── InsiderOneTest.java

```

## 👩‍💻 Hazırlayan
Zeynep Yünsel

QA Engineer

