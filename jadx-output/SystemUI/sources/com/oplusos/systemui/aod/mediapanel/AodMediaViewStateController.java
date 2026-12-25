package com.oplusos.systemui.aod.mediapanel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.PowerManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.controller.WorkshopAodController;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.notification.mediapanel.widget.AodMediaPanelView;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderBase;
import com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderCollapse;
import com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderExpanded;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodMediaViewStateController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodMediaViewState";
    public boolean animating;
    private final AodMediaViewStateController$configChangeListener$1 configChangeListener;
    public Context context;
    public int curMode;
    public volatile int curState;
    public boolean rehearsing;
    public boolean shown;
    private final AodMediaViewStateHolderCollapse viewStateCollapse;
    private final AodMediaViewStateHolderExpanded viewStateExpanded;
    private PowerManager.WakeLock wakeLock;
    private final AodMediaViewStateAnimation animator = new AodMediaViewStateAnimation(this);
    private final CapsuleProgressAnimation progressAnimator = new CapsuleProgressAnimation(this, this);
    private final Set<AodMediaViewStateListener> _listeners = new CopyOnWriteArraySet();
    public int aodLayoutDirection = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class AodMediaViewStateAnimation extends ValueAnimator {
        private final AodMediaViewStateController aodMediaViewStateController;
        private AodMediaViewStateHolderBase curStateHolder;
        private AodMediaViewStateHolderBase oldStateHolder;
        private AodMediaControlPanel playerView;

        public AodMediaViewStateAnimation(AodMediaViewStateController aodMediaViewStateController) {
            this.aodMediaViewStateController = aodMediaViewStateController;
            setFloatValues(0.0f, 1.0f);
            setDuration(400L);
            addListener(new AnimatorListenerAdapter() { // from class: com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController.AodMediaViewStateAnimation.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    AodMediaViewStateAnimation.access$confirmEndState(AodMediaViewStateAnimation.this);
                    AodMediaViewStateAnimation.this.aodMediaViewStateController.setAnimating(false);
                    if (Intrinsics.areEqual(AodMediaViewStateAnimation.this.curStateHolder, aodMediaViewStateController.viewStateExpanded)) {
                        AodMediaStatisticUtil.setAodMediaStartUpExpandTime(false);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    AodMediaViewStateAnimation.this.aodMediaViewStateController.setAnimating(true);
                }
            });
            CapsuleProgressAnimation.AnonymousClass2 anonymousClass2 = new CapsuleProgressAnimation.AnonymousClass2(1);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            addUpdateListener(anonymousClass2);
            setInterpolator(new COUIMoveEaseInterpolator());
        }

        public static final void access$confirmEndState(AodMediaViewStateAnimation aodMediaViewStateAnimation) {
            aodMediaViewStateAnimation.aodMediaViewStateController.apply(aodMediaViewStateAnimation.playerView, AodMediaViewStateController.this.curState);
        }

        public final void animateTo(AodMediaControlPanel aodMediaControlPanel, AodMediaViewStateHolderBase aodMediaViewStateHolderBase, AodMediaViewStateHolderBase aodMediaViewStateHolderBase2) {
            if (aodMediaControlPanel == null) {
                return;
            }
            this.oldStateHolder = aodMediaViewStateHolderBase;
            this.curStateHolder = aodMediaViewStateHolderBase2;
            this.playerView = aodMediaControlPanel;
            start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AodMediaViewStateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class CapsuleProgressAnimation extends ValueAnimator {
        public boolean animating;
        private final AodMediaViewStateController aodMediaViewStateController;
        public boolean canceled;
        private Runnable endAction;
        private AodMediaControlPanel playerView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController$CapsuleProgressAnimation$2, reason: invalid class name */
        public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AodMediaPanelView playerView;
                switch (this.$r8$classId) {
                    case 0:
                        AodMediaControlPanel aodMediaControlPanel = ((CapsuleProgressAnimation) this.this$0).playerView;
                        if (aodMediaControlPanel != null && (playerView = aodMediaControlPanel.getPlayerView()) != null) {
                            playerView.mProgressGoingFraction = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            playerView.invalidate();
                            break;
                        }
                        break;
                    default:
                        if (((AodMediaViewStateAnimation) this.this$0).curStateHolder != null && ((AodMediaViewStateAnimation) this.this$0).curStateHolder != null) {
                            if (!Intrinsics.areEqual(((AodMediaViewStateAnimation) this.this$0).oldStateHolder, ((AodMediaViewStateAnimation) this.this$0).curStateHolder)) {
                                AodMediaViewStateHolderBase aodMediaViewStateHolderBase = ((AodMediaViewStateAnimation) this.this$0).oldStateHolder;
                                aodMediaViewStateHolderBase.getClass();
                                AodMediaControlPanel aodMediaControlPanel2 = ((AodMediaViewStateAnimation) this.this$0).playerView;
                                AodMediaViewStateHolderBase aodMediaViewStateHolderBase2 = ((AodMediaViewStateAnimation) this.this$0).curStateHolder;
                                aodMediaViewStateHolderBase2.getClass();
                                aodMediaViewStateHolderBase.transitionStateTo(aodMediaControlPanel2, aodMediaViewStateHolderBase2, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                                break;
                            } else {
                                valueAnimator.cancel();
                                break;
                            }
                        } else {
                            valueAnimator.cancel();
                            break;
                        }
                        break;
                }
            }
        }

        public CapsuleProgressAnimation(AodMediaViewStateController aodMediaViewStateController, AodMediaViewStateController aodMediaViewStateController2) {
            this.aodMediaViewStateController = aodMediaViewStateController2;
            setFloatValues(0.0f, 1.0f);
            addListener(new AnimatorListenerAdapter() { // from class: com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController.CapsuleProgressAnimation.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    CapsuleProgressAnimation.this.canceled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    AodMediaPanelView playerView;
                    super.onAnimationEnd(animator);
                    CapsuleProgressAnimation.this.setAnimating(false);
                    AodMediaControlPanel aodMediaControlPanel = CapsuleProgressAnimation.this.playerView;
                    if (aodMediaControlPanel != null && (playerView = aodMediaControlPanel.getPlayerView()) != null) {
                        playerView.mProgressGoingFraction = 0.0f;
                        playerView.invalidate();
                    }
                    CapsuleProgressAnimation capsuleProgressAnimation = CapsuleProgressAnimation.this;
                    if (capsuleProgressAnimation.canceled) {
                        capsuleProgressAnimation.canceled = false;
                        return;
                    }
                    Runnable runnable = capsuleProgressAnimation.endAction;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    CapsuleProgressAnimation.this.setAnimating(true);
                    CapsuleProgressAnimation.this.canceled = false;
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            addUpdateListener(anonymousClass2);
        }

        public final boolean getAnimating() {
            return this.animating;
        }

        public final void setAnimating(boolean z) {
            this.animating = z;
        }

        public final void start(AodMediaControlPanel aodMediaControlPanel, long j, Runnable runnable) {
            this.playerView = aodMediaControlPanel;
            this.endAction = runnable;
            setDuration(j);
            start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public AodMediaViewStateController(Context context, ConfigurationController configurationController, AodMediaViewStateHolderCollapse aodMediaViewStateHolderCollapse, AodMediaViewStateHolderExpanded aodMediaViewStateHolderExpanded) {
        this.viewStateCollapse = aodMediaViewStateHolderCollapse;
        this.viewStateExpanded = aodMediaViewStateHolderExpanded;
        this.context = AodUtils.getFixContext(context);
        AodMediaViewStateController$configChangeListener$1 aodMediaViewStateController$configChangeListener$1 = new AodMediaViewStateController$configChangeListener$1();
        aodMediaViewStateController$configChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeListener = aodMediaViewStateController$configChangeListener$1;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.context.getSystemService("power")).newWakeLock(1, "AodService:wakeLock");
        this.wakeLock = wakeLockNewWakeLock;
        if (wakeLockNewWakeLock != null) {
            wakeLockNewWakeLock.setReferenceCounted(false);
        }
        configurationController.addCallback(aodMediaViewStateController$configChangeListener$1);
    }

    public final void addAodClockView(AodClockLayout aodClockLayout) {
        this.viewStateExpanded.addAodClockView(aodClockLayout);
        this.viewStateCollapse.addAodClockView(aodClockLayout);
    }

    public final void addListener(AodMediaViewStateListener aodMediaViewStateListener) {
        this._listeners.add(aodMediaViewStateListener);
        ((WorkshopAodController) aodMediaViewStateListener).onStateChanged(this.curState);
    }

    public final void addTransListener(AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            ArrayList<Animator.AnimatorListener> listeners = this.animator.getListeners();
            if (listeners == null || !listeners.contains(animatorListenerAdapter)) {
                this.animator.addListener(animatorListenerAdapter);
            }
        }
    }

    public final void apply(AodMediaControlPanel aodMediaControlPanel, int i) {
        if ((aodMediaControlPanel != null ? aodMediaControlPanel.getPlayerView() : null) == null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "apply: playerView == null, return!!!");
        }
        if (i == 1) {
            this.viewStateExpanded.applyViewState(aodMediaControlPanel);
        } else {
            this.viewStateCollapse.applyViewState(aodMediaControlPanel);
        }
    }

    public final void cancelCapsuleProgressAnim(String str) {
        if (this.progressAnimator.getAnimating()) {
            OplusNotificationLogger.logAodMediaPanelNormal(TAG, "cancelCapsuleProgressAnim, cause=" + str);
            this.progressAnimator.cancel();
        }
    }

    public final void cancelTransTo() {
        if (this.animating && this.animator.isRunning()) {
            this.animator.cancel();
        }
    }

    public final boolean getAnimating() {
        return this.animating;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getCurMode() {
        return this.curMode;
    }

    public final int getCurState() {
        return this.curState;
    }

    public final boolean getRehearsing() {
        return this.rehearsing;
    }

    public final boolean getShown() {
        return this.shown;
    }

    public final void removeAodClickLayout() {
        this.viewStateExpanded.removeAodClickLayout();
        this.viewStateCollapse.removeAodClickLayout();
    }

    public final void removeListener(AodMediaViewStateListener aodMediaViewStateListener) {
        this._listeners.remove(aodMediaViewStateListener);
    }

    public final void removeTransListener(AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList<Animator.AnimatorListener> listeners;
        if (animatorListenerAdapter == null || (listeners = this.animator.getListeners()) == null || !listeners.contains(animatorListenerAdapter)) {
            return;
        }
        this.animator.removeListener(animatorListenerAdapter);
    }

    public final void requestWakeLockInMode() {
        boolean z = this.curMode == 2;
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (z) {
            if (wakeLock != null) {
                wakeLock.acquire(5000L);
            }
            KgdLogUtil.i(TAG, "acquire wakelock");
        } else {
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock2 = this.wakeLock;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
            KgdLogUtil.i(TAG, "release wakelock");
        }
    }

    public final void setAnimating(boolean z) {
        this.animating = z;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setCurMode(int i) {
        this.curMode = i;
    }

    public final void setCurState(int i) {
        boolean z = this.curState != i;
        this.curState = i;
        if (z) {
            Iterator<T> it = this._listeners.iterator();
            while (it.hasNext()) {
                ((WorkshopAodController) ((AodMediaViewStateListener) it.next())).onStateChanged(i);
            }
        }
    }

    public final void setLayoutDirection(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            this.aodLayoutDirection = iIntValue;
            OplusNotificationLogger.logAodMediaPanel(TAG, "setLayoutDirection = " + iIntValue);
        }
    }

    public final void setRehearsing(boolean z) {
        this.rehearsing = z;
    }

    public final void setShown(boolean z) {
        this.shown = z;
    }

    public final void shouldReloadResIfNeed() {
        AodMediaViewStateHolderCollapse aodMediaViewStateHolderCollapse = this.viewStateCollapse;
        if (aodMediaViewStateHolderCollapse.shouldReloadRes) {
            aodMediaViewStateHolderCollapse.shouldReloadRes = false;
            aodMediaViewStateHolderCollapse.initDimen(aodMediaViewStateHolderCollapse.context);
            aodMediaViewStateHolderCollapse.initProp(aodMediaViewStateHolderCollapse.context);
        }
        AodMediaViewStateHolderExpanded aodMediaViewStateHolderExpanded = this.viewStateExpanded;
        if (aodMediaViewStateHolderExpanded.shouldReloadRes) {
            aodMediaViewStateHolderExpanded.shouldReloadRes = false;
            aodMediaViewStateHolderExpanded.initDimen(aodMediaViewStateHolderExpanded.context);
            aodMediaViewStateHolderExpanded.initProp(aodMediaViewStateHolderExpanded.context);
        }
    }

    public final void startCapsuleProgressAnim(AodMediaControlPanel aodMediaControlPanel, long j, Runnable runnable, String str) {
        if (this.progressAnimator.getAnimating()) {
            return;
        }
        OplusNotificationLogger.logAodMediaPanelNormal(TAG, "startCapsuleProgressAnim, cause=" + str);
        this.progressAnimator.start(aodMediaControlPanel, j, runnable);
    }

    public final void transitionTo(AodMediaControlPanel aodMediaControlPanel, int i, int i2) {
        AodMediaViewStateHolderBase aodMediaViewStateHolderBase;
        AodMediaViewStateHolderBase aodMediaViewStateHolderBase2;
        if ((aodMediaControlPanel != null ? aodMediaControlPanel.getPlayerView() : null) == null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "transitionTo: playerView == null, return!!!");
            return;
        }
        if (i == 0) {
            aodMediaViewStateHolderBase = this.viewStateCollapse;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m("not a legal view state");
                return;
            }
            aodMediaViewStateHolderBase = this.viewStateExpanded;
        }
        if (i2 == 0) {
            aodMediaViewStateHolderBase2 = this.viewStateCollapse;
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m("not a legal view state");
                return;
            }
            aodMediaViewStateHolderBase2 = this.viewStateExpanded;
        }
        this.animator.animateTo(aodMediaControlPanel, aodMediaViewStateHolderBase, aodMediaViewStateHolderBase2);
    }
}
