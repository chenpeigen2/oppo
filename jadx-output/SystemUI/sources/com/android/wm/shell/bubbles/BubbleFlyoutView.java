package com.android.wm.shell.bubbles;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.shared.TriangleShape;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleFlyoutView extends FrameLayout {
    private static final float DOT_SCALE = 1.0f;
    private static final long FLYOUT_FADE_IN_DURATION = 250;
    private static final long FLYOUT_FADE_OUT_DURATION = 150;
    private static final float FLYOUT_FADE_Y = 40.0f;
    private static final boolean SHOW_POINTER = false;
    private static final float SIZE_PERCENTAGE = 0.222f;
    private final ArgbEvaluator mArgbEvaluator;
    private boolean mArrowPointingLeft;
    private final Paint mBgPaint;
    private final RectF mBgRect;
    private float mBgTranslationX;
    private float mBgTranslationY;
    private final int mBubbleElevation;
    private int mBubbleSize;
    private final float mCornerRadius;
    private float[] mDotCenter;
    private int mDotColor;
    private int mFloatingBackgroundColor;
    private final int mFlyoutElevation;
    private int mFlyoutMaxWidth;
    private final int mFlyoutPadding;
    private final int mFlyoutSpaceFromBubble;
    private final ViewGroup mFlyoutTextContainer;
    private float mFlyoutToDotHeightDelta;
    private float mFlyoutToDotWidthDelta;
    private float mFlyoutY;
    private int mFullRadius;
    private final ShapeDrawable mLeftTriangleShape;
    private final TextView mMessageText;
    private float mNewDotRadius;
    private float mNewDotSize;
    private int mNightModeFlags;
    private Runnable mOnHide;
    private float mOriginalDotSize;
    private Path mPath;
    private float mPercentStillFlyout;
    private float mPercentTransitionedToDot;
    private final int mPointerSize;
    private BubblePositioner mPositioner;
    private float mRestingTranslationX;
    private final ShapeDrawable mRightTriangleShape;
    private final ImageView mSenderAvatar;
    private final TextView mSenderText;
    private float mTranslationXWhenDot;
    private float mTranslationYWhenDot;
    private final Outline mTriangleOutline;

    public BubbleFlyoutView(Context context, BubblePositioner bubblePositioner) throws Resources.NotFoundException {
        super(context);
        this.mBgPaint = new Paint(3);
        this.mArgbEvaluator = new ArgbEvaluator();
        this.mArrowPointingLeft = true;
        this.mTriangleOutline = new Outline();
        this.mBgRect = new RectF();
        this.mFlyoutY = 0.0f;
        this.mPercentTransitionedToDot = 1.0f;
        this.mPercentStillFlyout = 0.0f;
        this.mFlyoutToDotWidthDelta = 0.0f;
        this.mFlyoutToDotHeightDelta = 0.0f;
        this.mTranslationXWhenDot = 0.0f;
        this.mTranslationYWhenDot = 0.0f;
        this.mRestingTranslationX = 0.0f;
        this.mPositioner = bubblePositioner;
        LayoutInflater.from(context).inflate(R.layout.bubble_flyout, (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.bubble_flyout_text_container);
        this.mFlyoutTextContainer = viewGroup;
        TextView textView = (TextView) findViewById(R.id.bubble_flyout_name);
        this.mSenderText = textView;
        TypefaceUtils.setTypeface(textView, TypefaceUtils.FontFamily.GSF_LABEL_LARGE);
        this.mSenderAvatar = (ImageView) findViewById(R.id.bubble_flyout_avatar);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.bubble_flyout_text);
        this.mMessageText = textView2;
        TypefaceUtils.setTypeface(textView2, TypefaceUtils.FontFamily.GSF_BODY_MEDIUM);
        Resources resources = getResources();
        this.mFlyoutPadding = resources.getDimensionPixelSize(R.dimen.bubble_flyout_padding_x);
        this.mFlyoutSpaceFromBubble = resources.getDimensionPixelSize(R.dimen.bubble_flyout_space_from_bubble);
        this.mPointerSize = 0;
        this.mBubbleElevation = resources.getDimensionPixelSize(R.dimen.bubble_elevation);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bubble_flyout_elevation);
        this.mFlyoutElevation = dimensionPixelSize;
        TypedArray typedArrayObtainStyledAttributes = ((FrameLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.dialogCornerRadius});
        this.mCornerRadius = resources.getDimensionPixelSize(R.dimen.bubble_flyout_expand_radius);
        typedArrayObtainStyledAttributes.recycle();
        setPadding(0, 0, 0, 0);
        setWillNotDraw(false);
        setClipChildren(true);
        setTranslationZ(dimensionPixelSize);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BubbleFlyoutView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                BubbleFlyoutView.this.getOutlineCustom(outline);
            }
        });
        setLayoutDirection(3);
        ShapeDrawable shapeDrawable = new ShapeDrawable(TriangleShape.createHorizontal(0, 0, true));
        this.mLeftTriangleShape = shapeDrawable;
        shapeDrawable.setBounds(0, 0, 0, 0);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(TriangleShape.createHorizontal(0, 0, false));
        this.mRightTriangleShape = shapeDrawable2;
        shapeDrawable2.setBounds(0, 0, 0, 0);
        this.mFullRadius = getResources().getDimensionPixelOffset(R.dimen.bubble_flyout_expand_radius);
        this.mFlyoutMaxWidth = getResources().getDimensionPixelOffset(R.dimen.bubble_flyout_width);
        this.mPath = new Path();
        applyConfigurationColors();
    }

    private void applyConfigurationColors() {
        this.mFloatingBackgroundColor = ((FrameLayout) this).mContext.getColor(android.R.color.ripple_material_light);
        this.mSenderText.setTextColor(((FrameLayout) this).mContext.getColor(android.R.color.primary_text_holo_light));
        this.mMessageText.setTextColor(((FrameLayout) this).mContext.getColor(android.R.color.primary_text_holo_light));
        this.mBgPaint.setColor(this.mFloatingBackgroundColor);
        this.mLeftTriangleShape.getPaint().setColor(this.mFloatingBackgroundColor);
        this.mRightTriangleShape.getPaint().setColor(this.mFloatingBackgroundColor);
    }

    private float clampPercentage(float f) {
        return Math.min(1.0f, Math.max(0.0f, f));
    }

    private void fade(boolean z, PointF pointF, boolean z2, Runnable runnable) {
        this.mFlyoutY = (pointF.y + this.mBubbleSize) - this.mFlyoutTextContainer.getHeight();
        setAlpha(z ? 0.0f : 1.0f);
        float f = this.mFlyoutY;
        if (z) {
            f += 40.0f;
        }
        setTranslationY(f);
        updateFlyoutX(pointF.x);
        setTranslationX(this.mRestingTranslationX);
        updateDot(pointF, z2);
        animate().alpha(z ? 1.0f : 0.0f).setDuration(z ? 250L : 150L).setInterpolator(z ? Interpolators.ALPHA_IN : Interpolators.ALPHA_OUT);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        float f2 = this.mFlyoutY;
        if (!z) {
            f2 -= 40.0f;
        }
        viewPropertyAnimatorAnimate.translationY(f2).setDuration(z ? 250L : 150L).setInterpolator(z ? Interpolators.ALPHA_IN : Interpolators.ALPHA_OUT).withEndAction(runnable);
    }

    private float getInterpolatedRadius() {
        float f = this.mNewDotRadius;
        float f2 = this.mPercentTransitionedToDot;
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f2, this.mCornerRadius, f * f2);
    }

    private void getOutline(Outline outline) {
        this.mTriangleOutline.isEmpty();
        Path path = new Path();
        float interpolatedRadius = getInterpolatedRadius();
        path.addRoundRect(this.mBgRect, interpolatedRadius, interpolatedRadius, Path.Direction.CW);
        outline.setPath(path);
        Matrix matrix = new Matrix();
        matrix.postTranslate(getLeft() + this.mBgTranslationX, getTop() + this.mBgTranslationY);
        float f = this.mPercentTransitionedToDot;
        if (f > 0.98f) {
            float f2 = (f - 0.98f) / 0.02f;
            float f3 = 1.0f - f2;
            float f4 = this.mNewDotRadius;
            matrix.postTranslate(f4 * f2, f4 * f2);
            matrix.preScale(f3, f3);
        }
        outline.mPath.transform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getOutlineCustom(Outline outline) {
        Path path = new Path();
        path.reset();
        boolean z = this.mArrowPointingLeft;
        RectF rectF = this.mBgRect;
        if (z) {
            int i = this.mFullRadius;
            path.addRoundRect(rectF, new float[]{i, i, i, i, i, i, 0.0f, 0.0f}, Path.Direction.CW);
        } else {
            int i2 = this.mFullRadius;
            path.addRoundRect(rectF, new float[]{i2, i2, i2, i2, 0.0f, 0.0f, i2, i2}, Path.Direction.CW);
        }
        outline.setPath(path);
        Matrix matrix = new Matrix();
        matrix.postTranslate(getLeft() + this.mBgTranslationX, getTop() + this.mBgTranslationY);
        float f = this.mPercentTransitionedToDot;
        if (f > 0.98f) {
            float f2 = (f - 0.98f) / 0.02f;
            float f3 = 1.0f - f2;
            float f4 = this.mNewDotRadius;
            matrix.postTranslate(f4 * f2, f4 * f2);
            matrix.preScale(f3, f3);
        }
        outline.mPath.transform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateUpdate$0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateUpdate$1(PointF pointF, boolean z) {
        fade(true, pointF, z, new BubbleFlyoutView$$ExternalSyntheticLambda0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateUpdate$2(Bubble.FlyoutMessage flyoutMessage, PointF pointF, boolean z) {
        updateFlyoutMessage(flyoutMessage);
        BubbleFlyoutView$$ExternalSyntheticLambda2 bubbleFlyoutView$$ExternalSyntheticLambda2 = new BubbleFlyoutView$$ExternalSyntheticLambda2();
        bubbleFlyoutView$$ExternalSyntheticLambda2.f$0 = this;
        bubbleFlyoutView$$ExternalSyntheticLambda2.f$1 = pointF;
        bubbleFlyoutView$$ExternalSyntheticLambda2.f$2 = z;
        VarHandle.storeStoreFence();
        post(bubbleFlyoutView$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupFlyoutStartingAsDot$3(PointF pointF, boolean z, Runnable runnable) {
        float height = (pointF.y + this.mBubbleSize) - this.mFlyoutTextContainer.getHeight();
        this.mFlyoutY = height;
        setTranslationY(height);
        updateFlyoutX(pointF.x);
        updateDot(pointF, z);
        if (runnable != null) {
            runnable.run();
        }
    }

    private void renderBackground(Canvas canvas) {
        float width = getWidth() - (this.mFlyoutToDotWidthDelta * this.mPercentTransitionedToDot);
        float height = getHeight() - (this.mFlyoutToDotHeightDelta * this.mPercentTransitionedToDot);
        getInterpolatedRadius();
        float f = this.mTranslationXWhenDot;
        float f2 = this.mPercentTransitionedToDot;
        this.mBgTranslationX = f * f2;
        this.mBgTranslationY = this.mTranslationYWhenDot * f2;
        RectF rectF = this.mBgRect;
        int i = this.mPointerSize;
        float f3 = this.mPercentStillFlyout;
        rectF.set(i * f3, 0.0f, width - (i * f3), height);
        this.mBgPaint.setColor(((Integer) this.mArgbEvaluator.evaluate(this.mPercentTransitionedToDot, Integer.valueOf(this.mFloatingBackgroundColor), Integer.valueOf(this.mDotColor))).intValue());
        canvas.save();
        canvas.translate(this.mBgTranslationX, this.mBgTranslationY);
        renderPointerTriangle(canvas, width, height);
        this.mPath.reset();
        boolean z = this.mArrowPointingLeft;
        Path path = this.mPath;
        if (z) {
            RectF rectF2 = this.mBgRect;
            int i2 = this.mFullRadius;
            path.addRoundRect(rectF2, new float[]{i2, i2, i2, i2, i2, i2, 0.0f, 0.0f}, Path.Direction.CW);
        } else {
            RectF rectF3 = this.mBgRect;
            int i3 = this.mFullRadius;
            path.addRoundRect(rectF3, new float[]{i3, i3, i3, i3, 0.0f, 0.0f, i3, i3}, Path.Direction.CW);
        }
        canvas.drawPath(this.mPath, this.mBgPaint);
        canvas.restore();
    }

    private void renderPointerTriangle(Canvas canvas, float f, float f2) {
    }

    private void updateFlyoutMessage(Bubble.FlyoutMessage flyoutMessage) {
        Drawable drawable = flyoutMessage.senderAvatar;
        if (drawable == null || !flyoutMessage.isGroupChat) {
            this.mSenderAvatar.setVisibility(8);
            this.mSenderAvatar.setTranslationX(0.0f);
            this.mMessageText.setTranslationX(0.0f);
            this.mSenderText.setTranslationX(0.0f);
        } else {
            this.mSenderAvatar.setVisibility(0);
            this.mSenderAvatar.setImageDrawable(drawable);
        }
        int maxFlyoutSize = ((int) this.mPositioner.getMaxFlyoutSize()) - (this.mFlyoutPadding * 2);
        boolean zIsEmpty = TextUtils.isEmpty(flyoutMessage.senderName);
        TextView textView = this.mSenderText;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setMaxWidth(maxFlyoutSize);
            this.mSenderText.setText(flyoutMessage.senderName);
            this.mSenderText.setVisibility(0);
        }
        this.mMessageText.setMaxWidth(maxFlyoutSize);
        this.mMessageText.setText(flyoutMessage.message);
    }

    public void animateUpdate(Bubble.FlyoutMessage flyoutMessage, PointF pointF, boolean z, float[] fArr, Runnable runnable) {
        this.mOnHide = runnable;
        this.mDotCenter = fArr;
        BubbleFlyoutView$$ExternalSyntheticLambda1 bubbleFlyoutView$$ExternalSyntheticLambda1 = new BubbleFlyoutView$$ExternalSyntheticLambda1(1);
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$0 = this;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$3 = flyoutMessage;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$1 = pointF;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        fade(false, pointF, z, bubbleFlyoutView$$ExternalSyntheticLambda1);
    }

    public boolean applyColorsAccordingToConfiguration(Configuration configuration) {
        int i = configuration.uiMode & 48;
        boolean z = i != this.mNightModeFlags;
        if (z) {
            this.mNightModeFlags = i;
            applyConfigurationColors();
        }
        return z;
    }

    public float getRestingTranslationX() {
        return this.mRestingTranslationX;
    }

    public void hideFlyout() {
        Runnable runnable = this.mOnHide;
        if (runnable != null) {
            runnable.run();
            this.mOnHide = null;
        }
        setVisibility(8);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (applyColorsAccordingToConfiguration(configuration)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        renderBackground(canvas);
        invalidateOutline();
        super.onDraw(canvas);
    }

    public void setCollapsePercent(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        this.mPercentTransitionedToDot = fMax;
        this.mPercentStillFlyout = 1.0f - fMax;
        float width = fMax * (this.mArrowPointingLeft ? -getWidth() : getWidth());
        float fClampPercentage = clampPercentage((this.mPercentStillFlyout - 0.75f) / 0.25f);
        this.mMessageText.setTranslationX(width);
        this.mMessageText.setAlpha(fClampPercentage);
        this.mSenderText.setTranslationX(width);
        this.mSenderText.setAlpha(fClampPercentage);
        this.mSenderAvatar.setTranslationX(width);
        this.mSenderAvatar.setAlpha(fClampPercentage);
        setTranslationZ(this.mFlyoutElevation - ((r3 - this.mBubbleElevation) * this.mPercentTransitionedToDot));
        invalidate();
    }

    public void setupFlyoutStartingAsDot(Bubble.FlyoutMessage flyoutMessage, PointF pointF, boolean z, int i, Runnable runnable, Runnable runnable2, float[] fArr, boolean z2) {
        int bubbleSize = this.mPositioner.getBubbleSize();
        this.mBubbleSize = bubbleSize;
        float f = bubbleSize * SIZE_PERCENTAGE;
        this.mOriginalDotSize = f;
        float f2 = (f * 1.0f) / 2.0f;
        this.mNewDotRadius = f2;
        this.mNewDotSize = f2 * 2.0f;
        updateFlyoutMessage(flyoutMessage);
        this.mArrowPointingLeft = z;
        this.mDotColor = i;
        this.mOnHide = runnable2;
        this.mDotCenter = fArr;
        setCollapsePercent(1.0f);
        BubbleFlyoutView$$ExternalSyntheticLambda1 bubbleFlyoutView$$ExternalSyntheticLambda1 = new BubbleFlyoutView$$ExternalSyntheticLambda1(0);
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$0 = this;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$1 = pointF;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$2 = z2;
        bubbleFlyoutView$$ExternalSyntheticLambda1.f$3 = runnable;
        VarHandle.storeStoreFence();
        post(bubbleFlyoutView$$ExternalSyntheticLambda1);
    }

    public void updateDot(PointF pointF, boolean z) {
        float f = z ? 0.0f : this.mNewDotSize;
        this.mFlyoutToDotWidthDelta = getWidth() - f;
        this.mFlyoutToDotHeightDelta = getHeight() - f;
        float f2 = z ? 0.0f : this.mOriginalDotSize / 2.0f;
        float f3 = pointF.x;
        float[] fArr = this.mDotCenter;
        float f4 = (f3 + fArr[0]) - f2;
        float f5 = (pointF.y + fArr[1]) - f2;
        float f6 = this.mRestingTranslationX - f4;
        float f7 = this.mFlyoutY - f5;
        this.mTranslationXWhenDot = -f6;
        this.mTranslationYWhenDot = -f7;
    }

    public void updateFlyoutX(float f) {
        this.mRestingTranslationX = this.mArrowPointingLeft ? f + this.mBubbleSize + this.mFlyoutSpaceFromBubble : (f - getWidth()) - this.mFlyoutSpaceFromBubble;
    }

    public void updateFontSize() {
        float dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(17105820);
        this.mMessageText.setTextSize(0, dimensionPixelSize);
        this.mSenderText.setTextSize(0, dimensionPixelSize);
    }
}
