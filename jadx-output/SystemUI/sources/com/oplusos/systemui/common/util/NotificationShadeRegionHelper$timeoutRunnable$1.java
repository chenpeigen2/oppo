package com.oplusos.systemui.common.util;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShadeRegionHelper$timeoutRunnable$1 implements Runnable {
    public static final NotificationShadeRegionHelper$timeoutRunnable$1 INSTANCE = new NotificationShadeRegionHelper$timeoutRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        WeakReference weakReference = NotificationShadeRegionHelper.currentView;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        NotificationShadeRegionHelper.setTouchExclusionRegion(false, view, "setTouchExclusionRegion timeout");
    }
}
