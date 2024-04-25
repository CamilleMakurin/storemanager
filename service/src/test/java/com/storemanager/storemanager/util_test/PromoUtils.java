package com.storemanager.storemanager.util_test;

import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.apache.commons.rng.simple.RandomSource.XO_RO_SHI_RO_128_PP;

import org.apache.commons.rng.UniformRandomProvider;

import com.storemanager.storemanager.product.model.promo.Carbs100G;
import com.storemanager.storemanager.product.model.promo.Category;
import com.storemanager.storemanager.product.model.promo.DescriptionItem;
import com.storemanager.storemanager.product.model.promo.EnergyV100G;
import com.storemanager.storemanager.product.model.promo.EnergyVKj100G;
import com.storemanager.storemanager.product.model.promo.Fat100G;
import com.storemanager.storemanager.product.model.promo.FattyAcids100G;
import com.storemanager.storemanager.product.model.promo.LogisticScheme;
import com.storemanager.storemanager.product.model.promo.ProductPromo;
import com.storemanager.storemanager.product.model.promo.Proteins100G;
import com.storemanager.storemanager.product.model.promo.Salt100G;
import com.storemanager.storemanager.product.model.promo.Sugar100G;
import com.storemanager.storemanager.product.model.promo.Tare;

public class PromoUtils {
    private static final UniformRandomProvider rng = XO_RO_SHI_RO_128_PP.create();

    public static ProductPromo generatePromoProduct() {
        return ProductPromo.builder()
                .id(randomUUID().toString())
                .name(randomAlphanumeric(5, 10))
                .descriptionText(randomAlphanumeric(10, 20))
                .categories(of(generatePromoCategory()))
                .image(randomAlphanumeric(5, 10))
                .priceWithVat(GenericUtils.getRandomPrice(1, 1000))
                .price(GenericUtils.getRandomPrice(1, 1000))
                .basePrice(GenericUtils.getRandomPrice(1, 1000))
                .vatAmount(GenericUtils.getRandomPrice(1, 1000))
                .priceSecond(GenericUtils.getRandomPrice(1, 1000))
                .amountForSecondPrice(rng.nextDouble(1, 1000))
                .incrementalValue(rng.nextDouble(1, 1000))
                .priceCoefficient(randomAlphanumeric(5, 10))
                .tare(generatePromoTare())
                .minimumAmount(rng.nextDouble(1, 100))
                .vat(rng.nextDouble(1, 100))
                .storageType(randomAlphanumeric(5, 10))
                .measureUnit(randomAlphanumeric(5, 10))
                .inStock(rng.nextBoolean())
                .ageToComply(rng.nextInt(1, 10))
                .urlSlug(randomAlphanumeric(5, 15))
                .urlSlugEn(randomAlphanumeric(5, 15))
                .packagingAmount(randomAlphanumeric(5, 15))
                .isNewProduct(rng.nextBoolean())
                .isSaleOut(rng.nextBoolean())
                .inStockAmount(randomAlphanumeric(5, 15))
                .productDocument(randomAlphanumeric(10, 20))
                .expiryInDays(rng.nextInt(0, 11))
                .compositText(randomAlphanumeric(10, 20))
                .purposeText(randomAlphanumeric(10, 20))
                .directionsText(randomAlphanumeric(10, 20))
                .alergensText(randomAlphanumeric(10, 20))
                .warningsText(randomAlphanumeric(10, 20))
                .producerName(randomAlphanumeric(10, 20))
                .originCountry(randomAlphanumeric(5))
                .logisticScheme(of(generatePromoLogisticScheme()))
                .descriptionItems(of(generatePromoDescriptionItem()))
                .amountSuggestions(of(randomAlphanumeric(10)))
                .productPrices(of(rng.nextDouble(10, 20), rng.nextDouble(10, 20)))
                .productDeliveryException(randomAlphanumeric(10, 20))
                .energyV100G(generatePromoEnergyV100G())
                .energyVKj100G(generatePromoEnergyVKj100G())
                .fattyAcids100G(generatePromoFattyAcids100G())
                .fat100G(generatePromoFat100G())
                .carbs100G(generatePromoCarbs100G())
                .sugar100G(generatePromoSugar100G())
                .proteins100G(generatePromoProteins100G())
                .salt100G(generatePromoSalt100G())
                .similarProducts(of())
                .build();
    }

    private static Category generatePromoCategory() {
        return Category.builder()
                .id(randomUUID().toString())
                .name(randomAlphanumeric(5, 10))
                .urlSlug(randomAlphanumeric(5, 15))
                .urlSlugEn(randomAlphanumeric(5, 15))
                .parent(randomAlphanumeric(1, 10))
                .productCount(rng.nextInt(1, 11))
                .icon(randomAlphanumeric(1, 10))
                .webIcon(randomAlphanumeric(1, 10))
                .headerImage(randomAlphanumeric(1, 10))
                .build();
    }

    private static Tare generatePromoTare() {
        return Tare.builder()
                .tarePrice(GenericUtils.getRandomPrice(1, 1000))
                .tareAmount(rng.nextInt(1, 10))
                .build();
    }

    private static LogisticScheme generatePromoLogisticScheme() {
        return LogisticScheme.builder()
                .transportGroup(randomAlphanumeric(1, 10))
                .transportGroupString(randomAlphanumeric(1, 10))
                .region(randomAlphanumeric(1, 10))
                .warehouse(randomAlphanumeric(1, 10))
                .build();
    }

    private static DescriptionItem generatePromoDescriptionItem() {
        return DescriptionItem.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static EnergyV100G generatePromoEnergyV100G() {
        return EnergyV100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static EnergyVKj100G generatePromoEnergyVKj100G() {
        return EnergyVKj100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static FattyAcids100G generatePromoFattyAcids100G() {
        return FattyAcids100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static Fat100G generatePromoFat100G() {
        return Fat100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static Carbs100G generatePromoCarbs100G() {
        return Carbs100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static Sugar100G generatePromoSugar100G() {
        return Sugar100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static Proteins100G generatePromoProteins100G() {
        return Proteins100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }

    private static Salt100G generatePromoSalt100G() {
        return Salt100G.builder()
                .id(randomUUID().toString())
                .title(randomAlphanumeric(5, 15))
                .description(randomAlphanumeric(10, 20))
                .build();
    }
}
