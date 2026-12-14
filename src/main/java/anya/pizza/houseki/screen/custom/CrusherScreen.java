package anya.pizza.houseki.screen.custom;

import anya.pizza.houseki.Houseki;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CrusherScreen extends AbstractContainerScreen<CrusherScreenHandler> {
    private static final Identifier GUI_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/crusher/crusher_gui.png");
    private static final Identifier ARROW_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/crusher/crush_progress.png");
    private static final Identifier CRUSHING_TEXTURE = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "textures/gui/crusher/crushing_progress.png");

    public CrusherScreen(CrusherScreenHandler handler, Inventory inventory, Component title) {
        super(handler, inventory, title, 176, 176);
    }

    @Override
    protected void init() {
        super.init();
        titleLabelX = 114;
        titleLabelY = -4;
        inventoryLabelY = imageHeight - 104;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        int x = leftPos;
        // The input slot sits above the menu origin.
        int y = topPos - 10;

        graphics.blit(GuiPipeline.TEXTURED, GUI_TEXTURE, x, y, 0, 0, 176, 176, 256, 256);
        renderProgressArrow(graphics, x, y);
        renderProgressCrushing(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor context, int x, int y) {
        if(menu.getPropertyDelegate().get(0) > 0 && menu.isCrafting()) {
            context.blit(GuiPipeline.TEXTURED, ARROW_TEXTURE, x + 79, y + 39, 0, 0,
                    menu.getScaledArrowProgress(), 16, 24, 16);
        }
    }

    private void renderProgressCrushing(GuiGraphicsExtractor context, int x, int y) {
        if (menu.isBurning()) {
            int progress = menu.getScaledFuelProgress();
            context.blit(GuiPipeline.TEXTURED, CRUSHING_TEXTURE, x + 5, y + 69 - progress, 0,
                    20 - progress, 6, progress, 6, 20);
        }
    }
}
