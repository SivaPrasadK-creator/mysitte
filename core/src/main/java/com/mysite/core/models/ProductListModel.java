package com.mysite.core.models;



import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class ProductListModel {

    @ValueMapValue
    private int productLimit;

    private List<Product> products;

    @PostConstruct
    protected void init() {
        products = new ArrayList<>();
        String apiUrl = "https://dummyjson.com/products?limit=" + productLimit;

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(apiUrl);
            try (CloseableHttpResponse response = httpClient.execute(request)) {
                String jsonResponse = EntityUtils.toString(response.getEntity());
                ObjectMapper mapper = new ObjectMapper();
                JsonNode root = mapper.readTree(jsonResponse);
                JsonNode productArray = root.get("products");

                if (productArray != null && productArray.isArray()) {
                    for (JsonNode productNode : productArray) {
                        String title = productNode.get("title").asText();
                        String thumbnail = productNode.get("thumbnail").asText();
                        double price = productNode.get("price").asDouble();
                        products.add(new Product(title, thumbnail,price));
                    }
                }

            }
        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public List<Product> getProducts() {
        return products;
    }

    public static class Product {
        private final String title;
        private final String image;
        private final double price;

        public Product(String title, String image,double price) {
            this.title = title;
            this.image = image;
            this.price=price;
        }

        public String getTitle() {
            return title;
        }

        public String getImage() {
            return image;
        }
        public double getPrice(){
            return price;
        }
    }
}

