package com.android.wm.shell.shared.bubbles;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.IntProperty;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DismissView extends FrameLayout {
    private static final String SHOULD_SETUP = "The view isn't ready. Should be called after `setup`";
    private final long DISMISS_SCRIM_FADE_MS;
    private final IntProperty<GradientDrawable> GRADIENT_ALPHA;
    private final PhysicsAnimator<DismissCircleView> animator;
    private DismissCircleView circle;
    private Config config;
    private GradientDrawable gradientDrawable;
    private boolean isShowing;
    private final PhysicsAnimator.SpringConfig spring;
    private WindowManager wm;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = Reflection.getOrCreateKotlinClass(DismissView.class).getSimpleName();

    public DismissView(Context context) {
        super(context);
        DismissCircleView dismissCircleView = new DismissCircleView(context);
        this.circle = dismissCircleView;
        this.animator = PhysicsAnimator.Companion.getInstance(dismissCircleView);
        this.spring = new PhysicsAnimator.SpringConfig(200.0f, 0.75f);
        this.DISMISS_SCRIM_FADE_MS = 200L;
        this.wm = (WindowManager) context.getSystemService("window");
        this.GRADIENT_ALPHA = new IntProperty<GradientDrawable>() { // from class: com.android.wm.shell.shared.bubbles.DismissView$GRADIENT_ALPHA$1
            @Override // android.util.Property
            public Integer get(GradientDrawable gradientDrawable) {
                return Integer.valueOf(gradientDrawable.getAlpha());
            }

            @Override // android.util.IntProperty
            public void setValue(GradientDrawable gradientDrawable, int i) {
                gradientDrawable.setAlpha(i);
            }
        };
        setClipToPadding(false);
        setClipChildren(false);
        setVisibility(4);
        addView(this.circle);
    }

    private final <T> T checkExists(T t) {
        if (t == null) {
            Log.e(TAG, SHOULD_SETUP);
        }
        return t;
    }

    private final GradientDrawable createGradient(int i) {
        int color = getContext().getColor(i);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb(178, Color.red(color), Color.green(color), Color.blue(color)), 0});
        gradientDrawable.setDither(true);
        gradientDrawable.setAlpha(0);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hide$lambda$0(DismissView dismissView) {
        dismissView.setVisibility(4);
        dismissView.circle.setScaleX(1.0f);
        dismissView.circle.setScaleY(1.0f);
        return Unit.INSTANCE;
    }

    private final void updatePadding() throws Resources.NotFoundException {
        Config config = (Config) checkExists(this.config);
        if (config == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.getBottomMarginResId());
        if (config.getApplyMarginOverNavBarInset()) {
            setPadding(0, 0, 0, this.wm.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom + dimensionPixelSize);
        } else {
            setPadding(0, 0, 0, dimensionPixelSize);
        }
    }

    public final void cancelAnimators() {
        this.animator.cancel(DynamicAnimation.TRANSLATION_Y);
    }

    public final DismissCircleView getCircle() {
        return this.circle;
    }

    public final Config getConfig() {
        return this.config;
    }

    public final void hide() {
        GradientDrawable gradientDrawable;
        if (this.isShowing && (gradientDrawable = (GradientDrawable) checkExists(this.gradientDrawable)) != null) {
            this.isShowing = false;
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 0);
            objectAnimatorOfInt.setDuration(this.DISMISS_SCRIM_FADE_MS);
            objectAnimatorOfInt.start();
            PhysicsAnimator<DismissCircleView> physicsAnimatorSpring = this.animator.spring(DynamicAnimation.TRANSLATION_Y, getHeight(), this.spring);
            DismissView$$ExternalSyntheticLambda0 dismissView$$ExternalSyntheticLambda0 = new DismissView$$ExternalSyntheticLambda0();
            dismissView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimatorSpring.withEndActions(dismissView$$ExternalSyntheticLambda0).start();
        }
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public final void setCircle(DismissCircleView dismissCircleView) {
        this.circle = dismissCircleView;
    }

    public final void setConfig(Config config) {
        this.config = config;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void setup(Config config) throws Resources.NotFoundException {
        this.config = config;
        setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId()), 80));
        updatePadding();
        GradientDrawable gradientDrawableCreateGradient = createGradient(config.getFloatingGradientColorResId());
        this.gradientDrawable = gradientDrawableCreateGradient;
        setBackground(gradientDrawableCreateGradient);
        this.circle.setId(config.getDismissViewResId());
        this.circle.setup(config.getBackgroundResId(), config.getIconResId(), config.getIconSizeResId());
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.getTargetSizeResId());
        this.circle.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 81));
        this.circle.setTranslationY(getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId()));
    }

    public final boolean show() {
        GradientDrawable gradientDrawable;
        if (this.isShowing || (gradientDrawable = (GradientDrawable) checkExists(this.gradientDrawable)) == null) {
            return false;
        }
        this.isShowing = true;
        setVisibility(0);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 255);
        objectAnimatorOfInt.setDuration(this.DISMISS_SCRIM_FADE_MS);
        objectAnimatorOfInt.start();
        PhysicsAnimator<DismissCircleView> physicsAnimator = this.animator;
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Y;
        physicsAnimator.cancel(anonymousClass1);
        this.animator.spring(anonymousClass1, 0.0f, this.spring).start();
        return true;
    }

    public final void updateResources() {
        Config config = (Config) checkExists(this.config);
        if (config == null) {
            return;
        }
        updatePadding();
        getLayoutParams().height = getResources().getDimensionPixelSize(config.getFloatingGradientHeightResId());
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.getTargetSizeResId());
        this.circle.getLayoutParams().width = dimensionPixelSize;
        this.circle.getLayoutParams().height = dimensionPixelSize;
        this.circle.requestLayout();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        private final boolean applyMarginOverNavBarInset;
        private final int backgroundResId;
        private int bottomMarginResId;
        private final int bubbleDismissInTargetResId;
        private final int bubbleDismissNormalResId;
        private final int dismissCircleSmallResId;
        private final int dismissViewResId;
        private final int floatingGradientColorResId;
        private final int floatingGradientHeightResId;
        private final int iconResId;
        private final int iconSizeResId;
        private final int targetSizeResId;

        public /* synthetic */ Config(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, (i12 & 2048) != 0 ? true : z);
        }

        public static /* synthetic */ Config copy$default(Config config, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i = config.dismissViewResId;
            }
            if ((i12 & 2) != 0) {
                i2 = config.targetSizeResId;
            }
            if ((i12 & 4) != 0) {
                i3 = config.iconSizeResId;
            }
            if ((i12 & 8) != 0) {
                i4 = config.bottomMarginResId;
            }
            if ((i12 & 16) != 0) {
                i5 = config.floatingGradientHeightResId;
            }
            if ((i12 & 32) != 0) {
                i6 = config.floatingGradientColorResId;
            }
            if ((i12 & 64) != 0) {
                i7 = config.backgroundResId;
            }
            if ((i12 & 128) != 0) {
                i8 = config.iconResId;
            }
            if ((i12 & 256) != 0) {
                i9 = config.bubbleDismissNormalResId;
            }
            if ((i12 & 512) != 0) {
                i10 = config.bubbleDismissInTargetResId;
            }
            if ((i12 & 1024) != 0) {
                i11 = config.dismissCircleSmallResId;
            }
            if ((i12 & 2048) != 0) {
                z = config.applyMarginOverNavBarInset;
            }
            int i13 = i11;
            boolean z2 = z;
            int i14 = i9;
            int i15 = i10;
            int i16 = i7;
            int i17 = i8;
            int i18 = i5;
            int i19 = i6;
            return config.copy(i, i2, i3, i4, i18, i19, i16, i17, i14, i15, i13, z2);
        }

        public final int component1() {
            return this.dismissViewResId;
        }

        public final int component10() {
            return this.bubbleDismissInTargetResId;
        }

        public final int component11() {
            return this.dismissCircleSmallResId;
        }

        public final boolean component12() {
            return this.applyMarginOverNavBarInset;
        }

        public final int component2() {
            return this.targetSizeResId;
        }

        public final int component3() {
            return this.iconSizeResId;
        }

        public final int component4() {
            return this.bottomMarginResId;
        }

        public final int component5() {
            return this.floatingGradientHeightResId;
        }

        public final int component6() {
            return this.floatingGradientColorResId;
        }

        public final int component7() {
            return this.backgroundResId;
        }

        public final int component8() {
            return this.iconResId;
        }

        public final int component9() {
            return this.bubbleDismissNormalResId;
        }

        public final Config copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z) {
            return new Config(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.dismissViewResId == config.dismissViewResId && this.targetSizeResId == config.targetSizeResId && this.iconSizeResId == config.iconSizeResId && this.bottomMarginResId == config.bottomMarginResId && this.floatingGradientHeightResId == config.floatingGradientHeightResId && this.floatingGradientColorResId == config.floatingGradientColorResId && this.backgroundResId == config.backgroundResId && this.iconResId == config.iconResId && this.bubbleDismissNormalResId == config.bubbleDismissNormalResId && this.bubbleDismissInTargetResId == config.bubbleDismissInTargetResId && this.dismissCircleSmallResId == config.dismissCircleSmallResId && this.applyMarginOverNavBarInset == config.applyMarginOverNavBarInset;
        }

        public final boolean getApplyMarginOverNavBarInset() {
            return this.applyMarginOverNavBarInset;
        }

        public final int getBackgroundResId() {
            return this.backgroundResId;
        }

        public final int getBottomMarginResId() {
            return this.bottomMarginResId;
        }

        public final int getBubbleDismissInTargetResId() {
            return this.bubbleDismissInTargetResId;
        }

        public final int getBubbleDismissNormalResId() {
            return this.bubbleDismissNormalResId;
        }

        public final int getDismissCircleSmallResId() {
            return this.dismissCircleSmallResId;
        }

        public final int getDismissViewResId() {
            return this.dismissViewResId;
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

        public int hashCode() {
            return Boolean.hashCode(this.applyMarginOverNavBarInset) + MonoSpline$$ExternalSyntheticOutline0.m(this.dismissCircleSmallResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bubbleDismissInTargetResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bubbleDismissNormalResId, MonoSpline$$ExternalSyntheticOutline0.m(this.iconResId, MonoSpline$$ExternalSyntheticOutline0.m(this.backgroundResId, MonoSpline$$ExternalSyntheticOutline0.m(this.floatingGradientColorResId, MonoSpline$$ExternalSyntheticOutline0.m(this.floatingGradientHeightResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bottomMarginResId, MonoSpline$$ExternalSyntheticOutline0.m(this.iconSizeResId, MonoSpline$$ExternalSyntheticOutline0.m(this.targetSizeResId, Integer.hashCode(this.dismissViewResId) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final void setBottomMarginResId(int i) {
            this.bottomMarginResId = i;
        }

        public String toString() {
            int i = this.dismissViewResId;
            int i2 = this.targetSizeResId;
            int i3 = this.iconSizeResId;
            int i4 = this.bottomMarginResId;
            int i5 = this.floatingGradientHeightResId;
            int i6 = this.floatingGradientColorResId;
            int i7 = this.backgroundResId;
            int i8 = this.iconResId;
            int i9 = this.bubbleDismissNormalResId;
            int i10 = this.bubbleDismissInTargetResId;
            int i11 = this.dismissCircleSmallResId;
            boolean z = this.applyMarginOverNavBarInset;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Config(dismissViewResId=", i, i2, ", targetSizeResId=", ", iconSizeResId=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", bottomMarginResId=", ", floatingGradientHeightResId=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i5, i6, ", floatingGradientColorResId=", ", backgroundResId=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i7, i8, ", iconResId=", ", bubbleDismissNormalResId=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i9, i10, ", bubbleDismissInTargetResId=", ", dismissCircleSmallResId=", sbM);
            sbM.append(i11);
            sbM.append(", applyMarginOverNavBarInset=");
            sbM.append(z);
            sbM.append(")");
            return sbM.toString();
        }

        public Config(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z) {
            this.dismissViewResId = i;
            this.targetSizeResId = i2;
            this.iconSizeResId = i3;
            this.bottomMarginResId = i4;
            this.floatingGradientHeightResId = i5;
            this.floatingGradientColorResId = i6;
            this.backgroundResId = i7;
            this.iconResId = i8;
            this.bubbleDismissNormalResId = i9;
            this.bubbleDismissInTargetResId = i10;
            this.dismissCircleSmallResId = i11;
            this.applyMarginOverNavBarInset = z;
        }
    }
}
