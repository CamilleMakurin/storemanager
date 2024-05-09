package com.storemanager.storemanager.product.model.promo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductPromo {
    private String id;
    private String name;
    private String descriptionText;
    private List<Category> categories;
    private String image;
    private double priceWithVat;
    private double price;
    private Object basePrice;
    private double vatAmount;
    private double priceSecond;
    private double amountForSecondPrice;
    private double incrementalValue;
    private String priceCoefficient;
    private Tare tare;
    private double minimumAmount;
    private double vat;
    private String storageType;
    private String measureUnit;
    private boolean inStock;
    private int ageToComply;
    private String urlSlug;
    private String urlSlugEn;
    private Object packagingAmount;
    private boolean isNewProduct;
    private boolean isSaleOut;
    private String inStockAmount;
    private String productDocument;
    private int expiryInDays;
    private String compositText;
    private String purposeText;
    private String directionsText;
    private String alergensText;
    private String warningsText;
    private String producerName;
    private String originCountry;
    private List<LogisticScheme> logisticScheme;
    private List<DescriptionItem> descriptionItems;
    private List<Object> amountSuggestions;
    private Object productPrices;
    private Object productDeliveryException;
    private EnergyV100G energyV100G;
    private EnergyVKj100G energyVKj100G;
    private FattyAcids100G fattyAcids100G;
    private Fat100G fat100G;
    private Carbs100G carbs100G;
    private Sugar100G sugar100G;
    private Proteins100G proteins100G;
    private Salt100G salt100G;
    private List<Object> similarProducts;
}
