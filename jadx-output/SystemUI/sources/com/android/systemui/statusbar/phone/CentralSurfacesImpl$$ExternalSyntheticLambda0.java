package com.android.systemui.statusbar.phone;

import android.os.Trace;
import android.util.ArraySet;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.FoldStateListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.startingsurface.StartingSurface;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda0 implements FoldStateListener.OnFoldStateChangeListener, Bubbles.BubbleExpandListener, StartingSurface.SysuiProxy, NotificationShadeWindowController.OtherwisedCollapsedListener {
    public /* synthetic */ Object f$0;

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleExpandListener
    public void onBubbleExpandChanged(boolean z, String str) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.f$0;
        Executor mainExecutor = centralSurfacesImpl.mContext.getMainExecutor();
        CentralSurfacesImpl$$ExternalSyntheticLambda28 centralSurfacesImpl$$ExternalSyntheticLambda28 = new CentralSurfacesImpl$$ExternalSyntheticLambda28(1);
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$0 = centralSurfacesImpl;
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$1 = z;
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$2 = str;
        VarHandle.storeStoreFence();
        mainExecutor.execute(centralSurfacesImpl$$ExternalSyntheticLambda28);
    }

    @Override // com.android.systemui.statusbar.phone.FoldStateListener.OnFoldStateChangeListener
    public void onFoldStateChanged(boolean z) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.f$0;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        Trace.beginSection("CentralSurfaces#onFoldedStateChanged");
        ShadeController shadeController = centralSurfacesImpl.mShadeController;
        boolean zIsShadeFullyOpen = shadeController.isShadeFullyOpen();
        boolean zIsExpandingOrCollapsing = shadeController.isExpandingOrCollapsing();
        if (zIsShadeFullyOpen && !z && centralSurfacesImpl.mState == 0) {
            centralSurfacesImpl.mStatusBarStateController.setLeaveOpenOnKeyguardHide(true);
        }
        if (centralSurfacesImpl.mState != 0 && (zIsShadeFullyOpen || zIsExpandingOrCollapsing)) {
            centralSurfacesImpl.mCloseQsBeforeScreenOff = true;
        }
        Trace.endSection();
    }

    @Override // com.android.wm.shell.startingsurface.StartingSurface.SysuiProxy
    public void requestTopUi(boolean z, String str) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.f$0;
        DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
        CentralSurfacesImpl$$ExternalSyntheticLambda28 centralSurfacesImpl$$ExternalSyntheticLambda28 = new CentralSurfacesImpl$$ExternalSyntheticLambda28(0);
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$0 = centralSurfacesImpl;
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$1 = z;
        centralSurfacesImpl$$ExternalSyntheticLambda28.f$2 = str;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda28);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController.OtherwisedCollapsedListener
    public void setWouldOtherwiseCollapse(boolean z) {
        ArraySet arraySet = ((CentralSurfacesImpl.AnonymousClass5.Callback) this.f$0).this$1.mOverlays;
        CentralSurfacesImpl$5$Callback$$ExternalSyntheticLambda2 centralSurfacesImpl$5$Callback$$ExternalSyntheticLambda2 = new CentralSurfacesImpl$5$Callback$$ExternalSyntheticLambda2();
        centralSurfacesImpl$5$Callback$$ExternalSyntheticLambda2.f$0 = z;
        VarHandle.storeStoreFence();
        arraySet.forEach(centralSurfacesImpl$5$Callback$$ExternalSyntheticLambda2);
    }
}
