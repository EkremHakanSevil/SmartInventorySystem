# Smart Inventory System

Java ve PostgreSQL ile yazılmış, konsoldan çalışan depo ve stok takip uygulaması. Ürünleri ve stok hareketlerini kaydeder, kritik seviyeye düşen ürünleri listeler.

*A console-based inventory tracker written in Java with JDBC and PostgreSQL. It records products and stock movements, and lists items that fall to their critical threshold. The interface is in Turkish.*

## Özellikler

- Ürün ekleme ve listeleme
- Ürün adına veya kategoriye göre arama
- Stok girişi ve çıkışı; her hareket tarih ve notla kaydedilir
- Kritik eşiğe inen ürünler için uyarı listesi
- Stok hareket geçmişi
- Denemek için hazır örnek ürünler

## Teknik notlar

- **Transaction:** Stok hareketi ile ürün miktarı tek transaction içinde güncellenir. Stok yetersizse ikisi birden geri alınır.
- **SQL güvenliği:** Kullanıcıdan gelen değerler `PreparedStatement` parametresi olarak gönderilir.
- **Katmanlar:** Menü (`main`), iş kuralları (`service`), veritabanı erişimi (`dao`) ve veri sınıfları (`model`) ayrıdır.

## Veritabanı şeması

```mermaid
erDiagram
    PRODUCTS ||--o{ STOCK_MOVEMENTS : "1 ürünün N adet hareketi olur"

    PRODUCTS {
        int product_id PK "SERIAL"
        string product_name "VARCHAR(100)"
        string category "VARCHAR(50)"
        int stock_quantity "DEFAULT 0"
        int min_threshold "DEFAULT 5"
        decimal unit_price "NUMERIC(10,2)"
    }

    STOCK_MOVEMENTS {
        int movement_id PK "SERIAL"
        int product_id FK "REFERENCES products(product_id)"
        string movement_type "VARCHAR(10) - IN/OUT"
        int quantity "INT NOT NULL"
        string notes "TEXT"
        timestamp movement_date "DEFAULT CURRENT_TIMESTAMP"
    }
```

## Kurulum

Java 8 veya üstü, Maven ve PostgreSQL gerekir.

1. Veritabanını ve tabloları oluştur. `schema.sql` varsa eski `products` ve `stock_movements` tablolarını siler:

```sh
createdb -U postgres inventory_db
psql -U postgres -d inventory_db -f schema.sql
```

2. Veritabanı şifreni ortam değişkeni olarak ver:

```sh
# Windows (PowerShell)
$env:DB_PASSWORD = "sifren"

# Linux / macOS
export DB_PASSWORD="sifren"
```

Farklı bir sunucu veya kullanıcı için `DB_URL` ve `DB_USER` da tanımlanabilir. Varsayılanlar `jdbc:postgresql://localhost:5432/inventory_db` ve `postgres`.

3. Çalıştır:

```sh
mvn compile exec:java "-Dexec.mainClass=com.inventory.main.Main"
```

Menüdeki 8 numaralı seçenek örnek ürünleri yükler.

## Klasör yapısı

```
src/com/inventory/
  main/      Konsol menüsü
  service/   Listeleme, arama, kritik stok
  dao/       SQL sorguları
  model/     Product, StockMovement
  util/      Veritabanı bağlantısı, tabloları sıfırlama
schema.sql   Tablo tanımları
```
