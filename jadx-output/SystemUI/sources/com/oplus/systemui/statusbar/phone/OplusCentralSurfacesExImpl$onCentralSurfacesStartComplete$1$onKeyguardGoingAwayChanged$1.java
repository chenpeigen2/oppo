package com.oplus.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.CentralSurfaces;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1 implements Runnable {
    public /* synthetic */ CentralSurfaces $centralSurfaces;

    @Override // java.lang.Runnable
    public final void run() {
        this.$centralSurfaces.updateScrimController();
    }
}
