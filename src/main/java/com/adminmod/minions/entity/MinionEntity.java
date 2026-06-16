package com.adminmod.minions.entity;
import com.adminmod.minions.gui.MinionGui;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.elements.InteractionElement;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import eu.pb4.polymer.virtualentity.api.elements.TextDisplayElement;
import eu.pb4.polymer.virtualentity.api.elements.VirtualElement;
import eu.pb4.polymer.virtualentity.api.attachment.ChunkAttachment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Hand;
import org.joml.Vector3f;
public class MinionEntity extends ElementHolder {
    public MinionEntity(ServerWorld world, BlockPos pos, MinionInstance instance) {
        ItemDisplayElement body = new ItemDisplayElement();
        body.setItem(new ItemStack(Items.PLAYER_HEAD));
        body.setTranslation(new Vector3f(0, 0.5f, 0));
        this.addElement(body);
        TextDisplayElement nameTag = new TextDisplayElement();
        nameTag.setText(Text.literal("§e" + instance.getType() + " Minion " + instance.getTier()));
        nameTag.setTranslation(new Vector3f(0, 1.2f, 0));
        this.addElement(nameTag);
        InteractionElement interaction = new InteractionElement();
        interaction.setHeight(1.0f); interaction.setWidth(0.8f);
        interaction.setHandler(new VirtualElement.InteractionHandler() {
            @Override public void interact(ServerPlayerEntity player, Hand hand) {
                new MinionGui(player, instance).open();
            }
        });
        this.addElement(interaction);
        ChunkAttachment.ofTicking(this, world, pos.toCenterPos());
    }
    public void remove() { if (getAttachment() != null) getAttachment().destroy(); }
}
