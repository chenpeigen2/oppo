package com.android.wm.shell.desktopmode;

import com.android.wm.shell.shared.desktopmode.DesktopScrimListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DesktopScrimController$updateDesktopScrim$1$1 implements Runnable {
    final /* synthetic */ boolean $applyLightOutEffect;
    final /* synthetic */ int $displayId;
    final /* synthetic */ DesktopScrimListener $listener;

    public DesktopScrimController$updateDesktopScrim$1$1(DesktopScrimListener desktopScrimListener, int i, boolean z) {
        this.$listener = desktopScrimListener;
        this.$displayId = i;
        this.$applyLightOutEffect = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$listener.onDesktopScrimEffectChanged(this.$displayId, this.$applyLightOutEffect);
    }
}
