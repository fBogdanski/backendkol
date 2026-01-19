#!/bin/bash

# Nazwa pliku wyjściowego
FILE="products.csv"
# Liczba rekordów do wygenerowania
COUNT=10000

echo "Generowanie $COUNT rekordów do pliku $FILE..."

# Tablice z przykładowymi danymi
BRANDS=("Apple" "Samsung" "Sony" "Dell" "Logitech" "Asus" "HP" "Lenovo" "Microsoft")
CATEGORIES=("Laptop" "Phone" "Monitor" "Mouse" "Keyboard" "Headphones" "Tablet")

# Dodanie nagłówka (musi pasować do Twojego ProductCsvDTO)
echo "Name,SKU,Price,InStock" > $FILE

# Pętla generująca dane
for ((i=1; i<=COUNT; i++))
do
    BRAND=${BRANDS[$RANDOM % ${#BRANDS[@]}]}
    CATEGORY=${CATEGORIES[$RANDOM % ${#CATEGORIES[@]}]}
    NAME="$BRAND $CATEGORY $i"
    SKU="SKU-$((1000 + i))"
    PRICE=$(( (RANDOM % 4950) + 50 )) # Cena od 50 do 5000

    # Losowanie InStock (true/false)
    if [ $((RANDOM % 2)) -eq 0 ]; then
        INSTOCK="true"
    else
        INSTOCK="false"
    fi

    # Zapisanie linii do pliku
    echo "$NAME,$SKU,$PRICE,$INSTOCK" >> $FILE
done

echo "Gotowe! Plik $FILE został utworzony."