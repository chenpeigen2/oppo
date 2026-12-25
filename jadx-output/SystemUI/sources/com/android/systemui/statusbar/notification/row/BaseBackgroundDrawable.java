package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.CamColor;
import androidx.core.content.res.CamUtils;
import androidx.core.content.res.ViewingConditions;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BaseBackgroundDrawable extends Drawable implements AnimatableActionBackground {
    private final Path buttonShape;
    private final Context context;
    public final float cornerRadius;
    public final float emphasizedOutlineStrokeWidth;
    private ValueAnimator fadeAnimator;
    private ValueAnimator gradientAnimator;
    private final RenderNode innerGlow;
    public int innerGlowAlpha;
    public final float insetVertical;
    private Function0 onAnimationCancelled;
    private Function0 onAnimationEnded;
    private Function0 onAnimationStarted;
    public final int outlineEndColor;
    private final Paint outlineGradientPaint;
    public final int outlineMiddleColor;
    public final int outlineStartColor;
    public final float outlineStrokeWidth;
    public float rotationAngle;
    public final float rotationStart;

    public BaseBackgroundDrawable(Context context) {
        this.context = context;
        this.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_corner_radius);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_outline_stroke_width) * 2.0f;
        this.outlineStrokeWidth = dimensionPixelSize;
        this.emphasizedOutlineStrokeWidth = 2.0f * context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_outline_stroke_width_emphasized);
        this.insetVertical = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_inset_vertical);
        RenderNode renderNode = new RenderNode("innerGlow");
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize((context.getResources().getConfiguration().uiMode & 48) == 32 ? R.dimen.animated_action_button_glow_radius_emphasized : R.dimen.animated_action_button_glow_radius);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(dimensionPixelSize2, dimensionPixelSize2, Shader.TileMode.MIRROR));
        this.innerGlow = renderNode;
        this.buttonShape = new Path();
        int color = context.getColor(R.color.animated_action_button_stroke_color);
        final int i = 1;
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        this.outlineGradientPaint = paint;
        this.outlineStartColor = boostChroma(context.getColor(android.R.color.search_widget_corpus_item_background));
        this.outlineMiddleColor = boostChroma(context.getColor(android.R.color.quaternary_device_default_settings));
        this.outlineEndColor = boostChroma(context.getColor(android.R.color.profile_badge_2));
        this.rotationStart = 35.0f;
        this.rotationAngle = 35.0f;
        this.innerGlowAlpha = 255;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(5000L);
        valueAnimatorOfFloat.setStartDelay(1000L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        final int i2 = 0;
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.systemui.statusbar.notification.row.BaseBackgroundDrawable$1$1
            public final /* synthetic */ BaseBackgroundDrawable this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                switch (i2) {
                    case 0:
                        Function0 function0 = this.this$0.onAnimationCancelled;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        BaseBackgroundDrawable.access$clearCallbacks(this.this$0);
                        break;
                    default:
                        super.onAnimationCancel(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 0:
                        Function0 function0 = this.this$0.onAnimationEnded;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        BaseBackgroundDrawable.access$clearCallbacks(this.this$0);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 1:
                        Function0 function0 = this.this$0.onAnimationStarted;
                        if (function0 != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        BaseBackgroundDrawable$1$2 baseBackgroundDrawable$1$2 = new BaseBackgroundDrawable$1$2(0);
        baseBackgroundDrawable$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(baseBackgroundDrawable$1$2);
        this.gradientAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setStartDelay(5000L);
        BaseBackgroundDrawable$1$2 baseBackgroundDrawable$1$22 = new BaseBackgroundDrawable$1$2(1);
        baseBackgroundDrawable$1$22.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(baseBackgroundDrawable$1$22);
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.systemui.statusbar.notification.row.BaseBackgroundDrawable$1$1
            public final /* synthetic */ BaseBackgroundDrawable this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                switch (i) {
                    case 0:
                        Function0 function0 = this.this$0.onAnimationCancelled;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        BaseBackgroundDrawable.access$clearCallbacks(this.this$0);
                        break;
                    default:
                        super.onAnimationCancel(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i) {
                    case 0:
                        Function0 function0 = this.this$0.onAnimationEnded;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        BaseBackgroundDrawable.access$clearCallbacks(this.this$0);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i) {
                    case 1:
                        Function0 function0 = this.this$0.onAnimationStarted;
                        if (function0 != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        this.fadeAnimator = valueAnimatorOfFloat2;
    }

    public static final void access$clearCallbacks(BaseBackgroundDrawable baseBackgroundDrawable) {
        baseBackgroundDrawable.onAnimationStarted = null;
        baseBackgroundDrawable.onAnimationEnded = null;
        baseBackgroundDrawable.onAnimationCancelled = null;
    }

    public static int boostChroma(int i) {
        ThreadLocal threadLocal = ColorUtils.TEMP_ARRAY;
        float[] fArr = {0.0f, 0.0f, fLStarFromInt};
        CamColor.fromColorInViewingConditions(i, ViewingConditions.DEFAULT, null, fArr);
        float fLStarFromInt = CamUtils.lStarFromInt(i);
        return fArr[1] < 5.0f ? i : CamColor.toColor(fArr[0], 70.0f, fLStarFromInt);
    }

    @Override // com.android.systemui.statusbar.notification.row.AnimatableActionBackground
    public void animate(Function0 function0, Function0 function02, Function0 function03) {
        this.onAnimationStarted = function0;
        this.onAnimationEnded = function02;
        this.onAnimationCancelled = function03;
        this.gradientAnimator.start();
        ValueAnimator valueAnimator = this.fadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        rectF.inset(0.0f, this.insetVertical);
        this.innerGlow.setPosition(0, 0, getBounds().width(), getBounds().height());
        try {
            drawAnimatedOutline(this.innerGlow.beginRecording(getBounds().width(), getBounds().height()), rectF, this.innerGlowAlpha, (this.context.getResources().getConfiguration().uiMode & 48) == 32 ? this.emphasizedOutlineStrokeWidth : this.outlineStrokeWidth);
            this.innerGlow.endRecording();
            Path path = this.buttonShape;
            int iSave = canvas.save();
            canvas.clipPath(path);
            try {
                drawAnimatedOutline(canvas, rectF, 255, this.outlineStrokeWidth);
                if (canvas.isHardwareAccelerated()) {
                    canvas.drawRenderNode(this.innerGlow);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (Throwable th) {
            this.innerGlow.endRecording();
            throw th;
        }
    }

    public final void drawAnimatedOutline(Canvas canvas, RectF rectF, int i, float f) {
        this.buttonShape.reset();
        Path path = this.buttonShape;
        float f2 = this.cornerRadius;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        LinearGradient linearGradient = new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{this.outlineStartColor, this.outlineMiddleColor, this.outlineEndColor}, new float[]{0.2f, 0.5f, 0.8f}, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setRotate(this.rotationAngle, rectF.centerX(), rectF.centerY());
        linearGradient.setLocalMatrix(matrix);
        this.outlineGradientPaint.setShader(linearGradient);
        this.outlineGradientPaint.setAlpha(i);
        this.outlineGradientPaint.setStrokeWidth(f);
        canvas.drawPath(this.buttonShape, this.outlineGradientPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.outlineGradientPaint.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.outlineGradientPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
