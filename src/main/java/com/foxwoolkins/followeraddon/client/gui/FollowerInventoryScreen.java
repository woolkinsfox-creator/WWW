package com.foxwoolkins.followeraddon.client.gui;

import com.foxwoolkins.followeraddon.inventory.FollowerInventoryContainer;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.gui.screen.inventory.InventoryScreen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import top.theillusivec4.curios.api.CuriosApi;

public class FollowerInventoryScreen extends ContainerScreen<FollowerInventoryContainer> {
    private static final ResourceLocation CHEST_GUI = new ResourceLocation("textures/gui/container/generic_54.png");

    public FollowerInventoryScreen(FollowerInventoryContainer container, PlayerInventory inv, ITextComponent title) {
        super(container, inv, title);
        this.imageHeight = 256;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        // Boton para gestionar accesorios Curios del seguidor
        this.addButton(new Button(this.leftPos + 115, this.topPos + 20, 52, 20, new StringTextComponent("Curios"), btn -> {
            CuriosApi.getCuriosHelper().getCuriosHandler(this.menu.follower);
        }));
    }

    @Override
    protected void renderBg(MatrixStack matrixStack, float partialTicks, int x, int y) {
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.minecraft.getTextureManager().bind(CHEST_GUI);
        this.blit(matrixStack, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        InventoryScreen.renderEntityInInventory(this.leftPos + 51, this.topPos + 75, 30, (float) (this.leftPos + 51 - x), (float) (this.topPos + 25 - y), this.menu.follower);
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.renderTooltip(matrixStack, mouseX, mouseY);
    }
}
