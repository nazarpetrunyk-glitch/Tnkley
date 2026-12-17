package ua.tinekryl.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class TinekrylRenderState extends LivingEntityRenderState {
    public boolean flying;
    /** Нахил тіла (градуси), додатний = носом вниз. */
    public float pitch;
    /** Крен на поворотах (радіани). */
    public float roll;
}
