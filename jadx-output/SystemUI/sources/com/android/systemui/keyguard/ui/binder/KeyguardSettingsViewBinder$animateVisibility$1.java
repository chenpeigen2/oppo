package com.android.systemui.keyguard.ui.binder;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSettingsViewBinder$animateVisibility$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $this_animateVisibility;
    public /* synthetic */ boolean $visible;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.$visible) {
                    this.$this_animateVisibility.setAlpha(0.0f);
                    this.$this_animateVisibility.setVisibility(0);
                    break;
                }
                break;
            default:
                if (!this.$visible) {
                    this.$this_animateVisibility.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
