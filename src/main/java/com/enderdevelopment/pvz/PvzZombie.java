package com.enderdevelopment.pvz;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;

public class PvzZombie extends Zombie {
    public PvzZombie(EntityType<? extends Zombie> type, Level level) { super(type, level); }
}
