package com.android.wm.shell.shared.bubbles;

import android.app.ActivityManager;
import android.content.Context;
import com.android.wm.shell.shared.desktopmode.DesktopState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleFeatureConfigImpl implements BubbleFeatureConfig {
    private final Context context;
    private final DesktopState desktopState;

    public BubbleFeatureConfigImpl(Context context, DesktopState desktopState) {
        this.context = context;
        this.desktopState = desktopState;
    }

    @Override // com.android.wm.shell.shared.bubbles.BubbleFeatureConfig
    public boolean areAppBubblesSupported() {
        return !((ActivityManager) this.context.getSystemService("activity")).isLowRamDevice() && BubbleFlagHelper.enableCreateAnyBubble() && !this.desktopState.isDesktopModeSupportedOnDisplay(this.context.getDisplayId()) && BubbleFlagHelper.enableCreateAnyBubble();
    }

    @Override // com.android.wm.shell.shared.bubbles.BubbleFeatureConfig
    public boolean isScrimEnabled(int i) {
        return true;
    }
}
