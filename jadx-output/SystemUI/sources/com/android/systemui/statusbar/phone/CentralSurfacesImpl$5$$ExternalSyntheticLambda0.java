package com.android.systemui.statusbar.phone;

import android.view.ViewGroup;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.OverlayPlugin;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CentralSurfacesImpl$5$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl.AnonymousClass5 f$0;
    public /* synthetic */ OverlayPlugin f$1;

    public /* synthetic */ CentralSurfacesImpl$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CentralSurfacesImpl.AnonymousClass5 anonymousClass5 = this.f$0;
                OverlayPlugin overlayPlugin = this.f$1;
                CentralSurfacesImpl centralSurfacesImpl = anonymousClass5.this$0;
                ViewGroup windowRootView = centralSurfacesImpl.mNotificationShadeWindowController.getWindowRootView();
                NavigationBarView navigationBarView = centralSurfacesImpl.getNavigationBarView();
                CentralSurfacesImpl.AnonymousClass5.Callback callback = new CentralSurfacesImpl.AnonymousClass5.Callback();
                callback.this$1 = anonymousClass5;
                callback.mPlugin = overlayPlugin;
                VarHandle.storeStoreFence();
                overlayPlugin.setup(windowRootView, navigationBarView, callback, centralSurfacesImpl.mDozeParameters);
                break;
            default:
                CentralSurfacesImpl.AnonymousClass5 anonymousClass52 = this.f$0;
                anonymousClass52.mOverlays.remove(this.f$1);
                ((NotificationShadeWindowControllerImpl) anonymousClass52.this$0.mNotificationShadeWindowController).setForcePluginOpen(anonymousClass52, anonymousClass52.mOverlays.size() != 0);
                break;
        }
    }
}
