package com.oplus.systemui.qs.widget;

import com.oplus.systemui.qs.widget.OplusFgsManagerController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusFgsManagerController$updateNumberOfVisibleRunningPackagesLocked$1$1 implements Runnable {
    public /* synthetic */ OplusFgsManagerController.OnNumberOfPackagesChangedListener $it;
    public /* synthetic */ int $numberPackages;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.onNumberOfPackagesChanged(this.$numberPackages);
    }
}
