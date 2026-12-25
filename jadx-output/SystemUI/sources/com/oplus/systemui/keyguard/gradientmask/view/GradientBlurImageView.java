package com.oplus.systemui.keyguard.gradientmask.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.R$styleable;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.drawable.MaskDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GradientBlurImageView extends AppCompatImageView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GradientBlurImageView";
    private COUISpringAnimation animation;
    private final Paint bitmapPaint;
    public int capsuleMaskHeight;
    public final int clockSizeState;
    private final GradientBlurImageView$delayTask$1 delayTask;
    public int immersedMaskHeight;
    public boolean isAvailable;
    private LinearGradient linearGradient;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public GradientBlurImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(2);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.bitmapPaint = paint;
        GradientBlurImageView$delayTask$1 gradientBlurImageView$delayTask$1 = new GradientBlurImageView$delayTask$1();
        gradientBlurImageView$delayTask$1.this$0 = this;
        gradientBlurImageView$delayTask$1.animaResponse = 0.3f;
        VarHandle.storeStoreFence();
        this.delayTask = gradientBlurImageView$delayTask$1;
        this.capsuleMaskHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_blur_capsule_mask_height);
        this.immersedMaskHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_blur_immersed_mask_height);
        this.clockSizeState = -1;
        this.isAvailable = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyguardMaskView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(0, -1);
        this.clockSizeState = i2;
        typedArrayObtainStyledAttributes.recycle();
        if (i2 == 2) {
            createMaskShader(this.immersedMaskHeight);
        } else {
            createMaskShader(this.capsuleMaskHeight);
        }
    }

    public static void hideBlurMask$default(GradientBlurImageView gradientBlurImageView, boolean z, float f, int i) {
        COUISpringForce spring;
        if ((i & 4) != 0) {
            f = 0.3f;
        }
        gradientBlurImageView.removeCallbacks(gradientBlurImageView.delayTask);
        if (gradientBlurImageView.isAvailable) {
            COUISpringAnimation cOUISpringAnimation = gradientBlurImageView.animation;
            if (cOUISpringAnimation == null || cOUISpringAnimation.mRunning || gradientBlurImageView.getAlpha() != 0.0f) {
                gradientBlurImageView.ensureAnimation$2();
                COUISpringAnimation cOUISpringAnimation2 = gradientBlurImageView.animation;
                if (!z) {
                    if (cOUISpringAnimation2 != null) {
                        cOUISpringAnimation2.cancel();
                    }
                    gradientBlurImageView.setAlpha(0.0f);
                    gradientBlurImageView.setVisibility(8);
                    return;
                }
                if (cOUISpringAnimation2 != null && (spring = cOUISpringAnimation2.getSpring()) != null) {
                    spring.setResponse(f);
                }
                COUISpringAnimation cOUISpringAnimation3 = gradientBlurImageView.animation;
                if (cOUISpringAnimation3 != null) {
                }
                COUISpringAnimation cOUISpringAnimation4 = gradientBlurImageView.animation;
                if (cOUISpringAnimation4 != null) {
                    cOUISpringAnimation4.animateToFinalPosition(0.0f);
                }
            }
        }
    }

    public final LinearGradient createMaskShader(int i) {
        LinearGradient linearGradient = this.clockSizeState == 2 ? new LinearGradient(0.0f, 0.0f, 0.0f, i, -16777216, 0, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, 0.0f, i, 0, -16777216, Shader.TileMode.CLAMP);
        this.linearGradient = linearGradient;
        return linearGradient;
    }

    public final void ensureAnimation$2() {
        if (this.animation == null) {
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(0.0f).setResponse(0.3f));
            cOUISpringAnimation.setMinimumVisibleChange(0.01f);
            GradientBlurImageView$ensureAnimation$1$1 gradientBlurImageView$ensureAnimation$1$1 = new GradientBlurImageView$ensureAnimation$1$1();
            gradientBlurImageView$ensureAnimation$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(gradientBlurImageView$ensureAnimation$1$1);
            GradientBlurImageView$ensureAnimation$1$2 gradientBlurImageView$ensureAnimation$1$2 = new GradientBlurImageView$ensureAnimation$1$2();
            gradientBlurImageView$ensureAnimation$1$2.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(gradientBlurImageView$ensureAnimation$1$2);
            this.animation = cOUISpringAnimation;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BlurConfig blurConfig = new BlurConfig(100, 0, null, null, null, null, false, null, null, 0, null, 33554430);
        ViewBlurProxy viewBlurProxy = new ViewBlurProxy(this, blurConfig, null, 28);
        viewBlurProxy.setBlurType(ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
        setImageDrawable(new AutoBlurDrawable(viewBlurProxy, new MaskDrawable(blurConfig)));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.capsuleMaskHeight = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_blur_capsule_mask_height);
        this.immersedMaskHeight = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_blur_immersed_mask_height);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setImageDrawable(null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || getDrawable() == null) {
            return;
        }
        float f = width;
        float f2 = height;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        super.onDraw(canvas);
        Paint paint = this.bitmapPaint;
        LinearGradient linearGradientCreateMaskShader = this.linearGradient;
        if (linearGradientCreateMaskShader == null) {
            linearGradientCreateMaskShader = createMaskShader(getMeasuredHeight());
        }
        paint.setShader(linearGradientCreateMaskShader);
        canvas.drawRect(0.0f, 0.0f, f, f2, this.bitmapPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        createMaskShader(getMeasuredHeight());
    }

    public final void setAvailableState(boolean z) {
        this.isAvailable = z;
        setVisibility(z ? 0 : 8);
        COUISpringAnimation cOUISpringAnimation = this.animation;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }

    public final void showBlurMask(long j, float f, boolean z) {
        COUISpringForce spring;
        removeCallbacks(this.delayTask);
        if (this.isAvailable) {
            COUISpringAnimation cOUISpringAnimation = this.animation;
            if (cOUISpringAnimation == null || cOUISpringAnimation.mRunning || getAlpha() != 1.0f) {
                setVisibility(0);
                ensureAnimation$2();
                if (j > 0) {
                    this.delayTask.setShowBlurMask(true);
                    this.delayTask.setWithAnimation(z);
                    this.delayTask.setAnimaResponse(f);
                    postDelayed(this.delayTask, j);
                    return;
                }
                COUISpringAnimation cOUISpringAnimation2 = this.animation;
                if (!z) {
                    if (cOUISpringAnimation2 != null) {
                        cOUISpringAnimation2.cancel();
                    }
                    setAlpha(1.0f);
                    return;
                }
                if (cOUISpringAnimation2 != null && (spring = cOUISpringAnimation2.getSpring()) != null) {
                    spring.setResponse(f);
                }
                COUISpringAnimation cOUISpringAnimation3 = this.animation;
                if (cOUISpringAnimation3 != null) {
                }
                COUISpringAnimation cOUISpringAnimation4 = this.animation;
                if (cOUISpringAnimation4 != null) {
                    cOUISpringAnimation4.animateToFinalPosition(1.0f);
                }
            }
        }
    }

    public GradientBlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ GradientBlurImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public GradientBlurImageView(Context context) {
        this(context, null, 0, 6, null);
    }
}
