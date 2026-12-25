package com.android.systemui.accessibility.floatingmenu;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.ArrayMap;
import android.util.IntProperty;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragToInteractView extends FrameLayout {
    private static final String SHOULD_SETUP = "The view isn't ready. Should be called after `setup`";
    private final IntProperty<GradientDrawable> GRADIENT_ALPHA;
    public final long INTERACT_SCRIM_FADE_MS;
    private Config config;
    private GradientDrawable gradientDrawable;
    private ArrayMap<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>> interactMap;
    public boolean isShowing;
    private final LinearLayout linearLayout;
    private final PhysicsAnimator.SpringConfig spring;
    private WindowManager wm;
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(DragToInteractView.class).getSimpleName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        public final int backgroundResId;
        public int bottomMarginResId;
        public final int floatingGradientColorResId;
        public final int floatingGradientHeightResId;
        public final int iconResId;
        public final int iconSizeResId;
        public final int targetSizeResId;

        public Config(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.targetSizeResId = i;
            this.iconSizeResId = i2;
            this.bottomMarginResId = i3;
            this.floatingGradientHeightResId = i4;
            this.floatingGradientColorResId = i5;
            this.backgroundResId = i6;
            this.iconResId = i7;
        }

        public final Config copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            return new Config(i, i2, i3, i4, i5, i6, i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.targetSizeResId == config.targetSizeResId && this.iconSizeResId == config.iconSizeResId && this.bottomMarginResId == config.bottomMarginResId && this.floatingGradientHeightResId == config.floatingGradientHeightResId && this.floatingGradientColorResId == config.floatingGradientColorResId && this.backgroundResId == config.backgroundResId && this.iconResId == config.iconResId;
        }

        public final int getBackgroundResId() {
            return this.backgroundResId;
        }

        public final int getBottomMarginResId() {
            return this.bottomMarginResId;
        }

        public final int getFloatingGradientColorResId() {
            return this.floatingGradientColorResId;
        }

        public final int getFloatingGradientHeightResId() {
            return this.floatingGradientHeightResId;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public final int getIconSizeResId() {
            return this.iconSizeResId;
        }

        public final int getTargetSizeResId() {
            return this.targetSizeResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.iconResId) + MonoSpline$$ExternalSyntheticOutline0.m(this.backgroundResId, MonoSpline$$ExternalSyntheticOutline0.m(this.floatingGradientColorResId, MonoSpline$$ExternalSyntheticOutline0.m(this.floatingGradientHeightResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bottomMarginResId, MonoSpline$$ExternalSyntheticOutline0.m(this.iconSizeResId, Integer.hashCode(this.targetSizeResId) * 31, 31), 31), 31), 31), 31);
        }

        public final void setBottomMarginResId(int i) {
            this.bottomMarginResId = i;
        }

        public String toString() {
            int i = this.bottomMarginResId;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Config(targetSizeResId=", this.targetSizeResId, this.iconSizeResId, ", iconSizeResId=", ", bottomMarginResId=");
            RectList$$ExternalSyntheticOutline0.m(i, this.floatingGradientHeightResId, ", floatingGradientHeightResId=", ", floatingGradientColorResId=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.floatingGradientColorResId, this.backgroundResId, ", backgroundResId=", ", iconResId=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.iconResId, ")", sbM);
        }
    }

    public DragToInteractView(Context context, WindowManager windowManager) {
        super(context);
        this.interactMap = new ArrayMap<>();
        this.linearLayout = new LinearLayout(context);
        this.spring = new PhysicsAnimator.SpringConfig(200.0f, 0.75f);
        this.INTERACT_SCRIM_FADE_MS = 200L;
        this.wm = windowManager;
        this.GRADIENT_ALPHA = new DragToInteractView$GRADIENT_ALPHA$1("alpha");
        setClipToPadding(false);
        setClipChildren(false);
        setVisibility(4);
        setup(new Config(R.dimen.dismiss_circle_size, R.dimen.dismiss_target_x_size, R.dimen.floating_dismiss_bottom_margin, R.dimen.floating_dismiss_gradient_height, android.R.color.system_neutral1_900, R.drawable.dismiss_circle_background, R.drawable.pip_ic_close_white));
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    public final Unit addCircle(int i) {
        Config config = this.config;
        if (config == null) {
            return null;
        }
        LinearLayout linearLayout = this.linearLayout;
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.getTargetSizeResId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 0.0f);
        layoutParams.gravity = 81;
        DismissCircleView dismissCircleView = new DismissCircleView(getContext());
        dismissCircleView.setId(i);
        dismissCircleView.setup(config.getBackgroundResId(), i == com.android.systemui.R.id.action_edit ? com.android.systemui.R.drawable.ic_screenshot_edit : R.drawable.pip_ic_close_white, config.getIconSizeResId());
        dismissCircleView.setLayoutParams(layoutParams);
        dismissCircleView.setTranslationY(getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId()));
        this.interactMap.put(Integer.valueOf(dismissCircleView.getId()), new Pair<>(dismissCircleView, PhysicsAnimator.Companion.getInstance(dismissCircleView)));
        linearLayout.addView(dismissCircleView);
        addSpace(linearLayout);
        return Unit.INSTANCE;
    }

    public final void addSpace(LinearLayout linearLayout) {
        Space space = new Space(getContext());
        space.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout.addView(space);
        linearLayout.setWeightSum(linearLayout.getWeightSum() + 1.0f);
    }

    public final Config getConfig() {
        return this.config;
    }

    public final ArrayMap<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>> getInteractMap() {
        return this.interactMap;
    }

    public final void hide() {
        if (this.isShowing) {
            GradientDrawable gradientDrawable = this.gradientDrawable;
            if (gradientDrawable == null) {
                Log.e(TAG, SHOULD_SETUP);
            }
            if (gradientDrawable == null) {
                return;
            }
            this.isShowing = false;
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 0);
            objectAnimatorOfInt.setDuration(this.INTERACT_SCRIM_FADE_MS);
            objectAnimatorOfInt.start();
            Iterator<Map.Entry<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>>> it = this.interactMap.entrySet().iterator();
            while (it.hasNext()) {
                PhysicsAnimator<DismissCircleView> physicsAnimatorSpring = it.next().getValue().getSecond().spring(DynamicAnimation.TRANSLATION_Y, getHeight(), this.spring);
                DragToInteractView$$ExternalSyntheticLambda0 dragToInteractView$$ExternalSyntheticLambda0 = new DragToInteractView$$ExternalSyntheticLambda0();
                dragToInteractView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimatorSpring.withEndActions(dragToInteractView$$ExternalSyntheticLambda0).start();
            }
        }
    }

    public final void setConfig(Config config) {
        this.config = config;
    }

    public final void setInteractMap(ArrayMap<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>> arrayMap) {
        this.interactMap = arrayMap;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void setup(Config config) {
        this.config = config;
        setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId()), 80));
        updatePadding();
        int color = getContext().getColor(config.getFloatingGradientColorResId());
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb(178, Color.red(color), Color.green(color), Color.blue(color)), 0});
        gradientDrawable.setDither(true);
        gradientDrawable.setAlpha(0);
        this.gradientDrawable = gradientDrawable;
        setBackground(gradientDrawable);
        this.linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.linearLayout.setWeightSum(0.0f);
        addView(this.linearLayout);
        addSpace(this.linearLayout);
    }

    public final void show() {
        if (this.isShowing) {
            return;
        }
        GradientDrawable gradientDrawable = this.gradientDrawable;
        if (gradientDrawable == null) {
            Log.e(TAG, SHOULD_SETUP);
        }
        if (gradientDrawable == null) {
            return;
        }
        this.isShowing = true;
        setVisibility(0);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 255);
        objectAnimatorOfInt.setDuration(this.INTERACT_SCRIM_FADE_MS);
        objectAnimatorOfInt.start();
        Iterator<Map.Entry<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>>> it = this.interactMap.entrySet().iterator();
        while (it.hasNext()) {
            PhysicsAnimator<DismissCircleView> second = it.next().getValue().getSecond();
            second.cancel();
            second.spring(DynamicAnimation.TRANSLATION_Y, 0.0f, this.spring).start();
        }
    }

    public final void updatePadding() {
        Config config = this.config;
        if (config == null) {
            Log.e(TAG, SHOULD_SETUP);
        }
        if (config == null) {
            return;
        }
        setPadding(0, 0, 0, getResources().getDimensionPixelSize(config.getBottomMarginResId()) + this.wm.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom);
    }

    public final void updateResources() {
        Config config = this.config;
        if (config == null) {
            Log.e(TAG, SHOULD_SETUP);
        }
        if (config == null) {
            return;
        }
        updatePadding();
        getLayoutParams().height = getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId());
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.getTargetSizeResId());
        Iterator<Map.Entry<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>>> it = this.interactMap.entrySet().iterator();
        while (it.hasNext()) {
            DismissCircleView first = it.next().getValue().getFirst();
            first.getLayoutParams().width = dimensionPixelSize;
            first.getLayoutParams().height = dimensionPixelSize;
            first.requestLayout();
        }
    }
}
