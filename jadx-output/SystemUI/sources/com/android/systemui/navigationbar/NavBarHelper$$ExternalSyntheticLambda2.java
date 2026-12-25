package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.NavBarHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavBarHelper$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ NavBarHelper f$0;
    public /* synthetic */ NavBarHelper.NavbarTaskbarStateUpdater f$1;
    public /* synthetic */ Boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarHelper navBarHelper = this.f$0;
        this.f$1.updateRotationWatcherState(navBarHelper.mRotationWatcherRotation, this.f$2);
    }
}
