package com.adminmod.minions.entity;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.attachment.ChunkAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import eu.pb4.polymer.virtualentity.api.elements.TextDisplayElement;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.joml.Vector3f;
public class MinionEntity extends ElementHolder {
    private final ItemDisplayElement bodyElement;
    private final TextDisplayElement nameElement;
    private final ChunkAttachment attachment;
    public MinionEntity(ServerWorld world, BlockPos pos, String name) {
        this.bodyElement = new ItemDisplayElement();
        this.bodyElement.setItem(new ItemStack(Items.PLAYER_HEAD));
        this.bodyElement.setTranslation(new Vector3f(0, 0.5f, 0));
        this.addElement(this.bodyElement);
        this.nameElement = new TextDisplayElement();
        this.nameElement.setText(Text.literal(name));
        this.nameElement.setTranslation(new Vector3f(0, 1.2f, 0));
        this.addElement(this.nameElement);
        this.attachment = ChunkAttachment.ofTicking(this, world, pos.toCenterPos());
    }
    public void remove() { this.attachment.destroy(); }
}
