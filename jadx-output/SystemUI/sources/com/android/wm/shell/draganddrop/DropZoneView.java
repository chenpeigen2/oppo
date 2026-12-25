package com.android.wm.shell.draganddrop;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DropZoneView extends FrameLayout {
    private static final boolean DEBUG_LAYOUT = false;
    private static final float HIGHLIGHT_ALPHA = 1.0f;
    private static final FloatProperty<DropZoneView> INSETS = new FloatProperty<DropZoneView>("insets") { // from class: com.android.wm.shell.draganddrop.DropZoneView.1
        @Override // android.util.Property
        public Float get(DropZoneView dropZoneView) {
            return Float.valueOf(dropZoneView.getMarginPercent());
        }

        @Override // android.util.FloatProperty
        public void setValue(DropZoneView dropZoneView, float f) {
            dropZoneView.setMarginPercent(f);
        }
    };
    private static final int MARGIN_ANIMATION_ENTER_DURATION = 400;
    private static final int MARGIN_ANIMATION_EXIT_DURATION = 350;
    private static final float SPLASHSCREEN_ALPHA = 0.0f;
    private ObjectAnimator mBackgroundAnimator;
    private float mBottomInset;
    private ColorDrawable mColorDrawable;
    private final float[] mContainerMargin;
    private float mCornerRadius;
    private TextView mDebugIndex;
    private DropZoneViewExt mDropZoneViewExt;
    private int mHighlightColor;
    private int mIconSize;
    private boolean mIgnoreBottomMargin;
    private ObjectAnimator mMarginAnimator;
    private int mMarginColor;
    private float mMarginPercent;
    private MarginView mMarginView;
    private final Path mPath;
    private float mRightInset;
    private boolean mShowingHighlight;
    private boolean mShowingMargin;
    private boolean mShowingSplash;
    private int mSplashScreenColor;
    private ImageView mSplashScreenView;
    private int mTargetBackgroundColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class MarginView extends View {
        public MarginView(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            DropZoneView.this.mPath.reset();
            DropZoneView.this.mPath.addRoundRect(DropZoneView.this.mMarginPercent * DropZoneView.this.mContainerMargin[0], DropZoneView.this.mMarginPercent * DropZoneView.this.mContainerMargin[1], getWidth() - (DropZoneView.this.mMarginPercent * DropZoneView.this.mContainerMargin[2]), (getHeight() - (DropZoneView.this.mMarginPercent * DropZoneView.this.mContainerMargin[3])) - (DropZoneView.this.mIgnoreBottomMargin ? 0.0f : DropZoneView.this.mBottomInset), DropZoneView.this.mMarginPercent * DropZoneView.this.mCornerRadius, DropZoneView.this.mMarginPercent * DropZoneView.this.mCornerRadius, Path.Direction.CW);
            DropZoneView.this.mPath.setFillType(Path.FillType.INVERSE_EVEN_ODD);
            canvas.clipPath(DropZoneView.this.mPath);
            canvas.drawColor(DropZoneView.this.mMarginColor);
        }
    }

    public DropZoneView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mPath = new Path();
        this.mContainerMargin = new float[4];
        setContainerMargin(0.0f, 0.0f, 0.0f, 0.0f);
        this.mCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.mMarginColor = getResources().getColor(R.color.taskbar_background_dark);
        int color = getResources().getColor(android.R.color.system_accent1_500);
        this.mHighlightColor = Color.argb(1.0f, Color.red(color), Color.green(color), Color.blue(color));
        this.mHighlightColor = getResources().getColor(R.color.split_dop_zone_view_high_light_color);
        this.mSplashScreenColor = Color.argb(0.0f, 0.0f, 0.0f, 0.0f);
        ColorDrawable colorDrawable = new ColorDrawable();
        this.mColorDrawable = colorDrawable;
        setBackgroundDrawable(colorDrawable);
        this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.split_rounded_corner_size);
        DropZoneViewExt dropZoneViewExt = new DropZoneViewExt(context);
        this.mDropZoneViewExt = dropZoneViewExt;
        ViewGroup.LayoutParams iconLayoutParams = this.mDropZoneViewExt.getIconLayoutParams(dropZoneViewExt.getIconSizePad(context.getResources().getDimensionPixelSize(R.dimen.split_decor_icon_size)));
        ImageView imageView = new ImageView(context);
        this.mSplashScreenView = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.mSplashScreenView, iconLayoutParams);
        this.mSplashScreenView.setAlpha(0.0f);
        MarginView marginView = new MarginView(context);
        this.mMarginView = marginView;
        addView(marginView, new FrameLayout.LayoutParams(-1, -1));
    }

    private void animateBackground(int i, int i2) {
        if (i2 == this.mTargetBackgroundColor) {
            return;
        }
        ObjectAnimator objectAnimator = this.mBackgroundAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this.mColorDrawable, LauncherMessenger.KEY_COLOR, i, i2);
        this.mBackgroundAnimator = objectAnimatorOfArgb;
        if (!this.mShowingSplash && !this.mShowingHighlight) {
            objectAnimatorOfArgb.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        }
        this.mBackgroundAnimator.start();
        this.mTargetBackgroundColor = i2;
    }

    private void animateMarginToState() {
        ObjectAnimator objectAnimator = this.mMarginAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, INSETS, this.mMarginPercent, this.mShowingMargin ? 1.0f : 0.0f);
        this.mMarginAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        this.mMarginAnimator.setDuration(this.mShowingMargin ? 400L : 350L);
        this.mMarginAnimator.start();
    }

    private void animateSplashScreenIcon() {
        setShowIcon(this.mShowingSplash, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getMarginPercent() {
        return this.mMarginPercent;
    }

    public void animateSwitch() {
        boolean z = this.mShowingHighlight;
        this.mShowingHighlight = !z;
        this.mShowingSplash = z;
        animateBackground(this.mColorDrawable.getColor(), !z ? this.mHighlightColor : this.mSplashScreenColor);
        animateSplashScreenIcon();
    }

    public Animator getAnimator() {
        ObjectAnimator objectAnimator = this.mMarginAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return this.mMarginAnimator;
        }
        ObjectAnimator objectAnimator2 = this.mBackgroundAnimator;
        if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
            return null;
        }
        return this.mBackgroundAnimator;
    }

    public DropZoneViewExt getDropZoneViewExt() {
        return this.mDropZoneViewExt;
    }

    public void onThemeChange() {
        this.mCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(getContext());
        this.mMarginColor = getResources().getColor(R.color.taskbar_background_dark);
        this.mHighlightColor = getResources().getColor(android.R.color.system_accent1_500);
        this.mCornerRadius = getResources().getDimensionPixelSize(R.dimen.split_rounded_corner_size);
        this.mHighlightColor = getResources().getColor(R.color.split_dop_zone_view_high_light_color);
        if (this.mMarginPercent > 0.0f) {
            this.mMarginView.invalidate();
        }
    }

    public void setAppInfo(int i, Drawable drawable) {
        Color colorValueOf = Color.valueOf(i);
        this.mSplashScreenColor = Color.argb(0.0f, colorValueOf.red(), colorValueOf.green(), colorValueOf.blue());
        this.mSplashScreenView.setImageDrawable(drawable);
    }

    public void setBottomInset(float f) {
        this.mBottomInset = f;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mSplashScreenView.getLayoutParams();
        layoutParams.bottomMargin = (int) f;
        this.mSplashScreenView.setLayoutParams(layoutParams);
        if (this.mMarginPercent > 0.0f) {
            this.mMarginView.invalidate();
        }
    }

    public void setContainerMargin(float f, float f2, float f3, float f4) {
        float[] fArr = this.mContainerMargin;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        if (this.mMarginPercent > 0.0f) {
            this.mMarginView.invalidate();
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void setDebugIndex(int i) {
    }

    public void setForceIgnoreBottomMargin(boolean z) {
        this.mIgnoreBottomMargin = z;
        if (this.mMarginPercent > 0.0f) {
            this.mMarginView.invalidate();
        }
    }

    public void setMarginPercent(float f) {
        if (f != this.mMarginPercent) {
            this.mMarginPercent = f;
            this.mMarginView.invalidate();
        }
    }

    public void setRightInset(float f) {
        this.mRightInset = f;
        updateIconMargin();
    }

    public void setShowIcon(boolean z, boolean z2) {
        DropZoneViewExt dropZoneViewExt = this.mDropZoneViewExt;
        if (dropZoneViewExt != null) {
            dropZoneViewExt.setShowIcon(this.mSplashScreenView, z, z2);
        }
    }

    public void setShowingHighlight(boolean z) {
        this.mShowingHighlight = z;
        this.mShowingSplash = !z;
        animateBackground(0, z ? this.mHighlightColor : this.mSplashScreenColor);
    }

    public void setShowingMargin(boolean z) {
        if (this.mShowingMargin != z) {
            this.mShowingMargin = z;
            animateMarginToState();
        }
        if (this.mShowingMargin) {
            return;
        }
        this.mShowingHighlight = false;
        this.mShowingSplash = false;
        animateBackground(this.mColorDrawable.getColor(), 0);
        animateSplashScreenIcon();
    }

    public void updateIconMargin(float f) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mSplashScreenView.getLayoutParams();
        layoutParams.rightMargin = 0;
        DropZoneViewExt dropZoneViewExt = this.mDropZoneViewExt;
        int padBottomMargin = dropZoneViewExt != null ? dropZoneViewExt.getPadBottomMargin() : 0;
        float f2 = this.mBottomInset;
        layoutParams.bottomMargin = ((int) f2) + padBottomMargin;
        float[] fArr = this.mContainerMargin;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = f2 + padBottomMargin;
        float f8 = this.mRightInset;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getLayoutParams();
        int i = layoutParams2.height;
        int i2 = layoutParams2.width;
        if (i > 0) {
            int i3 = this.mIconSize;
            layoutParams.bottomMargin = (int) ((((int) (((((((i - f4) - f6) - f7) - i3) / 2.0f) + f6) + f7)) - ((i - i3) / 2)) * f);
        } else if (i2 > 0) {
            int i4 = this.mIconSize;
            layoutParams.rightMargin = (int) ((((int) ChangeSize$$ExternalSyntheticOutline0.m((i2 - f3) - f8, i4, 2.0f, f8)) - ((i2 - i4) / 2)) * f);
        }
    }

    public void setShowIcon(boolean z) {
        setShowIcon(z, false);
    }

    public void updateIconMargin() {
        updateIconMargin(1.0f);
    }

    public DropZoneView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DropZoneView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropZoneView(Context context) {
        this(context, null);
    }
}
