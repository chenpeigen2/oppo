package com.android.systemui.temporarydisplay;

import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TemporaryViewDisplayController$displayScaleListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ TemporaryViewDisplayController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        TemporaryViewDisplayController.access$reinflateView(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        TemporaryViewDisplayController.access$reinflateView(this.this$0);
    }
}
