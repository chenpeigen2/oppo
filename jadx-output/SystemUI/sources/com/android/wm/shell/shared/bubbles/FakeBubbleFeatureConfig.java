package com.android.wm.shell.shared.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FakeBubbleFeatureConfig implements BubbleFeatureConfig {
    private boolean areAppBubblesSupported = true;
    private boolean isScrimEnabled;

    @Override // com.android.wm.shell.shared.bubbles.BubbleFeatureConfig
    public boolean areAppBubblesSupported() {
        return this.areAppBubblesSupported;
    }

    public final boolean getAreAppBubblesSupported() {
        return this.areAppBubblesSupported;
    }

    public final boolean isScrimEnabled() {
        return this.isScrimEnabled;
    }

    public final void setAreAppBubblesSupported(boolean z) {
        this.areAppBubblesSupported = z;
    }

    public final void setScrimEnabled(boolean z) {
        this.isScrimEnabled = z;
    }

    @Override // com.android.wm.shell.shared.bubbles.BubbleFeatureConfig
    public boolean isScrimEnabled(int i) {
        return this.isScrimEnabled;
    }
}
