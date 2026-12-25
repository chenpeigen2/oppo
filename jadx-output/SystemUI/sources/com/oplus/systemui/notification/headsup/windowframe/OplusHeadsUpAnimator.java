package com.oplus.systemui.notification.headsup.windowframe;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.systemui.util.JankUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator;
import com.oplus.systemui.notification.headsup.zoom.HeadsUpZoomParams;
import com.oplus.systemui.notification.headsup.zoom.HeadsUpZoomParamsKt;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategyImpl;
import com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PerformanceUtils;
import com.oplusos.systemui.common.utils.DeviceUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHeadsUpAnimator implements HeadsUpAnimator, HeadsUpViewControl, ConfigurationController.ConfigurationListener, OnImeHeightChangedListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HeadsUpAnimator";
    private final AmbientState ambientState;
    private Job collectJob;
    private final Context context;
    private final HeadsUpContainerWindow control;
    public float diffHoldY;
    private final PerDisplayRepository displaySubComponentRepository;
    private final HeadsUpHelper headsUpHelper;
    private final Lazy headsUpNotificationInteractor;
    private final HeadsUpZoomParams headsUpZoom;
    public float holdY;
    private COUIDynamicAnimation.OnAnimationEndListener lastDismissedDelayEndListener;
    private COUIDynamicAnimation.OnAnimationEndListener lastEndListenser;
    public float lastHoldY;
    public float lastY;
    private final Handler mainHandler;
    private final HeadsUpAnimator.NormalHeadsUpParams normalParams;
    private final NotifInflateDelayStrategyImpl notifInflateDelayStrategy;
    private HeadsUpAnimator.NormalHeadsUpParams params;
    private Float pendingAnimateEndValue;
    private final CoroutineScope scope;
    private final ShadeDisplaysRepository shadeDisplaysRepository;
    private final kotlin.Lazy springAnimation$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$animateTo$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ Object $endCallback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusHeadsUpAnimator this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            switch (this.$r8$classId) {
                case 0:
                    OplusHeadsUpAnimator oplusHeadsUpAnimator = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("onAnimationEnd: isCanceled=", "HeadsUpAnimator-->", "SystemUi--Notification", z);
                    }
                    oplusHeadsUpAnimator.pendingAnimateEndValue = null;
                    oplusHeadsUpAnimator.setPerformanceState(false);
                    oplusHeadsUpAnimator.getSpringAnimation().removeEndListener(this);
                    oplusHeadsUpAnimator.control.notifySizeOrLocationChanged(null);
                    ((Function0) this.$endCallback).invoke();
                    break;
                default:
                    OplusHeadsUpAnimator$dismiss$animateDismiss$1 oplusHeadsUpAnimator$dismiss$animateDismiss$1 = (OplusHeadsUpAnimator$dismiss$animateDismiss$1) this.$endCallback;
                    OplusHeadsUpAnimator oplusHeadsUpAnimator2 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("dismiss: wait show end isCanceled=", "HeadsUpAnimator-->", "SystemUi--Notification", z);
                    }
                    oplusHeadsUpAnimator2.getSpringAnimation().removeEndListener(this);
                    if (!z) {
                        Handler handler = oplusHeadsUpAnimator2.mainHandler;
                        OplusHeadsUpAnimator$dismiss$tempLastEndListener$1$onAnimationEnd$2 oplusHeadsUpAnimator$dismiss$tempLastEndListener$1$onAnimationEnd$2 = new OplusHeadsUpAnimator$dismiss$tempLastEndListener$1$onAnimationEnd$2();
                        oplusHeadsUpAnimator$dismiss$tempLastEndListener$1$onAnimationEnd$2.$animateDismiss = oplusHeadsUpAnimator$dismiss$animateDismiss$1;
                        VarHandle.storeStoreFence();
                        handler.post(oplusHeadsUpAnimator$dismiss$tempLastEndListener$1$onAnimationEnd$2);
                        break;
                    } else {
                        oplusHeadsUpAnimator$dismiss$animateDismiss$1.run();
                        break;
                    }
                    break;
            }
        }
    }

    public static Unit $r8$lambda$h3m0W74D5ET7qneYQkpmfROKkkQ(OplusHeadsUpAnimator oplusHeadsUpAnimator, View view) {
        oplusHeadsUpAnimator.notifInflateDelayStrategy.stopWaitAction(1, false);
        if (view instanceof ExpandableNotificationRow) {
            ((OplusNotificationEntryExImpl) ((ExpandableNotificationRow) view).getEntry().getEx()).setHeadsUpEnd();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpAnimator-->show: end");
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$qS9eTgJm2eWstbo2E9hlQc3oOPc(OplusHeadsUpAnimator oplusHeadsUpAnimator, View view) {
        oplusHeadsUpAnimator.notifInflateDelayStrategy.stopWaitAction(1, false);
        if (view instanceof ExpandableNotificationRow) {
            ((OplusNotificationEntryExImpl) ((ExpandableNotificationRow) view).getEntry().getEx()).setHeadsUpEnd();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpAnimator-->show: end");
        }
        JankUtils.gfxSceneEnd(oplusHeadsUpAnimator.context, 40);
        JankUtils.latencySceneEnd(oplusHeadsUpAnimator.context, 412);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$tjRxtVfihYB2VUmhA6elwmskMKQ(Function1 function1, OplusHeadsUpAnimator oplusHeadsUpAnimator) {
        if (function1 != null) {
            function1.invoke(oplusHeadsUpAnimator.control.getView());
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpAnimator-->onEndDrag: animation end");
        }
        return Unit.INSTANCE;
    }

    public OplusHeadsUpAnimator(Context context, AmbientState ambientState, HeadsUpZoomParams headsUpZoomParams, HeadsUpContainerWindow headsUpContainerWindow, NotifInflateDelayStrategyImpl notifInflateDelayStrategyImpl, Lazy lazy, Handler handler, HeadsUpHelper headsUpHelper, CoroutineScope coroutineScope, ShadeDisplaysRepository shadeDisplaysRepository, PerDisplayRepository perDisplayRepository) {
        this.context = context;
        this.ambientState = ambientState;
        this.headsUpZoom = headsUpZoomParams;
        this.control = headsUpContainerWindow;
        this.notifInflateDelayStrategy = notifInflateDelayStrategyImpl;
        this.headsUpNotificationInteractor = lazy;
        this.mainHandler = handler;
        this.headsUpHelper = headsUpHelper;
        this.scope = coroutineScope;
        this.shadeDisplaysRepository = shadeDisplaysRepository;
        this.displaySubComponentRepository = perDisplayRepository;
        headsUpContainerWindow.providerHeadsUpLayout().setImeHeightChangedListener(this);
        OplusHeadsUpAnimator$$ExternalSyntheticLambda1 oplusHeadsUpAnimator$$ExternalSyntheticLambda1 = new OplusHeadsUpAnimator$$ExternalSyntheticLambda1();
        oplusHeadsUpAnimator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusHeadsUpAnimator$$ExternalSyntheticLambda1);
        HeadsUpAnimator.NormalHeadsUpParams normalHeadsUpParams = new HeadsUpAnimator.NormalHeadsUpParams(ambientState);
        this.normalParams = normalHeadsUpParams;
        this.params = normalHeadsUpParams;
        float f = this.holdY;
        this.diffHoldY = f;
        this.lastHoldY = f;
    }

    public static final void access$handleStatusBarStateChanged(OplusHeadsUpAnimator oplusHeadsUpAnimator, int i) {
        if (oplusHeadsUpAnimator.control.getView() == null) {
            return;
        }
        oplusHeadsUpAnimator.refreshHoldY(i);
        if (oplusHeadsUpAnimator.lastHoldY == oplusHeadsUpAnimator.holdY) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->no need move");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpAnimator-->move: start");
        }
        oplusHeadsUpAnimator.animateTo(oplusHeadsUpAnimator.holdY, new OplusHeadsUpAnimator$$ExternalSyntheticLambda4(1));
        oplusHeadsUpAnimator.diffHoldY = oplusHeadsUpAnimator.holdY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPerformanceState(boolean z) {
        View view = this.control.getView();
        if (view == null || !(view instanceof ExpandableNotificationRow)) {
            return;
        }
        ((ExpandableNotificationRow) view).mRowEx.setBoostFrameRate(z);
    }

    public final void animateTo(float f, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("animateTo: ", this.control.getTranslationY(), " to ", f, "HeadsUpAnimator-->"));
        }
        this.control.notifySizeOrLocationChanged(Float.valueOf(f));
        if (getSpringAnimation().mRunning) {
            getSpringAnimation().cancel();
        }
        if (this.lastEndListenser != null) {
            getSpringAnimation().removeEndListener(this.lastEndListenser);
        }
        if (this.control.getView() == null) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "animateTo: control.view == null", null, 8);
            this.pendingAnimateEndValue = null;
            function0.invoke();
            return;
        }
        setPerformanceState(true);
        getSpringAnimation().setStartValue(this.control.getBaseTranslationY());
        this.pendingAnimateEndValue = Float.valueOf(f);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.$endCallback = function0;
        VarHandle.storeStoreFence();
        this.lastEndListenser = anonymousClass2;
        getSpringAnimation().addEndListener(this.lastEndListenser);
        getSpringAnimation().animateToFinalPosition(f);
    }

    public final void cleanupAndInvokeOnEnd(Function1 function1) {
        View view = this.control.getView();
        this.control.setView(null);
        if (this.params instanceof HeadsUpZoomParams) {
            this.headsUpZoom.setView(null);
            this.params = this.normalParams;
        }
        if (function1 != null) {
            function1.invoke(view);
        }
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator
    public void dismiss(boolean z, String str, Function1 function1) {
        Job job = this.collectJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.collectJob = null;
        if (this.control.getView() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->dismiss: has dismiss");
            }
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "HeadsUpAnimator-->", "SystemUi--Notification", TextFieldImplKt$$ExternalSyntheticOutline0.m("dismiss: ", ",springIsRunning:", ",reason: ", z, getSpringAnimation().mRunning));
        }
        if (!z) {
            tryClearDismissedDelayEndListener();
            if (getSpringAnimation().mRunning) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "HeadsUpAnimator-->dismiss: cancel");
                }
                getSpringAnimation().cancel();
            }
            if (this.lastEndListenser != null) {
                getSpringAnimation().removeEndListener(this.lastEndListenser);
                this.lastEndListenser = null;
            }
            cleanupAndInvokeOnEnd(function1);
            return;
        }
        OplusHeadsUpAnimator$dismiss$animateDismiss$1 oplusHeadsUpAnimator$dismiss$animateDismiss$1 = new OplusHeadsUpAnimator$dismiss$animateDismiss$1();
        oplusHeadsUpAnimator$dismiss$animateDismiss$1.this$0 = this;
        oplusHeadsUpAnimator$dismiss$animateDismiss$1.$onEnd = function1;
        VarHandle.storeStoreFence();
        if (!getSpringAnimation().mRunning) {
            oplusHeadsUpAnimator$dismiss$animateDismiss$1.run();
            return;
        }
        tryClearDismissedDelayEndListener();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        anonymousClass2.$endCallback = oplusHeadsUpAnimator$dismiss$animateDismiss$1;
        VarHandle.storeStoreFence();
        this.lastDismissedDelayEndListener = anonymousClass2;
        getSpringAnimation().addEndListener(anonymousClass2);
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator
    public boolean getIsNeedInterceptZoom() {
        return false;
    }

    public final ShadeDisplaysRepository getShadeDisplaysRepository() {
        return this.shadeDisplaysRepository;
    }

    public final boolean isHeadsUpAnimatorRunning() {
        return getSpringAnimation().mRunning;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        if (this.headsUpHelper.getTopIsFullscreen()) {
            refreshHoldY(2);
        } else {
            refreshHoldY(0);
        }
        this.diffHoldY = this.holdY;
        this.control.onConfigChanged(configuration);
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpViewControl
    public boolean onEndDrag(float f, float f2, Function1 function1) {
        int i = 0;
        if (!this.params.endHeadsUpTrackingEvent()) {
            View view = this.control.getView();
            ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
            if (expandableNotificationRow == null || !expandableNotificationRow.mLaunchAnimationRunning) {
                if ((this.control.getTranslationY() <= this.holdY && (this.control.getTouchMotion() == null || f <= this.ambientState.getExt().getMaxHeadsUpPullHeight())) || f2 <= -1.0f) {
                    this.control.ignoreTouchMotionCallback();
                    ((OplusHeadsUpNotificationInteractor) this.headsUpNotificationInteractor.get()).dismiss(true, "onEndDrag", function1);
                    return true;
                }
                if (this.control.getTranslationY() >= this.holdY + this.ambientState.getExt().getMaxHeadsUpPullHeight() || this.control.getTouchMotion() != null) {
                }
                float f3 = this.diffHoldY;
                OplusHeadsUpAnimator$$ExternalSyntheticLambda0 oplusHeadsUpAnimator$$ExternalSyntheticLambda0 = new OplusHeadsUpAnimator$$ExternalSyntheticLambda0(i);
                oplusHeadsUpAnimator$$ExternalSyntheticLambda0.f$0 = function1;
                oplusHeadsUpAnimator$$ExternalSyntheticLambda0.f$1 = this;
                VarHandle.storeStoreFence();
                animateTo(f3, oplusHeadsUpAnimator$$ExternalSyntheticLambda0);
                return false;
            }
        }
        setPerformanceState(false);
        if (function1 != null) {
            function1.invoke(null);
        }
        return false;
    }

    public final void onImeHeightChanged(int i, int i2, int i3) {
        Float f;
        float f2 = i2 + i3;
        float f3 = this.holdY;
        float f4 = f2 + f3;
        float f5 = i;
        if (f4 > f5) {
            f3 -= f4 - f5;
        }
        this.diffHoldY = f3;
        int i4 = 0;
        boolean z = (this.control.getView() instanceof ExpandableNotificationRow) && ((ExpandableNotificationRow) this.control.getView()).mRowEx.getIsZoomAnimating();
        if (this.diffHoldY == this.control.getTranslationY() || z) {
            return;
        }
        if (!getSpringAnimation().mRunning || (f = this.pendingAnimateEndValue) == null || Math.abs(f.floatValue() - this.diffHoldY) >= 0.01f) {
            animateTo(this.diffHoldY, new OplusHeadsUpAnimator$$ExternalSyntheticLambda4(i4));
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpAnimator-->".concat("onImeHeightChanged: skip during animation, no ime offset, pending=" + this.pendingAnimateEndValue));
        }
    }

    public final void onStartDrag() {
        setPerformanceState(true);
        this.lastY = this.control.getTranslationY();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("onStartDrag: ", this.lastY, "HeadsUpAnimator-->", "SystemUi--Notification");
        }
        if (getSpringAnimation().mRunning) {
            getSpringAnimation().cancel();
        }
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpViewControl
    public void onY(float f, Function0 function0) {
        Float fOnTouchMove = this.params.onTouchMove(new HeadsUpAnimator.MoveData(this.holdY, this.control.getTranslationY(), this.lastY, f, function0));
        if (fOnTouchMove != null) {
            this.control.setBaseTranslationY(fOnTouchMove.floatValue());
        }
    }

    public final void refreshHoldY(int i) {
        this.lastHoldY = this.holdY;
        float dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.heads_up_status_bar_padding);
        if (DeviceUtil.isLandscape(this.context) && (i == 2 || i == 1)) {
            this.holdY = dimensionPixelSize;
        } else {
            this.holdY = dimensionPixelSize + SystemBarUtils.getStatusBarHeight(this.context);
        }
    }

    public final void resetDrag() {
        if (this.headsUpZoom.endHeadsUpTrackingEvent()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->resetDrag");
            }
            setPerformanceState(false);
        }
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator
    public void reuseSwipeHelper(NotificationSwipeHelper notificationSwipeHelper) {
        this.control.reuseSwipeHelper(notificationSwipeHelper);
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator
    public void setHeadsUpHelper(OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper) {
        oplusHeadsUpTouchHelper.setControl(this);
        this.control.setHeadsUpHelper(oplusHeadsUpTouchHelper);
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator
    public void show(View view) {
        int i = 0;
        if (this.headsUpHelper.getTopIsFullscreen()) {
            refreshHoldY(2);
        } else {
            refreshHoldY(0);
        }
        this.collectJob = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        this.params = this.normalParams;
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            if (HeadsUpZoomParamsKt.isSupportZoom(expandableNotificationRow)) {
                resetDrag();
                this.headsUpZoom.setView(expandableNotificationRow);
                this.params = this.headsUpZoom;
            }
        }
        int i2 = 1;
        this.notifInflateDelayStrategy.startWaitAction(1);
        if (view.getParent() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->show: ");
            }
            this.control.setView(view);
            view.setVisibility(0);
            this.control.setTranslationY(view instanceof ExpandableNotificationRow ? Math.min((-((ExpandableNotificationRow) view).getActualHeight()) * 1.048205f, -430.0f) : -430.0f);
            JankUtils.callGcSupression(800);
            JankUtils.gfxSceneBegin(this.context, 40, JankUtils.BANNER_NF_APPEAR, 0L, 4L, true);
            PerformanceUtils.notifyAnimationNotification();
            JankUtils.latencySceneEnd(this.context, 411);
            float f = this.holdY;
            OplusHeadsUpAnimator$$ExternalSyntheticLambda2 oplusHeadsUpAnimator$$ExternalSyntheticLambda2 = new OplusHeadsUpAnimator$$ExternalSyntheticLambda2(i);
            oplusHeadsUpAnimator$$ExternalSyntheticLambda2.f$0 = this;
            oplusHeadsUpAnimator$$ExternalSyntheticLambda2.f$1 = view;
            VarHandle.storeStoreFence();
            animateTo(f, oplusHeadsUpAnimator$$ExternalSyntheticLambda2);
        } else {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->show: again");
            }
            float f2 = this.holdY;
            OplusHeadsUpAnimator$$ExternalSyntheticLambda2 oplusHeadsUpAnimator$$ExternalSyntheticLambda22 = new OplusHeadsUpAnimator$$ExternalSyntheticLambda2(i2);
            oplusHeadsUpAnimator$$ExternalSyntheticLambda22.f$0 = this;
            oplusHeadsUpAnimator$$ExternalSyntheticLambda22.f$1 = view;
            VarHandle.storeStoreFence();
            animateTo(f2, oplusHeadsUpAnimator$$ExternalSyntheticLambda22);
        }
        this.diffHoldY = this.holdY;
    }

    public final void tryClearDismissedDelayEndListener() {
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.lastDismissedDelayEndListener;
        if (onAnimationEndListener != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->tryClearDismissedDelayEndListener::but it has value");
            }
            getSpringAnimation().removeEndListener(onAnimationEndListener);
            this.lastDismissedDelayEndListener = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusHeadsUpAnimator.this.new AnonymousClass1(continuation);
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
                StateFlow displayId = OplusHeadsUpAnimator.this.getShadeDisplaysRepository().getDisplayId();
                OplusHeadsUpAnimator oplusHeadsUpAnimator = OplusHeadsUpAnimator.this;
                C07611 c07611 = new C07611();
                c07611.this$0 = oplusHeadsUpAnimator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (displayId.collect(c07611, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07611 implements FlowCollector {
            public /* synthetic */ OplusHeadsUpAnimator this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$2, reason: invalid class name */
            /* loaded from: classes2.dex */
            public final class AnonymousClass2 implements FlowCollector {
                public /* synthetic */ OplusHeadsUpAnimator this$0;

                /* JADX WARN: Removed duplicated region for block: B:14:0x0038 A[PHI: r0
  0x0038: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:10:0x0032, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    /*
                        r1 = this;
                        com.android.systemui.statusbar.window.shared.model.StatusBarWindowState r2 = (com.android.systemui.statusbar.window.shared.model.StatusBarWindowState) r2
                        boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                        if (r3 == 0) goto L2a
                        java.lang.String r3 = "Notification"
                        boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r3)
                        if (r3 == 0) goto L2a
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder
                        java.lang.String r0 = "onStatusBarWindowStateChanged:"
                        r3.<init>(r0)
                        r3.append(r2)
                        java.lang.String r3 = r3.toString()
                        java.lang.String r0 = "HeadsUpAnimator-->"
                        java.lang.String r3 = r0.concat(r3)
                        java.lang.String r0 = "SystemUi--Notification"
                        android.util.Log.d(r0, r3)
                    L2a:
                        int r2 = r2.ordinal()
                        r3 = 0
                        if (r2 == 0) goto L39
                        r0 = 1
                        if (r2 == r0) goto L38
                        r0 = 2
                        if (r2 == r0) goto L38
                        goto L39
                    L38:
                        r3 = r0
                    L39:
                        com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator r1 = r1.this$0
                        com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator.access$handleStatusBarStateChanged(r1, r3)
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator.AnonymousClass1.C07611.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator r0 = r6.this$0
                    boolean r1 = r8 instanceof com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r8
                    com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$emit$1 r1 = (com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$emit$1 r1 = new com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$emit$1
                    r1.<init>(r6, r8)
                L1a:
                    java.lang.Object r6 = r1.result
                    java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L36
                    if (r2 == r4) goto L2e
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                    return r3
                L2e:
                    java.lang.Object r7 = r1.L$0
                    com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository r7 = (com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository) r7
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L7f
                L36:
                    kotlin.ResultKt.throwOnFailure(r6)
                    boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                    if (r6 == 0) goto L50
                    java.lang.String r6 = "Notification"
                    boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
                    if (r6 == 0) goto L50
                    java.lang.String r6 = "displayId changed:"
                    java.lang.String r2 = "HeadsUpAnimator-->"
                    java.lang.String r5 = "SystemUi--Notification"
                    com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r7, r6, r2, r5)
                L50:
                    com.android.app.displaylib.PerDisplayRepository r6 = com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator.access$getDisplaySubComponentRepository$p(r0)
                    com.android.app.displaylib.PerDisplayInstanceRepositoryImpl r6 = (com.android.app.displaylib.PerDisplayInstanceRepositoryImpl) r6
                    java.lang.Object r6 = r6.getOrDefault(r7)
                    com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent r6 = (com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent) r6
                    com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository r6 = r6.getStatusBarWindowStateRepository()
                    kotlinx.coroutines.flow.StateFlow r2 = r6.getWindowState()
                    com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$2 r5 = new com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator$show$1$1$2
                    r5.<init>()
                    r5.this$0 = r0
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r6
                    r1.I$0 = r7
                    r1.label = r4
                    java.lang.Object r6 = r2.collect(r5, r1)
                    if (r6 != r8) goto L7f
                    return r8
                L7f:
                    kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator.AnonymousClass1.C07611.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Number) obj).intValue(), continuation);
            }
        }
    }
}
