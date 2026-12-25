package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface ShadeViewController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final float getFalsingThresholdFactor(WakefulnessModel wakefulnessModel) {
            return wakefulnessModel.isAwakeFromTapOrGesture() ? 1.5f : 1.0f;
        }
    }

    static float getFalsingThresholdFactor(WakefulnessModel wakefulnessModel) {
        return Companion.getFalsingThresholdFactor(wakefulnessModel);
    }

    @Deprecated
    static /* synthetic */ void getShadeFoldAnimator$annotations() {
    }

    default void collapse(boolean z, float f, String str) {
    }

    ShadeFoldAnimator getShadeFoldAnimator();

    ShadeHeadsUpTracker getShadeHeadsUpTracker();

    boolean handleExternalInterceptTouch(MotionEvent motionEvent);

    boolean handleExternalTouch(MotionEvent motionEvent);

    boolean isViewEnabled();

    @Deprecated
    void onStatusBarLongPress(MotionEvent motionEvent);

    void setAlpha(int i, boolean z);

    @Deprecated
    void setAlphaChangeAnimationEndAction(Runnable runnable);

    void setAmbientIndicationBottomPadding(int i);

    @Deprecated
    void setQsScrimEnabled(boolean z);

    void updateSystemUiStateFlags();

    void updateTouchableRegion();
}
