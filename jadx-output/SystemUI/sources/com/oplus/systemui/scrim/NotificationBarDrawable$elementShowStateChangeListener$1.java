package com.oplus.systemui.scrim;

import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationBarDrawable$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ NotificationBarDrawable this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        this.this$0.invalidateSelf();
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onFirstElementShowingChanged() {
    }
}
