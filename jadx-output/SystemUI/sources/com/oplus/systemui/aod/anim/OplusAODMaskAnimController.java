package com.oplus.systemui.aod.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.animation.AnimatorKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.OplusKgdMaskInteractorEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodBlackLayout;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAODMaskAnimController {
    public static final Companion Companion = new Companion();
    private static final String LOG_TAG_SHADE_RESHOW = "[ShadeReshowPending]";
    private static final String TAG = "OplusAODMaskAnimController";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile OplusAODMaskAnimController instance;
    private AodBlackLayout aodBlackLayout;
    public volatile boolean dimmingPausedForRotation;
    public volatile boolean iSAodBlackLayoutShow;
    private ObjectAnimator interruptedMaskRollbackAnimator;
    public volatile boolean isWakingUpAnimRunning;
    private View mAODMask;
    private AnimatorSet mAodMaskAnimSet;
    private IAodMaskAnimatorProcessListener mAodMaskAnimatorProcessListener;
    private Context mContext;
    private View pendingMaskDrawTarget;
    private Runnable pendingMaskDrawTimeout;
    private ViewTreeObserver.OnDrawListener pendingMaskOnDrawListener;
    public int shadeReshowGeneration;
    private List<Animator> mAodMaskAnimList = new ArrayList();
    private final ArrayList<PendingShadeReshowAction> pendingShadeReshowActions = new ArrayList<>();
    public volatile boolean maskBlackFirstFrameDrawn = true;
    private AnimState mAnimState = AnimState.ANIM_STATE_IDLE;
    public int mAODMaskAnimType = -1;
    public volatile int aodMaskAnimByScene = 4;
    private final IOplusGcSupressionExt mOplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
    private final OplusAODMaskAnimController$maskAlphaProperty$1 maskAlphaProperty = new OplusAODMaskAnimController$maskAlphaProperty$1(Float.TYPE, "maskAlpha");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AnimState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimState[] $VALUES;
        public static final AnimState ANIM_STATE_IDLE;
        public static final AnimState ANIM_STATE_PAUSED;
        public static final AnimState ANIM_STATE_PREPARED;
        public static final AnimState ANIM_STATE_RUNNING;
        public static final AnimState ANIM_STATE_STOPPED;

        static {
            AnimState animState = new AnimState("ANIM_STATE_IDLE", 0);
            ANIM_STATE_IDLE = animState;
            AnimState animState2 = new AnimState("ANIM_STATE_PREPARED", 1);
            ANIM_STATE_PREPARED = animState2;
            AnimState animState3 = new AnimState("ANIM_STATE_RUNNING", 2);
            ANIM_STATE_RUNNING = animState3;
            AnimState animState4 = new AnimState("ANIM_STATE_PAUSED", 3);
            ANIM_STATE_PAUSED = animState4;
            AnimState animState5 = new AnimState("ANIM_STATE_STOPPED", 4);
            ANIM_STATE_STOPPED = animState5;
            AnimState[] animStateArr = {animState, animState2, animState3, animState4, animState5};
            $VALUES = animStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnimState valueOf(String str) {
            return (AnimState) Enum.valueOf(AnimState.class, str);
        }

        public static AnimState[] values() {
            return (AnimState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusAODMaskAnimController getInstance(Context context) {
            if (OplusAODMaskAnimController.instance == null) {
                synchronized (this) {
                    if (OplusAODMaskAnimController.instance == null) {
                        OplusAODMaskAnimController.instance = new OplusAODMaskAnimController(context.getApplicationContext());
                    }
                }
            }
            OplusAODMaskAnimController oplusAODMaskAnimController = OplusAODMaskAnimController.instance;
            oplusAODMaskAnimController.getClass();
            return oplusAODMaskAnimController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IAodMaskAnimatorProcessListener {
        void onAnimationEnd();

        void onMaskDimmingInAnimationEnd();

        void onMaskDimmingInAnimationStart();

        default void onMaskOffForRealAodInAnimationEnd() {
        }

        default void onMaskOffForRealAodInAnimationStart() {
        }

        default void onMaskOffForRealAodOutAnimationEnd() {
        }

        default void onMaskOffForRealAodOutAnimationResume() {
        }

        default void onMaskOffForRealAodOutAnimationStart(long j) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PendingShadeReshowAction {
        private final Runnable action;
        public final int generation;

        public PendingShadeReshowAction(int i, Runnable runnable) {
            this.generation = i;
            this.action = runnable;
        }

        public final Runnable component2() {
            return this.action;
        }

        public final PendingShadeReshowAction copy(int i, Runnable runnable) {
            return new PendingShadeReshowAction(i, runnable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingShadeReshowAction)) {
                return false;
            }
            PendingShadeReshowAction pendingShadeReshowAction = (PendingShadeReshowAction) obj;
            return this.generation == pendingShadeReshowAction.generation && Intrinsics.areEqual(this.action, pendingShadeReshowAction.action);
        }

        public final Runnable getAction() {
            return this.action;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public final int hashCode() {
            return this.action.hashCode() + (Integer.hashCode(this.generation) * 31);
        }

        public String toString() {
            return "PendingShadeReshowAction(generation=" + this.generation + ", action=" + this.action + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$addMaskOffForRealAodAnimation$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public boolean maskInAnimaRealStart;
        public /* synthetic */ OplusAODMaskAnimController this$0;

        public final boolean getMaskInAnimaRealStart() {
            return this.maskInAnimaRealStart;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.maskInAnimaRealStart || ((Float) valueAnimator.getAnimatedValue()).floatValue() <= 0.2f) {
                return;
            }
            this.maskInAnimaRealStart = true;
            IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener = this.this$0.mAodMaskAnimatorProcessListener;
            if (iAodMaskAnimatorProcessListener != null) {
                iAodMaskAnimatorProcessListener.onMaskOffForRealAodInAnimationStart();
            }
        }

        public final void setMaskInAnimaRealStart(boolean z) {
            this.maskInAnimaRealStart = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$addMaskOffForRealAodAnimation$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Animator.AnimatorPauseListener {
        public /* synthetic */ View $mask;
        public /* synthetic */ ObjectAnimator $maskOutAnimator;
        public /* synthetic */ OplusAODMaskAnimController this$0;

        @Override // android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            View view = this.$mask;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("Mask out onAnimationPause alpha:", view.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
            }
            this.$maskOutAnimator.setCurrentPlayTime(0L);
            this.$mask.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            View view = this.$mask;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("Mask out onAnimationResume:", view.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
            }
            IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener = this.this$0.mAodMaskAnimatorProcessListener;
            if (iAodMaskAnimatorProcessListener != null) {
                iAodMaskAnimatorProcessListener.onMaskOffForRealAodOutAnimationResume();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$resetWakingUpAnimState$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $hideBlackView;
        public /* synthetic */ View $mask;
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusAODMaskAnimController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.resetWakingUpAnimState(this.$reason, this.$mask, this.$hideBlackView);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$updateWakingUpMaskAnim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20041 implements Runnable {
        public /* synthetic */ boolean $needStartAnim;
        public /* synthetic */ OplusAODMaskAnimController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.updateWakingUpMaskAnim(this.$needStartAnim);
        }
    }

    public OplusAODMaskAnimController(Context context) {
        this.mContext = context;
    }

    public static final void access$gcDesuppressionForMaskAnim(OplusAODMaskAnimController oplusAODMaskAnimController) {
        oplusAODMaskAnimController.mOplusGcSupressionExt.callGcDesupression(3);
    }

    public static final void access$gcSuppressionForMaskAnim(OplusAODMaskAnimController oplusAODMaskAnimController, int i) {
        oplusAODMaskAnimController.mOplusGcSupressionExt.callGcSupression(3, i);
    }

    public static final /* synthetic */ void access$setMAnimState$p(OplusAODMaskAnimController oplusAODMaskAnimController) {
        oplusAODMaskAnimController.mAnimState = AnimState.ANIM_STATE_STOPPED;
    }

    public static void forceDraw(View view) {
        if (view == null || view.getViewRootImpl() == null) {
            return;
        }
        view.getViewRootImpl().setReportNextDraw(false, "AOD-mask-anim");
    }

    public static final OplusAODMaskAnimController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    private final Interpolator getInterpolator() {
        return new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    }

    public static /* synthetic */ void resetWakingUpAnimState$default(OplusAODMaskAnimController oplusAODMaskAnimController, String str, int i) {
        oplusAODMaskAnimController.resetWakingUpAnimState(str, oplusAODMaskAnimController.mAODMask, (i & 4) != 0);
    }

    public static void stopAodMaskAnim$default(OplusAODMaskAnimController oplusAODMaskAnimController, int i) {
        ArrayList<Animator> childAnimations;
        int i2 = 0;
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) == 0;
        if (oplusAODMaskAnimController.isWakingUpAnimRunning && oplusAODMaskAnimController.isNoneLocalHbmPanoramicProcessType() && !z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->stopAodMaskAnim isWakingUpAnimRunning");
                return;
            }
            return;
        }
        boolean z3 = oplusAODMaskAnimController.isWakingUpAnimRunning;
        AnimatorSet animatorSet = oplusAODMaskAnimController.mAodMaskAnimSet;
        if (animatorSet != null) {
            if (z2 && oplusAODMaskAnimController.mAnimState != AnimState.ANIM_STATE_STOPPED) {
                animatorSet.removeAllListeners();
                AnimatorSet animatorSet2 = oplusAODMaskAnimController.mAodMaskAnimSet;
                if (animatorSet2 != null && (childAnimations = animatorSet2.getChildAnimations()) != null) {
                    int size = childAnimations.size();
                    while (i2 < size) {
                        Animator animator = childAnimations.get(i2);
                        i2++;
                        animator.removeAllListeners();
                    }
                }
                oplusAODMaskAnimController.mAnimState = AnimState.ANIM_STATE_STOPPED;
            }
            animatorSet.cancel();
            oplusAODMaskAnimController.mAodMaskAnimSet = null;
            oplusAODMaskAnimController.mAodMaskAnimList.clear();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("stopAodMaskAnim clearCallbacks = ", "OplusAODMaskAnimController-->", "SystemUi--Aod", z2);
            }
        }
        if (z3) {
            resetWakingUpAnimState$default(oplusAODMaskAnimController, "stopAodMaskAnim(forceStop=" + z + ")", 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList addMaskOffForRealAodAnimation(long r17, final android.view.View r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.anim.OplusAODMaskAnimController.addMaskOffForRealAodAnimation(long, android.view.View):java.util.ArrayList");
    }

    public final void cancelPendingShadeReshow(String str) {
        if (this.pendingShadeReshowActions.isEmpty() && this.pendingMaskOnDrawListener == null && this.pendingMaskDrawTimeout == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusAODMaskAnimController-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("[ShadeReshowPending] cancel size=", this.pendingShadeReshowActions.size(), this.shadeReshowGeneration, ", gen=", ", reason="));
        }
        this.shadeReshowGeneration++;
        Runnable runnable = this.pendingMaskDrawTimeout;
        if (runnable != null) {
            SystemUIThreadUtil.getMainHandler().removeCallbacks(runnable);
        }
        this.pendingMaskDrawTimeout = null;
        clearPendingMaskOnDrawListener();
        this.pendingShadeReshowActions.clear();
    }

    public final void checkAodBlackLayoutBeforeAnim() {
        NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
        if (notificationShadeWindowView != null) {
            showAodBlackLayout();
            if (this.mAODMask == null) {
                this.mAODMask = notificationShadeWindowView.findViewById(R.id.workshop_aod_anim_mock);
            }
        }
    }

    public final boolean checkMaskShow(View view) {
        if (view == null) {
            return false;
        }
        View viewFindViewById = this.mAODMask;
        if (viewFindViewById == null) {
            viewFindViewById = view.findViewById(R.id.workshop_aod_anim_mock);
        }
        this.mAODMask = viewFindViewById;
        AodBlackLayout aodBlackLayout = this.aodBlackLayout;
        if (aodBlackLayout == null) {
            aodBlackLayout = (AodBlackLayout) view.findViewById(R.id.workshop_aod_black_container);
        }
        this.aodBlackLayout = aodBlackLayout;
        KeyguardViewMediator keyguardViewMediator = ((OplusKeyguardViewMediatorExImpl) ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx()).getKeyguardViewMediator();
        View view2 = this.mAODMask;
        if (view2 == null || this.aodBlackLayout == null || keyguardViewMediator == null || view2.getVisibility() != 0) {
            return false;
        }
        AodBlackLayout aodBlackLayout2 = this.aodBlackLayout;
        aodBlackLayout2.getClass();
        return aodBlackLayout2.getVisibility() == 0 && !keyguardViewMediator.mDeviceInteractive;
    }

    public final void clearPendingMaskOnDrawListener() {
        ViewTreeObserver.OnDrawListener onDrawListener = this.pendingMaskOnDrawListener;
        View view = this.pendingMaskDrawTarget;
        this.pendingMaskOnDrawListener = null;
        this.pendingMaskDrawTarget = null;
        if (onDrawListener == null || view == null) {
            return;
        }
        try {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            }
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final ObjectAnimator createMaskAnim(boolean z, View view, long j, long j2, TimeInterpolator timeInterpolator, boolean z2, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = z ? ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f) : z2 ? ObjectAnimator.ofFloat(view, this.maskAlphaProperty, 1.0f, 0.0f) : ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setStartDelay(j2);
        if (timeInterpolator != null) {
            objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        }
        objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        return objectAnimatorOfFloat;
    }

    public final void doMaskAnimForNightModeChange() {
        View view = this.mAODMask;
        if (view != null) {
            stopAodMaskAnim$default(this, 3);
            view.setVisibility(0);
            view.setAlpha(1.0f);
            ObjectAnimator objectAnimatorCreateMaskAnim = createMaskAnim(false, view, 400L, 500L, getInterpolator(), false, new OplusAODMaskAnimController$doMaskAnimForNightModeChange$1$maskOutAnim$1());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorCreateMaskAnim);
            animatorSet.addListener(new C20012(view, this, 7));
            this.mAodMaskAnimSet = animatorSet;
            this.mAnimState = AnimState.ANIM_STATE_PREPARED;
            startAodMaskAnim();
        }
        LogUtil.w$default(LogUtil.TAG_AOD, TAG, "doMaskAnimForNightModeChange mAodMask null", null, 8);
    }

    public final int getAodMaskAnimByScene() {
        return this.aodMaskAnimByScene;
    }

    public final boolean getDimmingPausedForRotation() {
        return this.dimmingPausedForRotation;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final Animator getMaskInAnim() {
        if (this.mAODMask == null) {
            checkAodBlackLayoutBeforeAnim();
        }
        View view = this.mAODMask;
        if (view != null) {
            if (this.mAodMaskAnimSet == null) {
                if (AODDisplayUtil.getInstance(this.mContext).isDreaming()) {
                    SmoothTransitionController.Companion.getClass();
                    if (!SmoothTransitionController.isScreenON) {
                        return createMaskAnim(true, view, 100L, 0L, getInterpolator(), false, new C20012(view, this, 0));
                    }
                }
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, "getMaskInAnim illegal state ignore", null, 8);
                return null;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->getMaskInAnim return because mAodMaskAnimSet");
            }
        }
        return null;
    }

    public final Animator getMaskOutAnim() {
        if (this.mAodMaskAnimSet == null) {
            if (this.mAODMask == null) {
                checkAodBlackLayoutBeforeAnim();
            }
            final View view = this.mAODMask;
            if (view != null && view.getAlpha() != 0.0f) {
                final long durationOfAodMaskSmtAnim = SmoothTransitionController.Companion.getInstance(this.mContext).getDurationOfAodMaskSmtAnim();
                return createMaskAnim(false, view, durationOfAodMaskSmtAnim, 0L, getInterpolator(), false, new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.anim.OplusAODMaskAnimController.getMaskOutAnim.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startMaskOutAnim end");
                        }
                        view.setVisibility(8);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        long j = durationOfAodMaskSmtAnim;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(j, "startMaskOutAnim start, duration:", "OplusAODMaskAnimController-->", "SystemUi--Aod");
                        }
                        view.setVisibility(0);
                        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.getMContext());
                        aODDisplayUtil.setBlockRequestState(false);
                        aODDisplayUtil.requestScreenState(1, (int) durationOfAodMaskSmtAnim, "AOD-mask-trigger-out-anim");
                    }
                });
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->getMaskOutAnim return because mAodMaskAnimSet");
            return null;
        }
        return null;
    }

    public final ValueAnimator getPanoramicMaskInAnim() {
        checkAodBlackLayoutBeforeAnim();
        View view = this.mAODMask;
        if (view != null) {
            if (this.mAodMaskAnimSet == null) {
                if (AODDisplayUtil.getInstance(this.mContext).isDreaming()) {
                    SmoothTransitionController.Companion.getClass();
                    if (!SmoothTransitionController.isScreenON) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(700L);
                        valueAnimatorOfFloat.setInterpolator(OplusKgdAnimParams.INSTANCE.toCOUIStiffnessSpring(OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_ALPHA_OSPRING_DATA_AOD_TO_OFF()));
                        OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 = new OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1(0);
                        oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1.$mask = view;
                        VarHandle.storeStoreFence();
                        valueAnimatorOfFloat.addUpdateListener(oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1);
                        valueAnimatorOfFloat.addListener(new OplusAODMaskAnimController$getPanoramicMaskInAnim$2$2(view, this, valueAnimatorOfFloat));
                        return valueAnimatorOfFloat;
                    }
                }
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, "getPanoramicMaskInAnim illegal state ignore", null, 8);
                return null;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->getPanoramicMaskInAnim return because mAodMaskAnimSet");
            }
        }
        return null;
    }

    public final ValueAnimator getPanoramicMaskOutAnim(final boolean z) {
        checkAodBlackLayoutBeforeAnim();
        final View view = this.mAODMask;
        if (view == null) {
            return null;
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(OplusKgdAnimParams.INSTANCE.toCOUIStiffnessSpring(OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_ALPHA_OSPRING_DATA_OFF_TO_AOD()));
        valueAnimatorOfFloat.setDuration(r3.getOFF_TO_PANORAMIC_AOD_DURATION().get().intValue());
        OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 = new OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1(1);
        oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1.$mask = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getPanoramicMaskOutAnim$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (!this.isWakingUpAnimRunning || !this.isNoneLocalHbmPanoramicProcessType()) {
                    view.setVisibility(8);
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startPanoramicMaskOutAnim end");
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                ValueAnimator valueAnimator = valueAnimatorOfFloat;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(valueAnimator.getDuration(), "startPanoramicMaskOutAnim start, duration:", "OplusAODMaskAnimController-->", "SystemUi--Aod");
                }
                view.setVisibility(0);
                if (AODDisplayUtil.getInstance(this.getMContext()).getDeviceDisplayState() != 3 && valueAnimatorOfFloat.getDuration() > 0) {
                    View view2 = view;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("startPanoramicMaskOutAnim pause:", view2.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
                    }
                    if (z) {
                        this.pauseAodMaskAnim();
                    }
                }
                OplusAODMaskAnimController.forceDraw(view);
                AODDisplayUtil.getInstance(this.getMContext()).requestScreenState(1, OplusKgdAnimParams.PanelPanoramic.INSTANCE.getOFF_TO_PANORAMIC_AOD_DURATION().get().intValue(), "AOD-mask-trigger-out-anim");
            }
        });
        return valueAnimatorOfFloat;
    }

    public final void hideAodBlackView(String str) {
        AnimState animState;
        if (this.isWakingUpAnimRunning && isNoneLocalHbmPanoramicProcessType()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("hideAodBlackView#", str, " isWakingUpAnimRunning", "OplusAODMaskAnimController-->", "SystemUi--Aod");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("hideAodBlackView#", str, "OplusAODMaskAnimController-->", "SystemUi--Aod");
        }
        ObjectAnimator objectAnimator = this.interruptedMaskRollbackAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("reuse interrupted AOD mask rollback, reason=", str, "OplusAODMaskAnimController-->", "SystemUi--Aod");
                return;
            }
            return;
        }
        if (this.mAODMaskAnimType == 1 && ((animState = this.mAnimState) == AnimState.ANIM_STATE_RUNNING || animState == AnimState.ANIM_STATE_PAUSED || animState == AnimState.ANIM_STATE_STOPPED)) {
            View view = this.mAODMask;
            if (view != null) {
                float alpha = view.getAlpha();
                if (view.getVisibility() == 0 && alpha > 0.0f && alpha < 1.0f) {
                    OplusKgdMaskInteractorEx oplusKgdMaskInteractor = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKgdMaskInteractor();
                    if (oplusKgdMaskInteractor == null || !((OplusKgdMaskInteractor) oplusKgdMaskInteractor).isInWorkshopAodState()) {
                        stopAodMaskAnim$default(this, 1);
                        long jCoerceIn = RangesKt___RangesKt.coerceIn((long) (700.0f * alpha), 80L, 700L);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, alpha, 0.0f);
                        objectAnimatorOfFloat.setDuration(jCoerceIn);
                        objectAnimatorOfFloat.setInterpolator(objectAnimatorOfFloat.getInterpolator());
                        objectAnimatorOfFloat.addListener(new OplusAODMaskAnimController$getPanoramicMaskInAnim$2$2(this, view, str));
                        objectAnimatorOfFloat.start();
                        this.interruptedMaskRollbackAnimator = objectAnimatorOfFloat;
                        OplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6 oplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6 = new OplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6();
                        oplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6.$currentAlpha = alpha;
                        oplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6.$duration = jCoerceIn;
                        oplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6.$reason = str;
                        VarHandle.storeStoreFence();
                        LogUtil.i$default(LogUtil.TAG_AOD, TAG, null, oplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6, 4);
                        return;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("skip interrupted AOD mask rollback: Keyguard mask has entered WORKSHOP_AOD, reason=", str, "OplusAODMaskAnimController-->", "SystemUi--Aod");
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusAODMaskAnimController-->", "SystemUi--Aod", NormalizedTouchData$$ExternalSyntheticOutline0.m(alpha, view.getVisibility(), "mask.visibility:", " currentAlpha:", "  reason="));
                }
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            int i = this.mAODMaskAnimType;
            AnimState animState2 = this.mAnimState;
            StringBuilder sb = new StringBuilder("mAODMaskAnimType:");
            sb.append(i);
            sb.append(" mAnimState:");
            sb.append(animState2);
            sb.append(" reason=");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusAODMaskAnimController-->", "SystemUi--Aod", sb);
        }
        hideAodBlackViewImmediately(str);
    }

    public final void hideAodBlackViewImmediately(String str) {
        stopAodMaskAnim$default(this, 1);
        runPendingShadeReshowActions(this.shadeReshowGeneration, "hideAodBlackView#" + str);
        if (this.aodBlackLayout == null) {
            this.aodBlackLayout = (AodBlackLayout) ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView().findViewById(R.id.workshop_aod_black_container);
        }
        AodBlackLayout aodBlackLayout = this.aodBlackLayout;
        if (aodBlackLayout != null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "hideAodBlackViewImmediately#" + str + " " + aodBlackLayout, null, 8);
            aodBlackLayout.setVisibility(8);
            View viewFindViewById = aodBlackLayout.findViewById(R.id.workshop_aod_anim_mock);
            if (viewFindViewById != null) {
                viewFindViewById.setAlpha(0.0f);
                viewFindViewById.setVisibility(8);
                LogUtil.i(LogUtil.TAG_AOD, "AodBlackLayout", "hideAnimMock " + viewFindViewById);
            } else {
                LogUtil.w(LogUtil.TAG_AOD, "AodBlackLayout", "hideAnimMock error , mask is null");
            }
            aodBlackLayout.removeAllViews();
            if (viewFindViewById != null) {
                aodBlackLayout.addView(viewFindViewById);
            }
            this.iSAodBlackLayoutShow = false;
        } else {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "hideAodBlackView error, aodBlackLayout is null", null, 8);
        }
        if (!KeyguardRapidUnlockUtils.Companion.getKeyguardComposed() || AodManager.getInstance(this.mContext).isInCall()) {
            ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).reapplyCurrentState();
        }
    }

    public final boolean isAnimatorExist() {
        return this.mAodMaskAnimSet != null;
    }

    public final boolean isAnimatorPaused() {
        AnimatorSet animatorSet = this.mAodMaskAnimSet;
        return (animatorSet != null ? animatorSet.isPaused() : false) && this.mAnimState == AnimState.ANIM_STATE_PAUSED;
    }

    public final boolean isAnimatorRunning() {
        return this.mAodMaskAnimSet != null && this.mAnimState == AnimState.ANIM_STATE_RUNNING;
    }

    public final boolean isInAnimatorProcessing() {
        return (this.mAodMaskAnimSet == null || this.mAnimState == AnimState.ANIM_STATE_STOPPED) ? false : true;
    }

    public final boolean isNoneLocalHbmPanoramicProcessType() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType();
    }

    public final void maskForDeviceStateChange() {
        if (!AODDisplayUtil.getInstance(this.mContext).isDreaming()) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "maskForDeviceStateChange, forbid set VISIBLE while not dreaming", null, 8);
            return;
        }
        showAodMask("device_state_change");
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "maskForDeviceStateChange, show mask", null, 8);
        AodBlackLayout aodBlackLayout = this.aodBlackLayout;
        if (aodBlackLayout != null) {
            aodBlackLayout.invalidate();
        }
    }

    public final void notifyMaskShownForPendingDraw() {
        if (this.pendingShadeReshowActions.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->[ShadeReshowPending] mask visible, wait draw");
        }
        registerPendingMaskOnDrawListener();
    }

    public final void pauseAodMaskAnim() {
        AnimatorSet animatorSet = this.mAodMaskAnimSet;
        if (animatorSet != null) {
            animatorSet.pause();
            this.mAnimState = AnimState.ANIM_STATE_PAUSED;
        }
    }

    public final void prepareAodMaskAnim(int i, IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener, int i2) {
        List listArrayListOf;
        ArrayList<Animator> childAnimations;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "prepareAodMaskAnim type = " + i + " ,mAnimState = " + this.mAnimState + ", aodMaskAnimByScene =" + i2, null, 8);
        ObjectAnimator objectAnimator = this.interruptedMaskRollbackAnimator;
        int i3 = 2;
        if (i == 2) {
            if (objectAnimator != null) {
                this.interruptedMaskRollbackAnimator = null;
                objectAnimator.cancel();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->".concat("cancel interrupted AOD mask rollback, reason=newPanoramicAod"));
                }
            }
            AnimatorSet animatorSet = this.mAodMaskAnimSet;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.mAodMaskAnimSet = null;
            this.mAodMaskAnimatorProcessListener = null;
            return;
        }
        int i4 = 1;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->interruptedMaskRollbackAnimator isRunning true~");
                return;
            }
            return;
        }
        if (this.isWakingUpAnimRunning) {
            resetWakingUpAnimState$default(this, "prepareAodMaskAnim", 2);
        }
        AnimatorSet animatorSet2 = this.mAodMaskAnimSet;
        int i5 = 0;
        if (animatorSet2 != null && this.mAnimState != AnimState.ANIM_STATE_STOPPED) {
            animatorSet2.removeAllListeners();
            AnimatorSet animatorSet3 = this.mAodMaskAnimSet;
            if (animatorSet3 != null && (childAnimations = animatorSet3.getChildAnimations()) != null) {
                int size = childAnimations.size();
                int i6 = 0;
                while (i6 < size) {
                    Animator animator = childAnimations.get(i6);
                    i6++;
                    animator.removeAllListeners();
                }
            }
        }
        AnimatorSet animatorSet4 = this.mAodMaskAnimSet;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.mAODMask = null;
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "initMaskView current is aod full screen, return!", null, 8);
        } else {
            NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
            this.mAODMask = notificationShadeWindowView != null ? notificationShadeWindowView.findViewById(R.id.workshop_aod_anim_mock) : null;
            OplusAODMaskAnimController$initMaskView$r$1 oplusAODMaskAnimController$initMaskView$r$1 = new OplusAODMaskAnimController$initMaskView$r$1();
            oplusAODMaskAnimController$initMaskView$r$1.this$0 = this;
            VarHandle.storeStoreFence();
            if (notificationShadeWindowView == null || !notificationShadeWindowView.isAttachedToWindow()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->initMaskView, not attached to window, post to execute");
                }
                if (notificationShadeWindowView != null) {
                    notificationShadeWindowView.post(oplusAODMaskAnimController$initMaskView$r$1);
                }
            } else {
                oplusAODMaskAnimController$initMaskView$r$1.run();
            }
        }
        View view = this.mAODMask;
        if (view == null) {
            return;
        }
        this.mAodMaskAnimSet = new AnimatorSet();
        this.mAodMaskAnimList.clear();
        this.mAODMaskAnimType = i;
        this.aodMaskAnimByScene = i2;
        this.mAodMaskAnimatorProcessListener = iAodMaskAnimatorProcessListener;
        if (KeyguardRotationTransitionController.getInstance(this.mContext).mKeyguardScreenRotationAllowed.booleanValue()) {
            this.dimmingPausedForRotation = false;
        }
        if (i == 0) {
            boolean zIsPanoramicOffWhileDreaming = AODDisplayUtil.getInstance(this.mContext).isPanoramicOffWhileDreaming();
            List<Animator> list = this.mAodMaskAnimList;
            if (zIsPanoramicOffWhileDreaming) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->".concat("addPanoramicMaskOffWhileDreaming, delayDuration = 0"));
                }
                long durationForceOFF = AODDisplayUtil.getInstance(this.mContext).getDurationForceOFF();
                ValueAnimator panoramicMaskOutAnim = getPanoramicMaskOutAnim(true);
                if (panoramicMaskOutAnim == null) {
                    listArrayListOf = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    panoramicMaskOutAnim.setStartDelay(durationForceOFF);
                    panoramicMaskOutAnim.addListener(new C20012(this, view, 6));
                    OplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3 oplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3 = new OplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3();
                    oplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3.$maskOutAnimator = panoramicMaskOutAnim;
                    oplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3.$mask = view;
                    VarHandle.storeStoreFence();
                    panoramicMaskOutAnim.addPauseListener(oplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3);
                    OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 = new OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1(i3);
                    oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1.$mask = this;
                    VarHandle.storeStoreFence();
                    panoramicMaskOutAnim.addUpdateListener(oplusAODMaskAnimController$getPanoramicMaskInAnim$2$1);
                    listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(panoramicMaskOutAnim);
                }
                list.addAll(listArrayListOf);
            } else {
                list.addAll(addMaskOffForRealAodAnimation(0L, view));
            }
            AnimatorSet animatorSet5 = this.mAodMaskAnimSet;
            if (animatorSet5 != null) {
                animatorSet5.playSequentially(this.mAodMaskAnimList);
            }
        } else if (i == 1) {
            List<Animator> list2 = this.mAodMaskAnimList;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->addMaskDimmingAnimation");
            }
            long durationOfAodMaskSmtAnim = SmoothTransitionController.Companion.getInstance(this.mContext).getDurationOfAodMaskSmtAnim();
            long j = AODDisplayUtil.getInstance(this.mContext).mWindowAlreadyShown ? 0L : durationOfAodMaskSmtAnim;
            Interpolator interpolator = getInterpolator();
            list2.addAll(CollectionsKt__CollectionsKt.arrayListOf(createMaskAnim(true, view, j, 0L, interpolator, false, new C20012(view, this, i4)), createMaskAnim(false, view, AODDisplayUtil.getInstance(this.mContext).isTimeDisplayModeOpenAndNotInDuration() ? 0L : durationOfAodMaskSmtAnim, (!AODDisplayUtil.getInstance(this.mContext).mWindowAlreadyShown || ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) ? AODDisplayUtil.getInstance(this.mContext).mWindowAlreadyShown ? 100L : 0L : 10L, interpolator, true, new C20012(this, view, i3))));
            this.mAodMaskAnimList.addAll(addMaskOffForRealAodAnimation(10L, view));
            AnimatorSet animatorSet6 = this.mAodMaskAnimSet;
            if (animatorSet6 != null) {
                animatorSet6.playSequentially(this.mAodMaskAnimList);
            }
        } else if (i == 2) {
            this.mAodMaskAnimSet = null;
        } else if (i == 3) {
            List<Animator> list3 = this.mAodMaskAnimList;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->addNoneLocalHBMPanoramicMaskDimmingAnimation");
            }
            long jIntValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getNONE_LOCAL_HBM_ALPHA_MASK_IN_DURATION().get().intValue();
            long j2 = AODDisplayUtil.getInstance(this.mContext).mWindowAlreadyShown ? 0L : jIntValue;
            Interpolator interpolator2 = getInterpolator();
            ObjectAnimator objectAnimatorCreateMaskAnim = createMaskAnim(true, view, j2, 0L, interpolator2, false, new C20012(this, view, 4));
            objectAnimatorCreateMaskAnim.addPauseListener(new OplusAODMaskAnimController$addNoneLocalHBMPanoramicMaskDimmingAnimation$2());
            list3.addAll(CollectionsKt__CollectionsKt.arrayListOf(objectAnimatorCreateMaskAnim, createMaskAnim(false, view, jIntValue, r16.getNONE_LOCAL_HBM_ALPHA_MASK_OUT_DELAY().get().intValue(), interpolator2, false, new C20012(this, view, 5))));
            AnimatorSet animatorSet7 = this.mAodMaskAnimSet;
            if (animatorSet7 != null) {
                animatorSet7.playSequentially(this.mAodMaskAnimList);
            }
        }
        AnimatorSet animatorSet8 = this.mAodMaskAnimSet;
        if (animatorSet8 != null) {
            animatorSet8.addListener(new C20032(this, i5));
        }
        AnimatorSet animatorSet9 = this.mAodMaskAnimSet;
        if (animatorSet9 != null) {
            AnimatorKt.addPauseListener$default(animatorSet9, null, new OplusAODMaskAnimController$$ExternalSyntheticLambda0(), 1);
        }
        this.mAnimState = AnimState.ANIM_STATE_PREPARED;
    }

    public final void registerPendingMaskOnDrawListener() {
        ViewTreeObserver viewTreeObserver;
        Object objM10817constructorimpl;
        if (this.pendingMaskOnDrawListener != null) {
            return;
        }
        View view = this.aodBlackLayout;
        if (view == null) {
            view = this.mAODMask;
        }
        if (view == null || !view.isAttachedToWindow() || (viewTreeObserver = view.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->".concat("[ShadeReshowPending] register draw fail, run pending target=" + view));
            }
            runPendingShadeReshowActions(this.shadeReshowGeneration, "register_fail");
            return;
        }
        int i = this.shadeReshowGeneration;
        OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1 oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1 = new OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1();
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1.$target = view;
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1.this$0 = this;
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1.$expectedGeneration = i;
        VarHandle.storeStoreFence();
        this.pendingMaskOnDrawListener = oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1;
        this.pendingMaskDrawTarget = view;
        try {
            view.getViewTreeObserver().addOnDrawListener(oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1);
            view.invalidate();
            forceDraw(view);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[ShadeReshowPending] addOnDrawListener fail: ", thM10818exceptionOrNullimpl.getMessage(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
            }
            runPendingShadeReshowActions(this.shadeReshowGeneration, "add_listener_fail");
        }
    }

    public final void resetWakingUpAnimState(String str, View view, boolean z) {
        if (this.isWakingUpAnimRunning) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, Bundler$$ExternalSyntheticOutline0.m("resetWakingUpAnimState#", str, " should be called on main thread! post to UI thread"), null, 8);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.$reason = str;
                anonymousClass1.$mask = view;
                anonymousClass1.$hideBlackView = z;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(anonymousClass1);
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m("resetWakingUpAnimState#", str, "OplusAODMaskAnimController-->", "SystemUi--Aod");
            }
            this.isWakingUpAnimRunning = false;
            SmoothTransitionController.Companion.getInstance(this.mContext).setInterceptScreenOnPowerUnblock(false);
            if (view != null) {
                view.setAlpha(0.0f);
                view.setVisibility(8);
            }
            if (z) {
                hideAodBlackView("WakingUpAnimReset#".concat(str));
            }
        }
    }

    public final void resumeAodMaskAnim() {
        AnimatorSet animatorSet = this.mAodMaskAnimSet;
        if (animatorSet == null || animatorSet == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            View view = this.mAODMask;
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->".concat("resumeAodMaskAnim:" + (view != null ? Float.valueOf(view.getAlpha()) : null)));
        }
        animatorSet.resume();
        this.mAnimState = AnimState.ANIM_STATE_RUNNING;
    }

    public final void runPendingShadeReshowActions(int i, String str) {
        Object objM10817constructorimpl;
        if (i != this.shadeReshowGeneration) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusAODMaskAnimController-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("[ShadeReshowPending] skip stale run pending expectedGen=", i, this.shadeReshowGeneration, " currentGen=", " reason="));
                return;
            }
            return;
        }
        setMaskBlackFirstFrameDrawn(true);
        Runnable runnable = this.pendingMaskDrawTimeout;
        if (runnable != null) {
            SystemUIThreadUtil.getMainHandler().removeCallbacks(runnable);
        }
        this.pendingMaskDrawTimeout = null;
        clearPendingMaskOnDrawListener();
        if (this.pendingShadeReshowActions.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.pendingShadeReshowActions);
        this.pendingShadeReshowActions.clear();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusAODMaskAnimController-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("[ShadeReshowPending] run size=", arrayList.size(), i, ", gen=", ", reason="));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PendingShadeReshowAction pendingShadeReshowAction = (PendingShadeReshowAction) obj;
            if (pendingShadeReshowAction.getGeneration() == this.shadeReshowGeneration) {
                try {
                    pendingShadeReshowAction.getAction().run();
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[ShadeReshowPending] action fail: ", thM10818exceptionOrNullimpl.getMessage(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
                }
            }
        }
    }

    public final boolean runReshowShadeAfterMaskDrawn(Runnable runnable) {
        if (!((ScrimUtil.isLowGaussianLevel(this.mContext, false) && AODDisplayUtil.getInstance(this.mContext).isOffWhileDreaming()) ? !this.maskBlackFirstFrameDrawn : false)) {
            return false;
        }
        this.pendingShadeReshowActions.add(new PendingShadeReshowAction(this.shadeReshowGeneration, runnable));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusAODMaskAnimController-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("[ShadeReshowPending] pending size=", this.pendingShadeReshowActions.size(), this.shadeReshowGeneration, ", gen=", ", maskBlackFirstFrameDrawn="), this.maskBlackFirstFrameDrawn);
        }
        if (this.pendingMaskDrawTimeout == null) {
            int i = this.shadeReshowGeneration;
            OplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1 oplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1 = new OplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1();
            oplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1.this$0 = this;
            oplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1.$expectedGeneration = i;
            VarHandle.storeStoreFence();
            this.pendingMaskDrawTimeout = oplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1;
            SystemUIThreadUtil.getMainHandler().postDelayed(oplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1, 150L);
        }
        if (checkMaskShow()) {
            registerPendingMaskOnDrawListener();
        }
        return true;
    }

    public final void setAodMaskAnimByScene(int i) {
        this.aodMaskAnimByScene = i;
    }

    public final void setAodMaskVisibleWhileNotInDuration() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setAodMaskVisibilityWhileNotInDuration: show aod mask", null, 8);
        showAodMask("panoramic_aod_not_in_duration");
    }

    public final void setDimmingPausedForRotation(boolean z) {
        this.dimmingPausedForRotation = z;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMaskBlackFirstFrameDrawn(boolean z) {
        if (this.maskBlackFirstFrameDrawn == z) {
            return;
        }
        this.maskBlackFirstFrameDrawn = z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("[ShadeReshowPending] setMaskBlackFirstFrameDrawn=", "OplusAODMaskAnimController-->", "SystemUi--Aod", z);
        }
    }

    public final void setWakingUpAnimRunning(boolean z) {
        this.isWakingUpAnimRunning = z;
    }

    public final AodBlackLayout showAodBlackLayout() {
        if (this.aodBlackLayout == null) {
            NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
            this.aodBlackLayout = notificationShadeWindowView != null ? (AodBlackLayout) notificationShadeWindowView.findViewById(R.id.workshop_aod_black_container) : null;
        }
        AodBlackLayout aodBlackLayout = this.aodBlackLayout;
        if (aodBlackLayout != null && !this.iSAodBlackLayoutShow) {
            aodBlackLayout.setVisibility(0);
            this.iSAodBlackLayoutShow = true;
        }
        return this.aodBlackLayout;
    }

    public final void showAodMask(String str) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("showAodMask#", str), null, 8);
        if (this.mAODMask == null) {
            NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
            this.mAODMask = notificationShadeWindowView != null ? notificationShadeWindowView.findViewById(R.id.workshop_aod_anim_mock) : null;
        }
        showAodBlackLayout();
        if (AODDisplayUtil.getInstance(this.mContext).isOffWhileDreaming()) {
            setMaskBlackFirstFrameDrawn(false);
        }
        View view = this.mAODMask;
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(1.0f);
        }
        notifyMaskShownForPendingDraw();
    }

    public final void startAodMaskAnim() {
        AnimState animState = this.mAnimState;
        if (animState != AnimState.ANIM_STATE_PREPARED && animState != AnimState.ANIM_STATE_PAUSED) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "startAodMaskAnim fail because anim is not prepared", null, 8);
            return;
        }
        this.mAnimState = AnimState.ANIM_STATE_RUNNING;
        AnimatorSet animatorSet = this.mAodMaskAnimSet;
        if (animatorSet == null) {
            LogUtil.w$default(LogUtil.TAG, TAG, "startAodMaskAnim failed, mAodMaskAnimSet null", null, 8);
            AODDisplayUtil.getInstance(this.mContext).updateDisplayStateWithoutAodClientPolicy("startAodMaskAnim");
            this.mAnimState = AnimState.ANIM_STATE_STOPPED;
        } else {
            animatorSet.start();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startAodMaskAnim");
            }
        }
    }

    public final void updateWakingUpMaskAnim(boolean z) {
        if (z || this.isWakingUpAnimRunning) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                RunnableC20041 runnableC20041 = new RunnableC20041();
                runnableC20041.this$0 = this;
                runnableC20041.$needStartAnim = z;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(runnableC20041);
                return;
            }
            if (!z) {
                if (this.isWakingUpAnimRunning) {
                    resetWakingUpAnimState$default(this, "notStartWakingUpMaskAnim", 6);
                    return;
                }
                return;
            }
            if (this.mAodMaskAnimSet != null && !AODDisplayUtil.getInstance(this.mContext).isInPanoramicOffWhileDreamingAnimProcess()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForWakingUp, mask in in process, return");
                }
                AnimatorSet animatorSet = this.mAodMaskAnimSet;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                resetWakingUpAnimState$default(this, "doMaskAnimForWakingUp#early_return", 6);
                return;
            }
            View view = this.mAODMask;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->".concat("doMaskAnimForWakingUp mask =" + view));
            }
            if (view != null) {
                stopAodMaskAnim$default(this, 3);
                if (!this.iSAodBlackLayoutShow) {
                    showAodBlackLayout();
                }
                view.setVisibility(0);
                view.setAlpha(1.0f);
                SmoothTransitionController.Companion.getInstance(this.mContext).setInterceptScreenOnPowerUnblock(true);
                ObjectAnimator objectAnimatorCreateMaskAnim = createMaskAnim(false, view, 600L, 150L, getInterpolator(), false, new C20032(this, 1));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorCreateMaskAnim);
                animatorSet2.addListener(new C20012(view, this, 8));
                this.mAodMaskAnimSet = animatorSet2;
                this.mAnimState = AnimState.ANIM_STATE_PREPARED;
                this.isWakingUpAnimRunning = true;
                IDreamPolicy dreamPolicy = DreamHelper.getInstance().getDreamPolicy();
                if (dreamPolicy != null) {
                    dreamPolicy.onWakingUpAnimationStart();
                }
                startAodMaskAnim();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskInAnim$2, reason: invalid class name and case insensitive filesystem */
    public final class C20012 extends AnimatorListenerAdapter {
        public final /* synthetic */ View $mask;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OplusAODMaskAnimController this$0;

        public /* synthetic */ C20012(View view, OplusAODMaskAnimController oplusAODMaskAnimController, int i) {
            this.$r8$classId = i;
            this.$mask = view;
            this.this$0 = oplusAODMaskAnimController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 8:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForWakingUp onAnimationCancel");
                    }
                    this.this$0.mAodMaskAnimSet = null;
                    this.this$0.resetWakingUpAnimState("WakingUpAnimCancel", this.$mask, true);
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startMaskInAnim end");
                        break;
                    }
                    break;
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in anim end");
                    }
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener != null) {
                        iAodMaskAnimatorProcessListener.onMaskDimmingInAnimationEnd();
                    }
                    if (KeyguardRotationTransitionController.getInstance(this.this$0.getMContext()).mKeyguardScreenRotationAllowed.booleanValue() && SmoothTransitionController.Companion.getInstance(this.this$0.getMContext()).getUiState() == SmoothTransitionController.SmoothTransitionUiState.UNLOCK) {
                        this.this$0.setDimmingPausedForRotation(true);
                        this.this$0.pauseAodMaskAnim();
                        break;
                    }
                    break;
                case 2:
                    this.$mask.setVisibility(8);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming out anim end");
                    }
                    if (!AODDisplayUtil.getInstance(this.this$0.getMContext()).isTimeDisplayModeOpenAndNotInDuration() && !AODDisplayUtil.getInstance(this.this$0.getMContext()).mIsResetTriggerWhenWorkshop) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->onAnimationEnd pauseAodMaskAnim");
                        }
                        this.this$0.pauseAodMaskAnim();
                    }
                    IAodMaskAnimatorProcessListener unused = this.this$0.mAodMaskAnimatorProcessListener;
                    break;
                case 3:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask in end for real aod");
                    }
                    OplusAODMaskAnimController.forceDraw(this.$mask);
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener2 = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener2 != null) {
                        iAodMaskAnimatorProcessListener2.onMaskOffForRealAodInAnimationEnd();
                        break;
                    }
                    break;
                case 4:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in non-local-hbm-panoramic anim end");
                    }
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener3 = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener3 != null) {
                        iAodMaskAnimatorProcessListener3.onMaskDimmingInAnimationEnd();
                        break;
                    }
                    break;
                case 5:
                    this.$mask.setVisibility(8);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming out non-local-hbm-panoramic anim end");
                    }
                    IAodMaskAnimatorProcessListener unused2 = this.this$0.mAodMaskAnimatorProcessListener;
                    this.this$0.mAodMaskAnimSet = null;
                    break;
                case 6:
                default:
                    super.onAnimationEnd(animator);
                    break;
                case 7:
                    this.this$0.mAodMaskAnimSet = null;
                    this.$mask.setAlpha(0.0f);
                    this.$mask.setVisibility(8);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForNightModeChange onAnimationEnd");
                        break;
                    }
                    break;
                case 8:
                    this.this$0.mAodMaskAnimSet = null;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForWakingUp onAnimationEnd");
                    }
                    this.this$0.resetWakingUpAnimState("WakingUpAnimEnd", this.$mask, true);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startMaskInAnim start");
                    }
                    this.$mask.setVisibility(0);
                    this.this$0.checkAodBlackLayoutBeforeAnim();
                    AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.this$0.getMContext());
                    aODDisplayUtil.setBlockRequestState(false);
                    aODDisplayUtil.requestScreenState(1, 100, "AOD-mask-trigger-in-anim");
                    break;
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in anim start");
                    }
                    this.$mask.setVisibility(0);
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener != null) {
                        iAodMaskAnimatorProcessListener.onMaskDimmingInAnimationStart();
                        break;
                    }
                    break;
                case 2:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming out anim start");
                    }
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx();
                    OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = oplusKeyguardViewMediatorEx instanceof OplusKeyguardViewMediatorExImpl ? (OplusKeyguardViewMediatorExImpl) oplusKeyguardViewMediatorEx : null;
                    if (oplusKeyguardViewMediatorExImpl != null) {
                        oplusKeyguardViewMediatorExImpl.syncOpaqueBackgroundMaskIfWorkshopAod("maskDimmingOutStart");
                    }
                    if (AODDisplayUtil.getInstance(this.this$0.getMContext()).mWindowAlreadyShown && !AODDisplayUtil.getInstance(this.this$0.getMContext()).mKgShowingWhileGoingToSleep) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mWindowAlreadyShown is true, need mask out animator paused");
                        }
                        this.this$0.pauseAodMaskAnim();
                    }
                    IAodMaskAnimatorProcessListener unused = this.this$0.mAodMaskAnimatorProcessListener;
                    break;
                case 3:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask in start for real aod");
                    }
                    this.$mask.setVisibility(0);
                    break;
                case 4:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in non-local-hbm-panoramic anim start");
                    }
                    if (AODDisplayUtil.getInstance(this.this$0.getMContext()).mKgShowingWhileGoingToSleep) {
                        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODMaskAnimController.TAG, "mask dimming in non-local-hbm-panoramic pause for kg already shown", null, 8);
                        this.this$0.pauseAodMaskAnim();
                    }
                    this.$mask.setVisibility(0);
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener2 = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener2 != null) {
                        iAodMaskAnimatorProcessListener2.onMaskDimmingInAnimationStart();
                        break;
                    }
                    break;
                case 5:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming out non-local-hbm-panoramic anim start");
                    }
                    if (AODDisplayUtil.getInstance(this.this$0.getMContext()).mWindowAlreadyShown && !((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mWindowAlreadyShown is true, need mask out animator paused");
                        }
                        this.this$0.pauseAodMaskAnim();
                    }
                    IAodMaskAnimatorProcessListener unused2 = this.this$0.mAodMaskAnimatorProcessListener;
                    break;
                case 6:
                    View view = this.$mask;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("addPanoramicMaskOffWhileDreaming, Mask out onAnimationStart alpha:", view.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
                    }
                    AODDisplayUtil.getInstance(this.this$0.getMContext()).setBlockRequestState(false);
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener3 = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener3 != null) {
                        iAodMaskAnimatorProcessListener3.onMaskOffForRealAodInAnimationEnd();
                        break;
                    }
                    break;
                case 7:
                    this.$mask.setVisibility(0);
                    LogUtil.i$default(LogUtil.TAG_AOD, OplusAODMaskAnimController.TAG, "doMaskAnimForNightModeChange onAnimationStart", null, 8);
                    break;
                default:
                    this.$mask.setVisibility(0);
                    this.$mask.setAlpha(1.0f);
                    LogUtil.i$default(LogUtil.TAG_AOD, OplusAODMaskAnimController.TAG, "doMaskAnimForWakingUp onAnimationStart", null, 8);
                    break;
            }
        }

        public /* synthetic */ C20012(OplusAODMaskAnimController oplusAODMaskAnimController, View view, int i) {
            this.$r8$classId = i;
            this.this$0 = oplusAODMaskAnimController;
            this.$mask = view;
        }
    }

    public final boolean checkMaskShow() {
        View view = this.mAODMask;
        return (view == null || view == null || view.getVisibility() != 0) ? false : true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.anim.OplusAODMaskAnimController$prepareAodMaskAnim$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public final class C20032 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OplusAODMaskAnimController this$0;

        public /* synthetic */ C20032(OplusAODMaskAnimController oplusAODMaskAnimController, int i) {
            this.$r8$classId = i;
            this.this$0 = oplusAODMaskAnimController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mAodMaskAnimSet animation cancel");
                        break;
                    }
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForWakingUp maskOutAnim onAnimationCancel");
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mAodMaskAnimSet animation end");
                    }
                    IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener = this.this$0.mAodMaskAnimatorProcessListener;
                    if (iAodMaskAnimatorProcessListener != null) {
                        iAodMaskAnimatorProcessListener.onAnimationEnd();
                    }
                    OplusAODMaskAnimController.access$gcDesuppressionForMaskAnim(this.this$0);
                    this.this$0.mAodMaskAnimSet = null;
                    OplusAODMaskAnimController oplusAODMaskAnimController = this.this$0;
                    AnimState animState = AnimState.ANIM_STATE_IDLE;
                    OplusAODMaskAnimController.access$setMAnimState$p(oplusAODMaskAnimController);
                    break;
                default:
                    super.onAnimationEnd(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mAodMaskAnimSet animation start");
                    }
                    if (AODDisplayUtil.getInstance(this.this$0.getMContext()).isPanoramicProcessType() && !AODDisplayUtil.getInstance(this.this$0.getMContext()).isPanoramicOffWhileDreaming()) {
                        AODDisplayUtil.getInstance(this.this$0.getMContext()).refreshRealPowerBlock(Boolean.FALSE, "panoramicaod-process-onAnimationStart");
                    }
                    OplusAODMaskAnimController oplusAODMaskAnimController = this.this$0;
                    AnimatorSet animatorSet = oplusAODMaskAnimController.mAodMaskAnimSet;
                    OplusAODMaskAnimController.access$gcSuppressionForMaskAnim(oplusAODMaskAnimController, animatorSet != null ? (int) animatorSet.getTotalDuration() : 0);
                    IAodMaskAnimatorProcessListener unused = this.this$0.mAodMaskAnimatorProcessListener;
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            switch (this.$r8$classId) {
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->doMaskAnimForWakingUp maskOutAnim onAnimationStart");
                    }
                    SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(this.this$0.getMContext());
                    SmoothTransitionController.SmoothTransitionUiState powerOnUiState = companion.getPowerOnUiState();
                    LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "notifyNoneLocalHBMWakingUPUIState:" + powerOnUiState, null, 8);
                    companion.updateCurrentUistateWorkThread(powerOnUiState, companion.isWorkShopAod() || companion.isPanoramicAod());
                    break;
                default:
                    super.onAnimationStart(animator, z);
                    break;
            }
        }
    }

    public final void prepareAodMaskAnim(int i, IAodMaskAnimatorProcessListener iAodMaskAnimatorProcessListener) {
        prepareAodMaskAnim(i, iAodMaskAnimatorProcessListener, -1);
    }
}
