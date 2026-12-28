package me.owdding.resourecfulconfigaddons.test;

import com.teamresourceful.resourcefulconfig.api.annotations.Category;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigEntry;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigOption;

@Category(
    value = "category",
    categories = {
        TestSubCategory.class
    }
)
public class TestCategory {

    @ConfigEntry(
        id = "demoInteger",
        translation = "1"
    )
    public static int demoInteger = 1;
}
