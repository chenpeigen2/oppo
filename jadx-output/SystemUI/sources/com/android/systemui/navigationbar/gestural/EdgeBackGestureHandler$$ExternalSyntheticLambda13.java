package com.android.systemui.navigationbar.gestural;

import com.android.internal.policy.GestureNavigationSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GestureNavigationSettingsObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GestureNavigationSettingsObserver gestureNavigationSettingsObserver = this.f$0;
        switch (i) {
            case 0:
                gestureNavigationSettingsObserver.unregister();
                break;
            default:
                gestureNavigationSettingsObserver.register();
                break;
        }
    }
}
