package me.owdding.resourecfulconfigaddons.test;

import com.teamresourceful.resourcefulconfig.api.annotations.Category;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigEntry;

@Category(value = "subcategory")
public class TestSubCategory {

    @ConfigEntry(
        id = "demoInteger",
        translation = "1"
    )
    public static int demoInteger = 1;
}
