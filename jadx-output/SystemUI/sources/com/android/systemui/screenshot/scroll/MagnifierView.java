package com.android.systemui.screenshot.scroll;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.res.R$styleable;
import com.android.systemui.screenshot.scroll.CropView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MagnifierView extends View implements CropView.CropInteractionListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int mBorderColor;
    public final float mBorderPx;
    public Path mCheckerboard;
    public final float mCheckerboardBoxSize;
    public final Paint mCheckerboardPaint;
    public CropView.CropBoundary mCropBoundary;
    public Drawable mDrawable;
    public final Paint mHandlePaint;
    public Path mInnerCircle;
    public float mLastCenter;
    public float mLastCropPosition;
    public Path mOuterCircle;
    public final Paint mShadePaint;
    public ViewPropertyAnimator mTranslationAnimator;
    public final AnonymousClass1 mTranslationAnimatorListener;

    /* JADX WARN: Type inference failed for: r5v3, types: [com.android.systemui.screenshot.scroll.MagnifierView$1] */
    public MagnifierView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCheckerboardBoxSize = 40.0f;
        this.mLastCenter = 0.5f;
        this.mTranslationAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.systemui.screenshot.scroll.MagnifierView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                MagnifierView.this.mTranslationAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                MagnifierView.this.mTranslationAnimator = null;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MagnifierView, 0, 0);
        Paint paint = new Paint();
        this.mShadePaint = paint;
        paint.setColor(ColorUtils.setAlphaComponent(typedArrayObtainStyledAttributes.getColor(5, 0), typedArrayObtainStyledAttributes.getInteger(4, 255)));
        Paint paint2 = new Paint();
        this.mHandlePaint = paint2;
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(2, -16777216));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 20));
        this.mBorderPx = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.mBorderColor = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint3 = new Paint();
        this.mCheckerboardPaint = paint3;
        paint3.setColor(-7829368);
    }

    private int getParentWidth() {
        return ((View) getParent()).getWidth();
    }

    public final void onCropDragComplete() {
        ViewPropertyAnimator viewPropertyAnimatorScaleY = animate().alpha(0.0f).translationX((getParentWidth() - getWidth()) / 2).scaleX(0.2f).scaleY(0.2f);
        MagnifierView$$ExternalSyntheticLambda0 magnifierView$$ExternalSyntheticLambda0 = new MagnifierView$$ExternalSyntheticLambda0();
        magnifierView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewPropertyAnimatorScaleY.withEndAction(magnifierView$$ExternalSyntheticLambda0).start();
    }

    public final void onCropDragMoved(float f, float f2, int i) {
        boolean z = f2 > ((float) (getParentWidth() / 2));
        float parentWidth = z ? 0.0f : getParentWidth() - getWidth();
        boolean z2 = Math.abs(f2 - ((float) (getParentWidth() / 2))) < ((float) getParentWidth()) / 10.0f;
        boolean z3 = getTranslationX() < ((float) ((getParentWidth() - getWidth()) / 2));
        if (!z2 && z3 != z && this.mTranslationAnimator == null) {
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = animate().translationX(parentWidth);
            this.mTranslationAnimator = viewPropertyAnimatorTranslationX;
            viewPropertyAnimatorTranslationX.setListener(this.mTranslationAnimatorListener);
            this.mTranslationAnimator.start();
        }
        this.mLastCropPosition = f;
        setTranslationY(i - (getHeight() / 2));
        invalidate();
    }

    public final void onCropDragStarted(CropView.CropBoundary cropBoundary, float f, int i, float f2, float f3) {
        this.mCropBoundary = cropBoundary;
        this.mLastCenter = f2;
        float parentWidth = f3 > ((float) (getParentWidth() / 2)) ? 0.0f : getParentWidth() - getWidth();
        this.mLastCropPosition = f;
        setTranslationY(i - (getHeight() / 2));
        setPivotX(getWidth() / 2);
        setPivotY(getHeight() / 2);
        setScaleX(0.2f);
        setScaleY(0.2f);
        setAlpha(0.0f);
        setTranslationX((getParentWidth() - getWidth()) / 2);
        setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = animate().alpha(1.0f).translationX(parentWidth).scaleX(1.0f).scaleY(1.0f);
        this.mTranslationAnimator = viewPropertyAnimatorScaleY;
        viewPropertyAnimatorScaleY.setListener(this.mTranslationAnimatorListener);
        this.mTranslationAnimator.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.clipPath(this.mOuterCircle);
        canvas.drawColor(this.mBorderColor);
        canvas.clipPath(this.mInnerCircle);
        canvas.drawPath(this.mCheckerboard, this.mCheckerboardPaint);
        if (this.mDrawable != null) {
            canvas.save();
            canvas.translate(((-this.mDrawable.getBounds().width()) * this.mLastCenter) + (getWidth() / 2), ((-this.mDrawable.getBounds().height()) * this.mLastCropPosition) + (getHeight() / 2));
            this.mDrawable.draw(canvas);
            canvas.restore();
        }
        Rect rect = new Rect(0, 0, getWidth(), getHeight() / 2);
        if (this.mCropBoundary == CropView.CropBoundary.BOTTOM) {
            rect.offset(0, getHeight() / 2);
        }
        canvas.drawRect(rect, this.mShadePaint);
        canvas.drawLine(0.0f, getHeight() / 2, getWidth(), getHeight() / 2, this.mHandlePaint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth() / 2;
        Path path = new Path();
        this.mOuterCircle = path;
        float f = width;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(f, f, f, direction);
        Path path2 = new Path();
        this.mInnerCircle = path2;
        path2.addCircle(f, f, f - this.mBorderPx, direction);
        Path path3 = new Path();
        int iCeil = (int) Math.ceil(getWidth() / this.mCheckerboardBoxSize);
        int iCeil2 = (int) Math.ceil(getHeight() / this.mCheckerboardBoxSize);
        for (int i5 = 0; i5 < iCeil2; i5++) {
            for (int i6 = i5 % 2 == 0 ? 0 : 1; i6 < iCeil; i6 += 2) {
                float f2 = this.mCheckerboardBoxSize;
                path3.addRect(i6 * f2, i5 * f2, (i6 + 1) * f2, (i5 + 1) * f2, Path.Direction.CW);
            }
        }
        this.mCheckerboard = path3;
    }

    public MagnifierView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
