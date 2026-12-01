package com.ripple.rippleadditions;

import ic2.api.energy.prefab.BasicSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;

/**
 * Солнечная панель: 1 EU/t (как обычная панель IC2), tier 1 (LV).
 * Работает днём, при открытом небе и без дождя/грозы.
 */
public class TileEntitySolarPanel extends TileEntity implements ITickable {

    /** Сколько EU в тик отдаёт панель. */
    private static final double OUTPUT_PER_TICK = 1.0;
    /** Буфер энергии. */
    private static final double CAPACITY = 32.0;
    /** Tier 1 = LV (32 EU/t максимум по сети). */
    private static final int TIER = 1;

    private final BasicSource energySource = new BasicSource(this, CAPACITY, TIER);

    private boolean canGenerate = false;
    private int checkTimer = 0;

    @Override
    public void onLoad() {
        super.onLoad();
        if (!world.isRemote) {
            energySource.onLoad();
        }
    }

    @Override
    public void invalidate() {
        if (!world.isRemote) {
            energySource.invalidate();
        }
        super.invalidate();
    }

    @Override
    public void onChunkUnload() {
        if (!world.isRemote) {
            energySource.onChunkUnload();
        }
        super.onChunkUnload();
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        energySource.readFromNBT(tag);
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        energySource.writeToNBT(tag);
        return tag;
    }

    @Override
    public void update() {
        if (world.isRemote) return;

        // Проверяем условия раз в секунду (20 тиков), а не каждый тик
        if (checkTimer-- <= 0) {
            checkTimer = 20;
            canGenerate = world.canSeeSky(pos.up())
                    && world.isDaytime()
                    && !world.isRaining()
                    && !world.isThundering()
                    && !world.provider.isNether()
                    && world.provider.hasSkyLight();
        }

        if (canGenerate) {
            energySource.addEnergy(OUTPUT_PER_TICK);
        }
    }
}
