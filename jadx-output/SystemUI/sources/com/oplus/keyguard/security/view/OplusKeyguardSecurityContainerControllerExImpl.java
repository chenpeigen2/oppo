package com.oplus.keyguard.security.view;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardSecurityContainerControllerEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplus.keyguard.folder.OplusBouncerLocationController;
import com.oplus.keyguard.security.KeyguardFlingDetector;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.subdisplay.FakeSubDisplayUiController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardSecurityContainerControllerExImpl extends OplusKeyguardSecurityContainerControllerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardSecurityContainerControllerExImpl";
    private final PrimaryBouncerInteractor bouncerInteractor;
    private final Context context;
    private OplusKeyguardInputViewController controller;
    private final KeyguardFlingDetector dispatchFlingDetector;
    private final KeyguardFlingDetector flingDetector;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private Pair<Integer, Boolean> mLastDispatchedUpParams;
    private final Handler mainHandler;
    private final NotificationPanelViewController notificationPanelViewController;
    private OplusBouncerLocationController oplusBouncerLocationController;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final Lazy subDisplayBouncerControllerLazy;
    private final Lazy subDisplayUiControllerLazy;
    public long resumeTime = -1;
    private final List<MotionEvent> lifecycleMotionEvents = new ArrayList();
    public long eventTimeForDownEvent = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardSecurityContainerControllerExImpl$obtainLifecycleMotionEvent$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MotionEvent $lifecycleEvent;
        public /* synthetic */ OplusKeyguardSecurityContainerControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusKeyguardSecurityContainerControllerExImpl oplusKeyguardSecurityContainerControllerExImpl = this.this$0;
            MotionEvent motionEvent = this.$lifecycleEvent;
            motionEvent.getClass();
            oplusKeyguardSecurityContainerControllerExImpl.releaseLifecycleMotionEvent(motionEvent);
        }
    }

    public OplusKeyguardSecurityContainerControllerExImpl(Context context, NotificationPanelViewController notificationPanelViewController, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy3, PrimaryBouncerInteractor primaryBouncerInteractor, Handler handler) {
        this.context = context;
        this.notificationPanelViewController = notificationPanelViewController;
        this.subDisplayBouncerControllerLazy = lazy;
        this.subDisplayUiControllerLazy = lazy2;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.statusBarKeyguardViewManagerLazy = lazy3;
        this.bouncerInteractor = primaryBouncerInteractor;
        this.mainHandler = handler;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled()) {
            this.oplusBouncerLocationController = new OplusBouncerLocationController(context, keyguardUpdateMonitor);
        }
        OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1 oplusKeyguardSecurityContainerControllerExImpl$flingDetector$1 = new OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1(0);
        oplusKeyguardSecurityContainerControllerExImpl$flingDetector$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.flingDetector = new KeyguardFlingDetector(context, oplusKeyguardSecurityContainerControllerExImpl$flingDetector$1);
        OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1 oplusKeyguardSecurityContainerControllerExImpl$flingDetector$12 = new OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1(1);
        oplusKeyguardSecurityContainerControllerExImpl$flingDetector$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.dispatchFlingDetector = new KeyguardFlingDetector(context, oplusKeyguardSecurityContainerControllerExImpl$flingDetector$12);
    }

    public static final void access$onClickEvent(OplusKeyguardSecurityContainerControllerExImpl oplusKeyguardSecurityContainerControllerExImpl, MotionEvent motionEvent) {
        if (oplusKeyguardSecurityContainerControllerExImpl.resumeTime != -1 && SystemClock.uptimeMillis() - oplusKeyguardSecurityContainerControllerExImpl.resumeTime < 750) {
            KgdLogUtil.w(TAG, "onClickEvent: fastExit");
            return;
        }
        OplusKeyguardInputViewController oplusKeyguardInputViewController = oplusKeyguardSecurityContainerControllerExImpl.controller;
        if (oplusKeyguardInputViewController != null) {
            oplusKeyguardInputViewController.onClickEvent(motionEvent);
        }
    }

    public static final void access$onFling(OplusKeyguardSecurityContainerControllerExImpl oplusKeyguardSecurityContainerControllerExImpl, float f, float f2) {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = oplusKeyguardSecurityContainerControllerExImpl.controller;
        if (oplusKeyguardInputViewController != null) {
            oplusKeyguardInputViewController.onFling(f, f2);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void checkDueLifecycleMotionEvent(MotionEvent motionEvent, String str) {
        MotionEvent next;
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            ArrayList arrayList = new ArrayList();
            Iterator<MotionEvent> it = this.lifecycleMotionEvents.iterator();
            while (it.hasNext() && (next = it.next()) != motionEvent) {
                arrayList.add(next);
                if (next.getAction() == 0) {
                    KgdLogUtil.w(TAG, "checkDueLifecycleMotionEvent dueDownEventTime: " + next.getEventTime());
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            MotionEvent motionEvent2 = (MotionEvent) arrayList.get(0);
            int size = arrayList.size();
            int action2 = motionEvent2.getAction();
            long downTime = motionEvent2.getDownTime();
            long downTime2 = motionEvent.getDownTime();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("checkDueLifecycleMotionEvent dueEventSize: ", size, action2, ", firstDueEventAction: ", ", firstDueEventDownTime: ");
            sbM.append(downTime);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", lifecycleEventDownTime: ", downTime2, ", reason: ");
            sbM.append(str);
            KgdLogUtil.w(TAG, sbM.toString());
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public boolean dispatchTouchEvent(MotionEvent motionEvent, KeyguardSecurityModel.SecurityMode securityMode, KeyguardInputViewController keyguardInputViewController) {
        if (motionEvent.getAction() == 1) {
            this.mLastDispatchedUpParams = TuplesKt.to(Integer.valueOf(motionEvent.getId()), Boolean.valueOf(((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).primaryBouncerNeedsScrimming()));
        }
        if (motionEvent.getSource() == 8194 && motionEvent.getToolType(0) == 1 && motionEvent.getClassification() == 3 && motionEvent.getAction() == 0) {
            this.eventTimeForDownEvent = motionEvent.getEventTime();
        }
        if ((securityMode != KeyguardSecurityModel.SecurityMode.SimPin && securityMode != KeyguardSecurityModel.SecurityMode.SimPuk && securityMode != KeyguardSecurityModel.SecurityMode.LOCK_DEAD && !KeyguardUtils.Companion.isSystemFbeMode(this.context) && !OlockStateUtil.INSTANCE.getSafeModeEnable()) || KeyguardUpdateMonitor.getCurrentUser() == 888) {
            if (keyguardInputViewController instanceof OplusKeyguardInputViewController) {
                this.controller = (OplusKeyguardInputViewController) keyguardInputViewController;
            }
            this.dispatchFlingDetector.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent, securityMode, keyguardInputViewController);
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public boolean isLifecycleMotionEventAlive(MotionEvent motionEvent) {
        return this.lifecycleMotionEvents.contains(motionEvent);
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public final boolean isSystemFbeMode() {
        return KeyguardUtils.Companion.isSystemFbeMode(this.context);
    }

    public final boolean needInterceptToPanel(MotionEvent motionEvent) {
        Pair<Integer, Boolean> pair;
        Pair<Integer, Boolean> pair2;
        if (!this.notificationPanelViewController.isTracking()) {
            return ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).primaryBouncerNeedsScrimming() || (motionEvent.getAction() == 1 && (pair = this.mLastDispatchedUpParams) != null && pair.getFirst().intValue() == motionEvent.getId() && (pair2 = this.mLastDispatchedUpParams) != null && pair2.getSecond().booleanValue()) || (motionEvent.getSource() == 8194 && motionEvent.getToolType(0) == 1 && motionEvent.getClassification() == 3 && !this.bouncerInteractor.isInTransit() && motionEvent.getAction() == 3 && motionEvent.getEventTime() == this.eventTimeForDownEvent);
        }
        KgdLogUtil.i(TAG, "isNpvTrackingNeedStop true noNeedInterceptToPanel");
        return false;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public MotionEvent obtainLifecycleMotionEvent(MotionEvent motionEvent) {
        MotionEvent motionEventCopy = motionEvent.copy();
        List<MotionEvent> list = this.lifecycleMotionEvents;
        motionEventCopy.getClass();
        list.add(motionEventCopy);
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$lifecycleEvent = motionEventCopy;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 3000L);
        return motionEventCopy;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public final void onResume() {
        this.resumeTime = SystemClock.uptimeMillis();
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void onTouchEvent(MotionEvent motionEvent, KeyguardSecurityModel.SecurityMode securityMode, KeyguardInputViewController keyguardInputViewController) {
        NotificationPanelViewController.TouchHandler touchHandler;
        if ((securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk || securityMode == KeyguardSecurityModel.SecurityMode.LOCK_DEAD || KeyguardUtils.Companion.isSystemFbeMode(this.context) || OlockStateUtil.INSTANCE.getSafeModeEnable()) && KeyguardUpdateMonitor.getCurrentUser() != 888) {
            return;
        }
        if (keyguardInputViewController instanceof OplusKeyguardInputViewController) {
            this.controller = (OplusKeyguardInputViewController) keyguardInputViewController;
        }
        this.flingDetector.onTouchEvent(motionEvent);
        if (needInterceptToPanel(motionEvent) || (touchHandler = this.notificationPanelViewController.mTouchHandler) == null) {
            return;
        }
        touchHandler.handleTouch(motionEvent);
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void releaseLifecycleMotionEvent(MotionEvent motionEvent) {
        try {
            if (isLifecycleMotionEventAlive(motionEvent) && this.lifecycleMotionEvents.remove(motionEvent)) {
                motionEvent.recycle();
            }
        } catch (Exception e) {
            KgdLogUtil.e(TAG, "releaseLifecycleMotionEvent: recycling event exception", e);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void setHasDismissAction(boolean z, KeyguardInputViewController keyguardInputViewController) {
        if (keyguardInputViewController instanceof OplusKeyguardInputViewController) {
            ((OplusKeyguardInputViewController) keyguardInputViewController).setHasDismissAction(z);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public final void updateBouncerState(int i, boolean z) {
        OplusBouncerLocationController oplusBouncerLocationController = this.oplusBouncerLocationController;
        if (oplusBouncerLocationController != null) {
            int i2 = oplusBouncerLocationController.bouncerState;
            int i3 = z ? i2 | i : (~i) & i2;
            if (((i2 & 3) != 0) == ((i3 & 3) != 0)) {
                oplusBouncerLocationController.bouncerState = i3;
                return;
            }
            LogUtil.i$default("Keyguard", "OplusBouncerLocationController", Fragment$5$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("updateBouncerState enable:", i, ",flag:", ",mBouncerState:", z), i2, i3, ",newTempBouncerState:"), null, 8);
            oplusBouncerLocationController.bouncerState = i3;
            oplusBouncerLocationController.updateFlipperViewWidth();
            oplusBouncerLocationController.updateBouncerPosition(oplusBouncerLocationController.isBouncerShow);
            oplusBouncerLocationController.updateButtonAlpha();
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void updateSecurityContainerViewAndClick(KeyguardSecurityContainer keyguardSecurityContainer) {
        OplusBouncerLocationController oplusBouncerLocationController = this.oplusBouncerLocationController;
        if (oplusBouncerLocationController != null) {
            oplusBouncerLocationController.updateSecurityContainerViewAndClick(keyguardSecurityContainer);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityContainerControllerEx
    public void updateSecurityMode(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback) {
        if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSupportSubDisplay()) {
            OplusSubDisplayBouncerController oplusSubDisplayBouncerController = (OplusSubDisplayBouncerController) this.subDisplayBouncerControllerLazy.get();
            oplusSubDisplayBouncerController.updateSecurityMode(securityMode, keyguardSecurityCallback);
            ((FakeSubDisplayUiController) this.subDisplayUiControllerLazy.get()).setSubDisplayBouncerChontroller(oplusSubDisplayBouncerController);
        }
        updateBouncerState(2, securityMode == KeyguardSecurityModel.SecurityMode.Password || securityMode == KeyguardSecurityModel.SecurityMode.LOCK_DEAD);
    }
}
