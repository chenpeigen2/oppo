package com.coui.appcompat.passworddial.gesture;

import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.coui.animatekit.progressive.HorizontalProgressiveConfig;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.coui.appcompat.passworddial.PasswordDialChainRevealListener;
import com.coui.appcompat.passworddial.PasswordUnlockGestureLayout;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialKeyView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialProgressiveController {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String VIEW_TAG_FOOTER_REVEAL = "coui_password_unlock_footer_reveal";
    private static final String VIEW_TAG_HEADER_REVEAL = "coui_password_unlock_header_reveal";
    private Integer blurSnapTargetOffsetY;
    private Map<View, Integer> cachedProgressiveOrder;
    private final HorizontalProgressiveConfig chainProgressiveConfig;
    public int collapsedOffsetY;
    public int currentMediumFoldOffsetX;
    public int currentOffsetY;
    private ViewTreeObserver.OnGlobalLayoutListener debugLayoutListener;
    private PasswordDialGestureDebugOverlay debugOverlay;
    public boolean debugOverlayEnabled;
    private final View deleteKey;
    public boolean deleteKeyChainActive;
    public boolean deleteKeyVisibilityAnimating;
    private final View dialRoot;
    public float dispatchRevealEnvelope;
    public float downRawX;
    public float downRawY;
    public boolean draggingVertical;
    public boolean fingerDrivingReveal;
    private List<? extends View> footerRevealTargets;
    public long gestureDownUptimeMs;
    public int gestureSeq;
    private View gestureTouchHost;
    private VelocityTracker gestureVelocityTracker;
    private View headerRevealTarget;
    private final PasswordDialMatrixTranslationXAnimHelper horizontalAlignAnimHelper;
    public boolean horizontalAlignDeleteGroupBound;
    private View horizontalAlignDeleteGroupPrimary;
    private View horizontalAlignGroupPrimary;
    public boolean horizontalAlignHeaderGroupBound;
    public float horizontalBulkTranslationX;
    private final ViewGroup host;
    public boolean hostDisappearFrozen;
    public final PasswordDialKeyRevealHelper keyRevealHelper;
    private final IdentityHashMap<View, Float> lastAnimatedAbsoluteTx;
    private Boolean lastChainAnimPreviewExit;
    private Float lastDebugRawX;
    private Float lastDebugRawY;
    public float lastDispatchedRevealProgress;
    private final IdentityHashMap<View, Float> lastHorizontalChainTranslationX;
    public long lastMediumFoldAlignChangeMs;
    public long lastMoveLogUptimeMs;
    public int lastProgressLogBucket;
    public long lastRevealFlowLogUptimeMs;
    public float lastRevealProgress;
    public boolean layoutInitialized;
    private final View.OnLayoutChangeListener mInitLayoutListener;
    public boolean mInitLayoutObserved;
    private View mInitObservedPanel;
    public boolean mInitPosted;
    private final Runnable mInitRunnable;
    public boolean mReleased;
    public float maxGlobalBlurRadiusPx;
    public int mediumFoldAlignGeneration;
    public int mediumFoldAlignTargetOffsetX;
    private Function1 onChainRevealProgressChanged;
    public float panelBlurRevealEnvelope;
    public boolean pendingPlayEnter;
    public boolean pendingShowExpanded;
    private Integer pendingSimulatedOffsetY;
    private Float pendingSimulatedRawX;
    private Integer pendingSnapTargetOffset;
    public float primaryChainProgress;
    private final PasswordDialMatrixProgressiveAnimHelper progressiveAnimHelper;
    public boolean progressiveDeleteGroupBound;
    private View progressiveDeleteGroupPrimary;
    private View progressiveGroupPrimary;
    public boolean progressiveHeaderGroupBound;
    private final List<View> progressiveKeys;
    public final boolean revealBlurSupported;
    private View revealPanel;
    private View scrollRevealTarget;
    public float snapFlingRatio;
    public int snapThresholdPx;
    public boolean solidRenderMode;
    public int startOffsetY;
    public boolean touchInstalled;
    public final int touchSlop;
    public int verticalRevealFlingGeneration;
    private static final Companion Companion = new Companion();
    private static final Set<String> HIGH_FREQUENCY_REVEAL_PHASES = SetsKt__SetsKt.setOf((Object[]) new String[]{"callback_skip", "callback_apply", "sync_visuals", "finger_move"});
    private static final int[] LEFT_OPEN_ORDER = {1, 2, 3, 2, 3, 4, 3, 4, 5, 5};
    private static final int[] LEFT_CLOSE_ORDER = {5, 4, 3, 4, 3, 2, 3, 2, 1, 1};
    private static final int[] CENTER_OPEN_ORDER = {2, 1, 2, 3, 2, 3, 4, 3, 4, 4};
    private static final int[] CENTER_CLOSE_ORDER = {3, 4, 3, 2, 3, 2, 1, 2, 1, 1};
    private static final int[] RIGHT_OPEN_ORDER = {3, 2, 1, 4, 3, 2, 5, 4, 3, 5};
    private static final int[] RIGHT_CLOSE_ORDER = {3, 4, 5, 2, 3, 4, 1, 2, 3, 1};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HostDisappearVisualState {
        public static final Companion Companion = new Companion();
        public final float alpha;
        public final float scaleX;
        public final float scaleY;
        public final float translationX;
        public final float translationY;
        public final float translationZ;
        private final View view;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final HostDisappearVisualState capture(View view) {
                return new HostDisappearVisualState(view, view.getTranslationX(), view.getTranslationY(), view.getAlpha(), view.getScaleX(), view.getScaleY(), view.getTranslationZ());
            }
        }

        public HostDisappearVisualState(View view, float f, float f2, float f3, float f4, float f5, float f6) {
            this.view = view;
            this.translationX = f;
            this.translationY = f2;
            this.alpha = f3;
            this.scaleX = f4;
            this.scaleY = f5;
            this.translationZ = f6;
        }

        public final View component1() {
            return this.view;
        }

        public final HostDisappearVisualState copy(View view, float f, float f2, float f3, float f4, float f5, float f6) {
            return new HostDisappearVisualState(view, f, f2, f3, f4, f5, f6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HostDisappearVisualState)) {
                return false;
            }
            HostDisappearVisualState hostDisappearVisualState = (HostDisappearVisualState) obj;
            return Intrinsics.areEqual(this.view, hostDisappearVisualState.view) && Float.compare(this.translationX, hostDisappearVisualState.translationX) == 0 && Float.compare(this.translationY, hostDisappearVisualState.translationY) == 0 && Float.compare(this.alpha, hostDisappearVisualState.alpha) == 0 && Float.compare(this.scaleX, hostDisappearVisualState.scaleX) == 0 && Float.compare(this.scaleY, hostDisappearVisualState.scaleY) == 0 && Float.compare(this.translationZ, hostDisappearVisualState.translationZ) == 0;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final float getScaleX() {
            return this.scaleX;
        }

        public final float getScaleY() {
            return this.scaleY;
        }

        public final float getTranslationX() {
            return this.translationX;
        }

        public final float getTranslationY() {
            return this.translationY;
        }

        public final float getTranslationZ() {
            return this.translationZ;
        }

        public final View getView() {
            return this.view;
        }

        public final int hashCode() {
            return Float.hashCode(this.translationZ) + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(this.translationY, ChangeSize$$ExternalSyntheticOutline0.m(this.translationX, this.view.hashCode() * 31, 31), 31), 31), 31), 31);
        }

        public final void restore() {
            this.view.setTranslationX(this.translationX);
            this.view.setTranslationY(this.translationY);
            this.view.setAlpha(this.alpha);
            this.view.setScaleX(this.scaleX);
            this.view.setScaleY(this.scaleY);
            this.view.setTranslationZ(this.translationZ);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("HostDisappearVisualState(view=");
            sb.append(this.view);
            sb.append(", translationX=");
            sb.append(this.translationX);
            sb.append(", translationY=");
            sb.append(this.translationY);
            sb.append(", alpha=");
            sb.append(this.alpha);
            sb.append(", scaleX=");
            sb.append(this.scaleX);
            sb.append(", scaleY=");
            sb.append(this.scaleY);
            sb.append(", translationZ=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.translationZ, ')');
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ProgressiveDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ProgressiveDirection[] $VALUES;
        public static final ProgressiveDirection CLOSE;
        public static final ProgressiveDirection OPEN;

        static {
            ProgressiveDirection progressiveDirection = new ProgressiveDirection("OPEN", 0);
            OPEN = progressiveDirection;
            ProgressiveDirection progressiveDirection2 = new ProgressiveDirection("CLOSE", 1);
            CLOSE = progressiveDirection2;
            ProgressiveDirection[] progressiveDirectionArr = {progressiveDirection, progressiveDirection2};
            $VALUES = progressiveDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(progressiveDirectionArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ProgressiveDirection valueOf(String str) {
            return (ProgressiveDirection) Enum.valueOf(ProgressiveDirection.class, str);
        }

        public static ProgressiveDirection[] values() {
            return (ProgressiveDirection[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void $r8$lambda$3OwNc26GQB1XEBCreMKZ0hiboAM(com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r13) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.$r8$lambda$3OwNc26GQB1XEBCreMKZ0hiboAM(com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean $r8$lambda$pXrnvzokkMamWswTR1oEZDsDP24(final com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController r17, android.view.View r18, android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.$r8$lambda$pXrnvzokkMamWswTR1oEZDsDP24(com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordDialProgressiveController(ViewGroup viewGroup, List<? extends View> list, View view, View view2, View view3, View view4, View view5, View view6, List<? extends View> list2, boolean z) {
        this.host = viewGroup;
        this.progressiveKeys = list;
        this.deleteKey = view;
        this.dialRoot = view2;
        this.gestureTouchHost = view3;
        this.revealPanel = view4;
        this.scrollRevealTarget = view5;
        this.headerRevealTarget = view6;
        this.footerRevealTargets = list2;
        this.solidRenderMode = z;
        HorizontalProgressiveConfig horizontalProgressiveConfig = new HorizontalProgressiveConfig();
        this.chainProgressiveConfig = horizontalProgressiveConfig;
        PasswordDialMatrixProgressiveAnimHelper passwordDialMatrixProgressiveAnimHelper = new PasswordDialMatrixProgressiveAnimHelper(horizontalProgressiveConfig);
        this.progressiveAnimHelper = passwordDialMatrixProgressiveAnimHelper;
        PasswordDialMatrixTranslationXAnimHelper passwordDialMatrixTranslationXAnimHelper = new PasswordDialMatrixTranslationXAnimHelper(horizontalProgressiveConfig);
        this.horizontalAlignAnimHelper = passwordDialMatrixTranslationXAnimHelper;
        this.touchSlop = ViewConfiguration.get(view2.getContext()).getScaledTouchSlop();
        this.currentOffsetY = 360;
        this.snapFlingRatio = 0.35f;
        PasswordDialProgressiveController$$ExternalSyntheticLambda1 passwordDialProgressiveController$$ExternalSyntheticLambda1 = new PasswordDialProgressiveController$$ExternalSyntheticLambda1();
        passwordDialProgressiveController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInitLayoutListener = passwordDialProgressiveController$$ExternalSyntheticLambda1;
        PasswordDialProgressiveController$$ExternalSyntheticLambda0 passwordDialProgressiveController$$ExternalSyntheticLambda0 = new PasswordDialProgressiveController$$ExternalSyntheticLambda0(1);
        passwordDialProgressiveController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInitRunnable = passwordDialProgressiveController$$ExternalSyntheticLambda0;
        this.lastDispatchedRevealProgress = -1.0f;
        this.cachedProgressiveOrder = MapsKt__MapsKt.emptyMap();
        this.lastProgressLogBucket = -1;
        this.lastHorizontalChainTranslationX = new IdentityHashMap<>();
        this.lastAnimatedAbsoluteTx = new IdentityHashMap<>();
        PasswordDialGestureLog.INSTANCE.getClass();
        PasswordDialProgressiveParamsHolder passwordDialProgressiveParamsHolder = PasswordDialProgressiveParamsHolder.INSTANCE;
        PasswordDialGestureLog.paramsGestureDebugEnabled = passwordDialProgressiveParamsHolder.get().getGestureDebugEnabled();
        PasswordDialGlobalBlurHelper.INSTANCE.getClass();
        this.revealBlurSupported = UIUtil.confirmLevelAnim(AnimLevel.MID_END);
        refreshGestureMetrics();
        applyChainProgressiveConfig();
        PasswordDialMediumFoldAlignParamsHolder passwordDialMediumFoldAlignParamsHolder = PasswordDialMediumFoldAlignParamsHolder.INSTANCE;
        passwordDialMatrixTranslationXAnimHelper.applyCatchUpParams(passwordDialMediumFoldAlignParamsHolder.get());
        this.keyRevealHelper = new PasswordDialKeyRevealHelper(view2.getResources().getDisplayMetrics().density);
        PasswordDialProgressiveParamsExtKt.observe(passwordDialProgressiveParamsHolder.get(), view2, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installParamsObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PasswordDialProgressiveParams) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(PasswordDialProgressiveParams passwordDialProgressiveParams) {
                PasswordDialProgressiveController.access$applyRuntimeParamsFromOliveLink(this.this$0);
            }
        });
        PasswordDialChainParamsExtKt.observe(PasswordDialChainParamsHolder.INSTANCE.get(), view2, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installParamsObserver$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PasswordDialChainParams) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(PasswordDialChainParams passwordDialChainParams) {
                PasswordDialProgressiveController.access$applyRuntimeParamsFromOliveLink(this.this$0);
            }
        });
        PasswordDialMediumFoldAlignParamsExtKt.observe(passwordDialMediumFoldAlignParamsHolder.get(), view2, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installParamsObserver$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PasswordDialMediumFoldAlignParams) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParams) {
                PasswordDialProgressiveController.access$applyRuntimeParamsFromOliveLink(this.this$0);
            }
        });
        passwordDialMatrixProgressiveAnimHelper.setOnProgressChangedCallback(new Function2() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.1
            public final void invoke(View view7, float f) {
                boolean z2;
                float fComputeHeaderRevealProgressFromKeys;
                PasswordDialProgressiveController passwordDialProgressiveController = PasswordDialProgressiveController.this;
                if (passwordDialProgressiveController.hostDisappearFrozen) {
                    return;
                }
                if (PasswordDialProgressiveController.access$isChainParticipant(passwordDialProgressiveController, view7)) {
                    PasswordDialProgressiveController.this.applyKeyRevealVisuals(f, view7);
                }
                PasswordDialProgressiveController passwordDialProgressiveController2 = PasswordDialProgressiveController.this;
                View viewProgressivePrimaryKey = passwordDialProgressiveController2.progressivePrimaryKey();
                if (viewProgressivePrimaryKey != null && view7 == viewProgressivePrimaryKey) {
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
                    passwordDialProgressiveController2.primaryChainProgress = fCoerceIn;
                    passwordDialProgressiveController2.lastRevealProgress = fCoerceIn;
                    z2 = true;
                } else {
                    z2 = false;
                }
                PasswordDialProgressiveController passwordDialProgressiveController3 = PasswordDialProgressiveController.this;
                if (passwordDialProgressiveController3.deleteKeyChainActive) {
                    passwordDialProgressiveController3.syncDeleteTranslationFromZeroKey(view7, null);
                    PasswordDialProgressiveController.access$syncDeleteRevealFromZeroKey(PasswordDialProgressiveController.this, view7, f);
                }
                PasswordDialProgressiveController.this.syncHeaderTranslationFromPrimaryIfGrouped(view7, null);
                if (z2 && PasswordDialProgressiveController.this.usesPanelReveal()) {
                    PasswordDialProgressiveController.this.syncPanelRevealEffects();
                }
                PasswordDialProgressiveController passwordDialProgressiveController4 = PasswordDialProgressiveController.this;
                if (passwordDialProgressiveController4.fingerDrivingReveal) {
                    if (z2) {
                        PasswordDialProgressiveController.logRevealFlow$default(passwordDialProgressiveController4, "callback_skip", KeyguardSecurityStatistic.FINGER_TYPE, Float.valueOf(f), null, view7, null, 40);
                        return;
                    }
                    return;
                }
                if (z2) {
                    passwordDialProgressiveController4.dispatchChainRevealProgress(passwordDialProgressiveController4.primaryChainProgress);
                }
                PasswordDialProgressiveController passwordDialProgressiveController5 = PasswordDialProgressiveController.this;
                if (!passwordDialProgressiveController5.fingerDrivingReveal && passwordDialProgressiveController5.pendingSnapTargetOffset != null) {
                    PasswordDialProgressiveController.this.finishPendingSnapAnimationIfReady();
                }
                if (z2) {
                    boolean zUsesPanelReveal = PasswordDialProgressiveController.this.usesPanelReveal();
                    PasswordDialProgressiveController passwordDialProgressiveController6 = PasswordDialProgressiveController.this;
                    if (zUsesPanelReveal) {
                        passwordDialProgressiveController6.syncUnlockRevealVisuals(null, "chain_cb");
                        fComputeHeaderRevealProgressFromKeys = PasswordDialProgressiveController.this.primaryChainProgress;
                    } else {
                        fComputeHeaderRevealProgressFromKeys = passwordDialProgressiveController6.computeHeaderRevealProgressFromKeys();
                        PasswordDialProgressiveController passwordDialProgressiveController7 = PasswordDialProgressiveController.this;
                        passwordDialProgressiveController7.lastRevealProgress = fComputeHeaderRevealProgressFromKeys;
                        float f2 = passwordDialProgressiveController7.collapsedOffsetY;
                        passwordDialProgressiveController7.currentOffsetY = RangesKt___RangesKt.coerceIn(MathKt.roundToInt(f2 - (fComputeHeaderRevealProgressFromKeys * f2)), 0, passwordDialProgressiveController7.collapsedOffsetY);
                        PasswordDialProgressiveController.this.applyDialRevealVisuals(fComputeHeaderRevealProgressFromKeys);
                    }
                    PasswordDialProgressiveController.logRevealFlow$default(PasswordDialProgressiveController.this, "callback_apply", "chain", Float.valueOf(fComputeHeaderRevealProgressFromKeys), null, view7, null, 40);
                    PasswordDialProgressiveController.access$logProgressIfNeeded(PasswordDialProgressiveController.this, fComputeHeaderRevealProgressFromKeys);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((View) obj, ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }
        });
        passwordDialMatrixProgressiveAnimHelper.setOnTranslationChangedCallback(new Function2() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.2
            public final void invoke(View view7, float f) {
                if (PasswordDialProgressiveController.this.hostDisappearFrozen) {
                    return;
                }
                if (view7 instanceof PasswordDialKeyView) {
                    ((PasswordDialKeyView) view7).onChainTranslationChanged$coui_support_passworddial_release(f);
                } else if (view7 instanceof PasswordDialIconKeyView) {
                    ((PasswordDialIconKeyView) view7).onChainTranslationChanged$coui_support_passworddial_release(f);
                }
                PasswordDialProgressiveController.this.syncHeaderTranslationFromPrimaryIfGrouped(view7, Float.valueOf(f));
                PasswordDialProgressiveController passwordDialProgressiveController = PasswordDialProgressiveController.this;
                if (passwordDialProgressiveController.deleteKeyChainActive) {
                    passwordDialProgressiveController.syncDeleteTranslationFromZeroKey(view7, Float.valueOf(f));
                }
                PasswordDialProgressiveController.this.reconcileMediumFoldHorizontalOffsetAfterVerticalChain();
                if (PasswordDialProgressiveController.this.usesPanelReveal()) {
                    PasswordDialProgressiveController passwordDialProgressiveController2 = PasswordDialProgressiveController.this;
                    if (passwordDialProgressiveController2.fingerDrivingReveal) {
                        return;
                    }
                    View viewProgressivePrimaryKey = passwordDialProgressiveController2.progressivePrimaryKey();
                    if (viewProgressivePrimaryKey == null || view7 == viewProgressivePrimaryKey) {
                        PasswordDialProgressiveController.this.syncPanelRevealEffects();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((View) obj, ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }
        });
        passwordDialMatrixTranslationXAnimHelper.setResolveAnimStartAbsolute(new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.3
            @Override // kotlin.jvm.functions.Function1
            public final Float invoke(View view7) {
                Float f = (Float) PasswordDialProgressiveController.this.lastAnimatedAbsoluteTx.get(view7);
                return Float.valueOf(f == null ? PasswordDialProgressiveController.this.resolveKeyAbsoluteTranslationX(view7) : f.floatValue());
            }
        });
        passwordDialMatrixTranslationXAnimHelper.setOnTranslationChangedCallback(new Function2() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.4
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((View) obj, ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(View view7, float f) {
                PasswordDialProgressiveController passwordDialProgressiveController = PasswordDialProgressiveController.this;
                if (passwordDialProgressiveController.hostDisappearFrozen) {
                    return;
                }
                PasswordDialProgressiveController.access$onHorizontalAlignAnimatedAbsoluteChanged(passwordDialProgressiveController, view7, f);
            }
        });
        final Function1 function1 = new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installHorizontalChainTouchReleaseHooks$releaseListener$1
            {
                super(1);
            }

            public final void invoke(View view7) {
                if (this.this$0.horizontalAlignAnimHelper.isRunning()) {
                    PasswordDialProgressiveController.access$reconcileHorizontalChainTranslationXAfterKeyTouchRelease(this.this$0, view7);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.INSTANCE;
            }
        };
        for (View view7 : list) {
            if (view7 instanceof PasswordDialKeyView) {
                PasswordDialKeyView passwordDialKeyView = (PasswordDialKeyView) view7;
                final PasswordDialKeyView passwordDialKeyView2 = (PasswordDialKeyView) view7;
                passwordDialKeyView.setOnTouchMotionLayoutReleasedListener$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installHorizontalChainTouchReleaseHooks$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        function1.invoke(passwordDialKeyView2);
                        return Unit.INSTANCE;
                    }
                });
            } else if (view7 instanceof PasswordDialIconKeyView) {
                PasswordDialIconKeyView passwordDialIconKeyView = (PasswordDialIconKeyView) view7;
                final PasswordDialIconKeyView passwordDialIconKeyView2 = (PasswordDialIconKeyView) view7;
                passwordDialIconKeyView.setOnTouchMotionLayoutReleasedListener$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installHorizontalChainTouchReleaseHooks$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        function1.invoke(passwordDialIconKeyView2);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        View view8 = this.deleteKey;
        final PasswordDialIconKeyView passwordDialIconKeyView3 = view8 instanceof PasswordDialIconKeyView ? (PasswordDialIconKeyView) view8 : null;
        if (passwordDialIconKeyView3 != null) {
            passwordDialIconKeyView3.setOnTouchMotionLayoutReleasedListener$coui_support_passworddial_release(new Function0() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$installHorizontalChainTouchReleaseHooks$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    function1.invoke(passwordDialIconKeyView3);
                    return Unit.INSTANCE;
                }
            });
        }
        Function1 function12 = new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$bindChainRevealPressPrepare$prepare$1
            {
                super(1);
            }

            public final void invoke(View view9) {
                PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = this.this$0.keyRevealHelper;
                if (passwordDialKeyRevealHelper == null) {
                    passwordDialKeyRevealHelper = null;
                }
                passwordDialKeyRevealHelper.prepareForPress(view9);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.INSTANCE;
            }
        };
        for (View view9 : this.progressiveKeys) {
            if (view9 instanceof PasswordDialKeyView) {
                ((PasswordDialKeyView) view9).setChainRevealPressPrepare$coui_support_passworddial_release(function12);
            } else if (view9 instanceof PasswordDialIconKeyView) {
                ((PasswordDialIconKeyView) view9).setChainRevealPressPrepare$coui_support_passworddial_release(function12);
            }
        }
        View view10 = this.deleteKey;
        PasswordDialIconKeyView passwordDialIconKeyView4 = view10 instanceof PasswordDialIconKeyView ? (PasswordDialIconKeyView) view10 : null;
        if (passwordDialIconKeyView4 != null) {
            passwordDialIconKeyView4.setChainRevealPressPrepare$coui_support_passworddial_release(function12);
        }
        if (this.collapsedOffsetY <= 0 || this.progressiveKeys.isEmpty()) {
            return;
        }
        int i = this.collapsedOffsetY;
        this.currentOffsetY = i;
        this.startOffsetY = i;
        snapAllKeysToRevealOffset(i);
    }

    public static final void access$applyRuntimeParamsFromOliveLink(PasswordDialProgressiveController passwordDialProgressiveController) {
        if (passwordDialProgressiveController.hostDisappearFrozen) {
            return;
        }
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        passwordDialGestureLog.getClass();
        PasswordDialProgressiveParamsHolder passwordDialProgressiveParamsHolder = PasswordDialProgressiveParamsHolder.INSTANCE;
        PasswordDialGestureLog.paramsGestureDebugEnabled = passwordDialProgressiveParamsHolder.get().getGestureDebugEnabled();
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = passwordDialProgressiveController.keyRevealHelper;
        if (passwordDialKeyRevealHelper == null) {
            passwordDialKeyRevealHelper = null;
        }
        passwordDialKeyRevealHelper.refreshParams();
        int i = passwordDialProgressiveController.collapsedOffsetY;
        float fCoerceIn = i > 0 ? RangesKt___RangesKt.coerceIn(1.0f - (passwordDialProgressiveController.currentOffsetY / i), 0.0f, 1.0f) : passwordDialProgressiveController.lastRevealProgress;
        passwordDialProgressiveController.refreshGestureMetrics();
        passwordDialProgressiveController.applyChainProgressiveConfig();
        passwordDialProgressiveController.horizontalAlignAnimHelper.applyCatchUpParams(PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get());
        int i2 = passwordDialProgressiveController.collapsedOffsetY;
        passwordDialProgressiveController.currentOffsetY = i2 > 0 ? RangesKt___RangesKt.coerceIn(MathKt.roundToInt((1.0f - fCoerceIn) * i2), 0, passwordDialProgressiveController.collapsedOffsetY) : 0;
        passwordDialProgressiveController.startOffsetY = RangesKt___RangesKt.coerceIn(passwordDialProgressiveController.startOffsetY, 0, passwordDialProgressiveController.collapsedOffsetY);
        passwordDialProgressiveController.progressiveAnimHelper.setProgressRange(passwordDialProgressiveController.collapsedOffsetY);
        passwordDialProgressiveController.progressiveAnimHelper.syncOffset(passwordDialProgressiveController.currentOffsetY);
        passwordDialProgressiveController.syncAllKeyRevealVisualsFromTranslation();
        passwordDialProgressiveController.syncHeaderTranslationFromPrimaryIfGrouped((View) CollectionsKt___CollectionsKt.firstOrNull((List) passwordDialProgressiveController.progressiveKeys), null);
        passwordDialProgressiveController.lastRevealProgress = fCoerceIn;
        if (passwordDialProgressiveController.usesPanelReveal()) {
            passwordDialProgressiveController.primaryChainProgress = fCoerceIn;
        }
        passwordDialProgressiveController.syncUnlockRevealVisuals(null, "chain");
        if (!passwordDialProgressiveController.usesPanelReveal()) {
            passwordDialProgressiveController.applyDialRevealVisuals(fCoerceIn);
        }
        passwordDialGestureLog.getClass();
        passwordDialProgressiveController.setGestureDebugOverlayEnabled(PasswordDialGestureLog.paramsGestureDebugEnabled);
        if (passwordDialProgressiveController.layoutInitialized) {
            boolean chainAnimPreviewExit = passwordDialProgressiveParamsHolder.get().getChainAnimPreviewExit();
            Boolean bool = passwordDialProgressiveController.lastChainAnimPreviewExit;
            if (bool != null && !bool.equals(Boolean.valueOf(chainAnimPreviewExit))) {
                if (chainAnimPreviewExit) {
                    int i3 = passwordDialProgressiveController.collapsedOffsetY;
                    TouchArea touchArea = TouchArea.LEFT;
                    passwordDialProgressiveController.playChainAnimInternal(i3, ProgressiveDirection.CLOSE, "playExitAnim");
                } else {
                    passwordDialProgressiveController.playEnterAnimInternal();
                }
            }
            passwordDialProgressiveController.lastChainAnimPreviewExit = Boolean.valueOf(chainAnimPreviewExit);
        }
    }

    public static final void access$finishMediumFoldAlignWithConvergeIfNeeded(final PasswordDialProgressiveController passwordDialProgressiveController, final int i, final Function0 function0) {
        passwordDialProgressiveController.getClass();
        float alignEpsilonPx = PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get().getAlignEpsilonPx();
        float f = i;
        float fAbs = Math.abs(passwordDialProgressiveController.dialRoot.getTranslationX() - f);
        for (View view : passwordDialProgressiveController.progressiveKeys) {
            if (!isKeyTouchMotionAffectingLayout(view)) {
                Float fValueOf = passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(view);
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(passwordDialProgressiveController.resolveKeyAbsoluteTranslationX(view));
                }
                fAbs = Math.max(fAbs, Math.abs(fValueOf.floatValue() - f));
            }
        }
        View view2 = passwordDialProgressiveController.headerRevealTarget;
        if (view2 != null) {
            fAbs = Math.max(fAbs, Math.abs(view2.getTranslationX() - f));
        }
        View view3 = passwordDialProgressiveController.deleteKey;
        if (view3 != null && !isKeyTouchMotionAffectingLayout(view3)) {
            Float fValueOf2 = passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(view3);
            if (fValueOf2 == null) {
                View viewProgressiveZeroKey = passwordDialProgressiveController.progressiveZeroKey();
                fValueOf2 = viewProgressiveZeroKey != null ? passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(viewProgressiveZeroKey) : null;
                if (fValueOf2 == null) {
                    fValueOf2 = Float.valueOf(passwordDialProgressiveController.resolveKeyAbsoluteTranslationX(view3));
                }
            }
            fAbs = Math.max(fAbs, Math.abs(fValueOf2.floatValue() - f));
        }
        if (fAbs <= alignEpsilonPx) {
            passwordDialProgressiveController.snapAllKeysToHorizontalOffset(i);
            passwordDialProgressiveController.currentMediumFoldOffsetX = i;
            passwordDialProgressiveController.mediumFoldAlignTargetOffsetX = i;
            passwordDialProgressiveController.seedLastHorizontalChainTranslationXFromKeys();
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        passwordDialProgressiveController.mediumFoldAlignTargetOffsetX = i;
        passwordDialProgressiveController.expandKeysHorizontalTranslationToAbsolute();
        passwordDialProgressiveController.seedLastAnimatedAbsoluteTxFromKeys();
        passwordDialProgressiveController.applyHorizontalBulkDecomposition();
        passwordDialProgressiveController.seedLastHorizontalChainTranslationXFromKeys();
        final int i2 = passwordDialProgressiveController.mediumFoldAlignGeneration + 1;
        passwordDialProgressiveController.mediumFoldAlignGeneration = i2;
        passwordDialProgressiveController.horizontalAlignAnimHelper.convergeTo(i, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$finishMediumFoldAlignWithConvergeIfNeeded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = i2;
                PasswordDialProgressiveController passwordDialProgressiveController2 = passwordDialProgressiveController;
                if (i3 == passwordDialProgressiveController2.mediumFoldAlignGeneration) {
                    if (!zBooleanValue) {
                        passwordDialProgressiveController2.snapAllKeysToHorizontalOffset(i);
                        PasswordDialProgressiveController passwordDialProgressiveController3 = passwordDialProgressiveController;
                        int i4 = i;
                        passwordDialProgressiveController3.currentMediumFoldOffsetX = i4;
                        passwordDialProgressiveController3.mediumFoldAlignTargetOffsetX = i4;
                        passwordDialProgressiveController3.seedLastHorizontalChainTranslationXFromKeys();
                    }
                    Function0 function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final boolean access$isChainParticipant(PasswordDialProgressiveController passwordDialProgressiveController, View view) {
        if (passwordDialProgressiveController.progressiveKeys.contains(view)) {
            return true;
        }
        return passwordDialProgressiveController.deleteKeyChainActive && view == passwordDialProgressiveController.deleteKey;
    }

    public static final void access$logProgressIfNeeded(PasswordDialProgressiveController passwordDialProgressiveController, float f) {
        int i;
        float alpha;
        passwordDialProgressiveController.getClass();
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        passwordDialGestureLog.getClass();
        if (PasswordDialGestureLog.isDebugEnabled() && (i = (int) (20.0f * f)) != passwordDialProgressiveController.lastProgressLogBucket) {
            passwordDialProgressiveController.lastProgressLogBucket = i;
            View view = passwordDialProgressiveController.scrollRevealTarget;
            if (view != null) {
                alpha = resolveScrollContentTarget(view).getAlpha();
            } else {
                View view2 = passwordDialProgressiveController.headerRevealTarget;
                if (view2 == null) {
                    view2 = passwordDialProgressiveController.dialRoot;
                }
                alpha = view2.getAlpha();
            }
            String progress = formatProgress(1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
            StringBuilder sb = new StringBuilder("progress[callback] seq=");
            sb.append(passwordDialProgressiveController.gestureSeq);
            sb.append(" reveal=");
            sb.append(formatProgress(f));
            sb.append(" dismiss=");
            sb.append(progress);
            sb.append(" offset=");
            sb.append(passwordDialProgressiveController.currentOffsetY);
            sb.append(" alpha=");
            sb.append(formatProgress(alpha));
            sb.append(" blur=");
            PasswordDialGlobalBlurHelper passwordDialGlobalBlurHelper = PasswordDialGlobalBlurHelper.INSTANCE;
            float fCoerceIn = 1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            float f2 = passwordDialProgressiveController.maxGlobalBlurRadiusPx;
            passwordDialGlobalBlurHelper.getClass();
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f) * f2;
            float f3 = passwordDialProgressiveController.maxGlobalBlurRadiusPx;
            sb.append(formatProgress(fCoerceIn2 / (f3 >= 1.0f ? f3 : 1.0f)));
            passwordDialGestureLog.d(sb.toString());
        }
    }

    public static final void access$onHorizontalAlignAnimatedAbsoluteChanged(PasswordDialProgressiveController passwordDialProgressiveController, View view, float f) {
        passwordDialProgressiveController.lastAnimatedAbsoluteTx.put(view, Float.valueOf(f));
        View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) passwordDialProgressiveController.progressiveKeys);
        if (view2 != null && view == view2) {
            passwordDialProgressiveController.horizontalBulkTranslationX = f;
        }
        passwordDialProgressiveController.applyHorizontalBulkDecomposition();
    }

    public static final void access$onSnapFlingFinished(PasswordDialProgressiveController passwordDialProgressiveController, boolean z, int i, int i2, int i3) {
        if (i3 != passwordDialProgressiveController.verticalRevealFlingGeneration) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("target=", i, i2, " fingerWas=", " gen=");
            sbM.append(i3);
            logRevealFlow$default(passwordDialProgressiveController, "snap_fling_stale", "fling_cb", null, null, null, sbM.toString(), 28);
            return;
        }
        logRevealFlow$default(passwordDialProgressiveController, z ? "snap_fling_canceled" : "snap_fling_end", "fling_cb", null, null, null, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "target=", " fingerWas="), 28);
        passwordDialProgressiveController.pendingSnapTargetOffset = null;
        if (!z) {
            passwordDialProgressiveController.settleRevealToOffset(i);
            return;
        }
        int i4 = passwordDialProgressiveController.collapsedOffsetY;
        if (passwordDialProgressiveController.currentOffsetY < i4 / 2) {
            i4 = 0;
        }
        passwordDialProgressiveController.settleRevealToOffset(i4);
    }

    public static final void access$reconcileHorizontalChainTranslationXAfterKeyTouchRelease(PasswordDialProgressiveController passwordDialProgressiveController, View view) {
        float fResolveKeyAbsoluteTranslationX;
        Float f;
        if (passwordDialProgressiveController.deleteKeyChainActive && view == passwordDialProgressiveController.deleteKey) {
            View viewProgressiveZeroKey = passwordDialProgressiveController.progressiveZeroKey();
            if (viewProgressiveZeroKey == null || (f = passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(viewProgressiveZeroKey)) == null) {
                f = passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(view);
            }
            if (f == null) {
                if (viewProgressiveZeroKey == null) {
                    viewProgressiveZeroKey = view;
                }
                fResolveKeyAbsoluteTranslationX = passwordDialProgressiveController.resolveKeyAbsoluteTranslationX(viewProgressiveZeroKey);
            } else {
                fResolveKeyAbsoluteTranslationX = f.floatValue();
            }
        } else {
            Float f2 = passwordDialProgressiveController.lastAnimatedAbsoluteTx.get(view);
            if (f2 == null) {
                f2 = passwordDialProgressiveController.lastHorizontalChainTranslationX.get(view);
            }
            fResolveKeyAbsoluteTranslationX = f2 == null ? passwordDialProgressiveController.resolveKeyAbsoluteTranslationX(view) : f2.floatValue();
        }
        float f3 = fResolveKeyAbsoluteTranslationX - passwordDialProgressiveController.horizontalBulkTranslationX;
        if (Math.abs(view.getTranslationX() - f3) > 0.5f) {
            view.setTranslationX(f3);
        }
        passwordDialProgressiveController.lastHorizontalChainTranslationX.put(view, Float.valueOf(fResolveKeyAbsoluteTranslationX));
        if (passwordDialProgressiveController.deleteKeyChainActive && view == passwordDialProgressiveController.progressiveZeroKey()) {
            syncDeleteTranslationXFromZeroKey$default(passwordDialProgressiveController, view);
        }
    }

    public static final void access$syncDeleteRevealFromZeroKey(PasswordDialProgressiveController passwordDialProgressiveController, View view, float f) {
        View view2;
        View view3 = passwordDialProgressiveController.deleteKey;
        if (view3 == null || !passwordDialProgressiveController.deleteKeyChainActive || view == null || (view2 = passwordDialProgressiveController.progressiveDeleteGroupPrimary) == null || view != view2) {
            return;
        }
        passwordDialProgressiveController.applyKeyRevealVisuals(f, view3);
    }

    public static View findClickableInHierarchy(float f, float f2, View view) {
        View viewFindClickableInHierarchy;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            do {
                childCount--;
                if (-1 < childCount) {
                    View childAt = viewGroup.getChildAt(childCount);
                    childAt.getClass();
                    viewFindClickableInHierarchy = findClickableInHierarchy(f, f2, childAt);
                }
            } while (viewFindClickableInHierarchy == null);
            return viewFindClickableInHierarchy;
        }
        if (view.isClickable() && view.getVisibility() == 0 && PasswordDialGestureRegions.INSTANCE.isRawPointInsideViewOnScreen$coui_support_passworddial_release(view, f, f2)) {
            return view;
        }
        return null;
    }

    public static String formatProgress(float f) {
        return String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f))}, 1));
    }

    public static String formatTy(Float f) {
        return (f == null || Float.isNaN(f.floatValue())) ? "n/a" : String.format("%.1f", Arrays.copyOf(new Object[]{f}, 1));
    }

    public static boolean isKeyTouchMotionAffectingLayout(View view) {
        if (view instanceof PasswordDialKeyView) {
            return ((PasswordDialKeyView) view).isTouchMotionAffectingLayout$coui_support_passworddial_release();
        }
        if (view instanceof PasswordDialIconKeyView) {
            return ((PasswordDialIconKeyView) view).isTouchMotionAffectingLayout$coui_support_passworddial_release();
        }
        return false;
    }

    public static void logRevealFlow$default(PasswordDialProgressiveController passwordDialProgressiveController, String str, String str2, Float f, Float f2, View view, String str3, int i) {
        float fAverageOfFloat;
        String string;
        String str4;
        float f3;
        Float f4 = (i & 4) != 0 ? null : f;
        Float f5 = (i & 8) != 0 ? null : f2;
        View view2 = (i & 16) != 0 ? null : view;
        String str5 = (i & 32) != 0 ? "" : str3;
        passwordDialProgressiveController.getClass();
        PasswordDialGestureLog.INSTANCE.getClass();
        if (PasswordDialGestureLog.isDebugEnabled() && passwordDialProgressiveController.usesPanelReveal()) {
            float fComputeOffsetRevealProgress = passwordDialProgressiveController.computeOffsetRevealProgress();
            float f6 = passwordDialProgressiveController.primaryChainProgress;
            float fAbs = Math.abs(fComputeOffsetRevealProgress - f6);
            View view3 = passwordDialProgressiveController.headerRevealTarget;
            if (passwordDialProgressiveController.progressiveKeys.isEmpty()) {
                fAverageOfFloat = Float.NaN;
            } else {
                List<View> list = passwordDialProgressiveController.progressiveKeys;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(((View) it.next()).getTranslationY()));
                }
                fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
            }
            float f7 = passwordDialProgressiveController.currentOffsetY;
            boolean z = view3 != null && Math.abs(view3.getTranslationY() - f7) >= 0.5f;
            boolean z2 = fAbs >= 0.02f;
            if (view2 != null) {
                Float f8 = f4;
                StringBuilder sb = new StringBuilder(" keyId=");
                sb.append(view2.getId());
                sb.append(" keyP=");
                sb.append(formatProgress(f8 != null ? f8.floatValue() : 0.0f));
                string = sb.toString();
            } else {
                string = "";
            }
            String str6 = (z && z2) ? " MISMATCH_TY+PROG" : z ? " MISMATCH_TY" : z2 ? " MISMATCH_PROG" : "";
            Float f9 = f5;
            if (HIGH_FREQUENCY_REVEAL_PHASES.contains(str)) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                str4 = "";
                f3 = fComputeOffsetRevealProgress;
                if (jUptimeMillis - passwordDialProgressiveController.lastRevealFlowLogUptimeMs < (str6.length() > 0 ? 250L : 80L)) {
                    return;
                } else {
                    passwordDialProgressiveController.lastRevealFlowLogUptimeMs = jUptimeMillis;
                }
            } else {
                str4 = "";
                f3 = fComputeOffsetRevealProgress;
            }
            PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("[", str, "] seq=");
            BluetoothUtils$$ExternalSyntheticOutline0.m(passwordDialProgressiveController.gestureSeq, " src=", str2, " finger=", sbM);
            sbM.append(passwordDialProgressiveController.fingerDrivingReveal);
            sbM.append(" addGroup=");
            sbM.append(passwordDialProgressiveController.progressiveHeaderGroupBound);
            sbM.append("  offsetY=");
            sbM.append(passwordDialProgressiveController.currentOffsetY);
            sbM.append('/');
            sbM.append(passwordDialProgressiveController.collapsedOffsetY);
            sbM.append(" last=");
            sbM.append(formatProgress(passwordDialProgressiveController.lastRevealProgress));
            sbM.append(" offsetP=");
            sbM.append(formatProgress(f3));
            sbM.append(" keyP=");
            sbM.append(formatProgress(f6));
            sbM.append(" Δp=");
            sbM.append(formatProgress(fAbs));
            sbM.append(" headerTy=");
            sbM.append(formatTy(view3 != null ? Float.valueOf(view3.getTranslationY()) : null));
            sbM.append(" expectTy=");
            sbM.append(formatTy(Float.valueOf(f7)));
            sbM.append(" avgKeyTy=");
            sbM.append(formatTy(Float.valueOf(fAverageOfFloat)));
            sbM.append(f9 != null ? " bulkTy=".concat(formatTy(Float.valueOf(f9.floatValue()))) : str4);
            sbM.append(" headerα=");
            sbM.append(formatProgress(view3 != null ? view3.getAlpha() : 1.0f));
            sbM.append(string);
            sbM.append(str6);
            sbM.append(str5.length() > 0 ? " ".concat(str5) : str4);
            passwordDialGestureLog.reveal(sbM.toString());
        }
    }

    public static void notifyTouchChainTranslationXIfActive(float f, View view) {
        if (view instanceof PasswordDialKeyView) {
            ((PasswordDialKeyView) view).onChainTranslationXChanged$coui_support_passworddial_release(f);
        } else if (view instanceof PasswordDialIconKeyView) {
            ((PasswordDialIconKeyView) view).onChainTranslationXChanged$coui_support_passworddial_release(f);
        }
    }

    public static int[] resolveProgressiveOrder(TouchArea touchArea, ProgressiveDirection progressiveDirection) {
        int iOrdinal = touchArea.ordinal();
        if (iOrdinal == 0) {
            return progressiveDirection == ProgressiveDirection.OPEN ? LEFT_OPEN_ORDER : LEFT_CLOSE_ORDER;
        }
        if (iOrdinal == 1) {
            return progressiveDirection == ProgressiveDirection.OPEN ? CENTER_OPEN_ORDER : CENTER_CLOSE_ORDER;
        }
        if (iOrdinal == 2) {
            return progressiveDirection == ProgressiveDirection.OPEN ? RIGHT_OPEN_ORDER : RIGHT_CLOSE_ORDER;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static View resolveScrollContentTarget(View view) {
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        return viewGroup.getChildCount() > 0 ? viewGroup.getChildAt(0) : view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDeleteKeyChainActive$lambda$4(PasswordDialProgressiveController passwordDialProgressiveController) {
        passwordDialProgressiveController.bindProgressiveDeleteGroup();
        Map<View, Integer> mapEffectiveProgressiveOrder = passwordDialProgressiveController.effectiveProgressiveOrder();
        if (!mapEffectiveProgressiveOrder.isEmpty()) {
            passwordDialProgressiveController.progressiveAnimHelper.setProgressiveOrder(mapEffectiveProgressiveOrder);
        }
        passwordDialProgressiveController.resetProgressiveBase();
        passwordDialProgressiveController.syncDeleteTranslationFromZeroKey(passwordDialProgressiveController.progressiveZeroKey(), null);
    }

    public static void syncDeleteTranslationXFromZeroKey$default(PasswordDialProgressiveController passwordDialProgressiveController, View view) {
        View viewProgressiveZeroKey;
        View view2;
        if (passwordDialProgressiveController.horizontalAlignDeleteGroupBound && (viewProgressiveZeroKey = passwordDialProgressiveController.progressiveZeroKey()) != null) {
            if ((view == null || view == viewProgressiveZeroKey) && (view2 = passwordDialProgressiveController.deleteKey) != null) {
                float translationX = viewProgressiveZeroKey.getTranslationX();
                if (Math.abs(view2.getTranslationX() - translationX) < 0.5f) {
                    return;
                }
                view2.setTranslationX(translationX);
            }
        }
    }

    public final void animateMediumFoldAlignTo(final int i, MediumFoldAlignShiftDirection mediumFoldAlignShiftDirection, final Function0 function0) {
        TouchArea touchArea;
        PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParams = PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get();
        this.horizontalAlignAnimHelper.applyCatchUpParams(passwordDialMediumFoldAlignParams);
        int iOrdinal = mediumFoldAlignShiftDirection.ordinal();
        if (iOrdinal == 0) {
            touchArea = TouchArea.LEFT;
        } else if (iOrdinal == 1) {
            touchArea = TouchArea.RIGHT;
        } else {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            touchArea = TouchArea.CENTER;
        }
        int[] iArrResolveProgressiveOrder = resolveProgressiveOrder(touchArea, ProgressiveDirection.OPEN);
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.progressiveKeys.size());
        boolean z = false;
        int i2 = 0;
        for (Object obj : this.progressiveKeys) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            linkedHashMap.put((View) obj, Integer.valueOf(iArrResolveProgressiveOrder[i2]));
            i2 = i3;
        }
        this.horizontalAlignAnimHelper.setProgressiveOrder(linkedHashMap);
        bindHorizontalAlignHeaderGroup();
        if (this.deleteKeyChainActive) {
            bindHorizontalAlignDeleteGroup();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.lastMediumFoldAlignChangeMs;
        if (j > 0 && jUptimeMillis - j < ((long) passwordDialMediumFoldAlignParams.getRapidSwitchWindowMs())) {
            z = true;
        }
        this.lastMediumFoldAlignChangeMs = jUptimeMillis;
        int iRoundToInt = MathKt.roundToInt(resolvePrimaryKeyTranslationXForAlign());
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("mediumFoldAlign live=", iRoundToInt, i, " -> ", " area=");
        sbM.append(touchArea);
        sbM.append(" rapid=");
        sbM.append(z);
        passwordDialGestureLog.d(sbM.toString());
        this.mediumFoldAlignTargetOffsetX = i;
        expandKeysHorizontalTranslationToAbsolute();
        seedLastAnimatedAbsoluteTxFromKeys();
        applyHorizontalBulkDecomposition();
        seedLastHorizontalChainTranslationXFromKeys();
        final int i4 = this.mediumFoldAlignGeneration + 1;
        this.mediumFoldAlignGeneration = i4;
        this.horizontalAlignAnimHelper.flingTo(i, z, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.animateMediumFoldAlignTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i5 = i4;
                PasswordDialProgressiveController passwordDialProgressiveController = this;
                if (i5 == passwordDialProgressiveController.mediumFoldAlignGeneration) {
                    if (zBooleanValue) {
                        Function0 function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    } else {
                        PasswordDialProgressiveController.access$finishMediumFoldAlignWithConvergeIfNeeded(passwordDialProgressiveController, i, function0);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void animateRevealToOffset(int i, int i2) {
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, this.collapsedOffsetY);
        this.pendingSnapTargetOffset = Integer.valueOf(iCoerceIn);
        this.blurSnapTargetOffsetY = Integer.valueOf(iCoerceIn);
        this.progressiveAnimHelper.syncOffset(RangesKt___RangesKt.coerceIn(i2, 0, this.collapsedOffsetY));
        this.progressiveAnimHelper.moveTo(iCoerceIn);
        syncHeaderTranslationFromPrimary();
        ViewGroup viewGroup = this.host;
        PasswordDialProgressiveController$$ExternalSyntheticLambda0 passwordDialProgressiveController$$ExternalSyntheticLambda0 = new PasswordDialProgressiveController$$ExternalSyntheticLambda0(2);
        passwordDialProgressiveController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.post(passwordDialProgressiveController$$ExternalSyntheticLambda0);
        if (usesPanelReveal()) {
            return;
        }
        applyDialRevealVisuals(computeHeaderRevealProgressFromKeys());
    }

    public final void applyChainProgressiveConfig() {
        PasswordDialChainParamsKt.applyTo(PasswordDialChainParamsHolder.INSTANCE.get(), this.chainProgressiveConfig);
        if (this.solidRenderMode) {
            this.chainProgressiveConfig.setDragBaseResponse(0.5f);
            this.chainProgressiveConfig.setReleaseResponse(0.5f);
            this.chainProgressiveConfig.setDragResponseStep(0.0f);
            this.chainProgressiveConfig.setReleaseResponseStep(0.0f);
            this.chainProgressiveConfig.setReleaseResponseVelocityDelta(0.1f);
        }
    }

    public final void applyCollapsedStateImmediate() {
        View view;
        int i = this.collapsedOffsetY;
        this.currentOffsetY = i;
        this.startOffsetY = i;
        for (View view2 : this.progressiveKeys) {
            view2.setTranslationY(this.collapsedOffsetY);
            applyKeyRevealVisuals(0.0f, view2);
        }
        if (this.deleteKeyChainActive && (view = this.deleteKey) != null) {
            view.setTranslationY(this.collapsedOffsetY);
            applyKeyRevealVisuals(0.0f, view);
        }
        syncHeaderTranslationFromPrimary();
        this.progressiveAnimHelper.setProgressRange(this.collapsedOffsetY);
        this.progressiveAnimHelper.syncOffset(this.currentOffsetY);
        this.lastRevealProgress = 0.0f;
        this.primaryChainProgress = 0.0f;
        resetPanelBlurSnapState(0.0f);
        syncUnlockRevealVisuals(Float.valueOf(this.collapsedOffsetY), "collapsed");
        if (!usesPanelReveal()) {
            applyDialRevealVisuals(0.0f);
        }
        dispatchChainRevealProgress(0.0f);
    }

    public final void applyDialRevealVisuals(float f) {
        if (this.hostDisappearFrozen) {
            return;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dialRoot.setTranslationY(0.0f);
        View view = this.dialRoot;
        float panelRevealAlphaMin = PasswordDialProgressiveParamsHolder.INSTANCE.get().getPanelRevealAlphaMin();
        view.setAlpha(RangesKt___RangesKt.coerceIn((RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f) * (1.0f - panelRevealAlphaMin)) + panelRevealAlphaMin, 0.0f, 1.0f));
        this.dialRoot.setRenderEffect(null);
    }

    public final void applyGestureOffset(int i) {
        PasswordDialProgressiveController passwordDialProgressiveController;
        this.currentOffsetY = RangesKt___RangesKt.coerceIn(i, 0, this.collapsedOffsetY);
        float fComputeOffsetRevealProgress = computeOffsetRevealProgress();
        if (this.fingerDrivingReveal) {
            passwordDialProgressiveController = this;
        } else {
            passwordDialProgressiveController = this;
            logRevealFlow$default(passwordDialProgressiveController, "finger_drive_on", "offset", null, null, null, null, 60);
        }
        passwordDialProgressiveController.fingerDrivingReveal = true;
        passwordDialProgressiveController.primaryChainProgress = fComputeOffsetRevealProgress;
        passwordDialProgressiveController.lastRevealProgress = fComputeOffsetRevealProgress;
        passwordDialProgressiveController.blurSnapTargetOffsetY = Integer.valueOf(passwordDialProgressiveController.currentOffsetY);
        int iCoerceIn = RangesKt___RangesKt.coerceIn(passwordDialProgressiveController.resolveHelperOffsetFromKeys(passwordDialProgressiveController.currentOffsetY), 0, passwordDialProgressiveController.collapsedOffsetY);
        if (Math.abs(iCoerceIn - r10) > 0.5f) {
            passwordDialProgressiveController.progressiveAnimHelper.syncOffset(iCoerceIn);
        }
        passwordDialProgressiveController.progressiveAnimHelper.moveTo(passwordDialProgressiveController.currentOffsetY);
        passwordDialProgressiveController.syncAllKeyRevealVisualsFromTranslation();
        passwordDialProgressiveController.syncPanelRevealEffects();
        passwordDialProgressiveController.dispatchChainRevealProgress(fComputeOffsetRevealProgress);
        if (passwordDialProgressiveController.usesPanelReveal()) {
            return;
        }
        passwordDialProgressiveController.applyDialRevealVisuals(fComputeOffsetRevealProgress);
    }

    public final void applyHorizontalBulkDecomposition() {
        Float f;
        float f2 = this.horizontalBulkTranslationX;
        if (Math.abs(this.dialRoot.getTranslationX() - f2) > 0.5f) {
            this.dialRoot.setTranslationX(f2);
        }
        View view = this.headerRevealTarget;
        if (view != null && Math.abs(view.getTranslationX() - f2) >= 0.5f) {
            view.setTranslationX(f2);
            this.lastHorizontalChainTranslationX.put(view, Float.valueOf(f2));
        }
        for (View view2 : this.progressiveKeys) {
            Float f3 = this.lastAnimatedAbsoluteTx.get(view2);
            if (f3 != null) {
                float fFloatValue = f3.floatValue();
                this.lastHorizontalChainTranslationX.put(view2, Float.valueOf(fFloatValue));
                float f4 = fFloatValue - f2;
                if (isKeyTouchMotionAffectingLayout(view2)) {
                    notifyTouchChainTranslationXIfActive(f4, view2);
                } else if (Math.abs(view2.getTranslationX() - f4) > 0.5f) {
                    view2.setTranslationX(f4);
                }
            }
        }
        View view3 = this.deleteKey;
        if (view3 != null) {
            View viewProgressiveZeroKey = progressiveZeroKey();
            if ((viewProgressiveZeroKey == null || (f = this.lastAnimatedAbsoluteTx.get(viewProgressiveZeroKey)) == null) && (f = this.lastAnimatedAbsoluteTx.get(view3)) == null) {
                return;
            }
            float fFloatValue2 = f.floatValue();
            this.lastHorizontalChainTranslationX.put(view3, Float.valueOf(fFloatValue2));
            float f5 = fFloatValue2 - f2;
            if (isKeyTouchMotionAffectingLayout(view3)) {
                notifyTouchChainTranslationXIfActive(f5, view3);
            } else if (Math.abs(view3.getTranslationX() - f5) > 0.5f) {
                view3.setTranslationX(f5);
            }
        }
    }

    public final void applyKeyRevealVisuals(float f, View view) {
        boolean z = this.deleteKeyVisibilityAnimating && view == this.deleteKey;
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = this.keyRevealHelper;
        if (passwordDialKeyRevealHelper == null) {
            passwordDialKeyRevealHelper = null;
        }
        passwordDialKeyRevealHelper.apply(view, f, z, this.collapsedOffsetY);
    }

    public final void applyProgressiveOrder(TouchArea touchArea, ProgressiveDirection progressiveDirection, String str) {
        int[] iArrResolveProgressiveOrder = resolveProgressiveOrder(touchArea, progressiveDirection);
        boolean z = this.cachedProgressiveOrder.size() == this.progressiveKeys.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.progressiveKeys.size());
        int i = 0;
        for (Object obj : this.progressiveKeys) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            View view = (View) obj;
            int i3 = iArrResolveProgressiveOrder[i];
            Integer num = this.cachedProgressiveOrder.get(view);
            if (num == null || num.intValue() != i3) {
                z = false;
            }
            linkedHashMap.put(view, Integer.valueOf(i3));
            i = i2;
        }
        if (!z || this.cachedProgressiveOrder.isEmpty()) {
            this.cachedProgressiveOrder = linkedHashMap;
            Map<View, Integer> mapEffectiveProgressiveOrder = effectiveProgressiveOrder();
            if (!mapEffectiveProgressiveOrder.isEmpty()) {
                this.progressiveAnimHelper.setProgressiveOrder(mapEffectiveProgressiveOrder);
            }
            PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
            passwordDialGestureLog.getClass();
            if (PasswordDialGestureLog.isDebugEnabled()) {
                StringBuilder sb = new StringBuilder("progressiveOrder area=");
                sb.append(touchArea);
                sb.append(" direction=");
                sb.append(progressiveDirection);
                sb.append(" offset=");
                sb.append(this.currentOffsetY);
                sb.append(" orders=");
                sb.append(Arrays.toString(iArrResolveProgressiveOrder));
                sb.append(str.length() > 0 ? " ".concat(str) : "");
                passwordDialGestureLog.d(sb.toString());
            }
        }
    }

    public final void bindHorizontalAlignDeleteGroup() {
        View viewProgressiveZeroKey;
        View view;
        if (!this.deleteKeyChainActive || (viewProgressiveZeroKey = progressiveZeroKey()) == null || (view = this.deleteKey) == null) {
            return;
        }
        if (this.horizontalAlignDeleteGroupBound && this.horizontalAlignDeleteGroupPrimary == viewProgressiveZeroKey) {
            return;
        }
        View view2 = this.horizontalAlignDeleteGroupPrimary;
        if (view2 != null) {
            this.horizontalAlignAnimHelper.removeGroup(view2);
        }
        this.horizontalAlignDeleteGroupPrimary = null;
        this.horizontalAlignDeleteGroupBound = false;
        this.horizontalAlignAnimHelper.addGroup(viewProgressiveZeroKey, view);
        this.horizontalAlignDeleteGroupPrimary = viewProgressiveZeroKey;
        this.horizontalAlignDeleteGroupBound = true;
        syncDeleteTranslationXFromZeroKey$default(this, viewProgressiveZeroKey);
    }

    public final void bindHorizontalAlignHeaderGroup() {
        View view;
        View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
        if (view2 == null || (view = this.headerRevealTarget) == null) {
            return;
        }
        if (this.horizontalAlignHeaderGroupBound && this.horizontalAlignGroupPrimary == view2) {
            return;
        }
        View view3 = this.horizontalAlignGroupPrimary;
        if (view3 != null) {
            this.horizontalAlignAnimHelper.removeGroup(view3);
        }
        this.horizontalAlignGroupPrimary = null;
        this.horizontalAlignHeaderGroupBound = false;
        this.horizontalAlignAnimHelper.addGroup(view2, view);
        this.horizontalAlignGroupPrimary = view2;
        this.horizontalAlignHeaderGroupBound = true;
    }

    public final void bindProgressiveDeleteGroup() {
        View viewProgressiveZeroKey;
        View view;
        if (!this.deleteKeyChainActive || (viewProgressiveZeroKey = progressiveZeroKey()) == null || (view = this.deleteKey) == null) {
            return;
        }
        if (this.progressiveDeleteGroupBound && this.progressiveDeleteGroupPrimary == viewProgressiveZeroKey) {
            return;
        }
        View view2 = this.progressiveDeleteGroupPrimary;
        if (view2 != null) {
            this.progressiveAnimHelper.removeGroup(view2);
        }
        this.progressiveDeleteGroupPrimary = null;
        this.progressiveDeleteGroupBound = false;
        this.progressiveAnimHelper.addGroup(viewProgressiveZeroKey, view);
        this.progressiveDeleteGroupPrimary = viewProgressiveZeroKey;
        this.progressiveDeleteGroupBound = true;
        syncDeleteTranslationFromZeroKey(viewProgressiveZeroKey, null);
    }

    public final void bindUnlockGesture(View view, View view2, List<? extends View> list) {
        if (this.mReleased) {
            return;
        }
        stopWaitingForInitLayout();
        this.gestureTouchHost = view;
        this.revealPanel = view2;
        this.footerRevealTargets = list;
        View view3 = null;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ScrollView) || StringsKt__StringsKt.contains((CharSequence) childAt.getClass().getSimpleName(), (CharSequence) "ScrollView", false)) {
                    view3 = childAt;
                    break;
                }
            }
        }
        this.scrollRevealTarget = view3;
        resolveRevealSceneTargets(view2, view, list);
        resumeAfterHostDisappearIfNeeded();
        if (!this.layoutInitialized) {
            initCollapsed();
            return;
        }
        releaseTouchListener();
        this.touchInstalled = false;
        refreshGestureMetrics();
        this.collapsedOffsetY = this.collapsedOffsetY;
        applyCollapsedStateImmediate();
        installTouchIfNeeded();
        if (this.debugOverlayEnabled) {
            refreshDebugOverlay();
        }
    }

    public final void cancelVerticalRevealAnimation() {
        this.verticalRevealFlingGeneration++;
        this.progressiveAnimHelper.cancel();
        this.pendingSnapTargetOffset = null;
    }

    public final float computeHeaderRevealProgressFromKeys() {
        float fAverageOfFloat;
        int i;
        if (this.collapsedOffsetY <= 0) {
            return 1.0f;
        }
        if (this.progressiveKeys.isEmpty()) {
            return this.lastRevealProgress;
        }
        boolean zShouldDriveRevealTargetsViaKeyOneChain = shouldDriveRevealTargetsViaKeyOneChain();
        List<View> list = this.progressiveKeys;
        if (zShouldDriveRevealTargetsViaKeyOneChain) {
            View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (view == null) {
                i = this.currentOffsetY;
            } else if (isKeyTouchMotionAffectingLayout(view)) {
                View view2 = (View) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.progressiveKeys), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$resolvePrimaryKeyTranslationYForReveal$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(View view3) {
                        PasswordDialProgressiveController passwordDialProgressiveController = this.this$0;
                        int i2 = PasswordDialProgressiveController.$r8$clinit;
                        passwordDialProgressiveController.getClass();
                        return Boolean.valueOf(!PasswordDialProgressiveController.isKeyTouchMotionAffectingLayout(view3));
                    }
                }));
                if (view2 != null) {
                    fAverageOfFloat = view2.getTranslationY();
                } else {
                    i = this.currentOffsetY;
                }
            } else {
                fAverageOfFloat = view.getTranslationY();
            }
            fAverageOfFloat = i;
        } else {
            fAverageOfFloat = (float) SequencesKt___SequencesKt.averageOfFloat(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$computeHeaderRevealProgressFromKeys$referenceTranslationY$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(View view3) {
                    PasswordDialProgressiveController passwordDialProgressiveController = this.this$0;
                    int i2 = PasswordDialProgressiveController.$r8$clinit;
                    passwordDialProgressiveController.getClass();
                    return Boolean.valueOf(!PasswordDialProgressiveController.isKeyTouchMotionAffectingLayout(view3));
                }
            }), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$computeHeaderRevealProgressFromKeys$referenceTranslationY$2
                @Override // kotlin.jvm.functions.Function1
                public final Float invoke(View view3) {
                    return Float.valueOf(view3.getTranslationY());
                }
            }));
        }
        return RangesKt___RangesKt.coerceIn(1.0f - (fAverageOfFloat / this.collapsedOffsetY), 0.0f, 1.0f);
    }

    public final float computeOffsetRevealProgress() {
        int i = this.collapsedOffsetY;
        if (i <= 0) {
            return 1.0f;
        }
        return RangesKt___RangesKt.coerceIn(1.0f - (this.currentOffsetY / i), 0.0f, 1.0f);
    }

    public final String deleteTraceChainState$coui_support_passworddial_release() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.currentOffsetY);
        sb.append('/');
        sb.append(this.primaryChainProgress);
        sb.append('/');
        sb.append(this.deleteKeyChainActive);
        sb.append('/');
        sb.append(this.hostDisappearFrozen);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchChainRevealProgress(float r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r9 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r9, r0, r1)
            boolean r2 = r8.fingerDrivingReveal
            if (r2 == 0) goto Lf
            r8.dispatchRevealEnvelope = r9
        Ld:
            r0 = r9
            goto L5b
        Lf:
            java.lang.Integer r2 = r8.blurSnapTargetOffsetY
            r3 = 1017370378(0x3ca3d70a, float:0.02)
            r4 = 1065017672(0x3f7ae148, float:0.98)
            if (r2 == 0) goto L4b
            int r2 = r2.intValue()
            float r2 = r8.revealProgressForOffset(r2)
            float r5 = r8.dispatchRevealEnvelope
            r6 = 981668463(0x3a83126f, float:0.001)
            float r7 = r5 + r6
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 <= 0) goto L31
            float r0 = java.lang.Math.max(r5, r9)
            goto L48
        L31:
            float r6 = r5 - r6
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 >= 0) goto L3c
            float r0 = java.lang.Math.min(r5, r9)
            goto L48
        L3c:
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L42
            r0 = r1
            goto L48
        L42:
            int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r1 > 0) goto L47
            goto L48
        L47:
            r0 = r9
        L48:
            r8.dispatchRevealEnvelope = r0
            goto L5b
        L4b:
            float r2 = r8.dispatchRevealEnvelope
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L53
            r0 = r1
            goto L5b
        L53:
            int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r1 > 0) goto L58
            goto L5b
        L58:
            r8.dispatchRevealEnvelope = r9
            goto Ld
        L5b:
            float r9 = r8.lastDispatchedRevealProgress
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 != 0) goto L62
            goto L6f
        L62:
            r8.lastDispatchedRevealProgress = r0
            kotlin.jvm.functions.Function1 r8 = r8.onChainRevealProgressChanged
            if (r8 == 0) goto L6f
            java.lang.Float r9 = java.lang.Float.valueOf(r0)
            r8.invoke(r9)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.dispatchChainRevealProgress(float):void");
    }

    public final Map effectiveProgressiveOrder() {
        if (!this.cachedProgressiveOrder.isEmpty()) {
            return this.cachedProgressiveOrder;
        }
        if (this.progressiveKeys.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        int[] iArrResolveProgressiveOrder = resolveProgressiveOrder(TouchArea.CENTER, this.currentOffsetY >= this.collapsedOffsetY / 2 ? ProgressiveDirection.OPEN : ProgressiveDirection.CLOSE);
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.progressiveKeys.size());
        int i = 0;
        for (Object obj : this.progressiveKeys) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            linkedHashMap.put((View) obj, Integer.valueOf(iArrResolveProgressiveOrder[i]));
            i = i2;
        }
        return linkedHashMap;
    }

    public final void expandIfIdleAndCollapsed$coui_support_passworddial_release() {
        if (this.hostDisappearFrozen || this.pendingPlayEnter || this.pendingShowExpanded || this.blurSnapTargetOffsetY != null || this.pendingSnapTargetOffset != null || this.fingerDrivingReveal || this.currentOffsetY == 0) {
            return;
        }
        if (!this.layoutInitialized) {
            this.pendingShowExpanded = true;
            return;
        }
        PasswordDialGestureLog.INSTANCE.d("expandIfIdleAndCollapsed currentOffsetY=" + this.currentOffsetY);
        showExpandedImmediatelyInternal();
    }

    public final void expandKeysHorizontalTranslationToAbsolute() {
        float translationX = this.host.getTranslationX() + this.dialRoot.getTranslationX();
        if (Math.abs(translationX) <= PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get().getAlignEpsilonPx()) {
            return;
        }
        this.dialRoot.setTranslationX(0.0f);
        this.host.setTranslationX(0.0f);
        this.horizontalBulkTranslationX = 0.0f;
        for (View view : this.progressiveKeys) {
            view.setTranslationX(view.getTranslationX() + translationX);
        }
        View view2 = this.deleteKey;
        if (view2 != null) {
            view2.setTranslationX(view2.getTranslationX() + translationX);
        }
        View view3 = this.headerRevealTarget;
        if (view3 == null) {
            return;
        }
        view3.setTranslationX(0.0f);
    }

    public final void finishPendingSnapAnimationIfReady() {
        Integer num;
        Integer num2 = this.pendingSnapTargetOffset;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
            if (view == null || Math.abs(view.getTranslationY() - iIntValue) > 0.5f || (num = this.pendingSnapTargetOffset) == null) {
                return;
            }
            int iIntValue2 = num.intValue();
            this.pendingSnapTargetOffset = null;
            this.currentOffsetY = iIntValue2;
            float fRevealProgressForOffset = revealProgressForOffset(iIntValue2);
            this.lastRevealProgress = fRevealProgressForOffset;
            this.primaryChainProgress = fRevealProgressForOffset;
            this.progressiveAnimHelper.syncOffset(iIntValue2);
            snapAllKeysToRevealOffset(iIntValue2);
            if (usesPanelReveal()) {
                resetPanelBlurSnapState(fRevealProgressForOffset);
                syncPanelRevealEffects();
            }
            dispatchChainRevealProgress(fRevealProgressForOffset);
            View view2 = this.dialRoot;
            COUIPasswordDial cOUIPasswordDial = view2 instanceof COUIPasswordDial ? (COUIPasswordDial) view2 : null;
            if (cOUIPasswordDial != null) {
                cOUIPasswordDial.checkDeleteTraceState$coui_support_passworddial_release("chain_settled");
            }
        }
    }

    public final void freezeForHostDisappear() {
        if (this.hostDisappearFrozen) {
            return;
        }
        releaseAllKeysTouchForPanelGesture();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(this.dialRoot);
        linkedHashSet.add(this.host);
        linkedHashSet.addAll(this.progressiveKeys);
        View view = this.deleteKey;
        if (view != null) {
            linkedHashSet.add(view);
        }
        View view2 = this.headerRevealTarget;
        if (view2 != null) {
            linkedHashSet.add(view2);
        }
        Iterator<T> it = this.footerRevealTargets.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((View) it.next());
        }
        View view3 = this.scrollRevealTarget;
        if (view3 != null) {
            linkedHashSet.add(view3);
            linkedHashSet.add(resolveScrollContentTarget(view3));
        }
        HostDisappearVisualState.Companion companion = HostDisappearVisualState.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(companion.capture((View) it2.next()));
        }
        this.hostDisappearFrozen = true;
        int i = 0;
        this.pendingPlayEnter = false;
        this.pendingShowExpanded = false;
        this.pendingSnapTargetOffset = null;
        this.pendingSimulatedRawX = null;
        this.pendingSimulatedOffsetY = null;
        this.blurSnapTargetOffsetY = null;
        this.fingerDrivingReveal = false;
        this.draggingVertical = false;
        this.verticalRevealFlingGeneration++;
        this.mediumFoldAlignGeneration++;
        this.progressiveAnimHelper.cancel();
        this.horizontalAlignAnimHelper.cancel();
        releaseTouchListener();
        this.touchInstalled = false;
        VelocityTracker velocityTracker = this.gestureVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.gestureVelocityTracker = null;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HostDisappearVisualState) obj).restore();
        }
    }

    public final float getChainRevealProgress() {
        return revealProgressForOffset(this.currentOffsetY);
    }

    public final int getCurrentMediumFoldOffsetX() {
        return this.horizontalAlignAnimHelper.isRunning() ? this.mediumFoldAlignTargetOffsetX : this.currentMediumFoldOffsetX;
    }

    public final int getCurrentRevealOffsetY() {
        return RangesKt___RangesKt.coerceIn(this.currentOffsetY, 0, this.collapsedOffsetY);
    }

    public final Function1 getOnChainRevealProgressChanged$coui_support_passworddial_release() {
        return this.onChainRevealProgressChanged;
    }

    public final int getRevealTravelYPx() {
        int i = this.collapsedOffsetY;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final void initCollapsed() {
        if (this.mReleased || this.layoutInitialized || this.mInitPosted) {
            return;
        }
        this.mInitPosted = true;
        if (this.dialRoot.post(this.mInitRunnable)) {
            return;
        }
        this.mInitPosted = false;
    }

    public final void installTouchIfNeeded() {
        if (this.touchInstalled) {
            return;
        }
        this.touchInstalled = true;
        PasswordDialProgressiveController$$ExternalSyntheticLambda4 passwordDialProgressiveController$$ExternalSyntheticLambda4 = new PasswordDialProgressiveController$$ExternalSyntheticLambda4();
        passwordDialProgressiveController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        View view = this.gestureTouchHost;
        PasswordUnlockGestureLayout passwordUnlockGestureLayout = view instanceof PasswordUnlockGestureLayout ? (PasswordUnlockGestureLayout) view : null;
        if (passwordUnlockGestureLayout == null) {
            view.setOnTouchListener(passwordDialProgressiveController$$ExternalSyntheticLambda4);
            PasswordDialGestureLog.INSTANCE.getClass();
            setGestureDebugOverlayEnabled(PasswordDialGestureLog.paramsGestureDebugEnabled);
        } else {
            passwordUnlockGestureLayout.setTouchBridge(passwordDialProgressiveController$$ExternalSyntheticLambda4);
            PasswordDialProgressiveController$$ExternalSyntheticLambda5 passwordDialProgressiveController$$ExternalSyntheticLambda5 = new PasswordDialProgressiveController$$ExternalSyntheticLambda5();
            passwordDialProgressiveController$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            passwordUnlockGestureLayout.setDialGesturePolicy(passwordDialProgressiveController$$ExternalSyntheticLambda5);
        }
    }

    public final boolean isDeleteTraceExpanded$coui_support_passworddial_release() {
        return this.layoutInitialized && !this.hostDisappearFrozen && !this.fingerDrivingReveal && !this.progressiveAnimHelper.isRunning() && this.pendingSnapTargetOffset == null && this.currentOffsetY == 0;
    }

    public final void logTouchReject(MotionEvent motionEvent, String str) {
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        passwordDialGestureLog.getClass();
        if (PasswordDialGestureLog.isDebugEnabled() && motionEvent.getActionMasked() == 0) {
            passwordDialGestureLog.d("touch reject seq=" + (this.gestureSeq + 1) + " reason=" + str + " local=(" + motionEvent.getX() + ',' + motionEvent.getY() + ") dial=" + this.dialRoot.getWidth() + 'x' + this.dialRoot.getHeight());
        }
    }

    public final void playChainAnimInternal(final int i, ProgressiveDirection progressiveDirection, String str) {
        TouchArea touchArea = TouchArea.CENTER;
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " fromOffset=");
        RectList$$ExternalSyntheticOutline0.m(this.currentOffsetY, i, " -> ", " area=", sbM16m);
        sbM16m.append(touchArea);
        sbM16m.append(" direction=");
        sbM16m.append(progressiveDirection);
        passwordDialGestureLog.d(sbM16m.toString());
        applyProgressiveOrder(touchArea, progressiveDirection, "");
        this.fingerDrivingReveal = false;
        this.pendingSnapTargetOffset = null;
        this.blurSnapTargetOffsetY = Integer.valueOf(i);
        this.panelBlurRevealEnvelope = revealProgressForOffset(this.currentOffsetY);
        final int i2 = this.currentOffsetY;
        cancelVerticalRevealAnimation();
        snapAllKeysToRevealOffset(this.currentOffsetY);
        this.startOffsetY = this.currentOffsetY;
        resetProgressiveBase();
        this.progressiveAnimHelper.syncOffset(i2);
        final int i3 = this.verticalRevealFlingGeneration;
        this.progressiveAnimHelper.flingTo(i, new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.playChainAnimInternal.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PasswordDialProgressiveController.access$onSnapFlingFinished(PasswordDialProgressiveController.this, ((Boolean) obj).booleanValue(), i, i2, i3);
                return Unit.INSTANCE;
            }
        });
    }

    public final void playEnterAnimInternal() {
        TouchArea touchArea = TouchArea.LEFT;
        playChainAnimInternal(0, ProgressiveDirection.OPEN, "playEnterAnim");
    }

    public final View progressivePrimaryKey() {
        return (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
    }

    public final View progressiveZeroKey() {
        return (View) CollectionsKt___CollectionsKt.lastOrNull((List) this.progressiveKeys);
    }

    public final void reconcileMediumFoldHorizontalOffsetAfterVerticalChain() {
        View view;
        Float f;
        if (this.horizontalAlignAnimHelper.isRunning()) {
            float alignEpsilonPx = PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get().getAlignEpsilonPx();
            boolean z = false;
            for (View view2 : this.progressiveKeys) {
                if (!isKeyTouchMotionAffectingLayout(view2) && (f = this.lastHorizontalChainTranslationX.get(view2)) != null) {
                    float fFloatValue = f.floatValue();
                    if (Math.abs(resolveKeyAbsoluteTranslationX(view2) - fFloatValue) > alignEpsilonPx) {
                        view2.setTranslationX(fFloatValue - this.horizontalBulkTranslationX);
                        this.lastAnimatedAbsoluteTx.put(view2, Float.valueOf(fFloatValue));
                        notifyTouchChainTranslationXIfActive(view2.getTranslationX(), view2);
                        z = true;
                    }
                }
            }
            if (z && this.deleteKeyChainActive) {
                syncDeleteTranslationXFromZeroKey$default(this, progressiveZeroKey());
                return;
            }
            return;
        }
        float f2 = this.currentMediumFoldOffsetX;
        float alignEpsilonPx2 = PasswordDialMediumFoldAlignParamsHolder.INSTANCE.get().getAlignEpsilonPx();
        List<View> list = this.progressiveKeys;
        if ((list instanceof Collection) && list.isEmpty()) {
            view = this.headerRevealTarget;
            if (view != null) {
                return;
            } else {
                return;
            }
        }
        for (View view3 : list) {
            if (!isKeyTouchMotionAffectingLayout(view3) && Math.abs(resolveKeyAbsoluteTranslationX(view3) - f2) > alignEpsilonPx2) {
                break;
            }
        }
        view = this.headerRevealTarget;
        if ((view != null || Math.abs(view.getTranslationX() - f2) <= alignEpsilonPx2) && Math.abs(this.dialRoot.getTranslationX() - f2) <= alignEpsilonPx2) {
            return;
        }
        snapAllKeysToHorizontalOffset(this.currentMediumFoldOffsetX);
        seedLastHorizontalChainTranslationXFromKeys();
        if (this.deleteKeyChainActive) {
            syncDeleteTranslationXFromZeroKey$default(this, progressiveZeroKey());
        }
    }

    public final void refreshDebugOverlay() {
        PasswordDialGestureDebugOverlay passwordDialGestureDebugOverlay;
        if (this.debugOverlayEnabled && (passwordDialGestureDebugOverlay = this.debugOverlay) != null && this.gestureTouchHost.getWidth() > 0 && this.gestureTouchHost.getHeight() > 0) {
            PasswordDialGestureRegions passwordDialGestureRegions = PasswordDialGestureRegions.INSTANCE;
            View view = this.gestureTouchHost;
            View view2 = this.dialRoot;
            ViewGroup viewGroup = this.host;
            List<View> list = this.progressiveKeys;
            View view3 = this.revealPanel;
            boolean zUsesPanelReveal = usesPanelReveal();
            float fComputeOffsetRevealProgress = computeOffsetRevealProgress();
            passwordDialGestureRegions.getClass();
            passwordDialGestureDebugOverlay.updateSnapshot(passwordDialGestureRegions.buildSnapshot(view, view2, viewGroup, list, view3, zUsesPanelReveal, fComputeOffsetRevealProgress >= 0.85f, this.lastDebugRawX, this.lastDebugRawY));
        }
    }

    public final void refreshGestureMetrics() {
        PasswordDialProgressiveParams passwordDialProgressiveParams = PasswordDialProgressiveParamsHolder.INSTANCE.get();
        float f = this.host.getResources().getDisplayMetrics().density;
        this.snapThresholdPx = MathKt.roundToInt(passwordDialProgressiveParams.getGestureSnapThresholdDp() * f);
        this.snapFlingRatio = passwordDialProgressiveParams.getSnapFlingRatio();
        int iRoundToInt = MathKt.roundToInt(passwordDialProgressiveParams.getGestureRevealTravelDp() * f);
        if (iRoundToInt < 1) {
            iRoundToInt = 1;
        }
        this.collapsedOffsetY = iRoundToInt;
        this.maxGlobalBlurRadiusPx = passwordDialProgressiveParams.getPanelDismissBlurRadiusDp() * f;
    }

    public final void release() {
        PasswordDialProgressiveController passwordDialProgressiveController;
        this.mReleased = true;
        this.dialRoot.removeCallbacks(this.mInitRunnable);
        this.mInitPosted = false;
        stopWaitingForInitLayout();
        removeDebugOverlay();
        this.progressiveAnimHelper.setOnProgressChangedCallback(null);
        this.progressiveAnimHelper.setOnTranslationChangedCallback(null);
        View view = this.progressiveGroupPrimary;
        if (view != null) {
            this.progressiveAnimHelper.removeGroup(view);
        }
        this.progressiveGroupPrimary = null;
        this.progressiveHeaderGroupBound = false;
        View view2 = this.progressiveDeleteGroupPrimary;
        if (view2 != null) {
            this.progressiveAnimHelper.removeGroup(view2);
        }
        this.progressiveDeleteGroupPrimary = null;
        this.progressiveDeleteGroupBound = false;
        this.deleteKeyChainActive = false;
        this.deleteKeyVisibilityAnimating = false;
        this.progressiveAnimHelper.release();
        View view3 = this.horizontalAlignGroupPrimary;
        if (view3 != null) {
            this.horizontalAlignAnimHelper.removeGroup(view3);
        }
        this.horizontalAlignGroupPrimary = null;
        this.horizontalAlignHeaderGroupBound = false;
        View view4 = this.horizontalAlignDeleteGroupPrimary;
        if (view4 != null) {
            this.horizontalAlignAnimHelper.removeGroup(view4);
        }
        this.horizontalAlignDeleteGroupPrimary = null;
        this.horizontalAlignDeleteGroupBound = false;
        this.horizontalAlignAnimHelper.release();
        releaseTouchListener();
        if (this.fingerDrivingReveal) {
            passwordDialProgressiveController = this;
            logRevealFlow$default(passwordDialProgressiveController, "finger_drive_off", "clear", null, null, null, null, 60);
        } else {
            passwordDialProgressiveController = this;
        }
        passwordDialProgressiveController.fingerDrivingReveal = false;
        passwordDialProgressiveController.pendingSnapTargetOffset = null;
        passwordDialProgressiveController.resetPanelBlurSnapState(1.0f);
        VelocityTracker velocityTracker = passwordDialProgressiveController.gestureVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        passwordDialProgressiveController.gestureVelocityTracker = null;
        passwordDialProgressiveController.resetAllKeyRevealVisuals();
        View view5 = passwordDialProgressiveController.headerRevealTarget;
        if (view5 != null) {
            view5.setTranslationY(0.0f);
        }
        Iterator<T> it = passwordDialProgressiveController.footerRevealTargets.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationY(0.0f);
        }
        View view6 = passwordDialProgressiveController.scrollRevealTarget;
        if (view6 != null) {
            view6.setTranslationY(0.0f);
        }
        View view7 = passwordDialProgressiveController.headerRevealTarget;
        if (view7 != null) {
            view7.setAlpha(1.0f);
        }
        View view8 = passwordDialProgressiveController.headerRevealTarget;
        if (view8 != null) {
            view8.setRenderEffect(null);
        }
        View view9 = passwordDialProgressiveController.scrollRevealTarget;
        if (view9 != null) {
            view9.setAlpha(1.0f);
        }
        View view10 = passwordDialProgressiveController.scrollRevealTarget;
        if (view10 != null) {
            View viewResolveScrollContentTarget = resolveScrollContentTarget(view10);
            viewResolveScrollContentTarget.setAlpha(1.0f);
            view10.setRenderEffect(null);
            viewResolveScrollContentTarget.setRenderEffect(null);
        }
        passwordDialProgressiveController.dialRoot.setTranslationY(0.0f);
        passwordDialProgressiveController.dialRoot.setAlpha(1.0f);
        passwordDialProgressiveController.dialRoot.setRenderEffect(null);
        PasswordDialGlobalBlurHelper passwordDialGlobalBlurHelper = PasswordDialGlobalBlurHelper.INSTANCE;
        View view11 = passwordDialProgressiveController.scrollRevealTarget;
        if (view11 == null) {
            view11 = passwordDialProgressiveController.revealPanel;
        }
        passwordDialGlobalBlurHelper.clearOverlayGradientBlur(view11);
        VelocityTracker velocityTracker2 = passwordDialProgressiveController.gestureVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
        }
        passwordDialProgressiveController.gestureVelocityTracker = null;
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = passwordDialProgressiveController.keyRevealHelper;
        if (passwordDialKeyRevealHelper == null) {
            passwordDialKeyRevealHelper = null;
        }
        passwordDialKeyRevealHelper.release();
        passwordDialProgressiveController.layoutInitialized = false;
        passwordDialProgressiveController.pendingPlayEnter = false;
        passwordDialProgressiveController.pendingShowExpanded = false;
        passwordDialProgressiveController.hostDisappearFrozen = false;
        passwordDialProgressiveController.touchInstalled = false;
        passwordDialProgressiveController.cachedProgressiveOrder = MapsKt__MapsKt.emptyMap();
        passwordDialProgressiveController.lastChainAnimPreviewExit = null;
        passwordDialProgressiveController.onChainRevealProgressChanged = null;
        passwordDialProgressiveController.lastDispatchedRevealProgress = -1.0f;
        passwordDialProgressiveController.dispatchRevealEnvelope = 0.0f;
        passwordDialProgressiveController.verticalRevealFlingGeneration = 0;
    }

    public final void releaseAllKeysTouchForPanelGesture() {
        for (View view : this.progressiveKeys) {
            if (view instanceof PasswordDialKeyView) {
                ((PasswordDialKeyView) view).releaseTouchForPanelGesture$coui_support_passworddial_release();
            } else if (view instanceof PasswordDialIconKeyView) {
                ((PasswordDialIconKeyView) view).releaseTouchForPanelGesture$coui_support_passworddial_release();
            }
        }
        View view2 = this.deleteKey;
        PasswordDialIconKeyView passwordDialIconKeyView = view2 instanceof PasswordDialIconKeyView ? (PasswordDialIconKeyView) view2 : null;
        if (passwordDialIconKeyView != null) {
            passwordDialIconKeyView.releaseTouchForPanelGesture$coui_support_passworddial_release();
        }
    }

    public final void releaseTouchListener() {
        View view = this.gestureTouchHost;
        PasswordUnlockGestureLayout passwordUnlockGestureLayout = view instanceof PasswordUnlockGestureLayout ? (PasswordUnlockGestureLayout) view : null;
        if (passwordUnlockGestureLayout != null) {
            passwordUnlockGestureLayout.setTouchBridge(null);
            passwordUnlockGestureLayout.setDialGesturePolicy(null);
        }
        this.gestureTouchHost.setOnTouchListener(null);
        this.touchInstalled = false;
    }

    public final void removeDebugOverlay() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.debugLayoutListener;
        if (onGlobalLayoutListener != null) {
            this.gestureTouchHost.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            this.dialRoot.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.debugLayoutListener = null;
        PasswordDialGestureDebugOverlay passwordDialGestureDebugOverlay = this.debugOverlay;
        if (passwordDialGestureDebugOverlay != null) {
            ViewParent parent = passwordDialGestureDebugOverlay.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(passwordDialGestureDebugOverlay);
            }
        }
        this.debugOverlay = null;
        this.lastDebugRawX = null;
        this.lastDebugRawY = null;
    }

    public final void resetAllKeyRevealVisuals() {
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper;
        View view;
        Iterator<T> it = this.progressiveKeys.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            passwordDialKeyRevealHelper = this.keyRevealHelper;
            if (!zHasNext) {
                break;
            }
            View view2 = (View) it.next();
            if (passwordDialKeyRevealHelper != null) {
                passwordDialKeyRevealHelper = passwordDialKeyRevealHelper;
            }
            passwordDialKeyRevealHelper.resetToResting(view2);
        }
        if (!this.deleteKeyChainActive || (view = this.deleteKey) == null) {
            return;
        }
        (passwordDialKeyRevealHelper != null ? passwordDialKeyRevealHelper : null).resetToResting(view);
    }

    public final void resetPanelBlurSnapState(float f) {
        this.blurSnapTargetOffsetY = null;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.panelBlurRevealEnvelope = fCoerceIn;
        this.dispatchRevealEnvelope = fCoerceIn;
    }

    public final void resetProgressiveBase() {
        Map<View, Integer> mapEffectiveProgressiveOrder = effectiveProgressiveOrder();
        if (mapEffectiveProgressiveOrder.isEmpty()) {
            return;
        }
        this.progressiveAnimHelper.clearProgressiveOrder();
        this.progressiveAnimHelper.setProgressiveOrder(mapEffectiveProgressiveOrder);
    }

    public final int resolveHelperOffsetFromKeys(int i) {
        Object obj;
        if (this.progressiveKeys.isEmpty() || this.collapsedOffsetY <= 0) {
            return this.currentOffsetY;
        }
        float f = i;
        Iterator<Object> it = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.progressiveKeys), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$resolveHelperOffsetFromKeys$referenceTy$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(View view) {
                PasswordDialProgressiveController passwordDialProgressiveController = this.this$0;
                int i2 = PasswordDialProgressiveController.$r8$clinit;
                passwordDialProgressiveController.getClass();
                return Boolean.valueOf(!PasswordDialProgressiveController.isKeyTouchMotionAffectingLayout(view));
            }
        }).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(((View) next).getTranslationY() - f);
                do {
                    Object next2 = it.next();
                    float fAbs2 = Math.abs(((View) next2).getTranslationY() - f);
                    if (Float.compare(fAbs, fAbs2) < 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        View view = (View) obj;
        return MathKt.roundToInt(view != null ? view.getTranslationY() : this.currentOffsetY);
    }

    public final float resolveKeyAbsoluteTranslationX(View view) {
        return view.getTranslationX() + this.host.getTranslationX() + this.dialRoot.getTranslationX();
    }

    public final float resolvePrimaryKeyTranslationXForAlign() {
        int i;
        View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
        if (view == null) {
            i = this.currentMediumFoldOffsetX;
        } else {
            if (!isKeyTouchMotionAffectingLayout(view)) {
                return resolveKeyAbsoluteTranslationX(view);
            }
            View view2 = (View) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.progressiveKeys), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController.resolvePrimaryKeyTranslationXForAlign.1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(View view3) {
                    PasswordDialProgressiveController passwordDialProgressiveController = PasswordDialProgressiveController.this;
                    int i2 = PasswordDialProgressiveController.$r8$clinit;
                    passwordDialProgressiveController.getClass();
                    return Boolean.valueOf(!PasswordDialProgressiveController.isKeyTouchMotionAffectingLayout(view3));
                }
            }));
            if (view2 != null) {
                return resolveKeyAbsoluteTranslationX(view2);
            }
            i = this.currentMediumFoldOffsetX;
        }
        return i;
    }

    public final void resolveRevealSceneTargets(View view, View view2, List list) {
        View viewFindViewWithTag = view.findViewWithTag(VIEW_TAG_HEADER_REVEAL);
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = view2.findViewWithTag(VIEW_TAG_HEADER_REVEAL);
        }
        this.headerRevealTarget = viewFindViewWithTag;
        if (list.isEmpty()) {
            View viewFindViewWithTag2 = view.findViewWithTag(VIEW_TAG_FOOTER_REVEAL);
            if (viewFindViewWithTag2 == null) {
                viewFindViewWithTag2 = view2.findViewWithTag(VIEW_TAG_FOOTER_REVEAL);
            }
            list = CollectionsKt__CollectionsKt.listOfNotNull(viewFindViewWithTag2);
        }
        this.footerRevealTargets = list;
        View view3 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
        if (view3 != null) {
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.listOfNotNull(this.headerRevealTarget), (Iterable) this.footerRevealTargets);
            if (!listPlus.isEmpty()) {
                View view4 = this.progressiveGroupPrimary;
                if (view4 != null) {
                    this.progressiveAnimHelper.removeGroup(view4);
                }
                this.progressiveGroupPrimary = null;
                this.progressiveHeaderGroupBound = false;
                PasswordDialMatrixProgressiveAnimHelper passwordDialMatrixProgressiveAnimHelper = this.progressiveAnimHelper;
                View[] viewArr = (View[]) listPlus.toArray(new View[0]);
                passwordDialMatrixProgressiveAnimHelper.addGroup(view3, (View[]) Arrays.copyOf(viewArr, viewArr.length));
                this.progressiveGroupPrimary = view3;
                this.progressiveHeaderGroupBound = true;
            }
        }
        bindHorizontalAlignHeaderGroup();
    }

    public final void resumeAfterHostDisappearIfNeeded() {
        if (this.hostDisappearFrozen) {
            this.hostDisappearFrozen = false;
            if (this.layoutInitialized) {
                installTouchIfNeeded();
            }
        }
    }

    public final float revealProgressForOffset(int i) {
        int i2 = this.collapsedOffsetY;
        if (i2 <= 0) {
            return 1.0f;
        }
        return RangesKt___RangesKt.coerceIn(1.0f - (i / i2), 0.0f, 1.0f);
    }

    public final void seedLastAnimatedAbsoluteTxFromKeys() {
        this.lastAnimatedAbsoluteTx.clear();
        for (View view : this.progressiveKeys) {
            this.lastAnimatedAbsoluteTx.put(view, Float.valueOf(resolveKeyAbsoluteTranslationX(view)));
        }
        View view2 = this.deleteKey;
        if (view2 != null) {
            this.lastAnimatedAbsoluteTx.put(view2, Float.valueOf(resolveKeyAbsoluteTranslationX(view2)));
        }
        View view3 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys);
        this.horizontalBulkTranslationX = view3 != null ? resolveKeyAbsoluteTranslationX(view3) : this.dialRoot.getTranslationX();
    }

    public final void seedLastHorizontalChainTranslationXFromKeys() {
        this.lastHorizontalChainTranslationX.clear();
        for (View view : this.progressiveKeys) {
            this.lastHorizontalChainTranslationX.put(view, Float.valueOf(resolveKeyAbsoluteTranslationX(view)));
        }
        View view2 = this.deleteKey;
        if (view2 != null) {
            this.lastHorizontalChainTranslationX.put(view2, Float.valueOf(resolveKeyAbsoluteTranslationX(view2)));
        }
        View view3 = this.headerRevealTarget;
        if (view3 != null) {
            this.lastHorizontalChainTranslationX.put(view3, Float.valueOf(view3.getTranslationX()));
        }
    }

    public final void setDeleteKeyChainActive(boolean z) {
        if (this.deleteKeyChainActive == z) {
            return;
        }
        this.deleteKeyChainActive = z;
        View view = this.deleteKey;
        if (view == null) {
            return;
        }
        int i = 0;
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = this.keyRevealHelper;
        if (z) {
            View viewProgressiveZeroKey = progressiveZeroKey();
            float translationY = viewProgressiveZeroKey != null ? viewProgressiveZeroKey.getTranslationY() : this.collapsedOffsetY;
            view.setTranslationY(translationY);
            int i2 = this.collapsedOffsetY;
            if (i2 > 0) {
                (passwordDialKeyRevealHelper != null ? passwordDialKeyRevealHelper : null).getClass();
                applyKeyRevealVisuals(PasswordDialKeyRevealHelper.computeProgressFromTranslationY(translationY, i2), view);
            }
            bindProgressiveDeleteGroup();
            bindHorizontalAlignDeleteGroup();
        } else {
            View view2 = this.progressiveDeleteGroupPrimary;
            if (view2 != null) {
                this.progressiveAnimHelper.removeGroup(view2);
            }
            this.progressiveDeleteGroupPrimary = null;
            this.progressiveDeleteGroupBound = false;
            View view3 = this.horizontalAlignDeleteGroupPrimary;
            if (view3 != null) {
                this.horizontalAlignAnimHelper.removeGroup(view3);
            }
            this.horizontalAlignDeleteGroupPrimary = null;
            this.horizontalAlignDeleteGroupBound = false;
            view.setTranslationY(0.0f);
            if (view.isAttachedToWindow() && view.getVisibility() == 0) {
                (passwordDialKeyRevealHelper != null ? passwordDialKeyRevealHelper : null).resetToResting(view);
            }
        }
        Map mapEffectiveProgressiveOrder = effectiveProgressiveOrder();
        if (!mapEffectiveProgressiveOrder.isEmpty()) {
            this.progressiveAnimHelper.setProgressiveOrder((Map<View, Integer>) mapEffectiveProgressiveOrder);
        }
        resetProgressiveBase();
        if (z) {
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                PasswordDialProgressiveController$$ExternalSyntheticLambda0 passwordDialProgressiveController$$ExternalSyntheticLambda0 = new PasswordDialProgressiveController$$ExternalSyntheticLambda0(i);
                passwordDialProgressiveController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                view.post(passwordDialProgressiveController$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void setDeleteKeyVisibilityAnimating(boolean z) {
        this.deleteKeyVisibilityAnimating = z;
    }

    public final void setGestureDebugOverlayEnabled(boolean z) {
        this.debugOverlayEnabled = z;
        if (!z) {
            removeDebugOverlay();
            return;
        }
        if (this.debugOverlay == null) {
            View view = this.gestureTouchHost;
            AttributeSet attributeSet = null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                PasswordDialGestureDebugOverlay passwordDialGestureDebugOverlay = new PasswordDialGestureDebugOverlay(this.gestureTouchHost.getContext(), attributeSet, 6, 0);
                viewGroup.addView(passwordDialGestureDebugOverlay, new FrameLayout.LayoutParams(-1, -1));
                passwordDialGestureDebugOverlay.setElevation(this.dialRoot.getResources().getDisplayMetrics().density * 24.0f);
                this.debugOverlay = passwordDialGestureDebugOverlay;
                PasswordDialProgressiveController$$ExternalSyntheticLambda3 passwordDialProgressiveController$$ExternalSyntheticLambda3 = new PasswordDialProgressiveController$$ExternalSyntheticLambda3();
                passwordDialProgressiveController$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                this.debugLayoutListener = passwordDialProgressiveController$$ExternalSyntheticLambda3;
                this.gestureTouchHost.getViewTreeObserver().addOnGlobalLayoutListener(passwordDialProgressiveController$$ExternalSyntheticLambda3);
                this.dialRoot.getViewTreeObserver().addOnGlobalLayoutListener(passwordDialProgressiveController$$ExternalSyntheticLambda3);
                PasswordDialGestureLog.INSTANCE.d("gestureDebugOverlay attached on ".concat(viewGroup.getClass().getSimpleName()));
            }
        }
        refreshDebugOverlay();
    }

    public final void setOnChainRevealProgressChanged$coui_support_passworddial_release(Function1 function1) {
        this.onChainRevealProgressChanged = function1;
    }

    public final void setOnChainRevealProgressListener$coui_support_passworddial_release(PasswordDialChainRevealListener passwordDialChainRevealListener) {
        this.onChainRevealProgressChanged = passwordDialChainRevealListener != null ? new PasswordDialProgressiveController$setOnChainRevealProgressListener$1(1) : null;
    }

    public final void setSolidRenderMode(boolean z) {
        if (this.solidRenderMode == z) {
            return;
        }
        this.solidRenderMode = z;
        applyChainProgressiveConfig();
    }

    public final void settleRevealToOffset(int i) {
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, this.collapsedOffsetY);
        float fRevealProgressForOffset = revealProgressForOffset(iCoerceIn);
        this.currentOffsetY = iCoerceIn;
        this.lastRevealProgress = fRevealProgressForOffset;
        if (usesPanelReveal()) {
            this.primaryChainProgress = fRevealProgressForOffset;
        }
        this.progressiveAnimHelper.syncOffset(iCoerceIn);
        snapAllKeysToRevealOffset(iCoerceIn);
        reconcileMediumFoldHorizontalOffsetAfterVerticalChain();
        if (usesPanelReveal()) {
            syncPanelRevealEffects();
            resetPanelBlurSnapState(fRevealProgressForOffset);
            if (fRevealProgressForOffset >= 0.998f) {
                PasswordDialGlobalBlurHelper passwordDialGlobalBlurHelper = PasswordDialGlobalBlurHelper.INSTANCE;
                View view = this.scrollRevealTarget;
                if (view == null) {
                    view = this.revealPanel;
                }
                passwordDialGlobalBlurHelper.clearOverlayGradientBlur(view);
            }
        } else {
            applyDialRevealVisuals(fRevealProgressForOffset);
        }
        if (fRevealProgressForOffset >= 0.998f) {
            resetAllKeyRevealVisuals();
        }
        dispatchChainRevealProgress(fRevealProgressForOffset);
        View view2 = this.dialRoot;
        COUIPasswordDial cOUIPasswordDial = view2 instanceof COUIPasswordDial ? (COUIPasswordDial) view2 : null;
        if (cOUIPasswordDial != null) {
            cOUIPasswordDial.checkDeleteTraceState$coui_support_passworddial_release("chain_settled");
        }
    }

    public final boolean shouldDriveRevealTargetsViaKeyOneChain() {
        if (!usesPanelReveal() || this.progressiveKeys.isEmpty()) {
            return false;
        }
        return (this.headerRevealTarget == null && this.footerRevealTargets.isEmpty()) ? false : true;
    }

    public final void showExpandedImmediatelyInternal() {
        cancelVerticalRevealAnimation();
        releaseAllKeysTouchForPanelGesture();
        this.fingerDrivingReveal = false;
        this.pendingSnapTargetOffset = null;
        this.blurSnapTargetOffsetY = 0;
        settleRevealToOffset(0);
        installTouchIfNeeded();
    }

    public final void snapAllKeysToHorizontalOffset(int i) {
        float f = i;
        this.dialRoot.setTranslationX(f);
        this.host.setTranslationX(0.0f);
        this.horizontalBulkTranslationX = f;
        this.lastAnimatedAbsoluteTx.clear();
        for (View view : this.progressiveKeys) {
            view.setTranslationX(0.0f);
            notifyTouchChainTranslationXIfActive(0.0f, view);
        }
        View view2 = this.deleteKey;
        if (view2 != null) {
            view2.setTranslationX(0.0f);
            notifyTouchChainTranslationXIfActive(0.0f, view2);
        }
        View view3 = this.headerRevealTarget;
        if (view3 == null) {
            return;
        }
        view3.setTranslationX(f);
    }

    public final void snapAllKeysToRevealOffset(int i) {
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper;
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper2;
        View view;
        if (this.collapsedOffsetY <= 0 || this.progressiveKeys.isEmpty()) {
            return;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, this.collapsedOffsetY);
        Iterator<T> it = this.progressiveKeys.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            passwordDialKeyRevealHelper2 = this.keyRevealHelper;
            if (!zHasNext) {
                break;
            }
            View view2 = (View) it.next();
            view2.setTranslationY(fCoerceIn);
            if (passwordDialKeyRevealHelper2 != null) {
                passwordDialKeyRevealHelper = passwordDialKeyRevealHelper2;
            }
            int i2 = this.collapsedOffsetY;
            passwordDialKeyRevealHelper.getClass();
            applyKeyRevealVisuals(PasswordDialKeyRevealHelper.computeProgressFromTranslationY(fCoerceIn, i2), view2);
        }
        if (this.deleteKeyChainActive && (view = this.deleteKey) != null) {
            view.setTranslationY(fCoerceIn);
            passwordDialKeyRevealHelper = passwordDialKeyRevealHelper2 != null ? passwordDialKeyRevealHelper2 : null;
            int i3 = this.collapsedOffsetY;
            passwordDialKeyRevealHelper.getClass();
            applyKeyRevealVisuals(PasswordDialKeyRevealHelper.computeProgressFromTranslationY(fCoerceIn, i3), view);
        }
        syncHeaderTranslationFromPrimary();
    }

    public final void snapMediumFoldAlignTo(int i) {
        this.mediumFoldAlignGeneration++;
        this.lastMediumFoldAlignChangeMs = 0L;
        this.horizontalAlignAnimHelper.cancel();
        this.currentMediumFoldOffsetX = i;
        this.mediumFoldAlignTargetOffsetX = i;
        snapAllKeysToHorizontalOffset(i);
        seedLastHorizontalChainTranslationXFromKeys();
        this.horizontalAlignAnimHelper.clearProgressiveOrder();
    }

    public final void stopWaitingForInitLayout() {
        if (this.mInitLayoutObserved) {
            this.host.removeOnLayoutChangeListener(this.mInitLayoutListener);
            View view = this.mInitObservedPanel;
            if (view != null) {
                view.removeOnLayoutChangeListener(this.mInitLayoutListener);
            }
            this.mInitObservedPanel = null;
            this.mInitLayoutObserved = false;
        }
    }

    public final void syncAllKeyRevealVisualsFromTranslation() {
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper;
        PasswordDialKeyRevealHelper passwordDialKeyRevealHelper2;
        View view;
        if (this.collapsedOffsetY <= 0) {
            return;
        }
        Iterator<T> it = this.progressiveKeys.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            passwordDialKeyRevealHelper2 = this.keyRevealHelper;
            if (!zHasNext) {
                break;
            }
            View view2 = (View) it.next();
            if (passwordDialKeyRevealHelper2 != null) {
                passwordDialKeyRevealHelper = passwordDialKeyRevealHelper2;
            }
            float translationY = view2.getTranslationY();
            int i = this.collapsedOffsetY;
            passwordDialKeyRevealHelper.getClass();
            applyKeyRevealVisuals(PasswordDialKeyRevealHelper.computeProgressFromTranslationY(translationY, i), view2);
        }
        if (!this.deleteKeyChainActive || (view = this.deleteKey) == null) {
            return;
        }
        passwordDialKeyRevealHelper = passwordDialKeyRevealHelper2 != null ? passwordDialKeyRevealHelper2 : null;
        float translationY2 = view.getTranslationY();
        int i2 = this.collapsedOffsetY;
        passwordDialKeyRevealHelper.getClass();
        applyKeyRevealVisuals(PasswordDialKeyRevealHelper.computeProgressFromTranslationY(translationY2, i2), view);
    }

    public final void syncDeleteTranslationFromZeroKey(View view, Float f) {
        View view2;
        View view3 = this.deleteKey;
        if (view3 != null && this.deleteKeyChainActive && this.progressiveDeleteGroupBound && (view2 = this.progressiveDeleteGroupPrimary) != null) {
            if (view == null || view == view2) {
                float fFloatValue = f != null ? f.floatValue() : view2.getTranslationY();
                if (Math.abs(view3.getTranslationY() - fFloatValue) < 0.5f) {
                    return;
                }
                view3.setTranslationY(fFloatValue);
            }
        }
    }

    public final void syncHeaderTranslationFromPrimary() {
        syncHeaderTranslationFromPrimaryIfGrouped((View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys), null);
    }

    public final void syncHeaderTranslationFromPrimaryIfGrouped(View view, Float f) {
        View view2;
        if (shouldDriveRevealTargetsViaKeyOneChain() && (view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.progressiveKeys)) != null) {
            if (view == null || view == view2) {
                float fFloatValue = f != null ? f.floatValue() : view2.getTranslationY();
                for (View view3 : CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.listOfNotNull(this.headerRevealTarget), (Iterable) this.footerRevealTargets)) {
                    if (Math.abs(view3.getTranslationY() - fFloatValue) >= 0.5f) {
                        view3.setTranslationY(fFloatValue);
                        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
                        passwordDialGestureLog.getClass();
                        if (PasswordDialGestureLog.isDebugEnabled()) {
                            passwordDialGestureLog.reveal("group_ty seq=" + this.gestureSeq + " sync_from_key1 ty=" + formatTy(Float.valueOf(fFloatValue)) + " tag=" + view3.getTag() + " id=" + view3.getId());
                        }
                    }
                }
            }
        }
    }

    public final void syncPanelRevealEffects() {
        float fAverageOfFloat;
        float fComputeProgressFromTranslationY;
        float fCoerceIn;
        Integer num;
        if (this.hostDisappearFrozen || !usesPanelReveal()) {
            return;
        }
        float f = this.primaryChainProgress;
        if (this.collapsedOffsetY <= 0) {
            fCoerceIn = 1.0f;
        } else {
            if (this.fingerDrivingReveal) {
                fComputeProgressFromTranslationY = computeOffsetRevealProgress();
            } else {
                PasswordDialKeyRevealHelper passwordDialKeyRevealHelper = this.keyRevealHelper;
                if (passwordDialKeyRevealHelper == null) {
                    passwordDialKeyRevealHelper = null;
                }
                if (this.progressiveKeys.isEmpty()) {
                    fAverageOfFloat = this.currentOffsetY;
                } else {
                    boolean zShouldDriveRevealTargetsViaKeyOneChain = shouldDriveRevealTargetsViaKeyOneChain();
                    List<View> list = this.progressiveKeys;
                    if (zShouldDriveRevealTargetsViaKeyOneChain) {
                        fAverageOfFloat = ((View) CollectionsKt___CollectionsKt.first((List) list)).getTranslationY();
                    } else {
                        List<View> list2 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Float.valueOf(((View) it.next()).getTranslationY()));
                        }
                        fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
                    }
                }
                int i = this.collapsedOffsetY;
                passwordDialKeyRevealHelper.getClass();
                fComputeProgressFromTranslationY = PasswordDialKeyRevealHelper.computeProgressFromTranslationY(fAverageOfFloat, i);
            }
            fCoerceIn = RangesKt___RangesKt.coerceIn(fComputeProgressFromTranslationY, 0.0f, 1.0f);
            if (this.fingerDrivingReveal || (num = this.blurSnapTargetOffsetY) == null) {
                this.panelBlurRevealEnvelope = fCoerceIn;
            } else {
                float fRevealProgressForOffset = revealProgressForOffset(num.intValue());
                float f2 = this.panelBlurRevealEnvelope;
                if (fRevealProgressForOffset > f2 + 0.001f) {
                    fCoerceIn = Math.max(f2, fCoerceIn);
                } else if (fRevealProgressForOffset < f2 - 0.001f) {
                    fCoerceIn = Math.min(f2, fCoerceIn);
                }
                this.panelBlurRevealEnvelope = fCoerceIn;
            }
        }
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(1.0f - fCoerceIn, 0.0f, 1.0f);
        float panelRevealAlphaMin = PasswordDialProgressiveParamsHolder.INSTANCE.get().getPanelRevealAlphaMin();
        float fCoerceIn3 = RangesKt___RangesKt.coerceIn((RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) * (1.0f - panelRevealAlphaMin)) + panelRevealAlphaMin, 0.0f, 1.0f);
        View view = this.scrollRevealTarget;
        View view2 = view == null ? this.revealPanel : view;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        this.dialRoot.setTranslationY(0.0f);
        this.dialRoot.setAlpha(1.0f);
        View view3 = this.scrollRevealTarget;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.scrollRevealTarget;
        if (view4 != null) {
            resolveScrollContentTarget(view4).setAlpha(1.0f);
            if (view4 != view2) {
                view4.setRenderEffect(null);
            }
            View viewResolveScrollContentTarget = resolveScrollContentTarget(view4);
            if (viewResolveScrollContentTarget != view2) {
                viewResolveScrollContentTarget.setRenderEffect(null);
            }
        }
        View view5 = this.headerRevealTarget;
        if (view5 != null) {
            view5.setAlpha(fCoerceIn3);
        }
        if (view5 != null) {
            view5.setRenderEffect(null);
        }
        if (this.revealBlurSupported) {
            View view6 = this.scrollRevealTarget;
            if (view6 == null) {
                view6 = this.revealPanel;
            }
            if (fCoerceIn >= 0.998f) {
                PasswordDialGlobalBlurHelper.INSTANCE.clearOverlayGradientBlur(view6);
            } else {
                PasswordDialGlobalBlurHelper.INSTANCE.applyOverlayGradientBlur(view6, fCoerceIn2, this.maxGlobalBlurRadiusPx);
            }
        }
    }

    public final void syncUnlockRevealVisuals(Float f, String str) {
        float fAverageOfFloat;
        if (usesPanelReveal()) {
            float f2 = this.primaryChainProgress;
            if (f != null) {
                fAverageOfFloat = f.floatValue();
            } else {
                boolean zShouldDriveRevealTargetsViaKeyOneChain = shouldDriveRevealTargetsViaKeyOneChain();
                List<View> list = this.progressiveKeys;
                if (zShouldDriveRevealTargetsViaKeyOneChain) {
                    fAverageOfFloat = ((View) CollectionsKt___CollectionsKt.first((List) list)).getTranslationY();
                } else if (list.isEmpty()) {
                    float f3 = (1.0f - this.lastRevealProgress) * this.collapsedOffsetY;
                    fAverageOfFloat = 0.0f;
                    if (f3 >= 0.0f) {
                        fAverageOfFloat = f3;
                    }
                } else {
                    fAverageOfFloat = (float) SequencesKt___SequencesKt.averageOfFloat(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.progressiveKeys), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$resolveBulkTranslationYFromKeys$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(View view) {
                            PasswordDialProgressiveController passwordDialProgressiveController = this.this$0;
                            int i = PasswordDialProgressiveController.$r8$clinit;
                            passwordDialProgressiveController.getClass();
                            return Boolean.valueOf(!PasswordDialProgressiveController.isKeyTouchMotionAffectingLayout(view));
                        }
                    }), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialProgressiveController$resolveBulkTranslationYFromKeys$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Float invoke(View view) {
                            return Float.valueOf(view.getTranslationY());
                        }
                    }));
                }
            }
            logRevealFlow$default(this, "sync_visuals", str, Float.valueOf(f2), Float.valueOf(fAverageOfFloat), null, null, 48);
            syncPanelRevealEffects();
        }
    }

    public final boolean usesPanelReveal() {
        return this.revealPanel != null;
    }
}
