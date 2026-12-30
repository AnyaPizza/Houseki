package anya.pizza.houseki.screen.custom;

import anya.pizza.houseki.Houseki;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jspecify.annotations.NonNull;

public class HydroCrafterScreen extends AbstractContainerScreen<HydroCrafterScreenHandler> {
    private static final Identifier GUI_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/hydro_crafter/hydro_crafter_gui.png");
    private static final Identifier ARROW_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/hydro_crafter/hydro_crafter_arrow.png");
    private static final Identifier WATER_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/hydro_crafter/hydro_crafter_water.png");

    public HydroCrafterScreen(HydroCrafterScreenHandler handler, Inventory inventory, Component title) {
        super(handler, inventory, title, 176, 176);
    }

    @Override
    protected void init() {
        super.init();
        titleLabelX = (imageWidth - font.width(title)) / 2;
        titleLabelY = 6;
        inventoryLabelY = imageHeight - 104;
    }

    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        int x = leftPos;
        int y = topPos;

        graphics.blit(GuiPipeline.TEXTURED, GUI_TEXTURE, x, y, 0, 0, 176, 176, 256, 256);
        renderProgressArrow(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor context, int x, int y) {
        if (menu.getPropertyDelegate().get(0) > 0 && menu.isCrafting()) {
            context.blit(GuiPipeline.TEXTURED, ARROW_TEXTURE, x + 79, y + 39, 0, 0,
                    menu.getScaledArrowProgress(), 16, 24, 16);
        }
    }
}
