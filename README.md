# Java-Springboot

Spring Boot ile yazılmış, katmanlı mimariye sahip bir REST API. Örnek mağaza veritabanı **Northwind** üzerindeki ürünleri, kategorileri ve müşterileri listeler, ekler ve siler.

Spring Boot ve katmanlı mimariyi öğrenmek için geliştirdiğim bir proje.

## Kullanılan teknolojiler

- Java 17
- Spring Boot 4.1.3 (Web MVC, Data JPA)
- PostgreSQL
- Lombok
- springdoc-openapi (Swagger UI)
- Maven

## Mimari

İstek katmanlardan sırayla geçer. Her katman yalnızca bir altındakiyle konuşur:

```
İstek → Controller (api) → Service (business) → DAO (dataAccess) → PostgreSQL
```

| Klasör | Görevi |
|---|---|
| `api/controllers` | HTTP isteklerini karşılar ve cevabı döndürür |
| `business/abstracts` | Yapılabilecek işleri tanımlayan arayüzler (`ProductService`, `CustomerService`) |
| `business/concretes` | İş kurallarını uygulayan sınıflar (`ProductManager`, `CustomerManager`) |
| `dataAccess/abstracts` | Spring Data JPA depoları (`ProductDao`, `CustomerDao`) |
| `entities/concretes` | Veritabanı tablolarına karşılık gelen sınıflar (`Product`, `Category`, `Customer`) |
| `core/utilities/result` | Bütün cevaplarda kullanılan ortak sonuç sınıfları |

Bütün cevaplar aynı biçimde döner:

```json
{
  "success": true,
  "message": "Data Listelendi",
  "data": [ ... ]
}
```

Bunun için `Result`, `DataResult`, `SuccessDataResult`, `ErrorResult` gibi sınıflardan oluşan küçük bir sonuç hiyerarşisi kullanılıyor.

## API uç noktaları

### Ürünler: `/api/products`

| Metot | Adres | Açıklama |
|---|---|---|
| GET | `/getall` | Bütün ürünleri listeler |
| GET | `/getByProductName?productName=Chai` | Ürünü adına göre getirir |
| POST | `/add` | Yeni ürün ekler (JSON gövde) |
| DELETE | `/delete?id=78` | Ürünü numarasına göre siler |

### Müşteriler: `/api/customers`

| Metot | Adres | Açıklama |
|---|---|---|
| GET | `/getcustomers` | Bütün müşterileri listeler |
| POST | `/add` | Yeni müşteri ekler, iletişim kişisinin adı boş olamaz |
| DELETE | `/delete?id=ALFKI` | Müşteriyi koduna göre siler |

## Çalıştırma

1. PostgreSQL'de `Northwind` adında bir veritabanı oluşturup Northwind örnek verilerini yükleyin.
2. `demo/src/main/resources/` klasöründe `secret.properties` adlı bir dosya oluşturun ve veritabanı şifrenizi yazın:
   ```properties
   spring.datasource.password=sifreniz
   ```
   Bu dosya `.gitignore` içinde olduğu için depoya gönderilmez. Kullanıcı adı ve veritabanı adresi `application.properties` dosyasında.
3. `demo` klasöründe uygulamayı başlatın:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Swagger arayüzünü açın: <http://localhost:8080/swagger-ui/index.html>

## Sıradaki adımlar

- `ProductDao`'da hazır olan arama metotları (kategoriye göre, adında geçen, adıyla başlayan vb.) için controller uç noktaları eklemek
- Silme işlemlerinde kaydın var olup olmadığını kontrol etmek
- Ürün eklerken alan doğrulaması yapmak
- Kategoriler için ayrı servis ve controller yazmak
