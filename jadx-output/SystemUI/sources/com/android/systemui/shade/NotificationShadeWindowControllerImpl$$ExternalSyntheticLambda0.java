package com.android.systemui.shade;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.WindowManagerGlobal;
import com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WindowManagerGlobal.getWindowManagerService().onNotificationShadeExpanded(this.f$0, this.f$1.booleanValue());
        } catch (RemoteException e) {
            Log.e(OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, "Failed to call onNotificationShadeExpanded", e);
        }
    }
}
