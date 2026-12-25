package com.oplus.systemui.keyguard.gradientmask.view;

import android.app.WallpaperColors;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GradientColorImageView extends View {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ColorMaskView";
    private COUISpringAnimation animation;
    public int bottomMaskColor;
    public int capsuleMaskHeight;
    public final int clockSizeState;
    private final GradientColorImageView$delayTask$1 delayTask;
    public int immersedMaskHeight;
    public boolean isAvailable;
    private LinearGradient linearGradient;
    private final Paint maskPaint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int extractSeedColor(Bitmap bitmap) {
            Bitmap bitmapCopy;
            if (bitmap.isRecycled()) {
                return -16777216;
            }
            if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                bitmapCopy.getClass();
            } else {
                bitmapCopy = bitmap;
            }
            int height = bitmapCopy.getHeight() / 2;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy, 0, height, bitmapCopy.getWidth(), height);
            int argb = WallpaperColors.fromBitmap(bitmapCreateBitmap).getPrimaryColor().toArgb();
            if (!bitmapCopy.equals(bitmap)) {
                bitmapCopy.recycle();
            }
            bitmapCreateBitmap.recycle();
            return argb;
        }
    }

    public GradientColorImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bottomMaskColor = -16777216;
        this.maskPaint = new Paint(1);
        GradientColorImageView$delayTask$1 gradientColorImageView$delayTask$1 = new GradientColorImageView$delayTask$1();
        gradientColorImageView$delayTask$1.this$0 = this;
        gradientColorImageView$delayTask$1.animaResponse = 0.3f;
        VarHandle.storeStoreFence();
        this.delayTask = gradientColorImageView$delayTask$1;
        this.capsuleMaskHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_color_capsule_mask_height);
        this.immersedMaskHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_color_immersed_mask_height);
        this.clockSizeState = -1;
        this.isAvailable = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyguardMaskView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(0, -1);
        this.clockSizeState = i2;
        typedArrayObtainStyledAttributes.recycle();
        setTransitionAlpha(i2 != 1 ? i2 != 2 ? 1.0f : 0.4f : 0.2f);
        createMaskShader();
    }

    public static void hideColorMask$default(GradientColorImageView gradientColorImageView, boolean z, float f, int i) {
        COUISpringForce spring;
        if ((i & 4) != 0) {
            f = 0.3f;
        }
        gradientColorImageView.removeCallbacks(gradientColorImageView.delayTask);
        if (gradientColorImageView.isAvailable) {
            COUISpringAnimation cOUISpringAnimation = gradientColorImageView.animation;
            if (cOUISpringAnimation == null || cOUISpringAnimation.mRunning || gradientColorImageView.getAlpha() != 0.0f) {
                gradientColorImageView.ensureAnimation();
                COUISpringAnimation cOUISpringAnimation2 = gradientColorImageView.animation;
                if (!z) {
                    if (cOUISpringAnimation2 != null) {
                        cOUISpringAnimation2.cancel();
                    }
                    gradientColorImageView.setAlpha(0.0f);
                    gradientColorImageView.setVisibility(8);
                    return;
                }
                if (cOUISpringAnimation2 != null && (spring = cOUISpringAnimation2.getSpring()) != null) {
                    spring.setResponse(f);
                }
                COUISpringAnimation cOUISpringAnimation3 = gradientColorImageView.animation;
                if (cOUISpringAnimation3 != null) {
                }
                COUISpringAnimation cOUISpringAnimation4 = gradientColorImageView.animation;
                if (cOUISpringAnimation4 != null) {
                    cOUISpringAnimation4.animateToFinalPosition(0.0f);
                }
            }
        }
    }

    public final LinearGradient createMaskShader() {
        if (this.clockSizeState != 2) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.capsuleMaskHeight, 0, this.bottomMaskColor, Shader.TileMode.CLAMP);
            this.linearGradient = linearGradient;
            return linearGradient;
        }
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), new int[]{-16777216, 0, 0, -16777216}, new float[]{0.0f, this.immersedMaskHeight / getHeight(), (getHeight() - this.immersedMaskHeight) / getHeight(), 1.0f}, Shader.TileMode.CLAMP);
        this.linearGradient = linearGradient2;
        return linearGradient2;
    }

    public final void ensureAnimation() {
        if (this.animation == null) {
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(0.0f).setResponse(0.3f));
            cOUISpringAnimation.setMinimumVisibleChange(0.01f);
            GradientColorImageView$ensureAnimation$1$1 gradientColorImageView$ensureAnimation$1$1 = new GradientColorImageView$ensureAnimation$1$1();
            gradientColorImageView$ensureAnimation$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(gradientColorImageView$ensureAnimation$1$1);
            GradientColorImageView$ensureAnimation$1$2 gradientColorImageView$ensureAnimation$1$2 = new GradientColorImageView$ensureAnimation$1$2();
            gradientColorImageView$ensureAnimation$1$2.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(gradientColorImageView$ensureAnimation$1$2);
            this.animation = cOUISpringAnimation;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.capsuleMaskHeight = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_color_capsule_mask_height);
        this.immersedMaskHeight = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_color_immersed_mask_height);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = width;
        float f2 = height;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        Paint paint = this.maskPaint;
        LinearGradient linearGradientCreateMaskShader = this.linearGradient;
        if (linearGradientCreateMaskShader == null) {
            linearGradientCreateMaskShader = createMaskShader();
        }
        paint.setShader(linearGradientCreateMaskShader);
        canvas.drawRect(0.0f, 0.0f, f, f2, this.maskPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        createMaskShader();
    }

    public final void setAvailableState(boolean z) {
        this.isAvailable = z;
        setVisibility(z ? 0 : 8);
        COUISpringAnimation cOUISpringAnimation = this.animation;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }

    public final void showColorMask(long j, float f, boolean z) {
        COUISpringForce spring;
        removeCallbacks(this.delayTask);
        if (this.isAvailable) {
            COUISpringAnimation cOUISpringAnimation = this.animation;
            if (cOUISpringAnimation == null || cOUISpringAnimation.mRunning || getAlpha() != 1.0f) {
                setVisibility(0);
                ensureAnimation();
                if (j > 0) {
                    this.delayTask.setShowColorMask(true);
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

    public GradientColorImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ GradientColorImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public GradientColorImageView(Context context) {
        this(context, null, 0, 6, null);
    }
}
