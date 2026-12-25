package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda25 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((ShadeController) obj).makeExpandedInvisible();
                break;
            default:
                CentralSurfacesImpl.AnonymousClass5.Callback callback = (CentralSurfacesImpl.AnonymousClass5.Callback) obj;
                CentralSurfacesImpl.AnonymousClass5 anonymousClass5 = callback.this$1;
                CentralSurfacesImpl centralSurfacesImpl = anonymousClass5.this$0;
                NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
                CentralSurfacesImpl$$ExternalSyntheticLambda0 centralSurfacesImpl$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$$ExternalSyntheticLambda0();
                centralSurfacesImpl$$ExternalSyntheticLambda0.f$0 = callback;
                VarHandle.storeStoreFence();
                notificationShadeWindowController.setStateListener(centralSurfacesImpl$$ExternalSyntheticLambda0);
                ((NotificationShadeWindowControllerImpl) centralSurfacesImpl.mNotificationShadeWindowController).setForcePluginOpen(callback, anonymousClass5.mOverlays.size() != 0);
                break;
        }
    }
}
