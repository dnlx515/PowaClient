package com.powaclient.module.modules;

import com.powaclient.module.Category;
import com.powaclient.module.Module;

import net.minecraft.client.Minecraft;

public class NoHurtCamModule extends Module
{
    public NoHurtCamModule()
    {
        super("No Hurt Cam", Category.RENDER);
    }

    @Override
    public void onTick()
    {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc.thePlayer == null)
        {
            return;
        }

        mc.thePlayer.hurtTime = 0;
    }
}
