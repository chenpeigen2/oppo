package com.android.systemui.scrim;

import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.systemui.DependencyEx;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.util.LargeScreenUtils;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimView extends View {
    public static final boolean isDebugLoggable;
    public boolean mBlendWithMainColor;
    public PorterDuffColorFilter mColorFilter;
    public final Object mColorLock;
    public final ColorExtractor.GradientColors mColors;
    public Drawable mDrawable;
    public Rect mDrawableBounds;
    public final ProfileInstaller$$ExternalSyntheticLambda0 mExecutor;
    public final Looper mExecutorLooper;
    public ScrimViewEx mExt;
    public String mScrimName;
    public int mTintColor;
    public final ColorExtractor.GradientColors mTmpColors;
    public float mViewAlpha;

    static {
        isDebugLoggable = Build.IS_ENG || Log.isLoggable("ScrimView", 3);
    }

    public ScrimView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mColorLock = new Object();
        this.mTmpColors = new ColorExtractor.GradientColors();
        this.mViewAlpha = 1.0f;
        this.mBlendWithMainColor = true;
        setFocusable(false);
        setImportantForAccessibility(2);
        ScrimDrawable scrimDrawable = new ScrimDrawable();
        this.mDrawable = scrimDrawable;
        scrimDrawable.setCallback(this);
        this.mColors = new ColorExtractor.GradientColors();
        this.mExecutorLooper = Looper.myLooper();
        this.mExecutor = new ProfileInstaller$$ExternalSyntheticLambda0();
        ScrimView$$ExternalSyntheticLambda0 scrimView$$ExternalSyntheticLambda0 = new ScrimView$$ExternalSyntheticLambda0();
        scrimView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda0);
    }

    public final boolean canReceivePointerEvents() {
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return TouchLogger.logDispatchTouch(this.mScrimName, motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    public final void executeOnExecutor(Runnable runnable) {
        if (this.mExecutor == null || Looper.myLooper() == this.mExecutorLooper) {
            runnable.run();
        } else {
            this.mExecutor.getClass();
            runnable.run();
        }
    }

    public ColorExtractor.GradientColors getColors() {
        synchronized (this.mColorLock) {
            this.mTmpColors.set(this.mColors);
        }
        return this.mTmpColors;
    }

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    public Rect getDrawableBounds() {
        return this.mDrawableBounds;
    }

    public ScrimViewEx getExt() {
        if (this.mExt == null) {
            ScrimViewEx scrimViewEx = (ScrimViewEx) DependencyEx.sDependency.createNewInstance(ScrimViewEx.class);
            this.mExt = scrimViewEx;
            scrimViewEx.bindScrimView(this);
        }
        return this.mExt;
    }

    public int getTint() {
        return this.mTintColor;
    }

    public float getViewAlpha() {
        return this.mViewAlpha;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable == this.mDrawable) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mDrawable.getAlpha() > 0) {
            Resources resources = getResources();
            Drawable drawable = this.mDrawable;
            if (drawable instanceof ScrimDrawable) {
                ((ScrimDrawable) drawable).setShouldUseLargeScreenSize(LargeScreenUtils.shouldUseLargeScreenShadeHeader(resources));
            }
            this.mDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.mDrawableBounds;
        if (rect != null) {
            this.mDrawable.setBounds(rect);
        } else if (z) {
            this.mDrawable.setBounds(i, i2, i3, i4);
            invalidate();
        }
    }

    public void setBlendWithMainColor(boolean z) {
        this.mBlendWithMainColor = z;
    }

    public void setBlurRadius(float f) {
        String str = this.mScrimName;
        if (f <= 0.0f) {
            String strM = FileProvider$$ExternalSyntheticOutline0.m("Resetting blur RenderEffect to ScrimView ", str);
            if (isDebugLoggable) {
                Log.d("ScrimView", strM);
            }
            setRenderEffect(null);
            return;
        }
        String str2 = "Apply blur RenderEffect to ScrimView " + str + " for radius " + f;
        if (isDebugLoggable) {
            Log.d("ScrimView", str2);
        }
        setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
    }

    public void setBottomEdgePosition(int i) {
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ((ScrimDrawable) drawable).setBottomEdgePosition(i);
        }
    }

    public void setBottomEdgeRadius(float f) {
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ((ScrimDrawable) drawable).setBottomEdgeRadius(f);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        ScrimView$$ExternalSyntheticLambda3 scrimView$$ExternalSyntheticLambda3 = new ScrimView$$ExternalSyntheticLambda3();
        scrimView$$ExternalSyntheticLambda3.f$0 = this;
        scrimView$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda3);
    }

    public final void setColors(ColorExtractor.GradientColors gradientColors, boolean z) {
        if (gradientColors == null) {
            Path$$ExternalSyntheticBUOutline0.m("Colors cannot be null");
            return;
        }
        ScrimView$$ExternalSyntheticLambda1 scrimView$$ExternalSyntheticLambda1 = new ScrimView$$ExternalSyntheticLambda1();
        scrimView$$ExternalSyntheticLambda1.f$0 = this;
        scrimView$$ExternalSyntheticLambda1.f$1 = gradientColors;
        scrimView$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda1);
    }

    public void setCornerRadius(int i) {
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ((ScrimDrawable) drawable).setRoundedCorners(i);
        }
    }

    public void setDrawable(Drawable drawable) {
        ScrimView$$ExternalSyntheticLambda5 scrimView$$ExternalSyntheticLambda5 = new ScrimView$$ExternalSyntheticLambda5();
        scrimView$$ExternalSyntheticLambda5.f$0 = this;
        scrimView$$ExternalSyntheticLambda5.f$1 = drawable;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda5);
    }

    public void setScrimName(String str) {
        this.mScrimName = str;
    }

    public void setTint(int i) {
        ScrimView$$ExternalSyntheticLambda4 scrimView$$ExternalSyntheticLambda4 = new ScrimView$$ExternalSyntheticLambda4();
        scrimView$$ExternalSyntheticLambda4.f$0 = this;
        scrimView$$ExternalSyntheticLambda4.f$1 = i;
        scrimView$$ExternalSyntheticLambda4.f$2 = false;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda4);
    }

    public void setViewAlpha(float f) {
        if (Float.isNaN(f)) {
            Path$$ExternalSyntheticBUOutline0.m(Protection$$ExternalSyntheticOutline0.m(f, "alpha cannot be NaN: "));
            return;
        }
        ScrimView$$ExternalSyntheticLambda2 scrimView$$ExternalSyntheticLambda2 = new ScrimView$$ExternalSyntheticLambda2();
        scrimView$$ExternalSyntheticLambda2.f$0 = this;
        scrimView$$ExternalSyntheticLambda2.f$1 = f;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda2);
    }

    public final void updateColorWithTint(boolean z) {
        if (getExt() != null && this.mExt.isOplusLogic()) {
            this.mExt.updateColorWithTint(z);
            return;
        }
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ScrimDrawable scrimDrawable = (ScrimDrawable) drawable;
            float fAlpha = Color.alpha(this.mTintColor) / 255.0f;
            int iBlendARGB = this.mTintColor;
            if (this.mBlendWithMainColor) {
                iBlendARGB = ColorUtils.blendARGB(this.mColors.getMainColor(), this.mTintColor, fAlpha);
            }
            scrimDrawable.setColor(iBlendARGB, z);
            return;
        }
        if (Color.alpha(this.mTintColor) != 0) {
            PorterDuffColorFilter porterDuffColorFilter = this.mColorFilter;
            PorterDuff.Mode mode = porterDuffColorFilter == null ? PorterDuff.Mode.SRC_OVER : porterDuffColorFilter.getMode();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mColorFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getColor() != this.mTintColor) {
                this.mColorFilter = new PorterDuffColorFilter(this.mTintColor, mode);
            }
        } else {
            this.mColorFilter = null;
        }
        this.mDrawable.setColorFilter(this.mColorFilter);
        this.mDrawable.invalidateSelf();
    }

    public void setColors(@NonNull ColorExtractor.GradientColors gradientColors) {
        setColors(gradientColors, false);
    }

    public ScrimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ScrimView(Context context) {
        this(context, null);
    }
}
