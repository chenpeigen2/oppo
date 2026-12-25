package com.oplus.systemui.notification.lockscreen.capsule;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.event.CapsuleDragScaleEmptyHandler;
import com.oplus.systemui.notification.lockscreen.capsule.event.CapsuleDragScaleHelper;
import com.oplus.systemui.notification.lockscreen.capsule.event.CapsuleMotionTracker;
import com.oplus.systemui.notification.lockscreen.capsule.event.CapsuleScrollerHorizontal;
import com.oplus.systemui.notification.lockscreen.capsule.event.CapsuleScrollerVertical;
import com.oplus.systemui.notification.lockscreen.capsule.event.DraggableStateHelper;
import com.oplus.systemui.notification.lockscreen.capsule.event.ICapsuleDragEventHandler;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataChangeInterceptor;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataOrderHandler;
import com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleViewExpandKtKt;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateDecider;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import com.oplus.systemui.notification.material.NotificationSpotLightEffectManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationCapsuleContainerTouchHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationCapsuleContainerScroller";
    private final NotificationCapsuleContainer capsuleContainer;
    private final NotificationCapsuleContainerControllerImpl capsuleContainerController;
    private final Context context;
    private final CapsuleDataChangeInterceptor dataChangeInterceptor;
    private final Runnable delayResetDataInterceptTask;
    private final Lazy dragScaleHelper$delegate;
    private CapsuleItemView draggerView;
    public boolean enableHorizontalScroll = true;
    private final LockScreenNotificationExtStateDecider extStateDecider;
    private final CapsuleScrollerHorizontal hScroller;
    public int mActivePointerId;
    private final Handler mainHandler;
    public boolean motionHandled;
    private final CapsuleMotionTracker motionTracker;
    private final dagger.Lazy notificationCapsuleInteractor;
    private final dagger.Lazy oplusBiometricAuthControllerLazy;
    private final dagger.Lazy stateController;
    private final CapsuleScrollerVertical vScroller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final boolean isQuickImmerToImmer(ILockScreenExtStateController iLockScreenExtStateController) {
            ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType animateType = ((ILockScreenExtStateController.ExtStateEvent) iLockScreenExtStateController.getExtStateEvent().getValue()).getAnimateType();
            animateType.getClass();
            return animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_IMMERSIVE && SystemClock.uptimeMillis() - ((ILockScreenExtStateController.ExtStateEvent) iLockScreenExtStateController.getExtStateEvent().getValue()).getEventTime() < 200;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LongClickHelper {
        public static final LongClickHelper INSTANCE = new LongClickHelper();
        public static long lastClickTime;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$onTouchEvent$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((CapsuleScrollerHorizontal) this.receiver).onHorizontalMove(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$onTouchEvent$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((CapsuleScrollerHorizontal) this.receiver).onHorizontalUp(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$onTouchEvent$6, reason: invalid class name */
    final /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((NotificationCapsuleContainerControllerImpl) this.receiver).onCapsuleClick((CapsuleItemView) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$onTouchEvent$7, reason: invalid class name */
    /* loaded from: classes8.dex */
    final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((NotificationCapsuleContainerControllerImpl) this.receiver).onImmerToImmerClick((CapsuleItemView) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$CalprommvOoAiJs-0Wx-Qd5bFZA, reason: not valid java name */
    public static ICapsuleDragEventHandler m10313$r8$lambda$CalprommvOoAiJs0WxQd5bFZA(NotificationCapsuleContainerTouchHandler notificationCapsuleContainerTouchHandler) {
        return NotificationSpotLightEffectManager.spotLightEnabled ? new CapsuleDragScaleHelper(notificationCapsuleContainerTouchHandler.context, notificationCapsuleContainerTouchHandler.capsuleContainer, notificationCapsuleContainerTouchHandler.motionTracker) : CapsuleDragScaleEmptyHandler.INSTANCE;
    }

    /* renamed from: $r8$lambda$Wg1ZvjF_cIS4Pp-3sjOWNmPWNYw, reason: not valid java name */
    public static Unit m10314$r8$lambda$Wg1ZvjF_cIS4Pp3sjOWNmPWNYw(NotificationCapsuleContainerTouchHandler notificationCapsuleContainerTouchHandler, MotionEvent motionEvent, float f) {
        notificationCapsuleContainerTouchHandler.vScroller.onVerticalMove(motionEvent, f);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$_8CXhe587HUpunxKqWVaQ9-YYYA, reason: not valid java name */
    public static Unit m10315$r8$lambda$_8CXhe587HUpunxKqWVaQ9YYYA(NotificationCapsuleContainerTouchHandler notificationCapsuleContainerTouchHandler, Function1 function1) {
        CapsuleItemView baseCard = notificationCapsuleContainerTouchHandler.capsuleContainer.getAnimatorHelper().getAmbientState().getBaseCard();
        if (baseCard != null) {
            function1.invoke(baseCard);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$tCk2KAVSfo2ncn1iitzj-EGliTA, reason: not valid java name */
    public static Unit m10316$r8$lambda$tCk2KAVSfo2ncn1iitzjEGliTA(NotificationCapsuleContainerTouchHandler notificationCapsuleContainerTouchHandler, MotionEvent motionEvent, float f) {
        notificationCapsuleContainerTouchHandler.vScroller.onVerticalUp(motionEvent, f);
        return Unit.INSTANCE;
    }

    public NotificationCapsuleContainerTouchHandler(Context context, NotificationCapsuleContainer notificationCapsuleContainer, NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, LockScreenNotificationExtStateDecider lockScreenNotificationExtStateDecider) {
        this.context = context;
        this.capsuleContainer = notificationCapsuleContainer;
        this.capsuleContainerController = notificationCapsuleContainerControllerImpl;
        this.stateController = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.notificationCapsuleInteractor = lazy3;
        this.extStateDecider = lockScreenNotificationExtStateDecider;
        CapsuleDataChangeInterceptor capsuleDataChangeInterceptor = new CapsuleDataChangeInterceptor("CapsuleContainerDragInterceptor");
        this.dataChangeInterceptor = capsuleDataChangeInterceptor;
        this.mActivePointerId = -1;
        this.motionTracker = new CapsuleMotionTracker(context);
        NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda2 notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda2 = new NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda2();
        notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.dragScaleHelper$delegate = LazyKt__LazyJVMKt.lazy(notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda2);
        CapsuleScrollerHorizontal capsuleScrollerHorizontal = new CapsuleScrollerHorizontal(this, notificationCapsuleContainer, capsuleDataChangeInterceptor);
        this.hScroller = capsuleScrollerHorizontal;
        this.vScroller = new CapsuleScrollerVertical(notificationCapsuleContainer, capsuleDataChangeInterceptor, capsuleScrollerHorizontal, notificationCapsuleContainerControllerImpl, lazy3, getDragScaleHelper(), lazy, lockScreenNotificationExtStateDecider);
        capsuleDataChangeInterceptor.register();
        this.mainHandler = new Handler(Looper.getMainLooper());
        NotificationCapsuleContainerTouchHandler$delayResetDataInterceptTask$1 notificationCapsuleContainerTouchHandler$delayResetDataInterceptTask$1 = new NotificationCapsuleContainerTouchHandler$delayResetDataInterceptTask$1();
        notificationCapsuleContainerTouchHandler$delayResetDataInterceptTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayResetDataInterceptTask = notificationCapsuleContainerTouchHandler$delayResetDataInterceptTask$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getBeingDragged() {
        return this.motionTracker.getBeingDragged();
    }

    private final ICapsuleDragEventHandler getDragScaleHelper() {
        return (ICapsuleDragEventHandler) this.dragScaleHelper$delegate.getValue();
    }

    public final void cancelCapsuleDragScale(String str) {
        getDragScaleHelper().onCancelDragScale(str);
    }

    public final void enableHorizontalScroll(boolean z, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("enableHorizontalScrollChanged: enable=", ", reason=", str, z, "NotificationCapsuleContainerScroller-->"));
        }
        this.enableHorizontalScroll = z;
    }

    public final CapsuleScrollerHorizontal getHScroller() {
        return this.hScroller;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMoveEvent(android.view.MotionEvent r8, boolean r9, kotlin.jvm.functions.Function1 r10, com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0 r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler.handleMoveEvent(android.view.MotionEvent, boolean, kotlin.jvm.functions.Function1, com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0):void");
    }

    public final void handleUpEvent(MotionEvent motionEvent, boolean z, Function1 function1, NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0 notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0, Function1 function12, Function1 function13) {
        if (!z) {
            if (getBeingDragged()) {
                CapsuleMotionTracker.MoveVelocityInfo moveVelocityInfoComputeCurrentVelocity = this.motionTracker.computeCurrentVelocity(motionEvent);
                if (moveVelocityInfoComputeCurrentVelocity.getHorizontalDragging()) {
                    if (function1 != null) {
                        ((AnonymousClass4) function1).invoke(Float.valueOf(moveVelocityInfoComputeCurrentVelocity.getXVelocity()));
                    }
                    LockScreenStatisticUtil.recordCapsuleCount(CapsuleViewExpandKtKt.childSizeExcludeImmersiveCard(this.capsuleContainer));
                } else if (notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0 != null) {
                    notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda0.invoke(Float.valueOf(moveVelocityInfoComputeCurrentVelocity.getYVelocity()));
                }
            } else {
                if (function12 != null && motionEvent.getActionMasked() == 1) {
                    LongClickHelper.INSTANCE.getClass();
                    if (SystemClock.uptimeMillis() - LongClickHelper.lastClickTime <= 2000 && !this.capsuleContainer.getAnimatorHelper().getStateAnimRunning()) {
                        CapsuleItemView capsuleItemView = this.draggerView;
                        if (capsuleItemView != null) {
                            if (this.capsuleContainer.getAnimatorHelper().getAmbientState().isHorizontalFling) {
                                CapsuleScrollerHorizontal capsuleScrollerHorizontal = this.hScroller;
                                NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3 notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3 = new NotificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3();
                                notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3.f$0 = this;
                                notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3.f$1 = function12;
                                VarHandle.storeStoreFence();
                                capsuleScrollerHorizontal.setPendingClickWhenFling(notificationCapsuleContainerTouchHandler$$ExternalSyntheticLambda3);
                            } else {
                                if (Companion.isQuickImmerToImmer((ILockScreenExtStateController) this.stateController.get())) {
                                    CapsuleItemView baseCard = this.capsuleContainer.getAnimatorHelper().getAmbientState().getBaseCard();
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                        Log.d("SystemUi--Notification", "NotificationCapsuleContainerScroller-->".concat("handleItemClickEvent：immer to immer:" + baseCard));
                                    }
                                    if (baseCard != null && function13 != null) {
                                        ((AnonymousClass7) function13).invoke(baseCard);
                                    }
                                }
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                    Log.d("SystemUi--Notification", "NotificationCapsuleContainerScroller-->".concat("handleItemClickEvent：normalClick:" + capsuleItemView));
                                }
                                ((AnonymousClass6) function12).invoke(capsuleItemView);
                            }
                        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "NotificationCapsuleContainerScroller-->handleItemClickEvent：normalClick:null");
                        }
                    }
                }
                this.dataChangeInterceptor.unIntercept();
            }
        }
        getDragScaleHelper().onCapsuleDragEnd(motionEvent);
        resetEventStatus();
        this.capsuleContainer.getParent().requestDisallowInterceptTouchEvent(false);
        this.capsuleContainer.requestCancelTouchFeedback(true);
    }

    public final void horizontalScrollTo(CapsuleDataOrderHandler.CapsuleNextModel capsuleNextModel, float f) {
        this.hScroller.autoScrollTo(capsuleNextModel, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void publishUnInterceptTask() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationCapsuleContainerScroller-->publishUnInterceptTask");
        }
        this.mainHandler.postDelayed(this.delayResetDataInterceptTask, 100L);
    }

    public final void resetEventStatus() {
        this.mActivePointerId = -1;
        this.motionHandled = false;
        this.draggerView = null;
        LongClickHelper.INSTANCE.getClass();
        LongClickHelper.lastClickTime = SystemClock.uptimeMillis();
        DraggableStateHelper.INSTANCE.reset("resetEventStatus");
        this.motionTracker.recycleVelocityTracker();
    }
}
