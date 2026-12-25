package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.util.MathUtils;
import android.view.animation.LinearInterpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.anim.IOplusPanelKeyguardAnimController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanelKeyguardAnimControllerImpl implements IOplusPanelKeyguardAnimController {
    private static final String BASE_THEME_PACKAGE_NAME = "com.oplus.keyguard.clock.base";
    private static final String TAG = "OplusPanelKeyguardAnimControllerImpl";
    private static final String UNLOCK_SCENE_NAME = "NormalUnlockAnim";
    private final MutableStateFlow _bottomAreaAnimAlpha;
    private final MutableStateFlow _bottomAreaAnimScale;
    private final MutableStateFlow _bottomButtonAnimAlpha;
    private final MutableStateFlow _clockAnimAlpha;
    private final MutableStateFlow _clockAnimScale;
    private final MutableStateFlow _lockIconAnimAlpha;
    private final MutableStateFlow _lockIconAnimScale;
    private final MutableStateFlow _notificationAnimAlpha;
    private final MutableStateFlow _notificationAnimScale;
    private final MutableStateFlow _notificationAnimTranslateY;
    private final MutableStateFlow _oneshotClockAnimScale;
    private final MutableStateFlow _statusbarAnimAlpha;
    private final MutableStateFlow _statusbarColorIntensityAnimAlpha;
    private final MutableStateFlow _statusbarSystemIconsAnimAlpha;
    private final Flow bottomAreaAnimAlpha;
    private final Flow bottomAreaAnimScale;
    private final Flow bottomButtonAnimAlpha;
    private final Flow clockAnimAlpha;
    private final Flow clockAnimScale;
    private final Lazy configChangeCallback$delegate;
    private final dagger.Lazy configurationController;
    private final dagger.Lazy context;
    private PanelUiState curUiState;
    private final Lazy isLowAnimLevel$delegate;
    public boolean isNeedAnim;
    private final Lazy isPanelKydAnimEnable$delegate;
    private final Lazy keyguardUpdateCallback$delegate;
    private final dagger.Lazy keyguardUpdateMonitor;
    private PanelUiState lastUiState;
    private final Flow lockIconAnimAlpha;
    private final Flow lockIconAnimScale;
    private final dagger.Lazy lockScreenNotificationExtStateManager;
    private final dagger.Lazy mainHandler;
    private final Flow notificationAnimAlpha;
    private final Flow notificationAnimScale;
    private final Flow notificationAnimTranslateY;
    private final Runnable onUiStateChangeRunnable;
    private final dagger.Lazy oneShotAnimStateLazy;
    private final StateFlow oneshotClockAnimScale;
    private final IOplusGcSupressionExt oplusGcSupressionExt;
    private final dagger.Lazy oplusKeyguardViewMediator;
    private final dagger.Lazy oplusKgdMaskInteractor;
    private final dagger.Lazy oplusLockScreenWallpaperController;
    public long panelAnimDeferredStartToken;
    private Animator panelFractionAnimator;
    public volatile boolean panelKgdAnimationRunning;
    private NotificationPanelViewController panelViewCtl;
    private final dagger.Lazy powerInteractor;
    public volatile boolean preserveContentOnQsSleep;
    private final dagger.Lazy primaryBouncerInteractor;
    private final dagger.Lazy separateNotificationAndQS;
    private final dagger.Lazy shadeInteractor;
    private final MutableStateFlow shadeState;
    private SleepScene sleepScene;
    private final Lazy smoothTransitionCallback$delegate;
    private final Lazy stateListener$delegate;
    private final dagger.Lazy statusBarStateControllerImpl;
    private final Flow statusbarAnimAlpha;
    private final Flow statusbarColorIntensityAnimAlpha;
    private final Flow statusbarSystemIconsAnimAlpha;
    private final dagger.Lazy wallpaperAnimControllerImpl;
    public volatile boolean workShopScreenOffAnimRunning;
    public static final Companion Companion = new Companion();
    private static final TimeInterpolator oSpringInterpolator = OplusKgdAnimParams.INSTANCE.getOSpringAnimInterpolator();
    private static final COUIEaseInterpolator couiEaseInterpolator = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final TimeInterpolator getPanoramicAlphaSpringInterpolator() {
            Spring panoramic_alpha_ospring_data = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_ALPHA_OSPRING_DATA();
            return new COUISpringInterpolator(panoramic_alpha_ospring_data.stiffness(), panoramic_alpha_ospring_data.dampingRatio(), 0.0d, 0.0f, 0.0f);
        }

        public final TimeInterpolator getPanoramicScaleSpringInterpolator(boolean z) {
            Spring panoramic_scale_ospring_data_screen_off = !z ? OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_SCALE_OSPRING_DATA_SCREEN_OFF() : OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_SCALE_OSPRING_DATA_SCREEN_ON();
            return new COUISpringInterpolator(panoramic_scale_ospring_data_screen_off.stiffness(), panoramic_scale_ospring_data_screen_off.dampingRatio(), 0.0d, 0.0f, 0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FlowAnimAction {
        public final int delay;
        public final int duration;
        public final float end;
        private final MutableStateFlow flow;
        private final TimeInterpolator interpolator;
        public final float start;

        public FlowAnimAction(MutableStateFlow mutableStateFlow, float f, float f2, int i, int i2, TimeInterpolator timeInterpolator) {
            this.flow = mutableStateFlow;
            this.start = f;
            this.end = f2;
            this.duration = i;
            this.delay = i2;
            this.interpolator = timeInterpolator;
        }

        public final MutableStateFlow component1() {
            return this.flow;
        }

        public final TimeInterpolator component6() {
            return this.interpolator;
        }

        public final FlowAnimAction copy(MutableStateFlow mutableStateFlow, float f, float f2, int i, int i2, TimeInterpolator timeInterpolator) {
            return new FlowAnimAction(mutableStateFlow, f, f2, i, i2, timeInterpolator);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlowAnimAction)) {
                return false;
            }
            FlowAnimAction flowAnimAction = (FlowAnimAction) obj;
            return Intrinsics.areEqual(this.flow, flowAnimAction.flow) && Float.compare(this.start, flowAnimAction.start) == 0 && Float.compare(this.end, flowAnimAction.end) == 0 && this.duration == flowAnimAction.duration && this.delay == flowAnimAction.delay && Intrinsics.areEqual(this.interpolator, flowAnimAction.interpolator);
        }

        public final int getDelay() {
            return this.delay;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final float getEnd() {
            return this.end;
        }

        public final MutableStateFlow getFlow() {
            return this.flow;
        }

        public final TimeInterpolator getInterpolator() {
            return this.interpolator;
        }

        public final float getStart() {
            return this.start;
        }

        public final int hashCode() {
            return this.interpolator.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.delay, MonoSpline$$ExternalSyntheticOutline0.m(this.duration, ChangeSize$$ExternalSyntheticOutline0.m(this.end, ChangeSize$$ExternalSyntheticOutline0.m(this.start, this.flow.hashCode() * 31, 31), 31), 31), 31);
        }

        public String toString() {
            MutableStateFlow mutableStateFlow = this.flow;
            TimeInterpolator timeInterpolator = this.interpolator;
            StringBuilder sb = new StringBuilder("FlowAnimAction(flow=");
            sb.append(mutableStateFlow);
            sb.append(", start=");
            sb.append(this.start);
            sb.append(", end=");
            ChildHelper$$ExternalSyntheticOutline0.m(this.end, this.duration, ", duration=", ", delay=", sb);
            sb.append(this.delay);
            sb.append(", interpolator=");
            sb.append(timeInterpolator);
            sb.append(")");
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HideComponentInOtherScreenOffScene extends PanelSceneAnim {
        private final String sceneName = "HideComponentInOtherScreenOffScene";

        public HideComponentInOtherScreenOffScene() {
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            Companion companion = OplusPanelKeyguardAnimControllerImpl.Companion;
            OplusPanelKeyguardAnimControllerImpl.this.hideComponentWhenScreenOff(true);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class NormalScreenAnim extends PanelSceneAnim {
        private final String sceneName = "NormalScreenAnim";
        public final boolean screenOn;

        public NormalScreenAnim(boolean z) {
            this.screenOn = z;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            boolean z = this.screenOn;
            float f = z ? 1.0f : 0.0f;
            boolean z2 = this.isInterruptAnim;
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            float fFloatValue = z2 ? ((Number) oplusPanelKeyguardAnimControllerImpl._clockAnimScale.getValue()).floatValue() : z ? 0.9f : 1.0f;
            float f2 = z ? 1.0f : 0.9f;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._clockAnimScale, fFloatValue, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 24);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale, fFloatValue, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 24);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._notificationAnimScale, fFloatValue, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 24);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale, fFloatValue, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 24);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale, fFloatValue, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 24);
            float f3 = f;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha, 0.0f, f3, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimAlpha, 0.0f, f3, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        public final boolean getScreenOn() {
            return this.screenOn;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationStart() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY).setValue(Float.valueOf(0.0f));
            MutableStateFlow mutableStateFlow = oplusPanelKeyguardAnimControllerImpl._clockAnimAlpha;
            Float fValueOf = Float.valueOf(1.0f);
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomButtonAnimAlpha).setValue(fValueOf);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class NormalUnlockAnim extends PanelSceneAnim {
        private final String sceneName = OplusPanelKeyguardAnimControllerImpl.UNLOCK_SCENE_NAME;

        public NormalUnlockAnim() {
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._clockAnimScale, 0.0f, 1.0f, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale, 0.0f, 1.0f, (oplusPanelKeyguardAnimControllerImpl.lastUiState == PanelUiState.PANORAMIC_AOD && oplusPanelKeyguardAnimControllerImpl.curUiState == PanelUiState.UNLOCK && ((OplusKeyguardViewMediatorEx) oplusPanelKeyguardAnimControllerImpl.oplusKeyguardViewMediator.get()).oneShotAnimRunning()) ? OplusKgdAnimParams.INSTANCE.getOneshotAnimInterpolator() : OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._notificationAnimScale, 0.0f, 0.9f, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale, 0.0f, 0.9f, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale, 0.0f, 0.9f, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationEnd() {
            Float fValueOf = Float.valueOf(0.0f);
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            MutableStateFlow mutableStateFlow = oplusPanelKeyguardAnimControllerImpl._clockAnimScale;
            Float fValueOf2 = Float.valueOf(1.0f);
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf2);
            if (!this.isOneShotScene) {
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale).setValue(fValueOf2);
            }
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimScale).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarSystemIconsAnimAlpha).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarColorIntensityAnimAlpha).setValue(fValueOf2);
            if (!((OplusKeyguardViewMediatorEx) oplusPanelKeyguardAnimControllerImpl.oplusKeyguardViewMediator.get()).getHasStartedGoingToSleepAfterKeyguardExitAnim() && ((PowerInteractor) oplusPanelKeyguardAnimControllerImpl.powerInteractor.get()).getScreenPowerState().getValue() == ScreenPowerState.SCREEN_ON) {
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._clockAnimAlpha).setValue(fValueOf);
            }
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimAlpha).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha).setValue(fValueOf);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class PanelSceneAnim {
        private final List<FlowAnimAction> animList;
        private PanelUiState fromScene;
        public boolean isInterruptAnim;
        public boolean isOneShotScene;
        public int sceneDuration;
        private PanelUiState toScene;

        public PanelSceneAnim() {
            PanelUiState panelUiState = PanelUiState.UNKNOW_STATE;
            this.fromScene = panelUiState;
            this.toScene = panelUiState;
            this.animList = new ArrayList();
        }

        public static /* synthetic */ void anim$default(PanelSceneAnim panelSceneAnim, MutableStateFlow mutableStateFlow, float f, float f2, TimeInterpolator timeInterpolator, int i) {
            if ((i & 2) != 0) {
                f = ((Number) mutableStateFlow.getValue()).floatValue();
            }
            panelSceneAnim.anim(mutableStateFlow, f, f2, panelSceneAnim.sceneDuration, 0, timeInterpolator);
        }

        public final void anim(MutableStateFlow mutableStateFlow, float f, float f2, int i, int i2, TimeInterpolator timeInterpolator) {
            List<FlowAnimAction> list = this.animList;
            if (timeInterpolator == null) {
                timeInterpolator = new LinearInterpolator();
            }
            list.add(new FlowAnimAction(mutableStateFlow, f, f2, i, i2, timeInterpolator));
        }

        public abstract void animInit();

        public final PanelUiState getFromScene() {
            return this.fromScene;
        }

        public final int getSceneDuration() {
            return this.sceneDuration;
        }

        public abstract String getSceneName();

        public final PanelUiState getToScene() {
            return this.toScene;
        }

        public void onAnimationEnd() {
        }

        public void onAnimationStart() {
        }

        public final void onAnimationUpdate(float f) {
            for (FlowAnimAction flowAnimAction : this.animList) {
                int duration = flowAnimAction.getDuration();
                int delay = flowAnimAction.getDelay();
                int i = this.sceneDuration;
                float fConstrain = 1.0f;
                if (i != 0) {
                    float f2 = i;
                    float f3 = (delay * 1.0f) / f2;
                    int i2 = delay + duration;
                    float f4 = i2 >= i ? 1.0f : (i2 * 1.0f) / f2;
                    if (f < f3) {
                        fConstrain = 0.0f;
                    } else if (f < f4) {
                        fConstrain = MathUtils.constrain(MathUtils.map(f3, f4, 0.0f, 1.0f, f), 0.0f, 1.0f);
                    }
                }
                ((StateFlowImpl) flowAnimAction.getFlow()).setValue(Float.valueOf((flowAnimAction.getInterpolator().getInterpolation(fConstrain) * (flowAnimAction.getEnd() - flowAnimAction.getStart())) + flowAnimAction.getStart()));
            }
        }

        public final void setFromScene(PanelUiState panelUiState) {
            this.fromScene = panelUiState;
        }

        public final void setInterruptAnim(boolean z) {
            this.isInterruptAnim = z;
        }

        public final void setOneShotScene(boolean z) {
            this.isOneShotScene = z;
        }

        public final void setSceneDuration(int i) {
            this.sceneDuration = i;
        }

        public final void setToScene(PanelUiState panelUiState) {
            this.toScene = panelUiState;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PanelUiState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PanelUiState[] $VALUES;
        public static final PanelUiState AOD_OFF;
        public static final PanelUiState KEYGUARD;
        public static final PanelUiState NORMAL_AOD;
        public static final PanelUiState PANORAMIC_AOD;
        public static final PanelUiState UNKNOW_STATE;
        public static final PanelUiState UNLOCK;
        public static final PanelUiState WIDGETS_OPEN;
        public static final PanelUiState WORKSHOP_AOD;

        static {
            PanelUiState panelUiState = new PanelUiState("UNKNOW_STATE", 0);
            UNKNOW_STATE = panelUiState;
            PanelUiState panelUiState2 = new PanelUiState("UNLOCK", 1);
            UNLOCK = panelUiState2;
            PanelUiState panelUiState3 = new PanelUiState("KEYGUARD", 2);
            KEYGUARD = panelUiState3;
            PanelUiState panelUiState4 = new PanelUiState("WORKSHOP_AOD", 3);
            WORKSHOP_AOD = panelUiState4;
            PanelUiState panelUiState5 = new PanelUiState("NORMAL_AOD", 4);
            NORMAL_AOD = panelUiState5;
            PanelUiState panelUiState6 = new PanelUiState("PANORAMIC_AOD", 5);
            PANORAMIC_AOD = panelUiState6;
            PanelUiState panelUiState7 = new PanelUiState("AOD_OFF", 6);
            AOD_OFF = panelUiState7;
            PanelUiState panelUiState8 = new PanelUiState("WIDGETS_OPEN", 7);
            WIDGETS_OPEN = panelUiState8;
            PanelUiState[] panelUiStateArr = {panelUiState, panelUiState2, panelUiState3, panelUiState4, panelUiState5, panelUiState6, panelUiState7, panelUiState8};
            $VALUES = panelUiStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelUiStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PanelUiState valueOf(String str) {
            return (PanelUiState) Enum.valueOf(PanelUiState.class, str);
        }

        public static PanelUiState[] values() {
            return (PanelUiState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PanoramicScreenAnim extends PanelSceneAnim {
        private final String sceneName = "PanoramicScreenAnim";
        public final boolean screenOn;

        public PanoramicScreenAnim(boolean z) {
            this.screenOn = z;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            Float fValueOf = Float.valueOf(0.0f);
            if (!this.screenOn) {
                OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->".concat("hideComponentWhenScreenOffInSpecialScene sleepScene=" + oplusPanelKeyguardAnimControllerImpl.getSleepScene() + " preserveContentOnQsSleep=" + oplusPanelKeyguardAnimControllerImpl.preserveContentOnQsSleep));
                }
                int iOrdinal = OplusPanelKeyguardAnimControllerImpl.this.getSleepScene().ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._clockAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarSystemIconsAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarColorIntensityAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._notificationAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomAreaAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomButtonAnimAlpha).setValue(fValueOf);
                } else if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._clockAnimAlpha).setValue(fValueOf);
                        ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomAreaAnimAlpha).setValue(fValueOf);
                        ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomButtonAnimAlpha).setValue(fValueOf);
                    }
                } else if (!OplusPanelKeyguardAnimControllerImpl.this.preserveContentOnQsSleep) {
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._clockAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._lockIconAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarSystemIconsAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._statusbarColorIntensityAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._notificationAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomAreaAnimAlpha).setValue(fValueOf);
                    ((StateFlowImpl) OplusPanelKeyguardAnimControllerImpl.this._bottomButtonAnimAlpha).setValue(fValueOf);
                }
            }
            boolean z = this.screenOn;
            float f = z ? 1.0f : 0.0f;
            float f2 = z ? 1.0f : 0.9f;
            float f3 = z ? 1.0f : 0.0f;
            Companion companion = OplusPanelKeyguardAnimControllerImpl.Companion;
            TimeInterpolator panoramicAlphaSpringInterpolator = companion.getPanoramicAlphaSpringInterpolator();
            TimeInterpolator panoramicScaleSpringInterpolator = companion.getPanoramicScaleSpringInterpolator(this.screenOn);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._clockAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._notificationAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._bottomAreaAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._statusbarAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            float f4 = f;
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._lockIconAnimAlpha, 0.0f, f4, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._bottomButtonAnimAlpha, 0.0f, f4, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._statusbarSystemIconsAnimAlpha, 0.0f, f4, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._statusbarColorIntensityAnimAlpha, 0.0f, f3, panoramicAlphaSpringInterpolator, 26);
            float f5 = f2;
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._clockAnimScale, 0.0f, f5, panoramicScaleSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._oneshotClockAnimScale, 0.0f, f5, panoramicScaleSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._notificationAnimScale, 0.0f, f5, panoramicScaleSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, OplusPanelKeyguardAnimControllerImpl.this._bottomAreaAnimScale, 0.0f, f5, panoramicScaleSpringInterpolator, 26);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        public final boolean getScreenOn() {
            return this.screenOn;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationStart() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale).setValue(Float.valueOf(1.0f));
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY).setValue(Float.valueOf(0.0f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PanoramicScreenOffAnimFromUnlock extends PanelSceneAnim {
        private final String sceneName = "PanoramicScreenOffAnimFromUnlock";

        public PanoramicScreenOffAnimFromUnlock() {
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            PanoramicScreenOffAnimFromUnlock panoramicScreenOffAnimFromUnlock;
            Companion companion = OplusPanelKeyguardAnimControllerImpl.Companion;
            TimeInterpolator panoramicAlphaSpringInterpolator = companion.getPanoramicAlphaSpringInterpolator();
            TimeInterpolator panoramicScaleSpringInterpolator = companion.getPanoramicScaleSpringInterpolator(true);
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            MutableStateFlow mutableStateFlow = oplusPanelKeyguardAnimControllerImpl._statusbarSystemIconsAnimAlpha;
            Float fValueOf = Float.valueOf(0.0f);
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarColorIntensityAnimAlpha).setValue(fValueOf);
            if (this.isOneShotScene) {
                panoramicScreenOffAnimFromUnlock = this;
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._clockAnimAlpha).setValue(Float.valueOf(1.0f));
            } else {
                panoramicScreenOffAnimFromUnlock = this;
                PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._clockAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 24);
            }
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 24);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha, 0.0f, 1.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha, 0.0f, 0.0f, panoramicAlphaSpringInterpolator, 26);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock, oplusPanelKeyguardAnimControllerImpl._bottomButtonAnimAlpha, 0.0f, 0.0f, panoramicAlphaSpringInterpolator, 26);
            PanoramicScreenOffAnimFromUnlock panoramicScreenOffAnimFromUnlock2 = panoramicScreenOffAnimFromUnlock;
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock2, oplusPanelKeyguardAnimControllerImpl._clockAnimScale, 1.0f, 0.9f, panoramicScaleSpringInterpolator, 24);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock2, oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale, 1.0f, 0.9f, panoramicScaleSpringInterpolator, 24);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock2, oplusPanelKeyguardAnimControllerImpl._notificationAnimScale, 1.0f, 0.9f, panoramicScaleSpringInterpolator, 24);
            PanelSceneAnim.anim$default(panoramicScreenOffAnimFromUnlock2, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale, 1.0f, 0.9f, panoramicScaleSpringInterpolator, 24);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationStart() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale).setValue(Float.valueOf(1.0f));
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY).setValue(Float.valueOf(0.0f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResetAllAnimStateScene extends PanelSceneAnim {
        private final String sceneName = "ResetAllAnimStateScene";

        public ResetAllAnimStateScene() {
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            if (oplusPanelKeyguardAnimControllerImpl.isPanoramicAodBpUnlockAnim()) {
                KgdLogUtil.i(OplusPanelKeyguardAnimControllerImpl.TAG, "skip panel anim for panoramic aod unlock");
            } else {
                oplusPanelKeyguardAnimControllerImpl.resetAllAnimDataState();
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SleepScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SleepScene[] $VALUES;
        public static final SleepScene BOUNCER;
        public static final SleepScene BOUNCER_SCRIM;
        public static final SleepScene QS;
        public static final SleepScene SHADE_LOCKED;
        public static final SleepScene UNDEFINE;

        static {
            SleepScene sleepScene = new SleepScene("UNDEFINE", 0);
            UNDEFINE = sleepScene;
            SleepScene sleepScene2 = new SleepScene("BOUNCER", 1);
            BOUNCER = sleepScene2;
            SleepScene sleepScene3 = new SleepScene("BOUNCER_SCRIM", 2);
            BOUNCER_SCRIM = sleepScene3;
            SleepScene sleepScene4 = new SleepScene("QS", 3);
            QS = sleepScene4;
            SleepScene sleepScene5 = new SleepScene("SHADE_LOCKED", 4);
            SHADE_LOCKED = sleepScene5;
            SleepScene[] sleepSceneArr = {sleepScene, sleepScene2, sleepScene3, sleepScene4, sleepScene5};
            $VALUES = sleepSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sleepSceneArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SleepScene valueOf(String str) {
            return (SleepScene) Enum.valueOf(SleepScene.class, str);
        }

        public static SleepScene[] values() {
            return (SleepScene[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class WidgetsLaunchAnim extends PanelSceneAnim {
        private final String sceneName = "WidgetsLaunchScenes";
        private final TimeInterpolator springAnimInterpolator = OplusKgdAnimParams.INSTANCE.getWidgetsOpenInterpolator();

        public WidgetsLaunchAnim() {
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._clockAnimScale, 0.0f, 0.9f, this.springAnimInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale, 0.0f, 0.9f, this.springAnimInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._notificationAnimScale, 0.0f, 0.9f, this.springAnimInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale, 0.0f, 0.9f, this.springAnimInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale, 0.0f, 0.9f, this.springAnimInterpolator, 26);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        public final TimeInterpolator getSpringAnimInterpolator() {
            return this.springAnimInterpolator;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationEnd() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            MutableStateFlow mutableStateFlow = oplusPanelKeyguardAnimControllerImpl._clockAnimScale;
            Float fValueOf = Float.valueOf(1.0f);
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimScale).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale).setValue(fValueOf);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale).setValue(fValueOf);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class WorkShopScreenAnim extends PanelSceneAnim {
        public final int notiAlphaDuration;
        public final int notiDelayDuration;
        private final TimeInterpolator notiFadeInInterpolator;
        public final float notiMaxTranslateY;
        public final int notiTranslateDuration;
        private final String sceneName = "WorkShopScreenAnim";
        public final boolean screenOn;

        public WorkShopScreenAnim(boolean z) {
            this.screenOn = z;
            OplusKgdAnimParams oplusKgdAnimParams = OplusKgdAnimParams.INSTANCE;
            this.notiMaxTranslateY = oplusKgdAnimParams.getNotificationWorkShopFadeInTranslationY();
            this.notiAlphaDuration = oplusKgdAnimParams.getNotificationWorkShopFadeInAlphaDuration();
            this.notiTranslateDuration = oplusKgdAnimParams.getNotificationWorkShopFadeInTranslationDuration();
            this.notiDelayDuration = oplusKgdAnimParams.getNotificationWorkShopFadeInStartDelay((Context) OplusPanelKeyguardAnimControllerImpl.this.context.get());
            this.notiFadeInInterpolator = oplusKgdAnimParams.getNotificationWorkShopFadeInInterpolator();
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void animInit() {
            Float fValueOf = Float.valueOf(0.0f);
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            MutableStateFlow mutableStateFlow = oplusPanelKeyguardAnimControllerImpl._clockAnimAlpha;
            Float fValueOf2 = Float.valueOf(1.0f);
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomButtonAnimAlpha).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._clockAnimScale).setValue(fValueOf2);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._oneshotClockAnimScale).setValue(fValueOf2);
            if (oplusPanelKeyguardAnimControllerImpl.isLowAnimLevel()) {
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY).setValue(fValueOf);
            }
            boolean z = this.screenOn;
            if (!z && (oplusPanelKeyguardAnimControllerImpl.getSleepScene() == SleepScene.SHADE_LOCKED || oplusPanelKeyguardAnimControllerImpl.getSleepScene() == SleepScene.QS)) {
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha).setValue(fValueOf);
            }
            float f = z ? 1.0f : 0.0f;
            float f2 = z ? 1.0f : 0.9f;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._lockIconAnimScale, 0.0f, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._notificationAnimScale, 0.0f, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimScale, 0.0f, f2, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            float f3 = f;
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha, 0.0f, f3, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._bottomAreaAnimAlpha, 0.0f, f3, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            PanelSceneAnim.anim$default(this, oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha, 0.0f, f3, OplusPanelKeyguardAnimControllerImpl.oSpringInterpolator, 26);
            float fFloatValue = ((Number) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY.getValue()).floatValue();
            float f4 = this.notiMaxTranslateY;
            int i = 0;
            boolean z2 = fFloatValue < f4;
            if (z && z2) {
                i = this.notiDelayDuration;
            }
            int i2 = i;
            int i3 = z ? this.notiAlphaDuration : 160;
            if (!oplusPanelKeyguardAnimControllerImpl.isLowAnimLevel() && !((LockScreenNotificationExtStateManager) oplusPanelKeyguardAnimControllerImpl.lockScreenNotificationExtStateManager.get()).isImmersiveState()) {
                MutableStateFlow mutableStateFlow2 = oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY;
                float f5 = f4;
                if (!z) {
                    f4 = 0.0f;
                }
                if (z) {
                    f5 = 0.0f;
                }
                anim(mutableStateFlow2, f4, f5, this.notiTranslateDuration, i2, this.notiFadeInInterpolator);
            }
            anim(oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha, ((Number) oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha.getValue()).floatValue(), f, i3, i2, OplusPanelKeyguardAnimControllerImpl.couiEaseInterpolator);
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public String getSceneName() {
            return this.sceneName;
        }

        public final boolean getScreenOn() {
            return this.screenOn;
        }

        @Override // com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim
        public final void onAnimationEnd() {
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = OplusPanelKeyguardAnimControllerImpl.this;
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimTranslateY).setValue(Float.valueOf((this.screenOn || ((LockScreenNotificationExtStateManager) oplusPanelKeyguardAnimControllerImpl.lockScreenNotificationExtStateManager.get()).isImmersiveState()) ? 0.0f : this.notiMaxTranslateY));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl$combineKeyguard$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ float $defValue;
        /* synthetic */ float F$0;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, Continuation continuation) {
            super(3, continuation);
            this.$defValue = f;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            float fFloatValue = ((Number) obj2).floatValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$defValue, (Continuation) obj3);
            anonymousClass1.I$0 = iIntValue;
            anonymousClass1.F$0 = fFloatValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            float f = this.F$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return i == 1 ? Boxing.boxFloat(f) : Boxing.boxFloat(this.$defValue);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl$onStartedWakingUp$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC20451 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

        public /* synthetic */ RunnableC20451(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.curUiState == PanelUiState.KEYGUARD && !this.this$0.getPanelKgdAnimationRunning()) {
                        Animator animator = this.this$0.panelFractionAnimator;
                        if (animator == null || !animator.isRunning()) {
                            KgdLogUtil.i(OplusPanelKeyguardAnimControllerImpl.TAG, "onStartedWakingUp rollback early hide, uiState=" + this.this$0.curUiState);
                            this.this$0.resetAllAnimDataState();
                            break;
                        }
                    }
                    break;
                default:
                    OplusPanelKeyguardAnimControllerImpl.access$startPanelAnimation(this.this$0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl$startPanelFractionAnimatorInternal$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PanelSceneAnim $sceneAnim;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            this.$sceneAnim.onAnimationUpdate(animatedFraction);
            Trace.traceCounter(8L, "kgdPanelAnimFraction", (int) (animatedFraction * 100.0f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl$startPanelFractionAnimatorInternal$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements Animator.AnimatorListener {
        public /* synthetic */ PanelSceneAnim $sceneAnim;
        public boolean cancelled;
        public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.cancelled = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("playPanelSceneAnim end, cancelled=", "OplusPanelKeyguardAnimControllerImpl-->", "SystemUi--Keyguard", this.cancelled);
            }
            boolean zEquals = OplusPanelKeyguardAnimControllerImpl.UNLOCK_SCENE_NAME.equals(this.$sceneAnim.getSceneName());
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
            if (zEquals) {
                KeyguardRotationTransitionController.getInstance((Context) oplusPanelKeyguardAnimControllerImpl.context.get()).enableRotation(this.this$0.getRotationDelay(), true);
            } else {
                KeyguardRotationTransitionController.getInstance((Context) oplusPanelKeyguardAnimControllerImpl.context.get()).enableRotation(0, true);
            }
            this.this$0.panelFractionAnimator = null;
            this.this$0.setPanelKgdAnimationRunning(false);
            this.this$0.workShopScreenOffAnimRunning = false;
            if (!this.cancelled) {
                this.$sceneAnim.onAnimationEnd();
                this.this$0.printCurAnimDataState();
            }
            if (this.this$0.curUiState == PanelUiState.KEYGUARD || this.this$0.curUiState == PanelUiState.PANORAMIC_AOD) {
                OplusLockScreenWallpaperController oplusLockScreenWallpaperController = (OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get();
                if (oplusLockScreenWallpaperController.isLiveWallpaper || ((Boolean) oplusLockScreenWallpaperController.isLockScreenWallpaperEnableFlow().getValue()).booleanValue() || !OplusPanelKeyguardAnimControllerImpl.BASE_THEME_PACKAGE_NAME.equals(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getConfigName())) {
                    return;
                }
                ((OplusWallpaperAnimControllerImpl) this.this$0.wallpaperAnimControllerImpl.get()).checkIsWallpaperMatrixChanged();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->playPanelSceneAnim start");
            }
            boolean z = false;
            KeyguardRotationTransitionController.getInstance((Context) this.this$0.context.get()).enableRotation(0, false);
            this.this$0.setPanelKgdAnimationRunning(true);
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
            PanelSceneAnim panelSceneAnim = this.$sceneAnim;
            if ((panelSceneAnim instanceof WorkShopScreenAnim) && !((WorkShopScreenAnim) panelSceneAnim).getScreenOn()) {
                z = true;
            }
            oplusPanelKeyguardAnimControllerImpl.workShopScreenOffAnimRunning = z;
            OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl2 = this.this$0;
            if (oplusPanelKeyguardAnimControllerImpl2.isNeedAnim) {
                OplusPanelKeyguardAnimControllerImpl.access$gcSuppressionForPanelAnim(oplusPanelKeyguardAnimControllerImpl2, this.$sceneAnim.getSceneDuration());
            }
            this.$sceneAnim.onAnimationStart();
        }
    }

    public OplusPanelKeyguardAnimControllerImpl(dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10, dagger.Lazy lazy11, dagger.Lazy lazy12, dagger.Lazy lazy13, dagger.Lazy lazy14, dagger.Lazy lazy15) {
        this.context = lazy;
        this.oplusLockScreenWallpaperController = lazy2;
        this.powerInteractor = lazy3;
        this.mainHandler = lazy4;
        this.statusBarStateControllerImpl = lazy5;
        this.keyguardUpdateMonitor = lazy6;
        this.configurationController = lazy7;
        this.primaryBouncerInteractor = lazy8;
        this.oplusKgdMaskInteractor = lazy9;
        this.shadeInteractor = lazy10;
        this.wallpaperAnimControllerImpl = lazy11;
        this.lockScreenNotificationExtStateManager = lazy12;
        this.oneShotAnimStateLazy = lazy13;
        this.oplusKeyguardViewMediator = lazy14;
        this.separateNotificationAndQS = lazy15;
        PanelUiState panelUiState = PanelUiState.UNKNOW_STATE;
        this.lastUiState = panelUiState;
        this.curUiState = panelUiState;
        int i = 1;
        this.isNeedAnim = true;
        this.isPanelKydAnimEnable$delegate = LazyKt__LazyJVMKt.lazy(new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda0());
        this.sleepScene = SleepScene.UNDEFINE;
        OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 = new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(0);
        oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.isLowAnimLevel$delegate = LazyKt__LazyJVMKt.lazy(oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1);
        this.oplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
        RunnableC20451 runnableC20451 = new RunnableC20451(i);
        runnableC20451.this$0 = this;
        VarHandle.storeStoreFence();
        this.onUiStateChangeRunnable = runnableC20451;
        OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda12 = new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(i);
        oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda12);
        OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda13 = new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(2);
        oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.smoothTransitionCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda13);
        OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda14 = new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(3);
        oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.stateListener$delegate = LazyKt__LazyJVMKt.lazy(oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda14);
        OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda15 = new OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(4);
        oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda15);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.shadeState = MutableStateFlow;
        Float fValueOf = Float.valueOf(1.0f);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        this._clockAnimAlpha = MutableStateFlow2;
        this.clockAnimAlpha = combineKeyguard(MutableStateFlow2, 1.0f);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(fValueOf);
        this._clockAnimScale = MutableStateFlow3;
        this.clockAnimScale = FlowKt.combine(MutableStateFlow, ((PowerInteractor) lazy3.get()).isAsleep(), MutableStateFlow3, new OplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1(1.0f, null));
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(fValueOf);
        this._oneshotClockAnimScale = MutableStateFlow4;
        this.oneshotClockAnimScale = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(fValueOf);
        this._notificationAnimAlpha = MutableStateFlow5;
        this.notificationAnimAlpha = combineKeyguard(MutableStateFlow5, 1.0f);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(fValueOf);
        this._notificationAnimScale = MutableStateFlow6;
        this.notificationAnimScale = combineKeyguard(MutableStateFlow6, 1.0f);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._notificationAnimTranslateY = MutableStateFlow7;
        this.notificationAnimTranslateY = combineKeyguard(MutableStateFlow7, 0.0f);
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(fValueOf);
        this._lockIconAnimAlpha = MutableStateFlow8;
        this.lockIconAnimAlpha = combineKeyguard(MutableStateFlow8, 1.0f);
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(fValueOf);
        this._lockIconAnimScale = MutableStateFlow9;
        this.lockIconAnimScale = combineKeyguard(MutableStateFlow9, 1.0f);
        MutableStateFlow MutableStateFlow10 = StateFlowKt.MutableStateFlow(fValueOf);
        this._bottomAreaAnimAlpha = MutableStateFlow10;
        this.bottomAreaAnimAlpha = combineKeyguard(MutableStateFlow10, 1.0f);
        MutableStateFlow MutableStateFlow11 = StateFlowKt.MutableStateFlow(fValueOf);
        this._bottomAreaAnimScale = MutableStateFlow11;
        this.bottomAreaAnimScale = combineKeyguard(MutableStateFlow11, 1.0f);
        MutableStateFlow MutableStateFlow12 = StateFlowKt.MutableStateFlow(fValueOf);
        this._bottomButtonAnimAlpha = MutableStateFlow12;
        this.bottomButtonAnimAlpha = combineKeyguard(MutableStateFlow12, 1.0f);
        MutableStateFlow MutableStateFlow13 = StateFlowKt.MutableStateFlow(fValueOf);
        this._statusbarAnimAlpha = MutableStateFlow13;
        this.statusbarAnimAlpha = combineKeyguard(MutableStateFlow13, 1.0f);
        MutableStateFlow MutableStateFlow14 = StateFlowKt.MutableStateFlow(fValueOf);
        this._statusbarSystemIconsAnimAlpha = MutableStateFlow14;
        this.statusbarSystemIconsAnimAlpha = combineKeyguard(MutableStateFlow14, 1.0f);
        MutableStateFlow MutableStateFlow15 = StateFlowKt.MutableStateFlow(fValueOf);
        this._statusbarColorIntensityAnimAlpha = MutableStateFlow15;
        this.statusbarColorIntensityAnimAlpha = combineKeyguard(MutableStateFlow15, 1.0f);
    }

    public static final void access$gcSuppressionForPanelAnim(OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl, int i) {
        oplusPanelKeyguardAnimControllerImpl.oplusGcSupressionExt.callGcSupression(3, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$startPanelAnimation(com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl r11) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl.access$startPanelAnimation(com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl):void");
    }

    public static final void access$updateWorkshopNotificationVisibility(OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl, SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState) {
        float f;
        if (oplusPanelKeyguardAnimControllerImpl.isPanelKydAnimEnable() || !oplusPanelKeyguardAnimControllerImpl.isLowAnimLevel()) {
            return;
        }
        int iOrdinal = smoothTransitionUiState.ordinal();
        if (iOrdinal == 2) {
            f = 1.0f;
        } else if (iOrdinal != 3) {
            return;
        } else {
            f = 0.0f;
        }
        if (((Number) oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha.getValue()).floatValue() != f) {
            KgdLogUtil.i(TAG, "workshop notification fallback state=" + smoothTransitionUiState + " alpha=" + f);
            ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._notificationAnimAlpha).setValue(Float.valueOf(f));
        }
        if (((Number) oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha.getValue()).floatValue() == f && ((Number) oplusPanelKeyguardAnimControllerImpl._statusbarSystemIconsAnimAlpha.getValue()).floatValue() == f && ((Number) oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha.getValue()).floatValue() == f) {
            return;
        }
        KgdLogUtil.i(TAG, "workshop statusbar/lock fallback state=" + smoothTransitionUiState + " alpha=" + f);
        ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarAnimAlpha).setValue(Float.valueOf(f));
        ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._statusbarSystemIconsAnimAlpha).setValue(Float.valueOf(f));
        ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl._lockIconAnimAlpha).setValue(Float.valueOf(f));
    }

    private final OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1 getConfigChangeCallback() {
        return (OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1) this.configChangeCallback$delegate.getValue();
    }

    private final OplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1 getKeyguardUpdateCallback() {
        return (OplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1) this.keyguardUpdateCallback$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRotationDelay() {
        Pair<Long, Integer> lastUnlockWallpaperAnimTime = ((OplusWallpaperAnimControllerImpl) this.wallpaperAnimControllerImpl.get()).getLastUnlockWallpaperAnimTime();
        if (lastUnlockWallpaperAnimTime == null || SystemClock.elapsedRealtime() - lastUnlockWallpaperAnimTime.getFirst().longValue() >= lastUnlockWallpaperAnimTime.getSecond().intValue() || lastUnlockWallpaperAnimTime.getSecond().intValue() <= 800) {
            return 800;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("getRotationDelay:", lastUnlockWallpaperAnimTime.getSecond(), "OplusPanelKeyguardAnimControllerImpl-->", "SystemUi--Keyguard");
        }
        return lastUnlockWallpaperAnimTime.getSecond().intValue();
    }

    private final OplusPanelKeyguardAnimControllerImpl$smoothTransitionCallback$2$1 getSmoothTransitionCallback() {
        return (OplusPanelKeyguardAnimControllerImpl$smoothTransitionCallback$2$1) this.smoothTransitionCallback$delegate.getValue();
    }

    private final OplusPanelKeyguardAnimControllerImpl$stateListener$2$1 getStateListener() {
        return (OplusPanelKeyguardAnimControllerImpl$stateListener$2$1) this.stateListener$delegate.getValue();
    }

    public static void reSend(MutableStateFlow mutableStateFlow) {
        float fFloatValue = ((Number) mutableStateFlow.getValue()).floatValue();
        StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
        stateFlowImpl.setValue(Float.valueOf(fFloatValue - 0.001f));
        stateFlowImpl.setValue(Float.valueOf(fFloatValue));
    }

    public final boolean canDriveDozeAlphaTransition() {
        if (!isPanelKydAnimEnable()) {
            return false;
        }
        KeyguardWallpaperInfo currentWallpaperInfo = ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getCurrentWallpaperInfo();
        return currentWallpaperInfo == null || !currentWallpaperInfo.isEngineType();
    }

    public final Flow combineKeyguard(MutableStateFlow mutableStateFlow, float f) {
        return FlowKt.combine(this.shadeState, mutableStateFlow, new AnonymousClass1(f, null));
    }

    public final Flow getBottomAreaAnimAlpha() {
        return this.bottomAreaAnimAlpha;
    }

    public final Flow getBottomAreaAnimScale() {
        return this.bottomAreaAnimScale;
    }

    public final Flow getBottomButtonAnimAlpha() {
        return this.bottomButtonAnimAlpha;
    }

    public final Flow getClockAnimAlpha() {
        return this.clockAnimAlpha;
    }

    public final Flow getClockAnimScale() {
        return this.clockAnimScale;
    }

    public final Flow getLockIconAnimAlpha() {
        return this.lockIconAnimAlpha;
    }

    public final Flow getLockIconAnimScale() {
        return this.lockIconAnimScale;
    }

    public final Flow getNotificationAnimAlpha() {
        return this.notificationAnimAlpha;
    }

    public final Flow getNotificationAnimScale() {
        return this.notificationAnimScale;
    }

    public final Flow getNotificationAnimTranslateY() {
        return this.notificationAnimTranslateY;
    }

    public final StateFlow getOneshotClockAnimScale() {
        return this.oneshotClockAnimScale;
    }

    public final boolean getPanelKgdAnimationRunning() {
        return this.panelKgdAnimationRunning;
    }

    public final MutableStateFlow getShadeState() {
        return this.shadeState;
    }

    public final SleepScene getSleepScene() {
        return this.sleepScene;
    }

    public final Flow getStatusbarAnimAlpha() {
        return this.statusbarAnimAlpha;
    }

    public final Flow getStatusbarColorIntensityAnimAlpha() {
        return this.statusbarColorIntensityAnimAlpha;
    }

    public final Flow getStatusbarSystemIconsAnimAlpha() {
        return this.statusbarSystemIconsAnimAlpha;
    }

    public final void hideComponentWhenScreenOff(boolean z) {
        PanelUiState panelUiState;
        PanelUiState panelUiState2;
        Float fValueOf = Float.valueOf(0.9f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->".concat("hideComponentWhenScreenOff: lowAnimLevel=" + isLowAnimLevel() + ", oldState=" + this.lastUiState + ", newState=" + this.curUiState));
        }
        ((StateFlowImpl) this._notificationAnimAlpha).setValue(fValueOf3);
        ((StateFlowImpl) this._lockIconAnimAlpha).setValue(fValueOf3);
        ((StateFlowImpl) this._bottomAreaAnimAlpha).setValue(fValueOf3);
        ((StateFlowImpl) this._bottomButtonAnimAlpha).setValue(fValueOf3);
        ((StateFlowImpl) this._statusbarAnimAlpha).setValue(fValueOf3);
        if (!isLowAnimLevel()) {
            PanelUiState panelUiState3 = this.lastUiState;
            if (panelUiState3 == PanelUiState.UNLOCK && ((panelUiState2 = this.curUiState) == PanelUiState.AOD_OFF || panelUiState2 == PanelUiState.NORMAL_AOD)) {
                ((StateFlowImpl) this._clockAnimScale).setValue(fValueOf);
                ((StateFlowImpl) this._oneshotClockAnimScale).setValue(fValueOf);
            } else if (panelUiState3 == PanelUiState.NORMAL_AOD && ((panelUiState = this.curUiState) == PanelUiState.WORKSHOP_AOD || panelUiState == PanelUiState.PANORAMIC_AOD)) {
                ((StateFlowImpl) this._clockAnimScale).setValue(fValueOf2);
                ((StateFlowImpl) this._oneshotClockAnimScale).setValue(fValueOf2);
            }
        }
        MutableStateFlow mutableStateFlow = this._clockAnimAlpha;
        if (z) {
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf2);
        } else {
            ((StateFlowImpl) mutableStateFlow).setValue(fValueOf3);
        }
    }

    @Override // com.android.systemui.keyguard.anim.IOplusPanelKeyguardAnimController
    public void init(NotificationPanelViewController notificationPanelViewController) {
        SmoothTransitionController.Companion.getInstance((Context) this.context.get()).registerSmoothTransitionCallback(getSmoothTransitionCallback(), false, true);
        if (isPanelKydAnimEnable()) {
            this.panelViewCtl = notificationPanelViewController;
            ((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).addCallback((StatusBarStateController.StateListener) getStateListener());
            ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(getKeyguardUpdateCallback());
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLargeScreenFolding()) {
                ((ConfigurationController) this.configurationController.get()).addCallback(getConfigChangeCallback());
                return;
            }
            return;
        }
        if (isLowAnimLevel()) {
            ((StateFlowImpl) this.shadeState).setValue(Integer.valueOf(((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).getState()));
            ((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).addCallback((StatusBarStateController.StateListener) getStateListener());
            KgdLogUtil.i(TAG, "workshop notification fallback enabled for low animation level");
        }
    }

    public final boolean isGoto(PanelUiState panelUiState, PanelUiState panelUiState2) {
        return this.lastUiState == panelUiState && this.curUiState == panelUiState2;
    }

    public final boolean isLowAnimLevel() {
        return ((Boolean) this.isLowAnimLevel$delegate.getValue()).booleanValue();
    }

    public final boolean isPanelKydAnimEnable() {
        return ((Boolean) this.isPanelKydAnimEnable$delegate.getValue()).booleanValue();
    }

    public final boolean isPanoramicAodBpUnlockAnim() {
        return this.curUiState == PanelUiState.UNLOCK && this.lastUiState == PanelUiState.PANORAMIC_AOD && ScrimUtil.isBPAnimLevel(KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID());
    }

    public final void onStartedGoingToSleep() {
        boolean z = false;
        this.preserveContentOnQsSleep = false;
        if (isPanelKydAnimEnable()) {
            this.sleepScene = !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing ? SleepScene.UNDEFINE : ((PrimaryBouncerInteractor) this.primaryBouncerInteractor.get()).isBouncerShowing() ? ((PrimaryBouncerInteractor) this.primaryBouncerInteractor.get()).isScrimmed() ? SleepScene.BOUNCER_SCRIM : SleepScene.BOUNCER : (((Boolean) ((ShadeInteractor) this.shadeInteractor.get()).isQsExpanded().getValue()).booleanValue() || ((Boolean) ((ShadeInteractor) this.shadeInteractor.get()).isSeparateQsExpanded().getValue()).booleanValue()) ? SleepScene.QS : ((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).getState() == 2 ? SleepScene.SHADE_LOCKED : SleepScene.UNDEFINE;
            boolean zIsPanoramicAodEnable = SmoothTransitionController.Companion.isPanoramicAodEnable((Context) this.context.get());
            SleepScene sleepScene = this.sleepScene;
            SleepScene sleepScene2 = SleepScene.QS;
            if (sleepScene == sleepScene2 && zIsPanoramicAodEnable) {
                OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) this.separateNotificationAndQS.get();
                if (oplusSeparateNotificationAndQSEx.enableSeparateNotificationAndQS() && oplusSeparateNotificationAndQSEx.isClosing()) {
                    z = true;
                }
            }
            this.preserveContentOnQsSleep = z;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->".concat("onStartedGoingToSleep sleepScene=" + this.sleepScene + " preserveContentOnQsSleep=" + this.preserveContentOnQsSleep));
            }
            if ((!isLowAnimLevel() || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) && !(this.sleepScene == sleepScene2 && zIsPanoramicAodEnable && !this.preserveContentOnQsSleep)) {
                return;
            }
            hideComponentWhenScreenOff(!zIsPanoramicAodEnable);
        }
    }

    public final void onStartedWakingUp() {
        if (isPanelKydAnimEnable() && this.sleepScene == SleepScene.QS && this.curUiState == PanelUiState.KEYGUARD) {
            Handler handler = (Handler) this.mainHandler.get();
            RunnableC20451 runnableC20451 = new RunnableC20451(0);
            runnableC20451.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(runnableC20451);
        }
    }

    public final void printCurAnimDataState() {
        KgdLogUtil.i(TAG, "animState clockAlpha:" + this._clockAnimAlpha.getValue() + " clockScale=" + this._clockAnimScale.getValue() + " oneshotClockAnimScale=" + this._oneshotClockAnimScale.getValue() + " notiAlpha=" + this._notificationAnimAlpha.getValue() + " notiScale=" + this._notificationAnimScale.getValue() + " notiY=" + this._notificationAnimTranslateY.getValue() + " lockAlpha=" + this._lockIconAnimAlpha.getValue() + " lockScale=" + this._lockIconAnimScale.getValue() + " btmAreaAlpha=" + this._bottomAreaAnimAlpha.getValue() + " btmAreaScale=" + this._bottomAreaAnimScale.getValue() + " btmBtnAlpha=" + this._bottomButtonAnimAlpha.getValue() + " barAlpha=" + this._statusbarAnimAlpha.getValue() + "barSystemIconsAlpha=" + this._statusbarSystemIconsAnimAlpha.getValue() + "barColorIntensityAlpha=" + this._statusbarColorIntensityAnimAlpha.getValue());
    }

    public final void reSendAllAnimScaleState() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->reSendAllAnimScaleState");
        }
        reSend(this._clockAnimScale);
        reSend(this._oneshotClockAnimScale);
        reSend(this._notificationAnimScale);
        reSend(this._lockIconAnimScale);
        reSend(this._bottomAreaAnimScale);
    }

    public final void resetAllAnimDataState() {
        Float fValueOf = Float.valueOf(1.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->resetAllAnimDataState");
        }
        ((StateFlowImpl) this._clockAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._clockAnimScale).setValue(fValueOf);
        ((StateFlowImpl) this._oneshotClockAnimScale).setValue(fValueOf);
        ((StateFlowImpl) this._notificationAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._notificationAnimScale).setValue(fValueOf);
        ((StateFlowImpl) this._notificationAnimTranslateY).setValue(Float.valueOf(0.0f));
        ((StateFlowImpl) this._lockIconAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._lockIconAnimScale).setValue(fValueOf);
        ((StateFlowImpl) this._bottomAreaAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._bottomAreaAnimScale).setValue(fValueOf);
        ((StateFlowImpl) this._bottomButtonAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._statusbarAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._statusbarSystemIconsAnimAlpha).setValue(fValueOf);
        ((StateFlowImpl) this._statusbarColorIntensityAnimAlpha).setValue(fValueOf);
    }

    public final void restoreClockAnimAlpha(String str) {
        Animator animator;
        if (this.panelKgdAnimationRunning || ((animator = this.panelFractionAnimator) != null && animator.isRunning())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->".concat("restoreClockAnimAlpha skip, anim running, reason=" + str + ", value=" + this._clockAnimAlpha.getValue()));
                return;
            }
            return;
        }
        if (((Number) this._clockAnimAlpha.getValue()).floatValue() == 1.0f) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->".concat("restoreClockAnimAlpha reason=" + str + ", from=" + this._clockAnimAlpha.getValue()));
        }
        ((StateFlowImpl) this._clockAnimAlpha).setValue(Float.valueOf(1.0f));
    }

    public final void sendUiState(PanelUiState panelUiState, boolean z) {
        PanelUiState panelUiState2;
        if (isPanelKydAnimEnable() && (panelUiState2 = this.curUiState) != panelUiState) {
            StringBuilder sb = new StringBuilder("sendUiState old=");
            sb.append(panelUiState2);
            sb.append(" new=");
            sb.append(panelUiState);
            sb.append(" isAnim=");
            OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, sb, z);
            this.lastUiState = this.curUiState;
            this.curUiState = panelUiState;
            this.isNeedAnim = z;
            if (((Handler) this.mainHandler.get()).hasCallbacks(this.onUiStateChangeRunnable)) {
                ((Handler) this.mainHandler.get()).removeCallbacks(this.onUiStateChangeRunnable);
            }
            ((Handler) this.mainHandler.get()).post(this.onUiStateChangeRunnable);
        }
    }

    public final void setPanelKgdAnimationRunning(boolean z) {
        this.panelKgdAnimationRunning = z;
    }

    public final void setSleepScene(SleepScene sleepScene) {
        this.sleepScene = sleepScene;
    }

    public final void startPanelFractionAnimatorInternal(PanelSceneAnim panelSceneAnim, boolean z) {
        if (isPanelKydAnimEnable()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(panelSceneAnim.getSceneDuration());
            valueAnimatorOfFloat.setInterpolator(null);
            panelSceneAnim.setInterruptAnim(z);
            panelSceneAnim.setFromScene(this.lastUiState);
            panelSceneAnim.setToScene(this.curUiState);
            panelSceneAnim.animInit();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$sceneAnim = panelSceneAnim;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(anonymousClass2);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.$sceneAnim = panelSceneAnim;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(anonymousClass3);
            this.panelFractionAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            if (this.isNeedAnim) {
                return;
            }
            valueAnimatorOfFloat.end();
        }
    }

    public final void triggerKeyguardUnlockAnimEventEnd() {
        if (isPanelKydAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->onUnlockEventEnd end anim");
            }
            Animator animator = this.panelFractionAnimator;
            if (animator != null) {
                animator.end();
            }
            if (isPanoramicAodBpUnlockAnim()) {
                resetAllAnimDataState();
            }
            Float fValueOf = Float.valueOf(0.0f);
            KeyguardWallpaperInfo currentWallpaperInfo = ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getCurrentWallpaperInfo();
            if (currentWallpaperInfo != null && currentWallpaperInfo.isEngineType() && this.curUiState == PanelUiState.UNLOCK) {
                ((StateFlowImpl) this._clockAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) this._notificationAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) this._lockIconAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) this._bottomAreaAnimAlpha).setValue(fValueOf);
                ((StateFlowImpl) this._statusbarAnimAlpha).setValue(fValueOf);
            }
        }
    }

    public final void triggerKeyguardUnlockByNoAnimEvent() {
        if (isPanelKydAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->startUnlockByNoAnim");
            }
            sendUiState(PanelUiState.UNLOCK, false);
        }
    }
}
