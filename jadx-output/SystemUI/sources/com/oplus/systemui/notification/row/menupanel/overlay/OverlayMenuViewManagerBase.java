package com.oplus.systemui.notification.row.menupanel.overlay;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.OneShotPreDrawListener;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.motion.BlurUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OverlayMenuViewManagerBase implements OverlayMenuViewManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OverlayMenuViewManagerBase";
    private OverlayMenuShowRequest activeRequest;
    private final Lazy anchorHelper$delegate;
    private final Lazy blurUtils$delegate;
    private View clonedView;
    private final ConfigurationController configurationController;
    private final OverlayMenuViewManagerBase$configurationListener$1 configurationListener;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private OverlayMenuPlacementAdapter currentAdapter;
    private OverlayMenuPanelView currentPanel;
    public boolean itemClickConsumed;
    private View originView;
    private Function0 pendingDismissEnd;
    private OverlayMenuViewPhase phase = OverlayMenuViewPhase.IDLE;
    private final OverlayMenuPopupPresenter popupPresenter;
    public boolean scrollLocked;
    public int showGeneration;
    private Job showJob;
    public boolean suppressPopupDismissCallback;
    public boolean watchingConfig;
    private final Lazy windowManager$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase$cloneThenAttach$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OverlayMenuViewManagerBase.this.cloneThenAttach(null, null, 0, this);
        }
    }

    public static WindowManager $r8$lambda$2h6ZaYvXgpHQxh4IG_806Pa5ZWI(OverlayMenuViewManagerBase overlayMenuViewManagerBase) {
        return (WindowManager) overlayMenuViewManagerBase.context.getSystemService("window");
    }

    /* renamed from: $r8$lambda$9s2FnOtnMCsDeQ-WYt3rEIkb3yk, reason: not valid java name */
    public static Unit m10337$r8$lambda$9s2FnOtnMCsDeQWYt3rEIkb3yk(OverlayMenuViewManagerBase overlayMenuViewManagerBase, Job job) {
        if (overlayMenuViewManagerBase.showJob == job) {
            overlayMenuViewManagerBase.showJob = null;
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lNedAYOVQhLLRFFMXtdt9wVrB6Y(OverlayMenuViewManagerBase overlayMenuViewManagerBase, OverlayMenuPanelView overlayMenuPanelView, Rect rect, int i) {
        if (i == overlayMenuViewManagerBase.showGeneration && overlayMenuViewManagerBase.getPhase() == OverlayMenuViewPhase.SHOWING) {
            overlayMenuViewManagerBase.popupPresenter.show(rect, overlayMenuPanelView, overlayMenuViewManagerBase.popupAboveThresholdHeight(overlayMenuPanelView), overlayMenuViewManagerBase.getAnchorHelper());
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$zObhaG_GK7aDoDqXnOkXlWFin6M(OverlayMenuViewManagerBase overlayMenuViewManagerBase, OverlayMenuPanelView overlayMenuPanelView, View view) {
        if (overlayMenuViewManagerBase.currentPanel == overlayMenuPanelView && overlayMenuViewManagerBase.getPhase() == OverlayMenuViewPhase.DISMISSING) {
            overlayMenuViewManagerBase.currentPanel = null;
            overlayMenuViewManagerBase.originView = null;
            overlayMenuViewManagerBase.clonedView = null;
            overlayMenuViewManagerBase.currentAdapter = null;
            overlayMenuViewManagerBase.setPhase(OverlayMenuViewPhase.IDLE);
            overlayMenuViewManagerBase.removePanel(overlayMenuPanelView);
            overlayMenuViewManagerBase.onOverlayDismissAnimationEnd(view);
            overlayMenuViewManagerBase.onHidden(view);
            OverlayMenuShowRequest overlayMenuShowRequest = overlayMenuViewManagerBase.activeRequest;
            if (overlayMenuShowRequest != null) {
                overlayMenuViewManagerBase.activeRequest = null;
                overlayMenuShowRequest.getOnClosed().invoke();
            }
            Function0 function0 = overlayMenuViewManagerBase.pendingDismissEnd;
            overlayMenuViewManagerBase.pendingDismissEnd = null;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (overlayMenuPanelView.getParent() != null) {
            overlayMenuViewManagerBase.removePanel(overlayMenuPanelView);
        }
        return Unit.INSTANCE;
    }

    public OverlayMenuViewManagerBase(Context context, ConfigurationController configurationController) {
        this.context = context;
        this.configurationController = configurationController;
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda1 overlayMenuViewManagerBase$$ExternalSyntheticLambda1 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda1(0);
        overlayMenuViewManagerBase$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowManager$delegate = LazyKt__LazyJVMKt.lazy(overlayMenuViewManagerBase$$ExternalSyntheticLambda1);
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain()));
        this.popupPresenter = new OverlayMenuPopupPresenter(context);
        this.blurUtils$delegate = LazyKt__LazyJVMKt.lazy(new OverlayMenuViewManagerBase$$ExternalSyntheticLambda2());
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda1 overlayMenuViewManagerBase$$ExternalSyntheticLambda12 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda1(1);
        overlayMenuViewManagerBase$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.anchorHelper$delegate = LazyKt__LazyJVMKt.lazy(overlayMenuViewManagerBase$$ExternalSyntheticLambda12);
        OverlayMenuViewManagerBase$configurationListener$1 overlayMenuViewManagerBase$configurationListener$1 = new OverlayMenuViewManagerBase$configurationListener$1();
        overlayMenuViewManagerBase$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = overlayMenuViewManagerBase$configurationListener$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$cloneAndAttach(com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase r7, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuShowRequest r8, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase.access$cloneAndAttach(com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuShowRequest, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$onPanelDetached(OverlayMenuViewManagerBase overlayMenuViewManagerBase, OverlayMenuPanelView overlayMenuPanelView, int i) {
        if (overlayMenuPanelView == overlayMenuViewManagerBase.currentPanel && i == overlayMenuViewManagerBase.showGeneration) {
            int iOrdinal = overlayMenuViewManagerBase.getPhase().ordinal();
            if (iOrdinal == 2) {
                overlayMenuViewManagerBase.requestSessionHide(OverlayMenuShowRequest.CAUSE_PANEL_DETACH, false);
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                overlayMenuViewManagerBase.finishDismissImmediate();
            }
        }
    }

    private final OverlayMenuAnchorHelper getAnchorHelper() {
        return (OverlayMenuAnchorHelper) this.anchorHelper$delegate.getValue();
    }

    private final BlurUtils getBlurUtils() {
        return (BlurUtils) this.blurUtils$delegate.getValue();
    }

    @SuppressLint({"WrongConstant"})
    private final WindowManager.LayoutParams getLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2020;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 8388659;
        layoutParams.flags = 134283560;
        layoutParams.privateFlags = 16;
        layoutParams.format = -3;
        layoutParams.setTitle(windowTitle());
        return layoutParams;
    }

    public void applyScrollLock(boolean z) {
    }

    public final void attachPanelAfterCreate(OverlayMenuShowRequest overlayMenuShowRequest, OverlayMenuPlacementAdapter overlayMenuPlacementAdapter, View view, Rect rect, int i, OverlayMenuPanelView overlayMenuPanelView) {
        overlayMenuPanelView.addView(view);
        this.itemClickConsumed = false;
        this.suppressPopupDismissCallback = false;
        OverlayMenuPopupPresenter overlayMenuPopupPresenter = this.popupPresenter;
        List<PopupListItem> items = overlayMenuShowRequest.getItems();
        OverlayMenuAnchorHelper anchorHelper = getAnchorHelper();
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda4 overlayMenuViewManagerBase$$ExternalSyntheticLambda4 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda4(2);
        overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$0 = this;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$1 = overlayMenuShowRequest;
        VarHandle.storeStoreFence();
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda0 overlayMenuViewManagerBase$$ExternalSyntheticLambda0 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda0(1);
        overlayMenuViewManagerBase$$ExternalSyntheticLambda0.f$0 = this;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda0.f$1 = overlayMenuShowRequest;
        VarHandle.storeStoreFence();
        overlayMenuPopupPresenter.prepare(overlayMenuPanelView, rect, items, anchorHelper, overlayMenuViewManagerBase$$ExternalSyntheticLambda4, overlayMenuViewManagerBase$$ExternalSyntheticLambda0);
        if (i != this.showGeneration || !((Boolean) overlayMenuShowRequest.getCanAttach().invoke()).booleanValue()) {
            OverlayMenuShowRequest overlayMenuShowRequest2 = this.activeRequest;
            if (overlayMenuShowRequest2 == null) {
                return;
            }
            this.activeRequest = null;
            overlayMenuShowRequest2.getOnAbandoned().invoke();
            return;
        }
        getWindowManager().addView(overlayMenuPanelView, getLayoutParams());
        if (i != this.showGeneration) {
            removePanel(overlayMenuPanelView);
            return;
        }
        this.currentPanel = overlayMenuPanelView;
        this.originView = overlayMenuShowRequest.getOriginView();
        this.clonedView = view;
        this.currentAdapter = overlayMenuPlacementAdapter;
        OverlayMenuViewPhase overlayMenuViewPhase = OverlayMenuViewPhase.SHOWING;
        setPhase(overlayMenuViewPhase);
        if (i != this.showGeneration) {
            if (getPhase() == overlayMenuViewPhase) {
                finishDismissImmediate();
                return;
            }
            return;
        }
        OverlayMenuViewManagerBase$bindPanelInteraction$1 overlayMenuViewManagerBase$bindPanelInteraction$1 = new OverlayMenuViewManagerBase$bindPanelInteraction$1();
        overlayMenuViewManagerBase$bindPanelInteraction$1.$request = overlayMenuShowRequest;
        overlayMenuViewManagerBase$bindPanelInteraction$1.this$0 = this;
        VarHandle.storeStoreFence();
        overlayMenuPanelView.setOnClickListener(overlayMenuViewManagerBase$bindPanelInteraction$1);
        if (!overlayMenuPanelView.isAttachedToWindow()) {
            OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1 overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1 = new OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1();
            overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1.$this_doOnAttach = overlayMenuPanelView;
            overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1.$panel$inlined = overlayMenuPanelView;
            overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1.this$0 = this;
            overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1.$request$inlined = overlayMenuShowRequest;
            overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1.$generation$inlined = i;
            VarHandle.storeStoreFence();
            overlayMenuPanelView.addOnAttachStateChangeListener(overlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1);
        } else if (overlayMenuPanelView.isAttachedToWindow()) {
            overlayMenuPanelView.addOnAttachStateChangeListener(new OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1(overlayMenuPanelView, this, overlayMenuPanelView, overlayMenuShowRequest, i));
        } else {
            access$onPanelDetached(this, overlayMenuPanelView, i);
        }
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda9 overlayMenuViewManagerBase$$ExternalSyntheticLambda9 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda9();
        overlayMenuViewManagerBase$$ExternalSyntheticLambda9.f$0 = this;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda9.f$1 = overlayMenuPanelView;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda9.f$2 = rect;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda9.f$3 = i;
        VarHandle.storeStoreFence();
        runWhenPanelReady(overlayMenuPanelView, overlayMenuViewManagerBase$$ExternalSyntheticLambda9);
        int iPanelBackgroundColor = overlayMenuPlacementAdapter.panelBackgroundColor(overlayMenuShowRequest.getOriginView());
        BlurUtils blurUtils = getBlurUtils();
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda10 overlayMenuViewManagerBase$$ExternalSyntheticLambda10 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda10();
        overlayMenuViewManagerBase$$ExternalSyntheticLambda10.f$0 = this;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda10.f$1 = overlayMenuShowRequest;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda10.f$2 = i;
        VarHandle.storeStoreFence();
        overlayMenuPanelView.showOverlay(iPanelBackgroundColor, blurUtils, overlayMenuViewManagerBase$$ExternalSyntheticLambda10);
        if (overlayMenuPlacementAdapter.lockNsslScrolling()) {
            applyScrollLock(true);
            this.scrollLocked = true;
        }
        if (!this.watchingConfig) {
            this.configurationController.addCallback(this.configurationListener);
            this.watchingConfig = true;
        }
        onShown(overlayMenuShowRequest.getOriginView(), overlayMenuPlacementAdapter.getPlacement(), overlayMenuShowRequest.getHapticFeedbackOnShown());
        overlayMenuShowRequest.getOnShown().invoke();
    }

    public ViewBlurProxy blurProxyFor(View view) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cloneThenAttach(com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuShowRequest r13, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter r14, int r15, kotlin.coroutines.jvm.internal.ContinuationImpl r16) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase.cloneThenAttach(com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuShowRequest, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public OverlayMenuAnchorHelper createAnchorHelper() {
        return new OverlayMenuAnchorHelper(this.context, true);
    }

    public abstract ViewGroup createPanel();

    public final void finishDismissImmediate() {
        if (this.watchingConfig) {
            this.configurationController.removeCallback(this.configurationListener);
            this.watchingConfig = false;
        }
        OverlayMenuPanelView overlayMenuPanelView = this.currentPanel;
        View view = this.originView;
        this.suppressPopupDismissCallback = true;
        this.popupPresenter.dismiss(false);
        if (this.scrollLocked) {
            applyScrollLock(false);
            this.scrollLocked = false;
        }
        this.currentPanel = null;
        this.originView = null;
        this.clonedView = null;
        this.currentAdapter = null;
        setPhase(OverlayMenuViewPhase.IDLE);
        if (overlayMenuPanelView != null) {
            removePanel(overlayMenuPanelView);
        }
        onOverlayDismissAnimationEnd(view);
        onHidden(view);
        OverlayMenuShowRequest overlayMenuShowRequest = this.activeRequest;
        if (overlayMenuShowRequest != null) {
            this.activeRequest = null;
            overlayMenuShowRequest.getOnClosed().invoke();
        }
        Function0 function0 = this.pendingDismissEnd;
        this.pendingDismissEnd = null;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManager
    public OverlayMenuViewPhase getPhase() {
        return this.phase;
    }

    public final WindowManager getWindowManager() {
        return (WindowManager) this.windowManager$delegate.getValue();
    }

    public final void handleShowFailure(Throwable th, OverlayMenuPanelView overlayMenuPanelView) throws Throwable {
        if (overlayMenuPanelView != null && overlayMenuPanelView == this.currentPanel && getPhase() != OverlayMenuViewPhase.SHOWING) {
            removePanel(overlayMenuPanelView);
        } else if (overlayMenuPanelView != null && overlayMenuPanelView != this.currentPanel && overlayMenuPanelView.getParent() != null) {
            removePanel(overlayMenuPanelView);
        }
        if (getPhase() == OverlayMenuViewPhase.CLONING) {
            setPhase(OverlayMenuViewPhase.IDLE);
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        if (!(th instanceof OverlayMenuCloneAbortedException)) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, TAG, windowTitle() + " show failed", th);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuViewManagerBase-->".concat(windowTitle() + " show aborted: " + th.getMessage()));
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManager
    public void hide(boolean z, Function0 function0) {
        this.showGeneration++;
        Job job = this.showJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.showJob = null;
        int iOrdinal = getPhase().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (getPhase() == OverlayMenuViewPhase.CLONING) {
                setPhase(OverlayMenuViewPhase.IDLE);
                OverlayMenuShowRequest overlayMenuShowRequest = this.activeRequest;
                if (overlayMenuShowRequest != null) {
                    this.activeRequest = null;
                    overlayMenuShowRequest.getOnAbandoned().invoke();
                }
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        int iPanelBackgroundColor = 0;
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            if (!z) {
                finishDismissImmediate();
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            if (function0 == null) {
                return;
            }
            Function0 function02 = this.pendingDismissEnd;
            OverlayMenuViewManagerBase$$ExternalSyntheticLambda0 overlayMenuViewManagerBase$$ExternalSyntheticLambda0 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda0(iPanelBackgroundColor);
            overlayMenuViewManagerBase$$ExternalSyntheticLambda0.f$0 = function02;
            overlayMenuViewManagerBase$$ExternalSyntheticLambda0.f$1 = function0;
            VarHandle.storeStoreFence();
            this.pendingDismissEnd = overlayMenuViewManagerBase$$ExternalSyntheticLambda0;
            return;
        }
        if (function0 != null) {
            Function0 function03 = this.pendingDismissEnd;
            OverlayMenuViewManagerBase$$ExternalSyntheticLambda0 overlayMenuViewManagerBase$$ExternalSyntheticLambda02 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda0(iPanelBackgroundColor);
            overlayMenuViewManagerBase$$ExternalSyntheticLambda02.f$0 = function03;
            overlayMenuViewManagerBase$$ExternalSyntheticLambda02.f$1 = function0;
            VarHandle.storeStoreFence();
            this.pendingDismissEnd = overlayMenuViewManagerBase$$ExternalSyntheticLambda02;
        }
        if (!z) {
            finishDismissImmediate();
            return;
        }
        if (this.watchingConfig) {
            this.configurationController.removeCallback(this.configurationListener);
            this.watchingConfig = false;
        }
        setPhase(OverlayMenuViewPhase.DISMISSING);
        OverlayMenuPanelView overlayMenuPanelView = this.currentPanel;
        View view = this.originView;
        View view2 = this.clonedView;
        OverlayMenuPlacementAdapter overlayMenuPlacementAdapter = this.currentAdapter;
        if (this.scrollLocked) {
            applyScrollLock(false);
            this.scrollLocked = false;
        }
        if (view != null && view2 != null && overlayMenuPlacementAdapter != null) {
            OverlayMenuViewManagerBase$$ExternalSyntheticLambda4 overlayMenuViewManagerBase$$ExternalSyntheticLambda4 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda4(iPanelBackgroundColor);
            overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$0 = overlayMenuPlacementAdapter;
            overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$1 = view2;
            VarHandle.storeStoreFence();
            resolveDismissTarget(view, overlayMenuViewManagerBase$$ExternalSyntheticLambda4);
        }
        this.suppressPopupDismissCallback = true;
        this.popupPresenter.dismiss(true);
        if (overlayMenuPanelView == null) {
            this.currentPanel = null;
            this.originView = null;
            this.clonedView = null;
            this.currentAdapter = null;
            setPhase(OverlayMenuViewPhase.IDLE);
            onHidden(view);
            OverlayMenuShowRequest overlayMenuShowRequest2 = this.activeRequest;
            if (overlayMenuShowRequest2 != null) {
                this.activeRequest = null;
                overlayMenuShowRequest2.getOnClosed().invoke();
            }
            Function0 function04 = this.pendingDismissEnd;
            this.pendingDismissEnd = null;
            if (function04 != null) {
                function04.invoke();
                return;
            }
            return;
        }
        if (overlayMenuPlacementAdapter != null) {
            if (view != null) {
                view2 = view;
            } else if (view2 == null) {
                view2 = overlayMenuPanelView;
            }
            iPanelBackgroundColor = overlayMenuPlacementAdapter.panelBackgroundColor(view2);
        }
        int i = iPanelBackgroundColor;
        long jDismissPanelDurationMs = overlayMenuPlacementAdapter != null ? overlayMenuPlacementAdapter.dismissPanelDurationMs() : 250L;
        onOverlayDismissAnimationStart(view);
        BlurUtils blurUtils = getBlurUtils();
        OverlayMenuViewManagerBase$$ExternalSyntheticLambda6 overlayMenuViewManagerBase$$ExternalSyntheticLambda6 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda6();
        overlayMenuViewManagerBase$$ExternalSyntheticLambda6.f$0 = this;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda6.f$1 = overlayMenuPanelView;
        overlayMenuViewManagerBase$$ExternalSyntheticLambda6.f$2 = view;
        VarHandle.storeStoreFence();
        overlayMenuPanelView.dismissOverlay(i, blurUtils, jDismissPanelDurationMs, overlayMenuViewManagerBase$$ExternalSyntheticLambda6);
    }

    public void onHidden(View view) {
    }

    public void onOverlayDismissAnimationEnd(View view) {
    }

    public void onOverlayDismissAnimationStart(View view) {
    }

    public void onOverlayResourcesChanged(Configuration configuration) {
    }

    public void onOverlayShowAnimationEnd(View view) {
    }

    public void onShown(View view, OverlayMenuPlacement overlayMenuPlacement, boolean z) {
    }

    public abstract OverlayMenuPlacementAdapter placementAdapter(OverlayMenuPlacement overlayMenuPlacement);

    public int popupAboveThresholdHeight(ViewGroup viewGroup) {
        return viewGroup.getHeight();
    }

    public final void refreshOverlayResources(Configuration configuration) {
        onOverlayResourcesChanged(configuration);
        this.popupPresenter.onConfigChanged();
        getAnchorHelper().updateResources();
    }

    public final void removePanel(OverlayMenuPanelView overlayMenuPanelView) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuViewManagerBase-->".concat(windowTitle() + " removePanel"));
        }
        overlayMenuPanelView.cancelOverlayAnimation();
        if (overlayMenuPanelView.getParent() != null) {
            getWindowManager().removeViewImmediate(overlayMenuPanelView);
        }
        if (overlayMenuPanelView.getParent() != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, Bundler$$ExternalSyntheticOutline0.m(windowTitle(), " removeViewImmediate failed"), null, 8);
            getWindowManager().removeView(overlayMenuPanelView);
        }
    }

    public final void requestSessionHide(String str, boolean z) {
        OverlayMenuShowRequest overlayMenuShowRequest = this.activeRequest;
        if (overlayMenuShowRequest == null) {
            return;
        }
        overlayMenuShowRequest.getOnDismissRequested().invoke(str, Boolean.valueOf(z));
    }

    public final void resetCloningIfStale(int i) {
        if (getPhase() == OverlayMenuViewPhase.CLONING && i == this.showGeneration) {
            setPhase(OverlayMenuViewPhase.IDLE);
            OverlayMenuShowRequest overlayMenuShowRequest = this.activeRequest;
            if (overlayMenuShowRequest == null) {
                return;
            }
            this.activeRequest = null;
            overlayMenuShowRequest.getOnAbandoned().invoke();
        }
    }

    public void resolveDismissTarget(View view, Function1 function1) {
        if (view.isAttachedToWindow()) {
            function1.invoke(view);
        }
    }

    public void runWhenPanelReady(View view, Function0 function0) {
        OverlayMenuViewManagerBase$runWhenPanelReady$$inlined$doOnPreDraw$1 overlayMenuViewManagerBase$runWhenPanelReady$$inlined$doOnPreDraw$1 = new OverlayMenuViewManagerBase$runWhenPanelReady$$inlined$doOnPreDraw$1();
        overlayMenuViewManagerBase$runWhenPanelReady$$inlined$doOnPreDraw$1.$action$inlined = function0;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(view, overlayMenuViewManagerBase$runWhenPanelReady$$inlined$doOnPreDraw$1);
    }

    public void setPhase(OverlayMenuViewPhase overlayMenuViewPhase) {
        this.phase = overlayMenuViewPhase;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManager
    public void show(OverlayMenuShowRequest overlayMenuShowRequest) {
        if (overlayMenuShowRequest.getItems().isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuViewManagerBase-->".concat(windowTitle() + " show: empty items"));
            }
            overlayMenuShowRequest.getOnAbandoned().invoke();
            return;
        }
        int iOrdinal = getPhase().ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OverlayMenuViewManagerBase-->".concat(windowTitle() + " show: busy phase=" + getPhase()));
                    return;
                }
                return;
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            finishDismissImmediate();
        }
        refreshOverlayResources(null);
        this.activeRequest = overlayMenuShowRequest;
        OverlayMenuPlacementAdapter overlayMenuPlacementAdapterPlacementAdapter = placementAdapter(overlayMenuShowRequest.getPlacement());
        int i2 = this.showGeneration + 1;
        this.showGeneration = i2;
        setPhase(OverlayMenuViewPhase.CLONING);
        Job jobLaunch$default = BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain().getImmediate(), null, new OverlayMenuViewManagerBase$launchShowJob$1(this, overlayMenuShowRequest, overlayMenuPlacementAdapterPlacementAdapter, i2, null), 2);
        this.showJob = jobLaunch$default;
        if (jobLaunch$default != null) {
            OverlayMenuViewManagerBase$$ExternalSyntheticLambda4 overlayMenuViewManagerBase$$ExternalSyntheticLambda4 = new OverlayMenuViewManagerBase$$ExternalSyntheticLambda4(i);
            overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$0 = this;
            overlayMenuViewManagerBase$$ExternalSyntheticLambda4.f$1 = jobLaunch$default;
            VarHandle.storeStoreFence();
            jobLaunch$default.invokeOnCompletion(overlayMenuViewManagerBase$$ExternalSyntheticLambda4);
        }
    }

    public abstract String windowTitle();
}
