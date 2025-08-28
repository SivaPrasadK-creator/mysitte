package com.mysite.core.models;



import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class)
public class CarouselModel {

    private static final Logger log = LoggerFactory.getLogger(CarouselModel.class);
    @ChildResource(name = "image1")
    private List<Resource> images;

    public List<String> getImagePaths() {

        log.info("hii im"+images.toString());
        List<String> imagePaths = new ArrayList<>();
        if (images != null) {
            for (Resource item : images) {
                String path = item.getValueMap().get("image", String.class);
                if (path != null) {
                    imagePaths.add(path);
                }
            }
        }
        return imagePaths;
    }
}

