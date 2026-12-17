package dev.voxira.client.module.hud;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Time played since joining the current world or server; resets on disconnect. */
public class SessionTimeModule extends HudModule {
    private long joinedAt;

    public SessionTimeModule() {
        super("session_time", "Session Time", "How long you have been on this world or server.", false, 4, 272);
    }

    @Override
    protected void onDisable() {
        joinedAt = 0; // ticks stop while disabled, so a stale start would survive a rejoin
    }

    @Override
    public void onTick() {
        if (MC.level == null) {
            joinedAt = 0;
        } else if (joinedAt == 0) {
            joinedAt = System.currentTimeMillis();
        }
    }

    static String format(long millis) {
        long s = Math.max(0, millis / 1000);
        return String.format("%d:%02d:%02d", s / 3600, s / 60 % 60, s % 60);
    }

    @Override
    public int width() {
        return labelWidth("00:00:00");
    }

    @Override
    public int height() {
        return 14;
    }

    @Override
    protected void draw(GuiGraphicsExtractor ctx) {
        drawLabel(ctx, format(joinedAt == 0 ? 0 : System.currentTimeMillis() - joinedAt));
    }
}
