package com.oplus.systemui.keyguard.tips;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import android.widget.COUISpringInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.tips.OplusKeyguardTipsController;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.tips.view.LockIconTipsView;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Triple;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController extends OplusKeyguardTipsController {
    private static final String CURRENT_LEVEL = "CURRENT_LEVEL";
    public static final Companion Companion = new Companion();
    private static final String REFRESH_ANIM = "refreshAnim";
    private static final String TAG = "LockIconTipsController";
    private static final String TIP = "tip";
    private static final String TIP_KEY = "tipKey";
    private final ChargingAnimationImpl.IChargeTipListener chargeTipCallback;
    private String chargeTipKey;
    private final Context context;
    public boolean continueTipChecked;
    private String currentChargeTip;
    private final Lazy defaultKeyguardInSettingsObserver;
    public long delayTime;
    private final LockIconTipsController$handler$1 handler;
    private AnimatorSet hideTipsAnimSet;
    private final Runnable hideTipsRun;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public float lastAlpha;
    public int lastMargin;
    public long lastShowTime;
    public int lastSpaceViewWidth;
    private final SparseBooleanArray lastTrustState;
    public int lastWidth;
    public int leftMarginWidth;
    private ImageView lockIcon;
    private ViewGroup lockIconAndTips;
    private final LockPatternUtils lockPatternUtils;
    private final Executor mainExecutor;
    private ValueAnimator marginWidthAnimator;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusFlavorManagerLazy;
    private Runnable reShowTips;
    public int rightMarginWidth;
    private final ScreenLifecycle screenLifecycle;
    private AnimatorSet showTipsAnimSet;
    private TextView spaceView;
    public int spaceViewWidth;
    private ObjectAnimator spaceViewWidthAnimator;
    private StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final Lazy statusBarStateController;
    private final LockIconTipsController$statusBarStateListener$1 statusBarStateListener;
    public int textWidth;
    private ObjectAnimator tipsAlphaAnim;
    private final ArrayDeque tipsQueue;
    public boolean tipsShow;
    public int tipsState;
    private LockIconTipsView tipsView;
    private ObjectAnimator tipsWidthAnimator;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    private Runnable updateRun;
    private final Runnable updateTipsWidthRunnable;
    private final UserTracker userTracker;
    private final LockIconTipsController$userTrackerCallback$1 userTrackerCallback;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.tips.LockIconTipsController$hideTips$8, reason: invalid class name */
    public final class AnonymousClass8 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockIconTipsController this$0;

        public /* synthetic */ AnonymousClass8(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            LinearLayout.LayoutParams layoutParams;
            switch (this.$r8$classId) {
                case 0:
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.this$0.setTipsMarginStart((int) (r8.leftMarginWidth * fFloatValue), (int) (fFloatValue * r8.rightMarginWidth));
                    break;
                case 1:
                    LockIconTipsController lockIconTipsController = this.this$0;
                    if (!lockIconTipsController.continueTipChecked) {
                        LockIconTipsView lockIconTipsView = lockIconTipsController.tipsView;
                        if ((lockIconTipsView != null ? lockIconTipsView.getAlpha() : 0.0f) < 0.01f) {
                            if (this.this$0.getTipsState() == 5 || this.this$0.getTipsState() == 4) {
                                LockIconTipsController lockIconTipsController2 = this.this$0;
                                lockIconTipsController2.continueTipChecked = true;
                                boolean zAccess$isChargeInQueue = LockIconTipsController.access$isChargeInQueue(lockIconTipsController2);
                                LockIconTipsController lockIconTipsController3 = this.this$0;
                                if (!zAccess$isChargeInQueue) {
                                    if (lockIconTipsController3.getTipsState() != 5 || 1 != this.this$0.needShowSlideLock()) {
                                        LockIconTipsController lockIconTipsController4 = this.this$0;
                                        lockIconTipsController4.lastAlpha = 0.0f;
                                        lockIconTipsController4.lastWidth = 0;
                                        lockIconTipsController4.lastMargin = 0;
                                        lockIconTipsController4.lastSpaceViewWidth = 0;
                                        break;
                                    } else {
                                        LockIconTipsController lockIconTipsController5 = this.this$0;
                                        LockIconTipsView lockIconTipsView2 = lockIconTipsController5.tipsView;
                                        lockIconTipsController5.lastAlpha = lockIconTipsView2 != null ? lockIconTipsView2.getAlpha() : 0.0f;
                                        LockIconTipsController lockIconTipsController6 = this.this$0;
                                        LockIconTipsView lockIconTipsView3 = lockIconTipsController6.tipsView;
                                        lockIconTipsController6.lastWidth = lockIconTipsView3 != null ? lockIconTipsView3.getWidth() : 0;
                                        LockIconTipsController lockIconTipsController7 = this.this$0;
                                        TextView textView = lockIconTipsController7.spaceView;
                                        lockIconTipsController7.lastSpaceViewWidth = textView != null ? textView.getWidth() : 0;
                                        LockIconTipsController lockIconTipsController8 = this.this$0;
                                        LockIconTipsView lockIconTipsView4 = lockIconTipsController8.tipsView;
                                        Object layoutParams2 = lockIconTipsView4 != null ? lockIconTipsView4.getLayoutParams() : null;
                                        layoutParams = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                                        lockIconTipsController8.lastMargin = layoutParams != null ? layoutParams.getMarginEnd() : 0;
                                        AnimatorSet animatorSet = this.this$0.hideTipsAnimSet;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        KgdLogUtil.i(LockIconTipsController.TAG, "hideTips, continue show slide lock tips");
                                        this.this$0.displayKeyguardTips(4);
                                        break;
                                    }
                                } else {
                                    LockIconTipsView lockIconTipsView5 = lockIconTipsController3.tipsView;
                                    lockIconTipsController3.lastAlpha = lockIconTipsView5 != null ? lockIconTipsView5.getAlpha() : 0.0f;
                                    LockIconTipsController lockIconTipsController9 = this.this$0;
                                    LockIconTipsView lockIconTipsView6 = lockIconTipsController9.tipsView;
                                    lockIconTipsController9.lastWidth = lockIconTipsView6 != null ? lockIconTipsView6.getWidth() : 0;
                                    LockIconTipsController lockIconTipsController10 = this.this$0;
                                    TextView textView2 = lockIconTipsController10.spaceView;
                                    lockIconTipsController10.lastSpaceViewWidth = textView2 != null ? textView2.getWidth() : 0;
                                    LockIconTipsController lockIconTipsController11 = this.this$0;
                                    LockIconTipsView lockIconTipsView7 = lockIconTipsController11.tipsView;
                                    Object layoutParams3 = lockIconTipsView7 != null ? lockIconTipsView7.getLayoutParams() : null;
                                    layoutParams = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                                    lockIconTipsController11.lastMargin = layoutParams != null ? layoutParams.getMarginEnd() : 0;
                                    AnimatorSet animatorSet2 = this.this$0.hideTipsAnimSet;
                                    if (animatorSet2 != null) {
                                        animatorSet2.cancel();
                                    }
                                    KgdLogUtil.i(LockIconTipsController.TAG, "hideTips, continue show charge tips");
                                    this.this$0.displayKeyguardTips(5);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                default:
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.this$0.setTipsMarginStart((int) (r8.leftMarginWidth * fFloatValue2), (int) (fFloatValue2 * r8.rightMarginWidth));
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.systemui.keyguard.tips.LockIconTipsController$handler$1] */
    public LockIconTipsController(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, WakefulnessLifecycle wakefulnessLifecycle, ScreenLifecycle screenLifecycle, KeyguardStateController keyguardStateController, Lazy lazy, Lazy lazy2, Lazy lazy3, LockPatternUtils lockPatternUtils, Lazy lazy4, UserTracker userTracker, Executor executor) {
        this.context = context;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.screenLifecycle = screenLifecycle;
        this.keyguardStateController = keyguardStateController;
        this.oplusFlavorManagerLazy = lazy;
        this.statusBarStateController = lazy2;
        this.defaultKeyguardInSettingsObserver = lazy3;
        this.lockPatternUtils = lockPatternUtils;
        this.oplusBiometricAuthControllerLazy = lazy4;
        this.userTracker = userTracker;
        this.mainExecutor = executor;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.tips.LockIconTipsController$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                String string;
                String string2;
                if (message.what == 100) {
                    Bundle data = message.getData();
                    boolean z = data != null ? data.getBoolean("refreshAnim") : false;
                    String str = "";
                    if (data == null || (string = data.getString("tipKey")) == null) {
                        string = "";
                    }
                    if (data != null && (string2 = data.getString("tip")) != null) {
                        str = string2;
                    }
                    LockIconTipsController.access$showChargeTips(this.this$0, z, string, str);
                }
            }
        };
        LockIconTipsController$hideTipsRun$1 lockIconTipsController$hideTipsRun$1 = new LockIconTipsController$hideTipsRun$1(0);
        lockIconTipsController$hideTipsRun$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hideTipsRun = lockIconTipsController$hideTipsRun$1;
        this.lastTrustState = new SparseBooleanArray();
        this.tipsQueue = new ArrayDeque();
        this.currentChargeTip = "";
        this.chargeTipKey = CURRENT_LEVEL;
        LockIconTipsController$userTrackerCallback$1 lockIconTipsController$userTrackerCallback$1 = new LockIconTipsController$userTrackerCallback$1();
        lockIconTipsController$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = lockIconTipsController$userTrackerCallback$1;
        LockIconTipsController$updateMonitorCallback$1 lockIconTipsController$updateMonitorCallback$1 = new LockIconTipsController$updateMonitorCallback$1();
        lockIconTipsController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = lockIconTipsController$updateMonitorCallback$1;
        LockIconTipsController$hideTipsRun$1 lockIconTipsController$hideTipsRun$12 = new LockIconTipsController$hideTipsRun$1(1);
        lockIconTipsController$hideTipsRun$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateTipsWidthRunnable = lockIconTipsController$hideTipsRun$12;
        LockIconTipsController$wakefulnessObserver$1 lockIconTipsController$wakefulnessObserver$1 = new LockIconTipsController$wakefulnessObserver$1();
        lockIconTipsController$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = lockIconTipsController$wakefulnessObserver$1;
        LockIconTipsController$statusBarStateListener$1 lockIconTipsController$statusBarStateListener$1 = new LockIconTipsController$statusBarStateListener$1();
        lockIconTipsController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = lockIconTipsController$statusBarStateListener$1;
        LockIconTipsController$chargeTipCallback$1 lockIconTipsController$chargeTipCallback$1 = new LockIconTipsController$chargeTipCallback$1();
        lockIconTipsController$chargeTipCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chargeTipCallback = lockIconTipsController$chargeTipCallback$1;
    }

    public static final void access$forceResetTips(LockIconTipsController lockIconTipsController) {
        lockIconTipsController.chargeTipKey = CURRENT_LEVEL;
        if (!lockIconTipsController.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())) {
            lockIconTipsController.forceHideTips();
            lockIconTipsController.tipsQueue.clear();
            lockIconTipsController.lastShowTime = 0L;
            if (lockIconTipsController.getTipsState() == 5) {
                lockIconTipsController.updateSlideLockTipsIfNeeded("onFinishedGoingToSleep");
                return;
            }
            return;
        }
        if (lockIconTipsController.tipsShow && lockIconTipsController.getTipsState() == 4) {
            return;
        }
        lockIconTipsController.forceHideTips();
        lockIconTipsController.tipsQueue.clear();
        lockIconTipsController.lastShowTime = 0L;
        lockIconTipsController.updateSlideLockTipsIfNeeded("onStartedWakingUp");
    }

    public static final boolean access$isChargeInQueue(LockIconTipsController lockIconTipsController) {
        Iterator it = lockIconTipsController.tipsQueue.iterator();
        while (it.hasNext()) {
            if (((Number) ((Triple) it.next()).getFirst()).intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    public static final void access$showChargeTips(LockIconTipsController lockIconTipsController, boolean z, String str, String str2) {
        AnimatorSet animatorSet;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int tipsState = lockIconTipsController.getTipsState();
            boolean z2 = lockIconTipsController.tipsShow;
            AnimatorSet animatorSet2 = lockIconTipsController.hideTipsAnimSet;
            Boolean boolValueOf = animatorSet2 != null ? Boolean.valueOf(animatorSet2.isRunning()) : null;
            boolean z3 = lockIconTipsController.continueTipChecked;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("showChargeTips tipsState=", tipsState, ", tipsShow=", ", hideTipsAnimSet.isRunning=", z2);
            sbM.append(boolValueOf);
            sbM.append(", refreshAnim=");
            sbM.append(z);
            sbM.append(", tipKey=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, ", tip=", str2, ", continueTipChecked=");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("LockIconTipsController-->", "SystemUi--Keyguard", sbM, z3);
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (!lockIconTipsController.tipsShow && ((animatorSet = lockIconTipsController.hideTipsAnimSet) == null || !animatorSet.isRunning() || lockIconTipsController.continueTipChecked)) {
            if (!z) {
                Iterator it = lockIconTipsController.tipsQueue.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Triple) it.next()).getThird(), str)) {
                        KgdLogUtil.i(TAG, "refreshAnim is false, same as chargeTipKey, ignore ".concat(str));
                        return;
                    }
                }
                if (str.equals(lockIconTipsController.chargeTipKey)) {
                    KgdLogUtil.i(TAG, "check again same as chargeTipKey, ignore ".concat(str));
                    return;
                }
            }
            lockIconTipsController.addToQueue(5, str2, str);
            lockIconTipsController.displayKeyguardTips(5);
            return;
        }
        if (lockIconTipsController.getTipsState() == 4) {
            KgdLogUtil.i(TAG, "hide smart lock tips first");
            if (z || !str.equals(lockIconTipsController.chargeTipKey)) {
                lockIconTipsController.addToQueue(5, str2, str);
                lockIconTipsController.hideTips();
                return;
            }
            return;
        }
        KgdLogUtil.i(TAG, "add chargeTip cache ".concat(str2));
        if (!z && str.equals(lockIconTipsController.chargeTipKey)) {
            KgdLogUtil.i(TAG, "same as chargeTipKey, ignore ".concat(str));
            return;
        }
        if (!z && !((KeyguardStateControllerImpl) lockIconTipsController.keyguardStateController).mShowing) {
            KgdLogUtil.i(TAG, "keyguard not showing , ignore ".concat(str));
        } else if (((KeyguardStateControllerImpl) lockIconTipsController.keyguardStateController).mPrimaryBouncerShowing) {
            KgdLogUtil.i(TAG, "in bouncer, ignore ".concat(str));
        } else {
            lockIconTipsController.addToQueue(5, str2, str);
            lockIconTipsController.displayKeyguardTips(5);
        }
    }

    public static final void access$showTips(LockIconTipsController lockIconTipsController, String str) {
        char c;
        boolean z;
        TextPaint paint;
        ImageView imageView;
        if (((KeyguardStateControllerImpl) lockIconTipsController.keyguardStateController).mPrimaryBouncerShowing) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockIconTipsController-->showTips, in bouncer, don't show tips");
                return;
            }
            return;
        }
        AnimatorSet animatorSet = lockIconTipsController.hideTipsAnimSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockIconTipsController-->showTips, hide tips animation is running");
            }
            AnimatorSet animatorSet2 = lockIconTipsController.hideTipsAnimSet;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
        }
        lockIconTipsController.notifyStartTipsShow();
        lockIconTipsController.reShowTips = null;
        if (lockIconTipsController.getTipsState() == 5 && (imageView = lockIconTipsController.lockIcon) != null && imageView.getVisibility() == 8) {
            lockIconTipsController.spaceViewWidth = 0;
        } else {
            lockIconTipsController.spaceViewWidth = lockIconTipsController.context.getResources().getDimensionPixelOffset(R.dimen.keyguard_tips_space_view_width);
        }
        lockIconTipsController.rightMarginWidth = lockIconTipsController.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_right);
        lockIconTipsController.leftMarginWidth = lockIconTipsController.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_left);
        LockIconTipsView lockIconTipsView = lockIconTipsController.tipsView;
        if (lockIconTipsView != null) {
            lockIconTipsView.setAlpha(lockIconTipsController.lastAlpha);
        }
        if (lockIconTipsController.lastAlpha < 0.01f) {
            lockIconTipsController.lastAlpha = 0.0f;
        }
        LockIconTipsView lockIconTipsView2 = lockIconTipsController.tipsView;
        if (lockIconTipsView2 != null) {
            lockIconTipsView2.setText(str);
        }
        LockIconTipsView lockIconTipsView3 = lockIconTipsController.tipsView;
        lockIconTipsController.textWidth = (lockIconTipsView3 == null || (paint = lockIconTipsView3.getPaint()) == null) ? lockIconTipsController.context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width) : (int) paint.measureText(str);
        int remainingWidth = lockIconTipsController.getRemainingWidth() - lockIconTipsController.spaceViewWidth;
        int i = lockIconTipsController.textWidth;
        LockIconTipsView lockIconTipsView4 = lockIconTipsController.tipsView;
        if (i > remainingWidth) {
            if (lockIconTipsView4 != null) {
                lockIconTipsView4.setEllipsize(TextUtils.TruncateAt.END);
            }
            LockIconTipsView lockIconTipsView5 = lockIconTipsController.tipsView;
            if (lockIconTipsView5 != null) {
                lockIconTipsView5.setMaxLines(2);
            }
        } else {
            if (lockIconTipsView4 != null) {
                lockIconTipsView4.setEllipsize(null);
            }
            LockIconTipsView lockIconTipsView6 = lockIconTipsController.tipsView;
            if (lockIconTipsView6 != null) {
                lockIconTipsView6.setMaxLines(1);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int i2 = lockIconTipsController.textWidth;
            int i3 = lockIconTipsController.lastWidth;
            int i4 = lockIconTipsController.lastMargin;
            int i5 = lockIconTipsController.rightMarginWidth;
            int i6 = lockIconTipsController.spaceViewWidth;
            int i7 = lockIconTipsController.lastSpaceViewWidth;
            c = 0;
            float f = lockIconTipsController.lastAlpha;
            ImageView imageView2 = lockIconTipsController.lockIcon;
            Integer numValueOf = imageView2 != null ? Integer.valueOf(imageView2.getVisibility()) : null;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("showTips, mTextWidth=", i2, i3, " , lastWidth = ", ", lastMargin = ");
            RectList$$ExternalSyntheticOutline0.m(i4, i5, ", rightMarginWidth = ", ", remainingWidth = ", sbM);
            RectList$$ExternalSyntheticOutline0.m(remainingWidth, i6, ", spaceViewWidth = ", ", lastSpaceViewWidth = ", sbM);
            IconProvider$$ExternalSyntheticOutline0.m(f, i7, ", lastAlpha = ", ", tipsView?.text = ", sbM);
            sbM.append(str);
            sbM.append(", lockIcon?.visibility = ");
            sbM.append(numValueOf);
            Log.d("SystemUi--Keyguard", "LockIconTipsController-->".concat(sbM.toString()));
        } else {
            c = 0;
        }
        boolean zIsNoNeedAnimator = lockIconTipsController.isNoNeedAnimator("showTips");
        LockIconTipsView lockIconTipsView7 = lockIconTipsController.tipsView;
        if (zIsNoNeedAnimator) {
            if (lockIconTipsView7 != null) {
                lockIconTipsView7.setWidth(lockIconTipsController.textWidth);
                lockIconTipsView7.setAlpha(1.0f);
            }
            TextView textView = lockIconTipsController.spaceView;
            if (textView != null) {
                textView.setWidth(lockIconTipsController.spaceViewWidth);
            }
            lockIconTipsController.setTipsMarginStart(lockIconTipsController.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_left), lockIconTipsController.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_right));
            lockIconTipsController.tipsShow = true;
            return;
        }
        float[] fArr = new float[2];
        fArr[c] = lockIconTipsController.lastAlpha;
        fArr[1] = 1.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lockIconTipsView7, "alpha", fArr);
        lockIconTipsController.tipsAlphaAnim = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
            objectAnimatorOfFloat.setStartDelay(340L);
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(lockIconTipsController.tipsView, "width", lockIconTipsController.lastWidth, lockIconTipsController.textWidth);
        lockIconTipsController.tipsWidthAnimator = objectAnimatorOfInt;
        if (objectAnimatorOfInt != null) {
            objectAnimatorOfInt.setDuration(350L);
            objectAnimatorOfInt.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
        }
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(lockIconTipsController.spaceView, "width", lockIconTipsController.lastSpaceViewWidth, lockIconTipsController.spaceViewWidth);
        lockIconTipsController.spaceViewWidthAnimator = objectAnimatorOfInt2;
        if (objectAnimatorOfInt2 != null) {
            objectAnimatorOfInt2.setDuration(350L);
            objectAnimatorOfInt2.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
        }
        float[] fArr2 = new float[2];
        fArr2[c] = (lockIconTipsController.lastMargin * 1.0f) / lockIconTipsController.rightMarginWidth;
        fArr2[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr2);
        lockIconTipsController.marginWidthAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(350L);
            valueAnimatorOfFloat.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
        }
        ValueAnimator valueAnimator = lockIconTipsController.marginWidthAnimator;
        if (valueAnimator != null) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(2);
            anonymousClass8.this$0 = lockIconTipsController;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(anonymousClass8);
        }
        ImageView imageView3 = lockIconTipsController.lockIcon;
        if (imageView3 != null && imageView3.getVisibility() == 8) {
            ObjectAnimator objectAnimator = lockIconTipsController.tipsWidthAnimator;
            if (objectAnimator != null) {
                objectAnimator.setDuration(0L);
            }
            ObjectAnimator objectAnimator2 = lockIconTipsController.spaceViewWidthAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.setDuration(0L);
            }
            ObjectAnimator objectAnimator3 = lockIconTipsController.tipsAlphaAnim;
            if (objectAnimator3 != null) {
                objectAnimator3.setStartDelay(0L);
            }
            ValueAnimator valueAnimator2 = lockIconTipsController.marginWidthAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(0L);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        lockIconTipsController.showTipsAnimSet = animatorSet3;
        ImageView imageView4 = lockIconTipsController.lockIcon;
        if (imageView4 == null || imageView4.getVisibility() != 8) {
            Animator[] animatorArr = new Animator[4];
            animatorArr[c] = lockIconTipsController.tipsWidthAnimator;
            z = true;
            animatorArr[1] = lockIconTipsController.spaceViewWidthAnimator;
            animatorArr[2] = lockIconTipsController.tipsAlphaAnim;
            animatorArr[3] = lockIconTipsController.marginWidthAnimator;
            animatorSet3.playTogether(animatorArr);
        } else {
            Animator[] animatorArr2 = new Animator[3];
            animatorArr2[c] = lockIconTipsController.tipsWidthAnimator;
            animatorArr2[1] = lockIconTipsController.spaceViewWidthAnimator;
            animatorArr2[2] = lockIconTipsController.tipsAlphaAnim;
            animatorSet3.playTogether(animatorArr2);
            z = true;
        }
        animatorSet3.start();
        lockIconTipsController.tipsShow = z;
    }

    public static final void access$updateTipsWidthIfNeed(LockIconTipsController lockIconTipsController) {
        if (!lockIconTipsController.keyguardUpdateMonitor.isKeyguardVisible$1() || TextUtils.isEmpty(lockIconTipsController.getInitialTipsMessage(lockIconTipsController.getTipsState())) || lockIconTipsController.getTipsState() != 4 || ((KeyguardStateControllerImpl) lockIconTipsController.keyguardStateController).mPrimaryBouncerShowing) {
            return;
        }
        lockIconTipsController.handler.post(lockIconTipsController.updateTipsWidthRunnable);
    }

    private final int getRemainingWidth() {
        int i = this.context.getResources().getDisplayMetrics().widthPixels;
        ImageView imageView = this.lockIcon;
        if (imageView != null && imageView.getVisibility() == 8) {
            return i;
        }
        ImageView imageView2 = this.lockIcon;
        int marginStart = 0;
        int width = i - (imageView2 != null ? imageView2.getWidth() : 0);
        LockIconTipsView lockIconTipsView = this.tipsView;
        if (lockIconTipsView != null) {
            ViewGroup.LayoutParams layoutParams = lockIconTipsView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
            }
        }
        return (width - marginStart) - (this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_view_margin) * 2);
    }

    public final void addToQueue(int i, String str, String str2) {
        if (i != 5) {
            if (this.tipsQueue.getSize() <= 0 || !Intrinsics.areEqual(String.valueOf(i), ((Triple) this.tipsQueue.last()).getSecond())) {
                this.tipsQueue.addLast(new Triple(1, String.valueOf(i), str));
                return;
            } else {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("addToQueue, same as tipsQueue.last(), ignore ", str2, "LockIconTipsController-->", "SystemUi--Keyguard");
                    return;
                }
                return;
            }
        }
        this.chargeTipKey = str2;
        if (this.tipsQueue.getSize() <= 0 || !Intrinsics.areEqual(str2, ((Triple) this.tipsQueue.last()).getSecond())) {
            this.tipsQueue.addLast(new Triple(0, str2, str));
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "addToQueue, same as tipsQueue.last(), ignore ", "LockIconTipsController-->", "SystemUi--Keyguard");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.oplus.systemui.keyguard.tips.LockIconTipsController$displayKeyguardTips$2$2, java.lang.Object] */
    public final void displayKeyguardTips(int i) {
        LockIconTipsController$displayKeyguardTips$2$3 lockIconTipsController$displayKeyguardTips$2$3;
        if (i == 0) {
            this.delayTime = 0L;
            this.tipsQueue.clear();
            this.lastShowTime = 0L;
        }
        Triple tripleQueueChecker = i != 0 ? i != 4 ? queueChecker(false) : new Triple(1, String.valueOf(i), getInitialTipsMessage(i)) : new Triple(2, String.valueOf(i), "");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockIconTipsController-->".concat("displayKeyguardTips, tipsState = " + i + ", message = " + tripleQueueChecker.getThird()));
        }
        LockIconTipsView lockIconTipsView = this.tipsView;
        if (lockIconTipsView != null) {
            Runnable runnable = this.updateRun;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            removeCallbacks(this.hideTipsRun);
            if (TextUtils.isEmpty((CharSequence) tripleQueueChecker.getThird())) {
                lockIconTipsController$displayKeyguardTips$2$3 = this.hideTipsRun;
            } else if (this.delayTime == 0) {
                ?? lockIconTipsController$displayKeyguardTips$2$2 = new LockIconTipsController$displayKeyguardTips$2$2();
                lockIconTipsController$displayKeyguardTips$2$2.$state = i;
                lockIconTipsController$displayKeyguardTips$2$2.$it = lockIconTipsView;
                lockIconTipsController$displayKeyguardTips$2$2.$messageTriple = tripleQueueChecker;
                lockIconTipsController$displayKeyguardTips$2$2.this$0 = this;
                VarHandle.storeStoreFence();
                lockIconTipsController$displayKeyguardTips$2$3 = lockIconTipsController$displayKeyguardTips$2$2;
            } else {
                LockIconTipsController$displayKeyguardTips$2$3 lockIconTipsController$displayKeyguardTips$2$32 = new LockIconTipsController$displayKeyguardTips$2$3();
                lockIconTipsController$displayKeyguardTips$2$32.this$0 = this;
                lockIconTipsController$displayKeyguardTips$2$32.$state = i;
                VarHandle.storeStoreFence();
                lockIconTipsController$displayKeyguardTips$2$3 = lockIconTipsController$displayKeyguardTips$2$32;
            }
            this.updateRun = lockIconTipsController$displayKeyguardTips$2$3;
            if (this.delayTime == 0) {
                setTipsState(i);
            }
            if (this.delayTime == 0 && Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Runnable runnable2 = this.updateRun;
                if (runnable2 != null) {
                    postAtFrontOfQueue(runnable2);
                    return;
                }
                return;
            }
            Runnable runnable3 = this.updateRun;
            if (runnable3 != null) {
                postDelayed(runnable3, this.delayTime + 10);
            }
        }
    }

    public final void forceHideTips() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3 = this.showTipsAnimSet;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.showTipsAnimSet) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.hideTipsAnimSet;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.hideTipsAnimSet) != null) {
            animatorSet.cancel();
        }
        notifyEndTipsShow();
        toStartPosition();
        this.tipsShow = false;
    }

    public final String getInitialTipsMessage(int i) {
        String string;
        boolean z = FaceSwitchHelper.getInstance(this.context).mFaceUnlockEnable && this.keyguardUpdateMonitor.isFaceEnrolled();
        boolean zIsPalmUnlockValid = ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockValid();
        if (i == 1) {
            string = this.context.getString(R.string.keyguard_faceunlock_tips_camera_occupied);
        } else if (i == 2) {
            string = this.context.getString((z && zIsPalmUnlockValid) ? R.string.keyguard_faceunlock_tips_commonunlock_not_available : zIsPalmUnlockValid ? R.string.keyguard_faceunlock_tips_palmunlock_not_available : R.string.keyguard_faceunlock_tips_camera_permission_disabled_faceunlock_not_available);
        } else if (i == 3) {
            string = this.context.getString(R.string.keyguard_faceunlock_tips_camera_error);
        } else if (i == 4) {
            string = this.context.getString(R.string.keyguard_lock_by_slide_down);
        } else if (i == 5) {
            string = this.currentChargeTip.toString();
        } else if (i != 19) {
            switch (i) {
                case 12:
                    string = this.context.getString(R.string.camera_hint);
                    break;
                case 13:
                    string = this.context.getString(R.string.voice_hint);
                    break;
                case 14:
                    string = this.context.getString(R.string.phone_hint);
                    break;
                default:
                    boolean z2 = FaceSwitchHelper.getInstance(this.context).mFaceUnlockEnable && this.keyguardUpdateMonitor.isFaceEnrolled();
                    boolean zIsPalmUnlockValid2 = ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockValid();
                    string = "";
                    switch (i) {
                        case 6:
                            string = this.context.getString(R.string.keyguard_fingerprint_tips_moving_too_fast);
                            break;
                        case 7:
                            string = this.context.getString(R.string.keyguard_fingerprint_tips_partial_shift);
                            break;
                        case 8:
                            string = this.context.getString(R.string.fingerprint_ql_tip_icon);
                            break;
                        case 9:
                            string = this.context.getString(R.string.fingerprint_ql_tip_point);
                            break;
                        case 10:
                            string = this.context.getString(R.string.kg_fingerprint_not_recognized);
                            break;
                        case 11:
                            this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isZero();
                            break;
                        case 15:
                            ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(false);
                            string = this.context.getString(R.string.keyguard_family_open_tip);
                            break;
                        case 16:
                            ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setShowUnderageTip(false);
                            string = this.context.getString(R.string.keyguard_underage_switch_system_tip);
                            break;
                        case 18:
                            string = this.context.getString(R.string.keyguard_fingerprint_verify_fail);
                            break;
                        case 20:
                            string = this.context.getString((z2 && zIsPalmUnlockValid2) ? R.string.keyguard_tips_fingerprint_moving_too_fast_and_palm_face_verifying : zIsPalmUnlockValid2 ? R.string.keyguard_tips_fingerprint_moving_too_fast_and_palm_verifying : R.string.keyguard_tips_fingerprint_moving_too_fast_and_face_verifying);
                            break;
                        case 21:
                            string = this.context.getString((z2 && zIsPalmUnlockValid2) ? R.string.keyguard_tips_fingerprint_verify_fail_and_palm_face_verifying : zIsPalmUnlockValid2 ? R.string.keyguard_tips_fingerprint_verify_fail_and_palm_verifying : R.string.keyguard_tips_fingerprint_verify_fail_and_face_verifying);
                            break;
                        case 22:
                            string = this.context.getString(R.string.keyguard_fingerprint_tips_incompat_film_detected);
                            break;
                    }
            }
        } else {
            string = this.context.getString((z && zIsPalmUnlockValid) ? R.string.keyguard_tips_face_palm_verify_fail_and_face_palm_try_again : zIsPalmUnlockValid ? R.string.keyguard_tips_palm_verify_fail_and_palm_try_again : R.string.keyguard_tips_face_verify_fail_and_face_try_again);
        }
        KgdLogUtil.i(TAG, "getInitialTipsMessage, state = " + i + ", message = " + string);
        OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
        if (!companion.getFINGERPRINT_BLOCK_POLICY_ENABLED() && i == 6) {
            companion.resetDisplayPowerOnAuthFailureIfNeeded(this.context);
        }
        return string;
    }

    @Override // com.android.systemui.keyguard.tips.OplusKeyguardTipsController
    public int getTipsState() {
        return this.tipsState;
    }

    public final void hideTips() {
        float f;
        if (!this.tipsShow) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockIconTipsController-->hideTips, tipsShow false");
                return;
            }
            return;
        }
        AnimatorSet animatorSet = this.hideTipsAnimSet;
        int i = 1;
        if (animatorSet != null && animatorSet.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockIconTipsController-->hideTips, hide tips animation is running");
                return;
            }
            return;
        }
        AnimatorSet animatorSet2 = this.showTipsAnimSet;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockIconTipsController-->hideTips, show tips animation is running, cancel");
            }
            AnimatorSet animatorSet3 = this.showTipsAnimSet;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        notifyEndTipsShow();
        int i2 = 0;
        if (isNoNeedAnimator("hideTips")) {
            toStartPosition();
            this.tipsShow = false;
            if ((getTipsState() == 5 || getTipsState() == 4) && updateSlideLockTipsIfNeeded("isNoNeedAnimator") == -1) {
                this.lastShowTime = 0L;
                return;
            }
            return;
        }
        LockIconTipsView lockIconTipsView = this.tipsView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lockIconTipsView, "alpha", lockIconTipsView != null ? lockIconTipsView.getAlpha() : 1.0f, 0.0f);
        this.tipsAlphaAnim = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
            f = 1.0f;
            objectAnimatorOfFloat.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
        } else {
            f = 1.0f;
        }
        LockIconTipsView lockIconTipsView2 = this.tipsView;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(lockIconTipsView2, "width", lockIconTipsView2 != null ? lockIconTipsView2.getWidth() : this.textWidth, 0);
        this.tipsWidthAnimator = objectAnimatorOfInt;
        if (objectAnimatorOfInt != null) {
            objectAnimatorOfInt.setDuration(350L);
            objectAnimatorOfInt.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
            objectAnimatorOfInt.setStartDelay(300L);
        }
        TextView textView = this.spaceView;
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(textView, "width", textView != null ? textView.getWidth() : this.spaceViewWidth, 0);
        this.spaceViewWidthAnimator = objectAnimatorOfInt2;
        if (objectAnimatorOfInt2 != null) {
            objectAnimatorOfInt2.setDuration(350L);
            objectAnimatorOfInt2.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
            objectAnimatorOfInt2.setStartDelay(300L);
        }
        LockIconTipsView lockIconTipsView3 = this.tipsView;
        ViewGroup.LayoutParams layoutParams = lockIconTipsView3 != null ? lockIconTipsView3.getLayoutParams() : null;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((((layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null) != null ? r7.getMarginEnd() : this.rightMarginWidth) * f) / this.rightMarginWidth, 0.0f);
        this.marginWidthAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(350L);
            valueAnimatorOfFloat.setInterpolator(new COUISpringInterpolator(0.9d, 0.0d));
            valueAnimatorOfFloat.setStartDelay(300L);
        }
        ValueAnimator valueAnimator = this.marginWidthAnimator;
        if (valueAnimator != null) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(i2);
            anonymousClass8.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(anonymousClass8);
        }
        ImageView imageView = this.lockIcon;
        if (imageView != null && imageView.getVisibility() == 8) {
            ObjectAnimator objectAnimator = this.tipsWidthAnimator;
            if (objectAnimator != null) {
                objectAnimator.setDuration(0L);
            }
            ObjectAnimator objectAnimator2 = this.tipsWidthAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.setStartDelay(300L);
            }
            ObjectAnimator objectAnimator3 = this.spaceViewWidthAnimator;
            if (objectAnimator3 != null) {
                objectAnimator3.setDuration(0L);
            }
            ObjectAnimator objectAnimator4 = this.spaceViewWidthAnimator;
            if (objectAnimator4 != null) {
                objectAnimator4.setStartDelay(300L);
            }
            ValueAnimator valueAnimator2 = this.marginWidthAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(0L);
            }
            ValueAnimator valueAnimator3 = this.marginWidthAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.setStartDelay(300L);
            }
        }
        this.hideTipsAnimSet = new AnimatorSet();
        ObjectAnimator objectAnimator5 = this.tipsAlphaAnim;
        if (objectAnimator5 != null) {
            AnonymousClass8 anonymousClass82 = new AnonymousClass8(i);
            anonymousClass82.this$0 = this;
            VarHandle.storeStoreFence();
            objectAnimator5.addUpdateListener(anonymousClass82);
        }
        if (getTipsState() != 4) {
            queueChecker(true);
        }
        AnimatorSet animatorSet4 = this.hideTipsAnimSet;
        if (animatorSet4 != null) {
            this.continueTipChecked = false;
            ImageView imageView2 = this.lockIcon;
            if (imageView2 == null || imageView2.getVisibility() != 8) {
                animatorSet4.playTogether(this.tipsWidthAnimator, this.spaceViewWidthAnimator, this.tipsAlphaAnim, this.marginWidthAnimator);
            } else {
                animatorSet4.playTogether(this.tipsWidthAnimator, this.spaceViewWidthAnimator, this.tipsAlphaAnim);
            }
            animatorSet4.start();
        }
        this.tipsShow = false;
    }

    @Override // com.android.systemui.keyguard.tips.OplusKeyguardTipsController
    public void init(ViewGroup viewGroup, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeExpansionStateManager shadeExpansionStateManager) {
        this.lockIconAndTips = viewGroup;
        this.lockIcon = (ImageView) viewGroup.findViewById(R.id.lock_icon);
        this.spaceView = (TextView) viewGroup.findViewById(R.id.lockicon_tips_space_view);
        this.tipsView = (LockIconTipsView) viewGroup.findViewById(R.id.lockicon_tips_view);
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.keyguardUpdateMonitor.registerCallback(this.updateMonitorCallback);
        this.wakefulnessLifecycle.addObserver(this.wakefulnessObserver);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSmartLock) {
            ((SysuiStatusBarStateController) this.statusBarStateController.get()).addCallback(this.statusBarStateListener);
        }
        ChargingAnimationImpl chargingAnimationImpl = ChargingAnimationImpl.getInstance(this.context);
        ChargingAnimationImpl.IChargeTipListener iChargeTipListener = this.chargeTipCallback;
        if (!chargingAnimationImpl.mChargeTipCallbacks.contains(iChargeTipListener)) {
            chargingAnimationImpl.mChargeTipCallbacks.add(iChargeTipListener);
        }
        this.userTracker.addCallback(this.userTrackerCallback, this.mainExecutor);
    }

    public final boolean isNoNeedAnimator(String str) {
        boolean z = this.screenLifecycle.getScreenState() == 2;
        boolean zIsKeyguardVisible$1 = this.keyguardUpdateMonitor.isKeyguardVisible$1();
        boolean z2 = this.keyguardUpdateMonitor.mKeyguardGoingAway;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockIconTipsController-->".concat(str + ", isScreenOn = " + z + ", isKeyguardVisible = " + zIsKeyguardVisible$1 + ", isKeyguardGoingAway = " + z2));
        }
        return (z && zIsKeyguardVisible$1) ? false : true;
    }

    public final boolean isTrustedToUntrusted() {
        boolean z = this.lastTrustState.get(KeyguardUpdateMonitor.getCurrentUser());
        boolean userHasTrust = this.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser());
        if (!z || userHasTrust) {
            return false;
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
            return true;
        }
        Log.d("SystemUi--Keyguard", "LockIconTipsController-->isTrustedToUntrusted, trusted to untrusted");
        return true;
    }

    @Override // com.android.systemui.keyguard.tips.OplusKeyguardTipsController
    public final void modifyTipsMargin() {
        LockIconTipsView lockIconTipsView = this.tipsView;
        if (!Intrinsics.areEqual(lockIconTipsView != null ? lockIconTipsView.getText() : null, "")) {
            LockIconTipsView lockIconTipsView2 = this.tipsView;
            if (!Intrinsics.areEqual(lockIconTipsView2 != null ? Float.valueOf(lockIconTipsView2.getAlpha()) : null, 0.0f)) {
                setTipsMarginStart(this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_left), this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_right));
                return;
            }
        }
        setTipsMarginStart(0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        if (com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportSmartLock == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int needShowSlideLock() {
        /*
            r13 = this;
            com.android.keyguard.KeyguardUpdateMonitor r0 = r13.keyguardUpdateMonitor
            int r1 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            boolean r0 = r0.getUserHasTrust(r1)
            com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher$Companion r1 = com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Companion
            com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher r1 = r1.getInstance()
            boolean r1 = r1.mOplusKeyguardLoad
            com.android.keyguard.KeyguardUpdateMonitor r2 = r13.keyguardUpdateMonitor
            boolean r2 = r2.isFingerprintAuthenticated()
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L2e
            com.android.keyguard.KeyguardUpdateMonitor r2 = r13.keyguardUpdateMonitor
            boolean r2 = r2.getIsFaceAuthenticated()
            if (r2 != 0) goto L2e
            com.android.systemui.statusbar.policy.KeyguardStateController r2 = r13.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r2 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r2
            boolean r2 = r2.mKeyguardGoingAway
            if (r2 != 0) goto L2e
            r2 = r4
            goto L2f
        L2e:
            r2 = r3
        L2f:
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L95
            java.lang.String r5 = "Keyguard"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r5 == 0) goto L95
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "LockIconTipsController-->"
            r5.<init>(r6)
            com.android.keyguard.KeyguardUpdateMonitor r6 = r13.keyguardUpdateMonitor
            boolean r6 = r6.isFingerprintAuthenticated()
            if (r6 != 0) goto L57
            com.android.keyguard.KeyguardUpdateMonitor r6 = r13.keyguardUpdateMonitor
            boolean r6 = r6.getIsFaceAuthenticated()
            if (r6 == 0) goto L55
            goto L57
        L55:
            r6 = r3
            goto L58
        L57:
            r6 = r4
        L58:
            com.android.systemui.statusbar.policy.KeyguardStateController r7 = r13.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r7 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r7
            boolean r7 = r7.mKeyguardGoingAway
            boolean r8 = r13.isTrustedToUntrusted()
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r9 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r9.getClass()
            boolean r9 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportSmartLock
            java.lang.String r10 = ", isBiometricAuthenticationSucceeded="
            java.lang.String r11 = ", isKeyguardGoingAway="
            java.lang.String r12 = "needShowSlideLock, isTrusted="
            java.lang.StringBuilder r6 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r12, r10, r11, r0, r6)
            java.lang.String r10 = ", isOplusKeyguardLoad = "
            java.lang.String r11 = ", isTrustedToUntrusted = "
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r10, r11, r6, r7, r1)
            java.lang.String r7 = ", isNoBiometricAuthentication = "
            java.lang.String r10 = ", KeyguardFeatureOption.isSupportSmartLock = "
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r7, r10, r6, r8, r2)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "SystemUi--Keyguard"
            android.util.Log.d(r6, r5)
        L95:
            if (r0 == 0) goto Lc0
            if (r2 != 0) goto La2
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportSmartLock
            if (r0 != 0) goto Lc0
        La2:
            if (r1 != 0) goto Lb4
            dagger.Lazy r13 = r13.statusBarStateController
            java.lang.Object r13 = r13.get()
            com.android.systemui.statusbar.SysuiStatusBarStateController r13 = (com.android.systemui.statusbar.SysuiStatusBarStateController) r13
            int r13 = r13.getState()
            r0 = 2
            if (r13 == r0) goto Lb4
            return r4
        Lb4:
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver$Companion r13 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.Companion
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r13 = r13.getInstance()
            boolean r13 = r13.isSuperPowerSaveState
            if (r13 == 0) goto Lbf
            return r4
        Lbf:
            return r3
        Lc0:
            boolean r13 = r13.isTrustedToUntrusted()
            if (r13 == 0) goto Lc7
            return r3
        Lc7:
            r13 = -1
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.tips.LockIconTipsController.needShowSlideLock():int");
    }

    public final Triple queueChecker(boolean z) {
        boolean z2;
        this.delayTime = 0L;
        if (this.tipsQueue.getSize() > 0) {
            z2 = true;
            if (this.lastShowTime == 0) {
                this.lastShowTime = System.currentTimeMillis();
                this.delayTime = 0L;
            } else if (this.tipsQueue.getSize() > 1) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.lastShowTime;
                if (jCurrentTimeMillis >= 1000) {
                    this.tipsQueue.removeFirstOrNull();
                    this.lastShowTime = z ? 0L : System.currentTimeMillis();
                    this.delayTime = 0L;
                } else {
                    this.delayTime = 1000 - jCurrentTimeMillis;
                }
            } else if (System.currentTimeMillis() - this.lastShowTime >= 2000) {
                this.lastShowTime = 0L;
                this.tipsQueue.removeFirstOrNull();
                this.delayTime = 0L;
                z2 = false;
            } else {
                this.delayTime = 2000 - (System.currentTimeMillis() - this.lastShowTime);
            }
        } else {
            z2 = false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockIconTipsController-->".concat("queueChecker, delayTime = " + this.delayTime + ", queue.size = " + this.tipsQueue.getSize()));
        }
        return z2 ? (Triple) this.tipsQueue.first() : new Triple(2, "0", "");
    }

    @Override // com.android.systemui.keyguard.tips.OplusKeyguardTipsController
    public final void setTipsMarginStart(int i, int i2) {
        LockIconTipsView lockIconTipsView = this.tipsView;
        ViewGroup.LayoutParams layoutParams = lockIconTipsView != null ? lockIconTipsView.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(i);
        }
        if (layoutParams2 != null) {
            layoutParams2.setMarginEnd(i2);
        }
        LockIconTipsView lockIconTipsView2 = this.tipsView;
        if (lockIconTipsView2 != null) {
            lockIconTipsView2.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.android.systemui.keyguard.tips.OplusKeyguardTipsController
    public void setTipsState(int i) {
        this.tipsState = i;
    }

    public final void toStartPosition() {
        LockIconTipsView lockIconTipsView = this.tipsView;
        if (lockIconTipsView != null) {
            lockIconTipsView.setAlpha(0.0f);
            lockIconTipsView.setWidth(0);
            lockIconTipsView.setText("");
        }
        TextView textView = this.spaceView;
        if (textView != null) {
            textView.setWidth(0);
        }
        setTipsMarginStart(0, 0);
        this.lastAlpha = 0.0f;
        this.lastWidth = 0;
        this.lastSpaceViewWidth = 0;
        this.lastMargin = 0;
    }

    public final int updateSlideLockTipsIfNeeded(String str) {
        int iNeedShowSlideLock = needShowSlideLock();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockIconTipsController-->".concat("updateSlideLockTipsIfNeeded reason=" + str + " show=" + iNeedShowSlideLock));
        }
        if (iNeedShowSlideLock == 0) {
            this.reShowTips = null;
            displayKeyguardTips(0);
            return iNeedShowSlideLock;
        }
        if (iNeedShowSlideLock != 1) {
            return iNeedShowSlideLock;
        }
        if (getTipsState() == 5 && this.tipsShow) {
            KgdLogUtil.i(TAG, "charge tips showing ,can not show slide lock");
            return iNeedShowSlideLock;
        }
        displayKeyguardTips(4);
        return iNeedShowSlideLock;
    }
}
