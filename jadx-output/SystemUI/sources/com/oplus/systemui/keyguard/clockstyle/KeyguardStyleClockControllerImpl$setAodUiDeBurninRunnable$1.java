package com.oplus.systemui.keyguard.clockstyle;

import android.os.Bundle;
import com.oplus.keyguard.plugin.ClockPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1 implements Runnable {
    public int duration;
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;
    public int translationX;
    public int translationY;

    public final int getDuration() {
        return this.duration;
    }

    public final int getTranslationX() {
        return this.translationX;
    }

    public final int getTranslationY() {
        return this.translationY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ClockPlugin clockPlugin = this.this$0.clockPlugin;
        int i = this.translationX;
        int i2 = this.translationY;
        int i3 = this.duration;
        clockPlugin.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("aodTranslationX", i);
        bundle.putInt("aodTranslationY", i2);
        bundle.putInt("duration", i3);
        clockPlugin.sendCommand("setAodUiDeBurnin", bundle);
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setTranslationX(int i) {
        this.translationX = i;
    }

    public final void setTranslationY(int i) {
        this.translationY = i;
    }
}
