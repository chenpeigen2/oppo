package com.google.android.setupdesign.view;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.google.android.setupdesign.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientCircularProgressIndicator extends View {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String STATE_INDICATOR_COLORS = "indicatorColors";

    @Deprecated
    public static final String STATE_IS_INDETERMINATE = "isIndeterminate";

    @Deprecated
    public static final String STATE_PROGRESS = "progress";

    @Deprecated
    public static final String STATE_SUPER_STATE = "superState";

    @Deprecated
    public static final String STATE_TRACK_COLOR = "trackColor";

    @Deprecated
    public static final String STATE_TRACK_THICKNESS_DP = "trackThicknessDp";
    private Shader activeShader;
    private final Paint backgroundTrackPaint;
    public float centerX;
    public float centerY;
    private final RectF drawRect;
    private ValueAnimator gradientAnimator;
    public float gradientRotation;
    private ValueAnimator indeterminateAnimator;
    public float indeterminateOffset;
    public float indeterminateSweep;
    private int[] indicatorColors;
    public boolean isIndeterminate;
    public boolean isMultiColor;
    private final Matrix matrix;
    public float progress;
    private final Paint progressPaint;
    public float radius;
    public int trackColor;
    public float trackThicknessDp;
    public float trackThicknessPx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public GradientCircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.backgroundTrackPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.progressPaint = paint2;
        this.drawRect = new RectF();
        this.matrix = new Matrix();
        this.trackThicknessDp = 4.0f;
        this.isIndeterminate = true;
        this.indicatorColors = new int[0];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudGradientCircularProgressIndicator, i, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (dimension != -1.0f) {
            setTrackThicknessDp(dimension / context.getResources().getDisplayMetrics().density);
        }
        setTrackColor(typedArrayObtainStyledAttributes.getColor(1, this.trackColor));
        setIndeterminate(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, new int[]{R.attr.colorPrimary}, 0, 0);
        setIndicatorColors(new int[]{typedArrayObtainStyledAttributes2.getColor(0, 0)});
        typedArrayObtainStyledAttributes2.recycle();
        syncThickness();
        paint.setColor(this.trackColor);
    }

    public final int[] getIndicatorColors() {
        return this.indicatorColors;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getTrackColor() {
        return this.trackColor;
    }

    public final float getTrackThicknessDp() {
        return this.trackThicknessDp;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.gradientAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            valueAnimatorOfFloat.setDuration(2500L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            GradientCircularProgressIndicator$$ExternalSyntheticLambda0 gradientCircularProgressIndicator$$ExternalSyntheticLambda0 = new GradientCircularProgressIndicator$$ExternalSyntheticLambda0(1);
            gradientCircularProgressIndicator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(gradientCircularProgressIndicator$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.start();
            this.gradientAnimator = valueAnimatorOfFloat;
        }
        if (this.isIndeterminate) {
            startIndeterminateAnimation();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.gradientAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.gradientAnimator = null;
        ValueAnimator valueAnimator2 = this.indeterminateAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.indeterminateAnimator = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        canvas.drawCircle(this.centerX, this.centerY, this.radius, this.backgroundTrackPaint);
        if (this.isMultiColor) {
            this.matrix.setRotate(this.gradientRotation, this.centerX, this.centerY);
            Shader shader = this.activeShader;
            if (shader != null) {
                shader.setLocalMatrix(this.matrix);
            }
        } else {
            Shader shader2 = this.activeShader;
            if (shader2 != null) {
                shader2.setLocalMatrix(null);
            }
        }
        boolean z = this.isIndeterminate;
        RectF rectF = this.drawRect;
        if (z) {
            canvas.drawArc(rectF, this.indeterminateOffset - 90.0f, this.indeterminateSweep, false, this.progressPaint);
        } else {
            canvas.drawArc(rectF, -90.0f, (this.progress / 100.0f) * 360.0f, false, this.progressPaint);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            setProgress(bundle.getFloat(STATE_PROGRESS));
            setIndeterminate(bundle.getBoolean(STATE_IS_INDETERMINATE));
            int[] intArray = bundle.getIntArray(STATE_INDICATOR_COLORS);
            if (intArray == null) {
                intArray = this.indicatorColors;
            }
            setIndicatorColors(intArray);
            setTrackColor(bundle.getInt(STATE_TRACK_COLOR));
            setTrackThicknessDp(bundle.getFloat(STATE_TRACK_THICKNESS_DP, 4.0f));
            this.backgroundTrackPaint.setColor(this.trackColor);
            syncThickness();
            parcelable = (Parcelable) bundle.getParcelable("superState", Parcelable.class);
        }
        super.onRestoreInstanceState(parcelable);
        updateShaderConfiguration();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putFloat(STATE_PROGRESS, this.progress);
        bundle.putBoolean(STATE_IS_INDETERMINATE, this.isIndeterminate);
        bundle.putIntArray(STATE_INDICATOR_COLORS, this.indicatorColors);
        bundle.putInt(STATE_TRACK_COLOR, this.trackColor);
        bundle.putFloat(STATE_TRACK_THICKNESS_DP, this.trackThicknessDp);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.centerX = i / 2.0f;
        this.centerY = i2 / 2.0f;
        float fMin = (Math.min((i - getPaddingLeft()) - getPaddingRight(), (i2 - getPaddingTop()) - getPaddingBottom()) - this.trackThicknessPx) / 2.0f;
        this.radius = fMin;
        RectF rectF = this.drawRect;
        float f = this.centerX;
        float f2 = this.centerY;
        rectF.set(f - fMin, f2 - fMin, f + fMin, f2 + fMin);
        updateShaderConfiguration();
    }

    public final void setIndeterminate(boolean z) {
        if (this.isIndeterminate != z) {
            this.isIndeterminate = z;
            if (z && isAttachedToWindow() && getVisibility() == 0) {
                startIndeterminateAnimation();
            } else {
                ValueAnimator valueAnimator = this.indeterminateAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.indeterminateAnimator = null;
            }
            invalidate();
        }
    }

    public final void setIndicatorColors(int[] iArr) {
        boolean z = false;
        if (iArr.length == 1) {
            iArr = new int[]{iArr[0], iArr[0]};
        }
        this.indicatorColors = iArr;
        if (iArr.length > 1) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] != this.indicatorColors[0]) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.isMultiColor = z;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        updateShaderConfiguration();
        invalidate();
    }

    public final void setProgress(float f) {
        this.progress = RangesKt___RangesKt.coerceIn(f, 0.0f, 100.0f);
        if (this.isIndeterminate) {
            return;
        }
        invalidate();
    }

    public final void setTrackColor(int i) {
        this.trackColor = i;
        this.backgroundTrackPaint.setColor(i);
        invalidate();
    }

    public final void setTrackThicknessDp(float f) {
        this.trackThicknessDp = f;
        syncThickness();
    }

    public final void startIndeterminateAnimation() {
        ValueAnimator valueAnimator = this.indeterminateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        GradientCircularProgressIndicator$$ExternalSyntheticLambda0 gradientCircularProgressIndicator$$ExternalSyntheticLambda0 = new GradientCircularProgressIndicator$$ExternalSyntheticLambda0(0);
        gradientCircularProgressIndicator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(gradientCircularProgressIndicator$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.start();
        this.indeterminateAnimator = valueAnimatorOfFloat;
    }

    public final void syncThickness() {
        float f = this.trackThicknessDp * getContext().getResources().getDisplayMetrics().density;
        this.trackThicknessPx = f;
        this.backgroundTrackPaint.setStrokeWidth(f);
        this.progressPaint.setStrokeWidth(this.trackThicknessPx);
        invalidate();
    }

    public final void updateShaderConfiguration() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, this.centerY, getWidth(), this.centerY, this.indicatorColors, (float[]) null, Shader.TileMode.CLAMP);
        this.activeShader = linearGradient;
        this.progressPaint.setShader(linearGradient);
    }

    public GradientCircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ GradientCircularProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public GradientCircularProgressIndicator(Context context) {
        this(context, null, 6, 0);
    }
}
