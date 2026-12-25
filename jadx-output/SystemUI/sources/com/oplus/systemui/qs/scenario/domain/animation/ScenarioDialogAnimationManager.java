package com.oplus.systemui.qs.scenario.domain.animation;

import android.graphics.Rect;
import android.util.Log;
import android.util.MathUtils;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager$starAnimation$animListener$1;
import com.oplusos.systemui.common.scenario.QSScenarioAnimListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogAnimationManager extends DetailAnimationManager implements QSScenarioAnimListener {
    private static final String TAG = "ScenarioDialogAnimationManager";
    private DetailAnimationManager.AnimationListener animListener;
    private final ScenarioDialogAnimationManager$configChangeCallback$1 configChangeCallback;
    private final ConfigurationController configurationController;
    private String dismissType;
    private ScenarioTransitionAnimatorController ghostController;
    private final OplusSeparateQSManager separateQSManager;
    public float value;
    public static final Companion Companion = new Companion();
    private static final DetailAnimationManager.Interpolators enterInterpolator = new DetailAnimationManager.Interpolators(new COUILinearInterpolator(), new COUILinearInterpolator(), new PanelAlphaInterpolator());
    private static final DetailAnimationManager.Interpolators exitInterpolator = new DetailAnimationManager.Interpolators(new COUILinearInterpolator(), new COUILinearInterpolator(), new PanelAlphaInterpolator());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DetailAnimationManager.Interpolators getEnterInterpolator() {
            return ScenarioDialogAnimationManager.enterInterpolator;
        }

        public final DetailAnimationManager.Interpolators getExitInterpolator() {
            return ScenarioDialogAnimationManager.exitInterpolator;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State extends TransitionAnimator.State {
        public boolean hasShareElement;
        private Rect iconRect;
        private Rect titleRect;
        public float transitionAlpha;
        public float translationY;

        public State() {
            super(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
            this.translationY = 1.0f;
            this.hasShareElement = true;
            this.iconRect = new Rect();
            this.titleRect = new Rect();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.State
        public State copy() {
            State state = new State();
            state.setTop(getTop());
            state.setBottom(getBottom());
            state.setLeft(getLeft());
            state.setRight(getRight());
            state.setTopCornerRadius(getTopCornerRadius());
            state.setBottomCornerRadius(getBottomCornerRadius());
            state.setCornerWeight(getCornerWeight());
            state.setVisible(getVisible());
            state.setAlpha(getAlpha());
            state.setPanelAlpha(getPanelAlpha());
            state.setContentAlpha(getContentAlpha());
            state.setIconalpha(getIconalpha());
            state.setIconScale(getIconScale());
            state.hasShareElement = this.hasShareElement;
            state.iconRect.set(this.iconRect);
            state.titleRect.set(this.titleRect);
            return state;
        }

        public final boolean getHasShareElement() {
            return this.hasShareElement;
        }

        public final Rect getIconRect() {
            return this.iconRect;
        }

        public final Rect getTitleRect() {
            return this.titleRect;
        }

        public final float getTransitionAlpha() {
            return this.transitionAlpha;
        }

        public final float getTranslationY() {
            return this.translationY;
        }

        public final void setHasShareElement(boolean z) {
            this.hasShareElement = z;
        }

        public final void setIconRect(Rect rect) {
            this.iconRect = rect;
        }

        public final void setTitleRect(Rect rect) {
            this.titleRect = rect;
        }

        public final void setTransitionAlpha(float f) {
            this.transitionAlpha = f;
        }

        public final void setTranslationY(float f) {
            this.translationY = f;
        }
    }

    public ScenarioDialogAnimationManager(View view, OplusSeparateQSManager oplusSeparateQSManager, ConfigurationController configurationController) {
        super(view);
        this.separateQSManager = oplusSeparateQSManager;
        this.configurationController = configurationController;
        this.dismissType = "animate";
        ScenarioDialogAnimationManager$configChangeCallback$1 scenarioDialogAnimationManager$configChangeCallback$1 = new ScenarioDialogAnimationManager$configChangeCallback$1();
        scenarioDialogAnimationManager$configChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeCallback = scenarioDialogAnimationManager$configChangeCallback$1;
        configurationController.addCallback(scenarioDialogAnimationManager$configChangeCallback$1);
        if (!view.isAttachedToWindow()) {
            configurationController.removeCallback(scenarioDialogAnimationManager$configChangeCallback$1);
            return;
        }
        ScenarioDialogAnimationManager$special$$inlined$doOnDetach$1 scenarioDialogAnimationManager$special$$inlined$doOnDetach$1 = new ScenarioDialogAnimationManager$special$$inlined$doOnDetach$1();
        scenarioDialogAnimationManager$special$$inlined$doOnDetach$1.$this_doOnDetach = view;
        scenarioDialogAnimationManager$special$$inlined$doOnDetach$1.this$0 = this;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(scenarioDialogAnimationManager$special$$inlined$doOnDetach$1);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public final void cancel() {
        DetailAnimationManager.AnimationListener animationListener = this.animListener;
        if (animationListener != null) {
            ((DetailAnimationManager$starAnimation$animListener$1) animationListener).canceled = true;
        }
        onAnimatorEnd(this.value);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public TransitionAnimator.Controller createEndController(Pair<? extends View, Float> pair, Triple<? extends View, Integer, ? extends Function0> triple, DetailAnimationManager.AnimationType animationType) {
        View first = pair.getFirst();
        if (useDefaultAnimation(animationType) || first == null) {
            return super.createEndController(pair, triple, animationType);
        }
        if (this.isLaunching) {
            return new ScenarioTargetViewTransitionAnimatorController(triple.getFirst(), triple.getSecond().intValue());
        }
        ScenarioGhostedViewTransitionAnimatorController scenarioGhostedViewTransitionAnimatorController = new ScenarioGhostedViewTransitionAnimatorController(first);
        this.ghostController = scenarioGhostedViewTransitionAnimatorController;
        return scenarioGhostedViewTransitionAnimatorController;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public TransitionAnimator.Controller createStartController(Pair<? extends View, Float> pair, Triple<? extends View, Integer, ? extends Function0> triple, DetailAnimationManager.AnimationType animationType) {
        View first = pair.getFirst();
        if (useDefaultAnimation(animationType) || first == null) {
            return super.createStartController(pair, triple, animationType);
        }
        if (!this.isLaunching) {
            return new ScenarioTargetViewTransitionAnimatorController(triple.getFirst(), triple.getSecond().intValue());
        }
        ScenarioGhostedViewTransitionAnimatorController scenarioGhostedViewTransitionAnimatorController = new ScenarioGhostedViewTransitionAnimatorController(first);
        this.ghostController = scenarioGhostedViewTransitionAnimatorController;
        return scenarioGhostedViewTransitionAnimatorController;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public DetailAnimationManager.AnimationType getAnimationType(View view) {
        return (view != null ? view.findViewById(R.id.scenario_dialog_view_bg) : null) == null ? DetailAnimationManager.AnimationType.MIDDLE_LAUNCH_TYPE : super.getAnimationType(view);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public DetailAnimationManager.Interpolators getInterpolators(DetailAnimationManager.AnimationType animationType) {
        return DetailAnimationManager.AnimationType.NORMAL_TYPE == animationType ? this.isLaunching ? enterInterpolator : exitInterpolator : super.getInterpolators(animationType);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager
    public void hideDetailToView(View view, String str, int i) {
        this.dismissType = str;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("hideDetailToView: type = ", str, "ScenarioDialogAnimationManager-->", "SystemUi--QuickSettings");
        }
        if (Intrinsics.areEqual(str, "animate") || Intrinsics.areEqual(str, "middle")) {
            this.separateQSManager.flingToScenario(false);
            if (isRunning()) {
                return;
            }
        }
        super.hideDetailToView(view, str, i);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public final boolean isRunning() {
        return this.animListener != null;
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorEnd(float f) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioDialogAnimationManager-->".concat("onAnimatorEnd: value = " + f + ", isLaunching = " + this.isLaunching));
        }
        this.value = f;
        DetailAnimationManager.AnimationListener animationListener = this.animListener;
        if (animationListener != null) {
            ((DetailAnimationManager$starAnimation$animListener$1) animationListener).onAnimationEnd();
        }
        this.animListener = null;
        this.separateQSManager.removeScenarioAnimatorCallback(this);
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorStart(float f) {
        this.value = f;
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorUpdate(float f, float f2, boolean z) {
        float f3 = this.isLaunching ? f : 1.0f - f;
        TransitionAnimator.State curState = getCurState();
        State state = curState instanceof State ? (State) curState : null;
        if (state != null) {
            state.setTransitionAlpha(f2);
            TransitionAnimator.State startState = this.isLaunching ? getStartState() : getEndState();
            ScenarioTransitionAnimatorController scenarioTransitionAnimatorController = this.ghostController;
            if (scenarioTransitionAnimatorController != null) {
                scenarioTransitionAnimatorController.fillViewState((State) startState);
            }
            State state2 = (State) getStartState();
            State state3 = (State) getEndState();
            if (state.getHasShareElement()) {
                int iRoundToInt = MathKt.roundToInt(MathUtils.lerp(state2.getIconRect().centerX(), state3.getIconRect().centerX(), f3));
                int iRoundToInt2 = MathKt.roundToInt(MathUtils.lerp(state2.getIconRect().centerY(), state3.getIconRect().centerY(), f3));
                int iRoundToInt3 = MathKt.roundToInt(MathUtils.lerp(state2.getIconRect().width(), state3.getIconRect().width(), f3) / 2.0f);
                int iRoundToInt4 = MathKt.roundToInt(MathUtils.lerp(state2.getIconRect().height(), state3.getIconRect().height(), f3) / 2.0f);
                state.getIconRect().set(iRoundToInt - iRoundToInt3, iRoundToInt2 - iRoundToInt4, iRoundToInt + iRoundToInt3, iRoundToInt2 + iRoundToInt4);
                int iRoundToInt5 = MathKt.roundToInt(MathUtils.lerp(state2.getTitleRect().centerX(), state3.getTitleRect().centerX(), f3));
                int iRoundToInt6 = MathKt.roundToInt(MathUtils.lerp(state2.getTitleRect().centerY(), state3.getTitleRect().centerY(), f3));
                int iRoundToInt7 = MathKt.roundToInt(MathUtils.lerp(state2.getTitleRect().width(), state3.getTitleRect().width(), f3) / 2.0f);
                int iRoundToInt8 = MathKt.roundToInt(MathUtils.lerp(state2.getTitleRect().height(), state3.getTitleRect().height(), f3) / 2.0f);
                state.getTitleRect().set(iRoundToInt5 - iRoundToInt7, iRoundToInt6 - iRoundToInt8, iRoundToInt5 + iRoundToInt7, iRoundToInt6 + iRoundToInt8);
            }
        }
        this.value = f;
        DetailAnimationManager.AnimationListener animationListener = this.animListener;
        if (animationListener != null) {
            ((DetailAnimationManager$starAnimation$animListener$1) animationListener).onAnimationUpdate(f3);
        }
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public void startAnimation(long j, DetailAnimationManager.AnimationType animationType, DetailAnimationManager.AnimationListener animationListener) {
        if (useDefaultAnimation(animationType)) {
            super.startAnimation(j, animationType, animationListener);
            return;
        }
        if (this.isLaunching) {
            this.separateQSManager.flingToScenario(true);
        }
        ((State) getCurState()).setHasShareElement(((State) getStartState()).getHasShareElement() && ((State) getEndState()).getHasShareElement());
        DetailAnimationManager$starAnimation$animListener$1 detailAnimationManager$starAnimation$animListener$1 = (DetailAnimationManager$starAnimation$animListener$1) animationListener;
        detailAnimationManager$starAnimation$animListener$1.canceled = false;
        detailAnimationManager$starAnimation$animListener$1.$onAnimationStart.invoke();
        this.separateQSManager.addScenarioAnimatorCallback(this);
        this.animListener = detailAnimationManager$starAnimation$animListener$1;
    }

    public final boolean useDefaultAnimation(DetailAnimationManager.AnimationType animationType) {
        return Intrinsics.areEqual(this.dismissType, "instant") || animationType == DetailAnimationManager.AnimationType.MIDDLE_LAUNCH_TYPE;
    }
}
