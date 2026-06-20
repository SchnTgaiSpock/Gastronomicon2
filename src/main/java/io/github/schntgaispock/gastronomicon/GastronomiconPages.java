package io.github.schntgaispock.gastronomicon;

import io.github.pylonmc.rebar.content.guide.RebarGuide;
import io.github.pylonmc.rebar.guide.pages.base.SimpleStaticGuidePage;
import org.bukkit.Material;

import static io.github.pylonmc.pylon.util.PylonUtils.pylonKey;

public class GastronomiconPages {

    public static final SimpleStaticGuidePage GASTRONOMICON = new SimpleStaticGuidePage(pylonKey("gastronomicon"));

    public static final SimpleStaticGuidePage TOOLS = new SimpleStaticGuidePage(pylonKey("tools"));
    public static final SimpleStaticGuidePage WORKSTATIONS = new SimpleStaticGuidePage(pylonKey("workstations"));
    public static final SimpleStaticGuidePage INGREDIENTS = new SimpleStaticGuidePage(pylonKey("ingredients"));
    public static final SimpleStaticGuidePage PROCESSED_INGREDIENTS = new SimpleStaticGuidePage(pylonKey("processed_ingredients"));
    public static final SimpleStaticGuidePage FOOD = new SimpleStaticGuidePage(pylonKey("food"));

    public static void initialise() {
        RebarGuide.getRootPage().addPage(Material.ACACIA_BOAT, GASTRONOMICON);

        GASTRONOMICON.addPage(Material.ACACIA_BOAT, TOOLS);
        GASTRONOMICON.addPage(Material.ACACIA_BOAT, WORKSTATIONS);
        GASTRONOMICON.addPage(Material.ACACIA_BOAT, INGREDIENTS);
        GASTRONOMICON.addPage(Material.ACACIA_BOAT, PROCESSED_INGREDIENTS);
        GASTRONOMICON.addPage(Material.ACACIA_BOAT, FOOD);
        RebarGuide.getRootPage().addPage(Material.ACACIA_BOAT, GASTRONOMICON);
    }
}
