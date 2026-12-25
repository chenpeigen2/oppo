package com.android.systemui.navigationbar.views.buttons;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.FloatProperty;
import android.util.Log;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyButtonDrawable extends Drawable {
    public static final AnonymousClass1 KEY_DRAWABLE_ROTATE;
    public static final AnonymousClass1 KEY_DRAWABLE_TRANSLATE_Y;
    public final AnimatedVectorDrawable mAnimatedDrawable;
    public final AnonymousClass3 mAnimatedDrawableCallback;
    public final Paint mIconPaint = new Paint(3);
    public final Paint mShadowPaint = new Paint(3);
    public final ShadowDrawableState mState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements Drawable.Callback {
        public /* synthetic */ KeyButtonDrawable this$0;

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            this.this$0.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            this.this$0.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            this.this$0.unscheduleSelf(runnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ShadowDrawableState extends Drawable.ConstantState {
        public int mAlpha;
        public int mBaseHeight;
        public int mBaseWidth;
        public int mChangingConfigurations;
        public Drawable.ConstantState mChildState;
        public int mDarkColor;
        public float mDarkIntensity;
        public boolean mHorizontalFlip;
        public boolean mIsHardwareBitmap;
        public Bitmap mLastDrawnIcon;
        public Bitmap mLastDrawnShadow;
        public int mLightColor;
        public float mRotateDegrees;
        public int mShadowColor;
        public int mShadowOffsetX;
        public int mShadowOffsetY;
        public int mShadowSize;
        public boolean mSupportsAnimation;
        public float mTranslationX;
        public float mTranslationY;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new KeyButtonDrawable(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable$1] */
    static {
        final int i = 0;
        KEY_DRAWABLE_ROTATE = new FloatProperty("KeyButtonRotation") { // from class: com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((KeyButtonDrawable) obj).getRotation());
                    default:
                        return Float.valueOf(((KeyButtonDrawable) obj).getTranslationY());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((KeyButtonDrawable) obj).setRotation(f);
                        break;
                    default:
                        ((KeyButtonDrawable) obj).setTranslationY(f);
                        break;
                }
            }
        };
        final int i2 = 1;
        KEY_DRAWABLE_TRANSLATE_Y = new FloatProperty("KeyButtonTranslateY") { // from class: com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((KeyButtonDrawable) obj).getRotation());
                    default:
                        return Float.valueOf(((KeyButtonDrawable) obj).getTranslationY());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((KeyButtonDrawable) obj).setRotation(f);
                        break;
                    default:
                        ((KeyButtonDrawable) obj).setTranslationY(f);
                        break;
                }
            }
        };
    }

    public KeyButtonDrawable(Drawable drawable, ShadowDrawableState shadowDrawableState) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimatedDrawableCallback = anonymousClass3;
        this.mState = shadowDrawableState;
        if (drawable != null) {
            shadowDrawableState.mBaseHeight = drawable.getIntrinsicHeight();
            shadowDrawableState.mBaseWidth = drawable.getIntrinsicWidth();
            shadowDrawableState.mChangingConfigurations = drawable.getChangingConfigurations();
            shadowDrawableState.mChildState = drawable.getConstantState();
        }
        if (shadowDrawableState.mSupportsAnimation) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) shadowDrawableState.mChildState.newDrawable().mutate();
            this.mAnimatedDrawable = animatedVectorDrawable;
            animatedVectorDrawable.setCallback(anonymousClass3);
            setDrawableBounds(animatedVectorDrawable);
        }
    }

    public static KeyButtonDrawable create(Context context, int i, int i2, int i3, boolean z) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        boolean z2 = false;
        boolean z3 = resources.getConfiguration().getLayoutDirection() == 1;
        Drawable drawable = context.getDrawable(i3);
        if (z3 && drawable.isAutoMirrored()) {
            z2 = true;
        }
        ShadowDrawableState shadowDrawableState = new ShadowDrawableState();
        shadowDrawableState.mLightColor = i;
        shadowDrawableState.mDarkColor = i2;
        shadowDrawableState.mSupportsAnimation = drawable instanceof AnimatedVectorDrawable;
        shadowDrawableState.mAlpha = 255;
        shadowDrawableState.mHorizontalFlip = z2;
        VarHandle.storeStoreFence();
        KeyButtonDrawable keyButtonDrawable = new KeyButtonDrawable(drawable, shadowDrawableState);
        if (z) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.nav_key_button_shadow_offset_x);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.nav_key_button_shadow_offset_y);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.nav_key_button_shadow_radius);
            int color = context.getColor(R.color.nav_key_button_shadow_color);
            ShadowDrawableState shadowDrawableState2 = keyButtonDrawable.mState;
            if (!shadowDrawableState2.mSupportsAnimation && (shadowDrawableState2.mShadowOffsetX != dimensionPixelSize || shadowDrawableState2.mShadowOffsetY != dimensionPixelSize2 || shadowDrawableState2.mShadowSize != dimensionPixelSize3 || shadowDrawableState2.mShadowColor != color)) {
                shadowDrawableState2.mShadowOffsetX = dimensionPixelSize;
                shadowDrawableState2.mShadowOffsetY = dimensionPixelSize2;
                shadowDrawableState2.mShadowSize = dimensionPixelSize3;
                shadowDrawableState2.mShadowColor = color;
                keyButtonDrawable.mShadowPaint.setColorFilter(new PorterDuffColorFilter(keyButtonDrawable.mState.mShadowColor, PorterDuff.Mode.SRC_ATOP));
                keyButtonDrawable.updateShadowAlpha();
                keyButtonDrawable.invalidateSelf();
            }
        }
        return keyButtonDrawable;
    }

    private void setDrawableBounds(Drawable drawable) {
        ShadowDrawableState shadowDrawableState = this.mState;
        int iAbs = Math.abs(shadowDrawableState.mShadowOffsetX) + shadowDrawableState.mShadowSize;
        ShadowDrawableState shadowDrawableState2 = this.mState;
        int iAbs2 = Math.abs(shadowDrawableState2.mShadowOffsetY) + shadowDrawableState2.mShadowSize;
        drawable.setBounds(iAbs, iAbs2, getIntrinsicWidth() - iAbs, getIntrinsicHeight() - iAbs2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        this.mState.getClass();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = this.mAnimatedDrawable;
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.draw(canvas);
            return;
        }
        boolean z = !KeyButtonView.DISABLE_HARDWARE_DRAW && canvas.isHardwareAccelerated();
        ShadowDrawableState shadowDrawableState = this.mState;
        boolean z2 = shadowDrawableState.mIsHardwareBitmap != z;
        if (z2) {
            shadowDrawableState.mIsHardwareBitmap = z;
        }
        if (shadowDrawableState.mLastDrawnIcon == null || z2) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Drawable drawableMutate = this.mState.mChildState.newDrawable().mutate();
            setDrawableBounds(drawableMutate);
            canvas2.save();
            if (this.mState.mHorizontalFlip) {
                canvas2.scale(-1.0f, 1.0f, intrinsicWidth * 0.5f, intrinsicHeight * 0.5f);
            }
            drawableMutate.draw(canvas2);
            canvas2.restore();
            if (this.mState.mIsHardwareBitmap) {
                bitmapCreateBitmap = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            }
            this.mState.mLastDrawnIcon = bitmapCreateBitmap;
        }
        canvas.save();
        ShadowDrawableState shadowDrawableState2 = this.mState;
        canvas.translate(shadowDrawableState2.mTranslationX, shadowDrawableState2.mTranslationY);
        canvas.rotate(this.mState.mRotateDegrees, getIntrinsicWidth() / 2, getIntrinsicHeight() / 2);
        ShadowDrawableState shadowDrawableState3 = this.mState;
        int i = shadowDrawableState3.mShadowSize;
        if (i > 0) {
            if (shadowDrawableState3.mLastDrawnShadow == null || z2) {
                if (i == 0) {
                    shadowDrawableState3.mLastDrawnIcon = null;
                } else {
                    int intrinsicWidth2 = getIntrinsicWidth();
                    int intrinsicHeight2 = getIntrinsicHeight();
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(intrinsicWidth2, intrinsicHeight2, Bitmap.Config.ARGB_8888);
                    Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
                    Drawable drawableMutate2 = this.mState.mChildState.newDrawable().mutate();
                    setDrawableBounds(drawableMutate2);
                    canvas3.save();
                    if (this.mState.mHorizontalFlip) {
                        canvas3.scale(-1.0f, 1.0f, intrinsicWidth2 * 0.5f, intrinsicHeight2 * 0.5f);
                    }
                    drawableMutate2.draw(canvas3);
                    canvas3.restore();
                    Paint paint = new Paint(3);
                    paint.setMaskFilter(new BlurMaskFilter(this.mState.mShadowSize, BlurMaskFilter.Blur.NORMAL));
                    Bitmap bitmapExtractAlpha = bitmapCreateBitmap2.extractAlpha(paint, new int[2]);
                    paint.setMaskFilter(null);
                    bitmapCreateBitmap2.eraseColor(0);
                    canvas3.drawBitmap(bitmapExtractAlpha, r4[0], r4[1], paint);
                    if (this.mState.mIsHardwareBitmap) {
                        bitmapCreateBitmap2 = bitmapCreateBitmap2.copy(Bitmap.Config.HARDWARE, false);
                    }
                    this.mState.mLastDrawnShadow = bitmapCreateBitmap2;
                }
            }
            double d = (float) ((this.mState.mRotateDegrees * 3.141592653589793d) / 180.0d);
            float fCos = ((float) ((Math.cos(d) * r9.mShadowOffsetX) + (Math.sin(d) * this.mState.mShadowOffsetY))) - this.mState.mTranslationX;
            double dCos = Math.cos(d) * this.mState.mShadowOffsetY;
            double dSin = Math.sin(d);
            ShadowDrawableState shadowDrawableState4 = this.mState;
            float f = ((float) (dCos - (dSin * shadowDrawableState4.mShadowOffsetX))) - shadowDrawableState4.mTranslationY;
            Bitmap bitmap = shadowDrawableState4.mLastDrawnShadow;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, fCos, f, this.mShadowPaint);
            } else {
                Log.w("KeyButtonDrawable", "bitmap is null when draw radius mShadowSize = " + this.mState.mShadowSize);
            }
        }
        Bitmap bitmap2 = this.mState.mLastDrawnIcon;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, this.mIconPaint);
        } else {
            Log.w("KeyButtonDrawable", "mLastDrawnIcon is null ");
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.mState;
    }

    public float getDarkIntensity() {
        return this.mState.mDarkIntensity;
    }

    public int getDrawableBackgroundColor() {
        this.mState.getClass();
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ShadowDrawableState shadowDrawableState = this.mState;
        return ((Math.abs(shadowDrawableState.mShadowOffsetY) + shadowDrawableState.mShadowSize) * 2) + shadowDrawableState.mBaseHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ShadowDrawableState shadowDrawableState = this.mState;
        return ((Math.abs(shadowDrawableState.mShadowOffsetX) + shadowDrawableState.mShadowSize) * 2) + shadowDrawableState.mBaseWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getRotation() {
        return this.mState.mRotateDegrees;
    }

    public float getTranslationX() {
        return this.mState.mTranslationX;
    }

    public float getTranslationY() {
        return this.mState.mTranslationY;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        AnimatedVectorDrawable animatedVectorDrawable = this.mAnimatedDrawable;
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.jumpToCurrentState();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mState.mAlpha = i;
        this.mIconPaint.setAlpha(i);
        updateShadowAlpha();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mIconPaint.setColorFilter(colorFilter);
        if (this.mAnimatedDrawable != null) {
            this.mState.getClass();
            this.mAnimatedDrawable.setColorFilter(colorFilter);
        }
        invalidateSelf();
    }

    public void setDarkIntensity(float f) {
        this.mState.mDarkIntensity = f;
        int iIntValue = ((Integer) ArgbEvaluator.getInstance().evaluate(f, Integer.valueOf(this.mState.mLightColor), Integer.valueOf(this.mState.mDarkColor))).intValue();
        updateShadowAlpha();
        setColorFilter(new PorterDuffColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP));
    }

    public void setRotation(float f) {
        ShadowDrawableState shadowDrawableState = this.mState;
        if (shadowDrawableState.mSupportsAnimation || shadowDrawableState.mRotateDegrees == f) {
            return;
        }
        shadowDrawableState.mRotateDegrees = f;
        invalidateSelf();
    }

    public void setTranslationX(float f) {
        ShadowDrawableState shadowDrawableState = this.mState;
        float f2 = shadowDrawableState.mTranslationY;
        if (shadowDrawableState.mTranslationX == f && f2 == f2) {
            return;
        }
        shadowDrawableState.mTranslationX = f;
        shadowDrawableState.mTranslationY = f2;
        invalidateSelf();
    }

    public void setTranslationY(float f) {
        ShadowDrawableState shadowDrawableState = this.mState;
        float f2 = shadowDrawableState.mTranslationX;
        if (f2 == f2 && shadowDrawableState.mTranslationY == f) {
            return;
        }
        shadowDrawableState.mTranslationX = f2;
        shadowDrawableState.mTranslationY = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (visible) {
            jumpToCurrentState();
        }
        return visible;
    }

    public final void updateShadowAlpha() {
        int iAlpha = Color.alpha(this.mState.mShadowColor);
        this.mShadowPaint.setAlpha(Math.round((1.0f - this.mState.mDarkIntensity) * (r4.mAlpha / 255.0f) * iAlpha));
    }
}
