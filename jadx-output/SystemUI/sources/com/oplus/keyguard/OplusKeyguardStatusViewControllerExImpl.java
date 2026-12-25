package com.oplus.keyguard;

import android.content.Context;
import com.android.keyguard.OplusKeyguardStatusViewControllerEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardStatusViewControllerExImpl extends OplusKeyguardStatusViewControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardStatusViewControllerEx";
    private final Lazy centralSurfaces;
    private final Lazy keyguardStyleClockController;
    private Context mContext;
    private final OplusKeyguardWatcher.Observer mOplusKeyguardObserver;
    private WeakReference<NotificationPanelViewController> panelViewController;
    private final int[] tmpLocations;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardStatusViewControllerExImpl(Lazy lazy, Lazy lazy2) {
        this.centralSurfaces = lazy;
        this.keyguardStyleClockController = lazy2;
        OplusKeyguardStatusViewControllerExImpl$mOplusKeyguardObserver$1 oplusKeyguardStatusViewControllerExImpl$mOplusKeyguardObserver$1 = new OplusKeyguardStatusViewControllerExImpl$mOplusKeyguardObserver$1();
        oplusKeyguardStatusViewControllerExImpl$mOplusKeyguardObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOplusKeyguardObserver = oplusKeyguardStatusViewControllerExImpl$mOplusKeyguardObserver$1;
        this.tmpLocations = new int[2];
    }

    @Override // com.android.keyguard.OplusKeyguardStatusViewControllerEx
    public void setupPanelViewController(NotificationPanelViewController notificationPanelViewController) {
        WeakReference<NotificationPanelViewController> weakReference = this.panelViewController;
        if ((weakReference != null ? weakReference.get() : null) != notificationPanelViewController) {
            this.panelViewController = new WeakReference<>(notificationPanelViewController);
        }
    }
}
