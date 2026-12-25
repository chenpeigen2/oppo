package com.android.systemui.statusbar.notification;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.animation.Interpolator;
import androidx.core.animation.ObjectAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.PulseExpansionInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationsKeyguardInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.oplus.systemui.notification.NotificationExtFlag;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationWakeUpCoordinator implements OnHeadsUpChangedListener, StatusBarStateController.StateListener, ShadeExpansionListener, Dumpable {
    public static final Companion Companion = new Companion();
    private static final NotificationWakeUpCoordinator$Companion$notificationVisibility$1 notificationVisibility = new NotificationWakeUpCoordinator$Companion$notificationVisibility$1("notificationVisibility");
    private final KeyguardBypassController bypassController;
    private final NotificationWakeUpCoordinator$bypassStateChangedListener$1 bypassStateChangedListener;
    public boolean collapsedEnoughToHide;
    private final CommunalInteractor communalInteractor;
    private final DozeParameters dozeParameters;
    public boolean fullyAwake;
    private Float hardDozeAmountOverride;
    private final HeadsUpManager headsUpManager;
    public float inputEasedDozeAmount;
    public float inputLinearDozeAmount;
    public float linearVisibilityAmount;
    private final NotificationWakeUpCoordinatorLogger logger;
    public boolean notificationsFullyHidden;
    public boolean notificationsVisible;
    public boolean notificationsVisibleForExpansion;
    private final NotificationsKeyguardInteractor notifsKeyguardInteractor;
    public float outputEasedDozeAmount;
    public float outputLinearDozeAmount;
    public boolean pulseExpanding;
    private final PulseExpansionInteractor pulseExpansionInteractor;
    public boolean pulsing;
    private final ScreenOffAnimationController screenOffAnimationController;
    public NotificationStackScrollLayoutController stackScrollerController;
    private final StatusBarStateController statusBarStateController;
    public float visibilityAmount;
    private ObjectAnimator visibilityAnimator;
    public boolean wakingUp;
    public boolean willWakeUp;
    public Interpolator visibilityInterpolator = Interpolators.FAST_OUT_SLOW_IN_REVERSE;
    private String hardDozeAmountOverrideSource = "n/a";
    private final Interpolator dozeAmountInterpolator = Interpolators.FAST_OUT_SLOW_IN;
    private final Set<NotificationEntry> entrySetToClearWhenFinished = new LinkedHashSet();
    private final ArrayList<WakeUpListener> wakeUpListeners = new ArrayList<>();
    public int state = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements WakeUpListener {
        public /* synthetic */ NotificationWakeUpCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator.WakeUpListener
        public final void onFullyHiddenChanged(boolean z) {
            if (z) {
                NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.this$0;
                if (notificationWakeUpCoordinator.notificationsVisibleForExpansion) {
                    notificationWakeUpCoordinator.setNotificationsVisibleForExpansion(false, false, false);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ NotificationWakeUpCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.this$0;
                Companion companion = NotificationWakeUpCoordinator.Companion;
                if (!notificationWakeUpCoordinator.overrideDozeAmountIfCommunalShowing()) {
                    notificationWakeUpCoordinator.maybeClearHardDozeAmountOverrideHidingNotifs();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationWakeUpCoordinator.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsIdleOnCommunal = NotificationWakeUpCoordinator.this.communalInteractor.isIdleOnCommunal();
                NotificationWakeUpCoordinator notificationWakeUpCoordinator = NotificationWakeUpCoordinator.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = notificationWakeUpCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsIdleOnCommunal.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface WakeUpListener {
        default void onFullyHiddenChanged(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator$setStackScroller$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC16391 implements Runnable {
        public /* synthetic */ NotificationWakeUpCoordinator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0.stackScrollerController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            boolean zIsPulseExpanding = notificationStackScrollLayoutController.mView.mAmbientState.isPulseExpanding();
            NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.this$0;
            int i = 0;
            boolean z = zIsPulseExpanding != notificationWakeUpCoordinator.pulseExpanding;
            notificationWakeUpCoordinator.pulseExpanding = zIsPulseExpanding;
            if (z) {
                ArrayList arrayList = notificationWakeUpCoordinator.wakeUpListeners;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((WakeUpListener) obj).getClass();
                }
                this.this$0.pulseExpansionInteractor.setPulseExpanding(this.this$0.pulseExpanding);
            }
        }
    }

    public NotificationWakeUpCoordinator(CoroutineScope coroutineScope, DumpManager dumpManager, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController, KeyguardBypassController keyguardBypassController, DozeParameters dozeParameters, ScreenOffAnimationController screenOffAnimationController, NotificationWakeUpCoordinatorLogger notificationWakeUpCoordinatorLogger, NotificationsKeyguardInteractor notificationsKeyguardInteractor, CommunalInteractor communalInteractor, PulseExpansionInteractor pulseExpansionInteractor) {
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = statusBarStateController;
        this.bypassController = keyguardBypassController;
        this.dozeParameters = dozeParameters;
        this.screenOffAnimationController = screenOffAnimationController;
        this.logger = notificationWakeUpCoordinatorLogger;
        this.notifsKeyguardInteractor = notificationsKeyguardInteractor;
        this.communalInteractor = communalInteractor;
        this.pulseExpansionInteractor = pulseExpansionInteractor;
        NotificationWakeUpCoordinator$bypassStateChangedListener$1 notificationWakeUpCoordinator$bypassStateChangedListener$1 = new NotificationWakeUpCoordinator$bypassStateChangedListener$1();
        notificationWakeUpCoordinator$bypassStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bypassStateChangedListener = notificationWakeUpCoordinator$bypassStateChangedListener$1;
        dumpManager.registerDumpable(this);
        headsUpManager.addListener(this);
        statusBarStateController.addCallback(this);
        keyguardBypassController.registerOnBypassStateChangedListener(notificationWakeUpCoordinator$bypassStateChangedListener$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        addListener(anonymousClass1);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(null), 7);
    }

    public static /* synthetic */ void getDozeAmountInterpolator$annotations() {
    }

    public static /* synthetic */ void getStatusBarState$annotations() {
    }

    private final void setNotificationsFullyHidden(boolean z) {
        if (this.notificationsFullyHidden != z) {
            this.notificationsFullyHidden = z;
            ArrayList<WakeUpListener> arrayList = this.wakeUpListeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                WakeUpListener wakeUpListener = arrayList.get(i);
                i++;
                wakeUpListener.onFullyHiddenChanged(z);
            }
            this.notifsKeyguardInteractor.setNotificationsFullyHidden(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisibilityAmount(float f) {
        this.logger.logSetVisibilityAmount(f);
        this.linearVisibilityAmount = f;
        this.visibilityAmount = this.visibilityInterpolator.getInterpolation(f);
        if (this.outputLinearDozeAmount == 0.0f || this.linearVisibilityAmount == 0.0f) {
            Iterator<T> it = this.entrySetToClearWhenFinished.iterator();
            while (it.hasNext()) {
                ((NotificationEntry) it.next()).setHeadsUpAnimatingAway(false);
            }
            this.entrySetToClearWhenFinished.clear();
        }
        updateHideAmount();
    }

    public final void addListener(WakeUpListener wakeUpListener) {
        this.wakeUpListeners.add(wakeUpListener);
    }

    public final boolean clearHardDozeAmountOverride() {
        if (this.hardDozeAmountOverride == null) {
            return false;
        }
        this.hardDozeAmountOverride = null;
        this.hardDozeAmountOverrideSource = FileProvider$$ExternalSyntheticOutline0.m("Cleared: ", this.hardDozeAmountOverrideSource);
        updateDozeAmount();
        return true;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("inputLinearDozeAmount: ", this.inputLinearDozeAmount, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("inputEasedDozeAmount: ", this.inputEasedDozeAmount, printWriter);
        printWriter.println("hardDozeAmountOverride: " + this.hardDozeAmountOverride);
        ActionReceiver$$ExternalSyntheticOutline1.m("hardDozeAmountOverrideSource: ", this.hardDozeAmountOverrideSource, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("outputLinearDozeAmount: ", this.outputLinearDozeAmount, printWriter);
        printWriter.println("outputEasedDozeAmount: " + this.outputEasedDozeAmount);
        printWriter.println("notificationVisibleAmount: 0.0");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "notificationsVisible: ", this.notificationsVisible);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "notificationsVisibleForExpansion: ", this.notificationsVisibleForExpansion);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("visibilityAmount: ", this.visibilityAmount, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("linearVisibilityAmount: ", this.linearVisibilityAmount, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "pulseExpanding: ", this.pulseExpanding);
        printWriter.println("state: ".concat(StatusBarState.toString(this.state)));
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "fullyAwake: ", this.fullyAwake);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "wakingUp: ", this.wakingUp);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "willWakeUp: ", this.willWakeUp);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "collapsedEnoughToHide: ", this.collapsedEnoughToHide);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "pulsing: ", this.pulsing);
        printWriter.println("notificationsFullyHidden: " + this.notificationsFullyHidden);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "canShowPulsingHuns: ", getCanShowPulsingHuns());
    }

    public final boolean getCanShowPulsingHuns() {
        boolean z = this.pulsing;
        if (!this.bypassController.getBypassEnabled()) {
            return z;
        }
        boolean z2 = true;
        if (!z && ((!this.wakingUp && !this.willWakeUp && !this.fullyAwake) || this.statusBarStateController.getState() != 1)) {
            z2 = false;
        }
        if (this.collapsedEnoughToHide) {
            return false;
        }
        return z2;
    }

    public final Interpolator getDozeAmountInterpolator() {
        return this.dozeAmountInterpolator;
    }

    public final boolean getFullyAwake() {
        return this.fullyAwake;
    }

    public final boolean getNotificationsFullyHidden() {
        return this.notificationsFullyHidden;
    }

    public final boolean getPulsing() {
        return this.pulsing;
    }

    public final int getStatusBarState() {
        return this.state;
    }

    public final boolean getWakingUp() {
        return this.wakingUp;
    }

    public final boolean getWillWakeUp() {
        return this.willWakeUp;
    }

    public final void maybeClearHardDozeAmountOverrideHidingNotifs() {
        if (Intrinsics.areEqual(this.hardDozeAmountOverride, 1.0f)) {
            boolean z = this.statusBarStateController.getState() == 1;
            boolean zIsDozing = this.statusBarStateController.isDozing();
            boolean bypassEnabled = this.bypassController.getBypassEnabled();
            boolean zBooleanValue = ((Boolean) this.communalInteractor.isIdleOnCommunal().getValue()).booleanValue();
            boolean zOverrideNotificationsFullyDozingOnKeyguard = this.screenOffAnimationController.overrideNotificationsFullyDozingOnKeyguard();
            boolean z2 = ((z && zIsDozing) || bypassEnabled || zOverrideNotificationsFullyDozingOnKeyguard || zBooleanValue) ? false : true;
            this.logger.logMaybeClearHardDozeAmountOverrideHidingNotifs(z2, z, zIsDozing, bypassEnabled, zBooleanValue, zOverrideNotificationsFullyDozingOnKeyguard);
            if (z2) {
                clearHardDozeAmountOverride();
            }
        }
    }

    public final void notifyAnimationStart(boolean z) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        float f = notificationStackScrollLayout.mInterpolatedHideAmount;
        if (f == 0.0f || f == 1.0f) {
            notificationStackScrollLayout.mBackgroundXFactor = !z ? 1.8f : 1.5f;
            notificationStackScrollLayout.mHideXInterpolator = !z ? Interpolators.FAST_OUT_SLOW_IN_REVERSE : Interpolators.FAST_OUT_SLOW_IN;
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        this.logger.logOnDozeAmountChanged(f, f2);
        this.inputLinearDozeAmount = f;
        this.inputEasedDozeAmount = f2;
        if (this.screenOffAnimationController.overrideNotificationsFullyDozingOnKeyguard()) {
            setHardDozeAmountOverride("Override: animating screen off", true);
        } else {
            if (overrideDozeAmountIfBypass() || overrideDozeAmountIfCommunalShowing() || clearHardDozeAmountOverride()) {
                return;
            }
            updateDozeAmount();
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        if (z) {
            setNotificationsVisible(false, false, false);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        boolean zShouldAnimateVisibility = shouldAnimateVisibility();
        if (z) {
            if (this.entrySetToClearWhenFinished.contains(notificationEntry)) {
                this.entrySetToClearWhenFinished.remove(notificationEntry);
                notificationEntry.setHeadsUpAnimatingAway(false);
            }
        } else if (this.outputLinearDozeAmount != 0.0f && this.linearVisibilityAmount != 0.0f) {
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            if (expandableNotificationRow != null && expandableNotificationRow.mDismissed) {
                zShouldAnimateVisibility = false;
            } else if (!this.wakingUp && !this.willWakeUp) {
                notificationEntry.setHeadsUpAnimatingAway(true);
                this.entrySetToClearWhenFinished.add(notificationEntry);
            }
        }
        updateNotificationVisibility(zShouldAnimateVisibility, false);
    }

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        float fraction = shadeExpansionChangeEvent.getFraction();
        boolean z = this.collapsedEnoughToHide;
        boolean z2 = fraction <= 0.9f;
        if (z2 != z) {
            boolean canShowPulsingHuns = getCanShowPulsingHuns();
            this.collapsedEnoughToHide = z2;
            boolean canShowPulsingHuns2 = getCanShowPulsingHuns();
            this.logger.logOnPanelExpansionChanged(z, z2, fraction, canShowPulsingHuns, canShowPulsingHuns2);
            if (!canShowPulsingHuns || canShowPulsingHuns2) {
                return;
            }
            updateNotificationVisibility(true, true);
            this.headsUpManager.releaseAllImmediately("WakeUp expansion changed");
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.logger.logOnStateChanged(i, this.state);
        if (this.state == 0 && i == 0) {
            setHardDozeAmountOverride("Override: Shade->Shade (lock cancelled by unlock)", false);
            this.state = i;
            return;
        }
        if (this.screenOffAnimationController.overrideNotificationsFullyDozingOnKeyguard()) {
            setHardDozeAmountOverride("Override: animating screen off", true);
            this.state = i;
        } else if (overrideDozeAmountIfBypass()) {
            this.state = i;
        } else if (overrideDozeAmountIfCommunalShowing()) {
            this.state = i;
        } else {
            maybeClearHardDozeAmountOverrideHidingNotifs();
            this.state = i;
        }
    }

    public final boolean overrideDozeAmountIfBypass() {
        if (!this.bypassController.getBypassEnabled()) {
            return false;
        }
        if (this.statusBarStateController.getState() == 1) {
            setHardDozeAmountOverride("Override: bypass (keyguard)", true);
        } else {
            setHardDozeAmountOverride("Override: bypass (shade)", false);
        }
        return true;
    }

    public final boolean overrideDozeAmountIfCommunalShowing() {
        if (!((Boolean) this.communalInteractor.isIdleOnCommunal().getValue()).booleanValue()) {
            return false;
        }
        if (this.statusBarStateController.getState() == 1) {
            setHardDozeAmountOverride("Override: communal (keyguard)", true);
        } else {
            setHardDozeAmountOverride("Override: communal (shade)", false);
        }
        return true;
    }

    public final void removeListener(WakeUpListener wakeUpListener) {
        this.wakeUpListeners.remove(wakeUpListener);
    }

    public final void setFullyAwake(boolean z) {
        this.fullyAwake = z;
    }

    public final void setHardDozeAmountOverride(String str, boolean z) {
        this.logger.logSetDozeAmountOverride(z, str);
        Float f = this.hardDozeAmountOverride;
        Float fValueOf = Float.valueOf(z ? 1.0f : 0.0f);
        this.hardDozeAmountOverride = fValueOf;
        this.hardDozeAmountOverrideSource = str;
        if (Intrinsics.areEqual(f, fValueOf)) {
            return;
        }
        updateDozeAmount();
    }

    public final void setNotificationsVisible(boolean z, boolean z2, boolean z3) {
        if (this.notificationsVisible == z) {
            return;
        }
        this.notificationsVisible = z;
        ObjectAnimator objectAnimator = this.visibilityAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!z2) {
            setVisibilityAmount(z ? 1.0f : 0.0f);
            return;
        }
        notifyAnimationStart(z);
        boolean z4 = this.notificationsVisible;
        this.visibilityInterpolator = z4 ? Interpolators.TOUCH_RESPONSE : Interpolators.FAST_OUT_SLOW_IN_REVERSE;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, notificationVisibility, z4 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.LINEAR);
        objectAnimatorOfFloat.setDuration(z3 ? 333L : 500L);
        objectAnimatorOfFloat.start();
        this.visibilityAnimator = objectAnimatorOfFloat;
    }

    public final void setNotificationsVisibleForExpansion(boolean z, boolean z2, boolean z3) {
        this.notificationsVisibleForExpansion = z;
        updateNotificationVisibility(z2, z3);
        if (z || !this.notificationsVisible) {
            return;
        }
        this.headsUpManager.releaseAllImmediately("WakeUp setNotifVis");
    }

    public final void setPulsing(boolean z) {
        this.pulsing = z;
        if (z) {
            updateNotificationVisibility(shouldAnimateVisibility(), false);
        }
    }

    public final void setStackScroller(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.stackScrollerController = notificationStackScrollLayoutController;
        this.pulseExpanding = notificationStackScrollLayoutController.mView.mAmbientState.isPulseExpanding();
        RunnableC16391 runnableC16391 = new RunnableC16391();
        runnableC16391.this$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController.setOnPulseHeightChangedListener(runnableC16391);
    }

    public final void setWakingUp(boolean z) {
        this.wakingUp = z;
        this.logger.logSetWakingUp(z);
        setWillWakeUp(false);
        if (z) {
            if (this.notificationsVisible && !this.notificationsVisibleForExpansion && !this.bypassController.getBypassEnabled()) {
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
                if (notificationStackScrollLayoutController == null) {
                    notificationStackScrollLayoutController = null;
                }
                NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
                notificationStackScrollLayout.setPulseHeight(notificationStackScrollLayout.getWakeUpHeight());
                int childCount = notificationStackScrollLayout.getChildCount();
                float translationY = -1.0f;
                boolean z2 = true;
                for (int i = 0; i < childCount; i++) {
                    ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i);
                    if (expandableView.getVisibility() != 8) {
                        boolean z3 = expandableView == notificationStackScrollLayout.mShelf;
                        if ((expandableView instanceof ExpandableNotificationRow) || z3) {
                            if (expandableView.getVisibility() != 0 || z3) {
                                if (!z2) {
                                    if (NotificationExtFlag.USE_OPLUS_PHYSICAL) {
                                        OplusPhysicsPropertyAnimator.setProperty(expandableView, OplusPhysicsPropertyAnimator.Y_TRANSLATION, translationY);
                                    } else {
                                        PhysicsPropertyAnimator.setProperty(expandableView, PhysicsPropertyAnimator.Y_TRANSLATION, translationY);
                                    }
                                }
                            } else if (z2) {
                                translationY = (expandableView.getTranslationY() + expandableView.getActualHeight()) - notificationStackScrollLayout.mShelf.getIntrinsicHeight();
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (!this.bypassController.getBypassEnabled() || this.notificationsVisible) {
                return;
            }
            updateNotificationVisibility(shouldAnimateVisibility(), false);
        }
    }

    public final void setWillWakeUp(boolean z) {
        if (z && this.outputLinearDozeAmount == 0.0f) {
            return;
        }
        this.willWakeUp = z;
    }

    public final boolean shouldAnimateVisibility() {
        return this.dozeParameters.getAlwaysOn() && !this.dozeParameters.getDisplayNeedsBlanking();
    }

    public final void updateDozeAmount() {
        Float f = this.hardDozeAmountOverride;
        float fFloatValue = f != null ? f.floatValue() : this.inputLinearDozeAmount;
        float f2 = this.outputLinearDozeAmount;
        boolean z = f2 == fFloatValue;
        boolean z2 = !z;
        if (fFloatValue != 1.0f && fFloatValue != 0.0f && (f2 == 0.0f || f2 == 1.0f)) {
            notifyAnimationStart(f2 == 1.0f);
        }
        this.outputLinearDozeAmount = fFloatValue;
        this.outputEasedDozeAmount = this.dozeAmountInterpolator.getInterpolation(fFloatValue);
        this.logger.logUpdateDozeAmount(this.inputLinearDozeAmount, this.hardDozeAmountOverride, this.outputLinearDozeAmount, this.statusBarStateController.getState(), z2);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        notificationStackScrollLayoutController.setDozeAmount(this.outputEasedDozeAmount);
        updateHideAmount();
        if (z || this.outputLinearDozeAmount != 0.0f) {
            return;
        }
        setNotificationsVisible(false, false, false);
        setNotificationsVisibleForExpansion(false, false, false);
    }

    public final void updateHideAmount() {
        float fMin = Math.min(1.0f - this.linearVisibilityAmount, this.outputLinearDozeAmount);
        float fMin2 = Math.min(1.0f - this.visibilityAmount, this.outputEasedDozeAmount);
        this.logger.logSetHideAmount(fMin);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mLinearHideAmount = fMin;
        notificationStackScrollLayout.mInterpolatedHideAmount = fMin2;
        boolean zIsFullyHidden = notificationStackScrollLayout.mAmbientState.isFullyHidden();
        boolean zIsHiddenAtAll = notificationStackScrollLayout.mAmbientState.isHiddenAtAll();
        notificationStackScrollLayout.mAmbientState.setHideAmount(fMin2);
        boolean zIsFullyHidden2 = notificationStackScrollLayout.mAmbientState.isFullyHidden();
        boolean zIsHiddenAtAll2 = notificationStackScrollLayout.mAmbientState.isHiddenAtAll();
        if (zIsFullyHidden2 != zIsFullyHidden) {
            notificationStackScrollLayout.updateVisibility$10();
            notificationStackScrollLayout.resetAllSwipeState();
        }
        if (!zIsHiddenAtAll && zIsHiddenAtAll2) {
            notificationStackScrollLayout.resetExposedMenuView$1();
        }
        if (zIsFullyHidden2 != zIsFullyHidden || zIsHiddenAtAll != zIsHiddenAtAll2) {
            notificationStackScrollLayout.invalidateOutline();
        }
        notificationStackScrollLayout.updateAlgorithmHeightAndPadding();
        notificationStackScrollLayout.requestChildrenUpdate$1();
        notificationStackScrollLayout.updateOwnTranslationZ();
        setNotificationsFullyHidden(fMin == 1.0f);
    }

    public final void updateNotificationVisibility(boolean z, boolean z2) {
        boolean z3 = (this.notificationsVisibleForExpansion || this.headsUpManager.hasNotifications()) && getCanShowPulsingHuns();
        if (z3 || !this.notificationsVisible || (!(this.wakingUp || this.willWakeUp) || this.outputLinearDozeAmount == 0.0f)) {
            setNotificationsVisible(z3, z, z2);
        }
    }
}
