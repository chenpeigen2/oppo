package com.oplus.systemui.shade;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.ChoreographerAddon;
import android.view.IChoreographerExt;
import android.view.IViewRootImplExt;
import android.view.IViewRootImplWrapper;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewRootImplAddon;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.OplusNotificationShadeWindowViewEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.phone.OplusCentralSurfacesEx;
import com.android.systemui.util.LargeScreenUtils;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplusos.keyguard.statistic.UnlockTimeStat;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationShadeWindowViewExImpl extends OplusNotificationShadeWindowViewEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationShadeWindowViewEx";
    public final AnonymousClass1 mGCTask;
    public boolean mIsFirstPendingGcOnBoot;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowViewExImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusNotificationShadeWindowViewExImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowViewExImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes8.dex */
        public final class C08951 implements MessageQueue.IdleHandler {
            public /* synthetic */ OplusNotificationShadeWindowViewExImpl this$0;

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                View notificationShadeWindowView = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().getNotificationShadeWindowView();
                NotificationShadeWindowView notificationShadeWindowView2 = notificationShadeWindowView instanceof NotificationShadeWindowView ? (NotificationShadeWindowView) notificationShadeWindowView : null;
                if (notificationShadeWindowView2 != null && !notificationShadeWindowView2.isShown()) {
                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                    OplusNotificationShadeWindowViewExImpl oplusNotificationShadeWindowViewExImpl = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                    anonymousClass1.this$0 = oplusNotificationShadeWindowViewExImpl;
                    VarHandle.storeStoreFence();
                    companion.runOnGcThread(anonymousClass1);
                    return false;
                }
                if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
                    return false;
                }
                AnonymousClass1 anonymousClass12 = this.this$0.mGCTask;
                if (anonymousClass12 == null) {
                    anonymousClass12 = null;
                }
                SystemUIThreadUtil.removeCallbacksInUiThread(anonymousClass12);
                AnonymousClass1 anonymousClass13 = this.this$0.mGCTask;
                SystemUIThreadUtil.runOnUiThreadDelay(anonymousClass13 != null ? anonymousClass13 : null, 5000L);
                if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    return false;
                }
                Log.d("SystemUi--Notification", "OplusNotificationShadeWindowViewEx-->Re-schedule GC-checking task for the future");
                return false;
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    MessageQueue queue = SystemUIThreadUtil.getMainHandler().getLooper().getQueue();
                    OplusNotificationShadeWindowViewExImpl oplusNotificationShadeWindowViewExImpl = this.this$0;
                    C08951 c08951 = new C08951();
                    c08951.this$0 = oplusNotificationShadeWindowViewExImpl;
                    VarHandle.storeStoreFence();
                    queue.addIdleHandler(c08951);
                    break;
                case 1:
                    boolean z = this.this$0.mIsFirstPendingGcOnBoot;
                    boolean z2 = Process.getPss(Process.myPid()) / 1048576 > 350;
                    if (z || z2) {
                        Runtime.getRuntime().gc();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "OplusNotificationShadeWindowViewEx-->GC after keyguard gone");
                        }
                        this.this$0.mIsFirstPendingGcOnBoot = false;
                        KeyguardThreadUtil.Companion.runOnGcThreadDelay(OplusNotificationShadeWindowViewExImpl$1$1$1$2.INSTANCE, 5000L);
                        break;
                    }
                    break;
                default:
                    FingerPrintTimeStat.Companion.getInstance(this.this$0.getContext()).recordFinishedTime();
                    UnlockTimeStat companion = UnlockTimeStat.Companion.getInstance(this.this$0.getContext());
                    if (companion != null) {
                        companion.recordFinishedTime(this.this$0.getContext());
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowViewExImpl$onWindowVisibilityChanged$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "applyVisibility_hide");
        }
    }

    public OplusNotificationShadeWindowViewExImpl(Context context) {
        super(context);
        this.mIsFirstPendingGcOnBoot = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGCTask = anonymousClass1;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public final boolean disableMargins() {
        return ((Boolean) ((OplusSeparateNotificationAndQSState) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSState.class)).getEnableSeparateNotificationAndQS().getValue()).booleanValue() || LargeScreenUtils.shouldUseSplitNotificationShade(getContext().getResources()) || DeviceUtil.shouldUseLargeFoldConfig(getContext().getResources());
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public final boolean isKeyguardBouncerContainerVisible() {
        NotificationShadeWindowView view = getView();
        View viewFindViewById = view != null ? view.findViewById(R.id.keyguard_bouncer_container) : null;
        return viewFindViewById != null && viewFindViewById.getVisibility() == 0;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public void onCloseSystemDialogs(String str) {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class);
        if (oplusSeparateNotificationAndQSEx != null && oplusSeparateNotificationAndQSEx.enableSeparateNotificationAndQS() && (keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)) != null) {
            oplusSeparateNotificationAndQSEx.collapseQSPanel(!keyguardUpdateMonitor.mKeyguardShowing, false, false);
        }
        OplusCentralSurfacesEx oplusCentralSurfacesEx = (OplusCentralSurfacesEx) DependencyEx.sDependency.getDependency(OplusCentralSurfacesEx.class);
        if (oplusCentralSurfacesEx != null) {
            oplusCentralSurfacesEx.collapseShadePanel();
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public void onVisibilityChanged(View view, int i) {
        if (view == getView()) {
            setWindowViewStartVisibleTime(i == 0 ? System.currentTimeMillis() : Long.MAX_VALUE);
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public void onWindowVisibilityChanged(int i, NotificationShadeWindowView notificationShadeWindowView) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onWindowVisibilityChanged to ", "OplusNotificationShadeWindowViewEx-->", "SystemUi--Keyguard");
        }
        if (i == 0) {
            KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "applyVisibility_show");
            return;
        }
        notificationShadeWindowView.postOnAnimation(AnonymousClass2.INSTANCE);
        FingerPrintTimeStat.Companion.getInstance(getContext()).getClass();
        FingerPrintTimeStat.onKeyguardViewInvisibleTime = SystemClock.elapsedRealtime();
        Handler handler = new Handler(Looper.getMainLooper());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public void setEnableTraversalLast(boolean z) {
        IChoreographerExt choreographerExt = ChoreographerAddon.getChoreographerExt(Choreographer.getInstance());
        if (choreographerExt != null) {
            choreographerExt.setEnableTraversalLast(z);
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setEnableTraversalLast enable=", z), null, 8);
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public void setWindowIsNeedDrawLast(View view, boolean z) {
        IViewRootImplExt extImpl;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl != null) {
            IViewRootImplWrapper iViewRootImplWrapperOplusWrapper = ViewRootImplAddon.oplusWrapper(viewRootImpl);
            if (iViewRootImplWrapperOplusWrapper != null && (extImpl = iViewRootImplWrapperOplusWrapper.getExtImpl()) != null) {
                extImpl.setIsNeedDrawLast(z);
            }
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setWindowIsNeedDrawLast isNeed=", z), null, 8);
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowViewEx
    public final void timeoutNeedPauseBlur() {
        ((PlatformBlurManager) DependencyEx.sDependency.getDependency(PlatformBlurManager.class)).handleTimeoutPauseBlur(true);
    }
}
