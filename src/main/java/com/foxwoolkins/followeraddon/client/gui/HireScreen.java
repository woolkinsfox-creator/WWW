package com.foxwoolkins.followeraddon.client.gui;

import com.foxwoolkins.followeraddon.network.PacketHandler;
import com.foxwoolkins.followeraddon.network.PacketHireFollower;
import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;

public class HireScreen extends Screen {
    private final int entityId;

    public HireScreen(int entityId) {
        super(new StringTextComponent("¿Contratar seguidor?"));
        this.entityId = entityId;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addButton(new Button(centerX - 105, centerY, 100, 20, new StringTextComponent("Contratar"), btn -> {
            PacketHandler.INSTANCE.sendToServer(new PacketHireFollower(entityId, true));
            this.onClose();
        }));

        this.addButton(new Button(centerX + 5, centerY, 100, 20, new StringTextComponent("No"), btn -> {
            this.onClose();
        }));
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        drawCenteredString(matrixStack, this.font, this.title, this.width / 2, this.height / 2 - 30, 0xFFFFFF);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
    }
}
