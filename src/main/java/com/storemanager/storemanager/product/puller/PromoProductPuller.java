package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.promo.PromoApiResponse;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class PromoProductPuller implements ProductPuller {
    private static final String API_URL_FORMAT = "https://m-lv-epromo.sanitex.org/api/v2/web_inventory/search?search=%s&count=1000&page=1";

    private String search;

    //GET PRODUCTS FROM PROMO API: https://m-lv-epromo.sanitex.org/api/v2/web_inventory/search?search=maize&count=100&page=1
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from PROMO...");

        //TODO: handle multiple pages
        RestTemplate restTemplate = new RestTemplate();
        String apiUrl = String.format(API_URL_FORMAT, search);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Languages", "lv");
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<PromoApiResponse> response = restTemplate.exchange(
                apiUrl, HttpMethod.GET, requestEntity, PromoApiResponse.class);


        //ResponseEntity<PromoApiResponse> response = restTemplate.getForEntity(apiUrl, PromoApiResponse.class);
        PromoApiResponse body = response.getBody();
        ProductList productList = new ProductList(body.getProducts()
                .stream()
                .map(this::mapToProduct)
                .filter(Product::isValid)
                .filter(p -> p.matchesSearch(search))
                .collect(Collectors.toList()));
        System.out.println("Finished pulling products from PROMO...");
        return productList;
    }

    private Product mapToProduct(com.storemanager.storemanager.product.model.promo.Product p) {
        Product product = new Product();
        product.setId(UUID.randomUUID().toString());
        product.setName(p.getName());
        product.setPrice(String.valueOf(p.getPrice()));
        product.setSource(Source.PROMO);
        product.setImageLink(p.getImage());
        product.setPricePerKg(p.getPriceCoefficient());
        return product;
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }

    @Override
    public Source getSource() {
        return Source.PROMO;
    }


    //old version of getting products until promo moved to using API. Uses selenium and firefox webdriver
    /*public ProductList pullProductsOld(String search) throws IOException {

        List<Product> products = new ArrayList<>();
        try {
            checkCookies(search);

            //GET
            //


            Document document = Jsoup.connect(String.format(URL, search)).cookies(cookies).get();
            Elements productGrid = document.getElementsByClass("lazyload-wrapper ");
            Elements produtsRow = productGrid.select(".product-list-container");

            for (Element productRow : produtsRow) {
                Elements productElements = productRow.select(".product-online-wrapper-outer");

                for (Element productElement : productElements) {
                    Elements productImageDiv = productElement.select(".product-image-holder");
                    Element imageElement = productImageDiv.select("img").first();
                    String imageLink = imageElement.absUrl("src");  //absolute URL on src

                    //get productName and price
                    String productName = productElement.select(".test-article-title").get(0).text();
                    String price = productElement.select(".current-price").get(0).text();
                    String pricePerKg = productElement.select(".price-of.test-article-pricecoef").get(0).text();

                    Product product = new Product();
                    product.setSource(Source.PROMO);
                    product.setImageLink(imageLink);
                    product.setName(productName);
                    product.setPrice(price);
                    product.setPricePerKg(pricePerKg);
                    products.add(product);

                }
            }
        } catch (Exception e) {
            System.out.println("Failed to pull products from MAXIMA: " + e.getMessage());
            throw new StoreManagerException("Failed to pull products from PROMO: " + e.getMessage());
        }
        return new ProductList(products);
    }

    public void checkCookies(String search) {

        if (cookies == null) {
            WebDriver browser;
            try {
                browser = getWebDriver();
                browser.get(PROMO_URL);
                Thread.sleep(5000);
                //accept coockies
                try {
                    browser.findElement(By.xpath("/html/body/div/div[2]/div[2]/button[2]/div/span")).click();

                } catch (Exception e) {
                    System.out.println("No GDPR notification found. Skipping...");
                }
                browser.findElement(By.xpath("/html/body/div/div[1]/div/header/nav/div[1]/div/div/a[1]")).click();
                Thread.sleep(5000);
                //input email
                browser.findElement(By.xpath("/html/body/div[1]/div[1]/main/div/div/form/div[1]/div[1]/div/input")).sendKeys("makurincamille@gmail.com");
                //input password
                browser.findElement(By.xpath("/html/body/div[1]/div[1]/main/div/div/form/div[1]/div[2]/div/div/input")).sendKeys("Riba12");
                //click Ienakt button
                browser.findElement(By.xpath("/html/body/div[1]/div[1]/main/div/div/form/div[2]/button/div/span")).click();
                Thread.sleep(5000);
                browser.get(String.format(URL, search));

                Set<Cookie> browserCookies = browser.manage().getCookies();
                browser.close();

                cookies = new HashMap<>();
                browserCookies.forEach(c -> cookies.put(c.getName(), c.getValue()));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private WebDriver getWebDriver() {
        System.setProperty(PROP_WEBDRIVER, GEKO_DRIVER_PATH);
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.download.viewableInternally.enabledTypes", "");
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "image/png");
        FirefoxBinary firefoxBinary = new FirefoxBinary();
        options.setBinary(firefoxBinary);
        options.addArguments("-headless");

        FirefoxDriver driver = new FirefoxDriver(options);
        Dimension screenDimension = new Dimension(2000, 1000);
        driver.manage().window().setSize(screenDimension);
        return driver;
    }*/
}
