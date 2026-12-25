package com.android.systemui.back.domain.interactor;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.OnBackInvokedCallback;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.OplusCentralSurfacesEx;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BackActionInteractor implements CoreStartable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BackActionInteractor";
    private final OnBackInvokedCallback callback;
    private final Context context;
    public boolean isCallbackRegistered;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final QuickSettingsController qsController;
    private final CoroutineScope scope;
    private final Lazy separateNotificationAndQSEx;
    private final ShadeBackActionInteractor shadeBackActionInteractor;
    private final ShadeController shadeController;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final StatusBarStateController statusBarStateController;
    private final SysUIViewDialogInteractor viewDialogInteractor;
    private final WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.back.domain.interactor.BackActionInteractor$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.back.domain.interactor.BackActionInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C00811 implements FlowCollector {
            public /* synthetic */ BackActionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                BackActionInteractor backActionInteractor = this.this$0;
                if (zBooleanValue) {
                    BackActionInteractor.access$registerBackCallback(backActionInteractor);
                } else {
                    BackActionInteractor.access$unregisterBackCallback(backActionInteractor);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BackActionInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsLockscreenOrNotiOrQSVisibleAndInteractive = BackActionInteractor.this.windowRootViewVisibilityInteractor.isLockscreenOrNotiOrQSVisibleAndInteractive();
                BackActionInteractor backActionInteractor = BackActionInteractor.this;
                C00811 c00811 = new C00811();
                c00811.this$0 = backActionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsLockscreenOrNotiOrQSVisibleAndInteractive.collect(c00811, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public BackActionInteractor(CoroutineScope coroutineScope, StatusBarStateController statusBarStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, ShadeBackActionInteractor shadeBackActionInteractor, QuickSettingsController quickSettingsController, Lazy lazy, SysUIViewDialogInteractor sysUIViewDialogInteractor, Context context) {
        this.scope = coroutineScope;
        this.statusBarStateController = statusBarStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.shadeController = shadeController;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.windowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.shadeBackActionInteractor = shadeBackActionInteractor;
        this.qsController = quickSettingsController;
        this.separateNotificationAndQSEx = lazy;
        this.viewDialogInteractor = sysUIViewDialogInteractor;
        this.context = context;
        BackActionInteractor$callback$2 backActionInteractor$callback$2 = new BackActionInteractor$callback$2();
        backActionInteractor$callback$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = backActionInteractor$callback$2;
    }

    public static final void access$registerBackCallback(BackActionInteractor backActionInteractor) {
        WindowOnBackInvokedDispatcher onBackInvokedDispatcher;
        if (backActionInteractor.isCallbackRegistered || (onBackInvokedDispatcher = backActionInteractor.getOnBackInvokedDispatcher()) == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("registerBackCallback ", backActionInteractor.context.getApplicationInfo().isOnBackInvokedCallbackEnabled()), null, 8);
        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, backActionInteractor.callback);
        backActionInteractor.isCallbackRegistered = true;
    }

    public static final void access$unregisterBackCallback(BackActionInteractor backActionInteractor) {
        WindowOnBackInvokedDispatcher onBackInvokedDispatcher;
        if (backActionInteractor.isCallbackRegistered && (onBackInvokedDispatcher = backActionInteractor.getOnBackInvokedDispatcher()) != null) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "unregisterBackCallback", null, 8);
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(backActionInteractor.callback);
            backActionInteractor.isCallbackRegistered = false;
        }
    }

    private final WindowOnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        ViewRootImpl viewRootImpl;
        ViewGroup windowRootView = this.notificationShadeWindowController.getWindowRootView();
        if (windowRootView == null || (viewRootImpl = windowRootView.getViewRootImpl()) == null) {
            return null;
        }
        return viewRootImpl.getOnBackInvokedDispatcher();
    }

    public final boolean onBackRequested() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: start");
        }
        if (this.statusBarKeyguardViewManager.mPrimaryBouncerInteractor.isFullyShowing()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: keyguard statusBar can handle back pressed");
            }
            this.statusBarKeyguardViewManager.onBackPressed();
            return true;
        }
        if (this.qsController.isCustomizing()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: hide CouiPopup");
            }
            this.qsController.closeQsCustomizer();
            return true;
        }
        if (GlobalUtils.hasDialogShowing()) {
            this.viewDialogInteractor.onBackAction();
            return true;
        }
        if (!((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS() || !((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).onBackPressed()) {
            if (this.qsController.getExpanded()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: qs is expanded");
                }
                this.shadeBackActionInteractor.animateCollapseQs(false);
                return true;
            }
            OplusCentralSurfacesEx oplusCentralSurfacesEx = (OplusCentralSurfacesEx) DependencyEx.sDependency.getDependency(OplusCentralSurfacesEx.class);
            if (oplusCentralSurfacesEx != null && oplusCentralSurfacesEx.getIsPanelShowing()) {
                oplusCentralSurfacesEx.dismissSettingsPanel("back pressed");
                return true;
            }
            if (this.statusBarStateController.getState() == 1 || this.statusBarStateController.getState() == 2 || this.statusBarKeyguardViewManager.mBouncerShowingOverDream) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: end. return false");
                }
                return false;
            }
            if (this.shadeBackActionInteractor.canBeCollapsed$1()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "BackActionInteractor-->onBackPressed: shadeSurface can be collapsed");
                }
                this.shadeBackActionInteractor.onBackPressed();
                this.shadeController.animateCollapseShade(0);
            }
            if (((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()) {
                ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).collapseQSPanel(true, false, false);
            }
        }
        return true;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
