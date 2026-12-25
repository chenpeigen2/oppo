package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.view.animation.PathInterpolator;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.systemui.R;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.keyguard.shared.model.ScrimAlpha;
import com.android.systemui.shade.PanelType;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.io.PrintWriter;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimControllerEx {
    private static final String TAG = "ScrimControllerEx";
    public static boolean isThirdTheme;
    private SysuiColorExtractor colorExtractor;
    public boolean isBrightnessAnimating;
    public boolean isQsVisible;
    public boolean lastRecordKeyGuardGoingAway;
    private ScrimState oldState = ScrimState.UNINITIALIZED;
    public ScrimController scrimController;
    public boolean shouldUpdateScrimOnBouncerTransitionFinished;
    public static final Companion Companion = new Companion();
    public static final PathInterpolator PANEL_TRANSITION_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private static final MutableStateFlow _isThirdThemeMode = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final StateFlow isThirdThemeMode() {
            return ScrimControllerEx._isThirdThemeMode;
        }

        public final void setThirdTheme(boolean z) {
            if (ScrimControllerEx.isThirdTheme != z) {
                ScrimControllerEx.isThirdTheme = z;
                ScrimControllerEx._isThirdThemeMode.setValue(Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PanelScrimParams {
        public float fraction;
        public int panelBottom;
        private final PanelType type;

        public PanelScrimParams(PanelType panelType, float f, int i) {
            this.type = panelType;
            this.fraction = f;
            this.panelBottom = i;
        }

        public final PanelType component1() {
            return this.type;
        }

        public final PanelScrimParams copy(PanelType panelType, float f, int i) {
            return new PanelScrimParams(panelType, f, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PanelScrimParams)) {
                return false;
            }
            PanelScrimParams panelScrimParams = (PanelScrimParams) obj;
            return this.type == panelScrimParams.type && Float.compare(this.fraction, panelScrimParams.fraction) == 0 && this.panelBottom == panelScrimParams.panelBottom;
        }

        public final float getFraction() {
            return this.fraction;
        }

        public final int getPanelBottom() {
            return this.panelBottom;
        }

        public final PanelType getType() {
            return this.type;
        }

        public final int hashCode() {
            return Integer.hashCode(this.panelBottom) + ChangeSize$$ExternalSyntheticOutline0.m(this.fraction, this.type.hashCode() * 31, 31);
        }

        public final void setFraction(float f) {
            this.fraction = f;
        }

        public final void setPanelBottom(int i) {
            this.panelBottom = i;
        }

        public String toString() {
            PanelType panelType = this.type;
            float f = this.fraction;
            int i = this.panelBottom;
            StringBuilder sb = new StringBuilder("PanelScrimParams(type=");
            sb.append(panelType);
            sb.append(", fraction=");
            sb.append(f);
            sb.append(", panelBottom=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i, ")", sb);
        }
    }

    public boolean applyStateOverride() {
        return false;
    }

    public void bindController(ScrimController scrimController) {
        setScrimController(scrimController);
    }

    public void cancelBrightnessFadeAnimation(String str) {
    }

    public boolean consumeScrimAlphaOverride(ScrimAlpha scrimAlpha) {
        return false;
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public void forceResetScrimVisibility() {
    }

    public boolean getAnimateChange(ScrimState scrimState) {
        return scrimState.getAnimateChange();
    }

    public long getAnimationDuration(ScrimState scrimState) {
        return scrimState.getAnimationDuration();
    }

    public SysuiColorExtractor getColorExtractor() {
        return this.colorExtractor;
    }

    public ViewBlurProxy.BlurType getFrontScrimBlurType() {
        return ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE;
    }

    public boolean getLastRecordKeyGuardGoingAway() {
        return this.lastRecordKeyGuardGoingAway;
    }

    public int getNotificationScrimBgColor(Context context) {
        return context.getColor(R.color.notification_scrim_bg_mask_color);
    }

    public final ScrimState getOldState() {
        return this.oldState;
    }

    public boolean getOplusLogic() {
        return false;
    }

    public float getScrimBehindBlurAmount() {
        return 0.0f;
    }

    public final ScrimController getScrimController() {
        ScrimController scrimController = this.scrimController;
        if (scrimController != null) {
            return scrimController;
        }
        return null;
    }

    public float getScrimFrontAlpha() {
        return 0.0f;
    }

    public float getScrimFrontBlurAmount() {
        return 0.0f;
    }

    public boolean getShouldUpdateScrimOnBouncerTransitionFinished() {
        return this.shouldUpdateScrimOnBouncerTransitionFinished;
    }

    public void handleGaussBlur(ScrimState scrimState, boolean z, float f) {
    }

    public ColorExtractor.GradientColors initColors() {
        return new ColorExtractor.GradientColors();
    }

    public boolean isDisableBouncerBlur() {
        return false;
    }

    public boolean isEnteringBouncer() {
        return false;
    }

    public boolean isKgNotificationCenter() {
        return false;
    }

    public boolean isNotNeedClearAlpha() {
        return false;
    }

    public boolean isUseWallpaperBlurWhenLeaveOpen() {
        return false;
    }

    public void logBufferAlpha(float f, float f2) {
    }

    public void onOccludeAnimationPlayingChanged(boolean z) {
    }

    public void onQsBottomVisibleChanged(boolean z) {
    }

    public void onStateChanged(ScrimState scrimState, ScrimState scrimState2) {
        this.oldState = scrimState;
    }

    public void scheduleHiddenBouncerBlurCheck() {
    }

    public void scrimViewsInitted() {
    }

    public void setBrightnessAnimating(boolean z) {
        this.isBrightnessAnimating = z;
    }

    public void setBrightnessMirrorVisible(boolean z) {
    }

    public void setColorExtractor(SysuiColorExtractor sysuiColorExtractor) {
        this.colorExtractor = sysuiColorExtractor;
    }

    public void setExtraScrimState() {
    }

    public void setLastRecordKeyGuardGoingAway(boolean z) {
        this.lastRecordKeyGuardGoingAway = z;
    }

    public void setNotificationsAlpha(float f) {
    }

    public void setQsDialogVisible(boolean z) {
    }

    public void setQsFullyExpanded(boolean z) {
    }

    public void setQsPosition(float f, int i, PanelType panelType, Function2 function2) {
        function2.invoke(Float.valueOf(f), Integer.valueOf(i));
    }

    public void setQsVisible(boolean z) {
        this.isQsVisible = z;
    }

    public final void setScrimController(ScrimController scrimController) {
        this.scrimController = scrimController;
    }

    public void setScrimFrontAlpha(float f) {
    }

    public void setShouldUpdateScrimOnBouncerTransitionFinished(boolean z) {
        this.shouldUpdateScrimOnBouncerTransitionFinished = z;
    }

    public void setSplitEnableForNotificationScrim(boolean z) {
    }

    public void setStartUnlockHintAnimationRunning(boolean z) {
    }

    public boolean shouldForceFinish(ScrimState scrimState, ScrimState scrimState2, boolean z) {
        return false;
    }

    public boolean shouldForceUpdate(boolean z) {
        return false;
    }

    public boolean shouldStartBrightnessFadeAnimation(ScrimState scrimState) {
        return false;
    }

    public void updateEditMode(boolean z) {
    }
}
