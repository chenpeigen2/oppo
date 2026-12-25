package com.android.systemui.panelanimation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.CallbackController;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PanelAnimationEx {
    public static final Companion Companion = new Companion();
    public float endMotionVel;
    public boolean isBreakCollapse;
    public boolean isStarPullDown;
    private final ExpandedFraction panelExpandFraction = ExpandedFraction.EMPTY.INSTANCE;
    private final TranslationYValue translationYValue = TranslationYValue.EMPTY.INSTANCE;
    private final ElementShowState elementShowState = ElementShowState.EMPTY.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface ElementShowingChangeListener {
        default void onElementShowingChanged() {
        }

        default void onFirstElementShowingChanged() {
        }

        default void onFixedElementShowingChanged() {
        }

        default void onShadeShowingChanged(int i, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ExpandedFractionChangeListener {
        default void onBlurFractionChange(float f) {
        }

        void onFractionChanged(float f);

        default void onFractionEnd(float f, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface PanelTranslationYChangeListener {
        void onTranslationYChanged();
    }

    public float calculatePanelHeightWhenTouchMove(float f, float f2, boolean z) {
        return f;
    }

    public void cancelKeyguardHAnimation() {
    }

    public void expandedForKeyguardQs(boolean z, boolean z2, String str, float f, float f2, float f3) {
    }

    public void expandedForKeyguardQsImmediate(float f, boolean z, String str, float f2, float f3, float f4) {
    }

    public float getAdjustExpandedHeight(float f, int i) {
        return f;
    }

    public ElementShowState getElementShowState() {
        return this.elementShowState;
    }

    public float getEndMotionVel() {
        return this.endMotionVel;
    }

    public ValueAnimator getHeightAnimator(float f, float f2, float f3, NotificationPanelViewController notificationPanelViewController, int i) {
        return ValueAnimator.ofFloat(f, f2);
    }

    public ExpandedFraction getPanelExpandFraction() {
        return this.panelExpandFraction;
    }

    public float getThresholdForTranslationY() {
        return 0.0f;
    }

    public TranslationYValue getTranslationYValue() {
        return this.translationYValue;
    }

    public boolean getUseLayeredAnimation() {
        return false;
    }

    public boolean isBreakCollapse() {
        return this.isBreakCollapse;
    }

    public boolean isElementShowing() {
        return true;
    }

    public boolean isEndHeightAnimator(float f, boolean z) {
        return f < 1.0f && f != 0.0f && z;
    }

    public boolean isFirstElementShowing() {
        return true;
    }

    public boolean isFixedElementShowing() {
        return true;
    }

    public boolean isInterceptTouchEvent(float f, float f2, float f3, boolean z, NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z2) {
        return false;
    }

    public boolean isNotInterceptTouchEvent(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        return false;
    }

    public boolean isRunningAnimation() {
        return false;
    }

    public boolean isSeamlessRunning() {
        return false;
    }

    public boolean isShadeShowing() {
        return true;
    }

    public boolean isStarPullDown() {
        return this.isStarPullDown;
    }

    public void onTouchMoveForKeyguardQs(float f, Function2 function2) {
    }

    public void onTouchMoveForKeyguardQs(boolean z, float f, VelocityTracker velocityTracker, MotionEvent motionEvent) {
    }

    public void pullDownNotificationPanelAnimatorEnd() {
    }

    public void releaseNavigationBarInvertColor() {
    }

    public void resetHeightAnimator() {
    }

    public void setBreakCollapse(boolean z) {
        this.isBreakCollapse = z;
    }

    public void setCurShadeExpanded(boolean z) {
    }

    public void setEndMotionVel(float f) {
        this.endMotionVel = f;
    }

    public void setKeyguardMiniChange(boolean z) {
    }

    public void setKeyguardStartValue(float f) {
    }

    public void setStarPullDown(boolean z) {
        this.isStarPullDown = z;
    }

    public void setupPanelCloseAnimationDuration(Animator animator) {
    }

    public boolean shouldExpandedWhenNoFling(float f) {
        return f >= 0.5f;
    }

    public boolean shouldSnapHideAfterCollapse() {
        return false;
    }

    public boolean shouldUpdateFlingOnLayout(boolean z, boolean z2) {
        return z;
    }

    public void starPullDownNotificationPanel() {
    }

    public void updateKeyguardTranslationY() {
    }

    public void updatePanelAnimatorFraction(float f, boolean z, boolean z2, float f2) {
    }

    public void updateVisibility(boolean z, View view) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ElementShowState extends CallbackController {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class EMPTY implements ElementShowState {
            public static final EMPTY INSTANCE = new EMPTY();

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void addCallback(ElementShowingChangeListener elementShowingChangeListener) {
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void removeCallback(ElementShowingChangeListener elementShowingChangeListener) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ExpandedFraction extends CallbackController {
        default void forceSyncBlurFraction(float f) {
        }

        default float getBlurFraction() {
            return 0.0f;
        }

        default float getElementFraction() {
            return 0.0f;
        }

        default float getRawFraction() {
            return 0.0f;
        }

        void setStartCustomRowActivity(boolean z);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class EMPTY implements ExpandedFraction {
            public static final EMPTY INSTANCE = new EMPTY();

            @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFraction
            public /* bridge */ /* synthetic */ float getBlurFraction() {
                return super.getBlurFraction();
            }

            @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFraction
            public /* bridge */ /* synthetic */ float getElementFraction() {
                return super.getElementFraction();
            }

            @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFraction
            public /* bridge */ /* synthetic */ float getRawFraction() {
                return super.getRawFraction();
            }

            @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFraction
            public void setStartCustomRowActivity(boolean z) {
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void addCallback(ExpandedFractionChangeListener expandedFractionChangeListener) {
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void removeCallback(ExpandedFractionChangeListener expandedFractionChangeListener) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface TranslationYValue extends CallbackController {
        default float getTranslationYValue() {
            return 0.0f;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class EMPTY implements TranslationYValue {
            public static final EMPTY INSTANCE = new EMPTY();

            @Override // com.android.systemui.panelanimation.PanelAnimationEx.TranslationYValue
            public /* bridge */ /* synthetic */ float getTranslationYValue() {
                return super.getTranslationYValue();
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void addCallback(PanelTranslationYChangeListener panelTranslationYChangeListener) {
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void removeCallback(PanelTranslationYChangeListener panelTranslationYChangeListener) {
            }
        }
    }
}
