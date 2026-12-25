package com.coui.appcompat.spotlight;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class COUISpotLightEffectDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SpotLightDrawable";
    private COUISpotLightEffect mEffect;
    public boolean mIsDirty;
    public boolean mIsPressed;
    private final Paint mPaint = new Paint(1);
    private final Rect mBounds = new Rect();
    public boolean mEnabled = true;
    public int mPointerId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public COUISpotLightEffectDrawable() {
        COUISpotLightEffectDrawable$$ExternalSyntheticLambda0 cOUISpotLightEffectDrawable$$ExternalSyntheticLambda0 = new COUISpotLightEffectDrawable$$ExternalSyntheticLambda0();
        cOUISpotLightEffectDrawable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEffect = new COUISpotLightEffect(cOUISpotLightEffectDrawable$$ExternalSyntheticLambda0);
    }

    public final void cancel() {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.cancel();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        COUISpotLightEffect cOUISpotLightEffect;
        if (canvas.isHardwareAccelerated() && (cOUISpotLightEffect = this.mEffect) != null) {
            if (!this.mIsDirty) {
                if (cOUISpotLightEffect.mProgress == 0.0f) {
                    return;
                }
            }
            this.mPaint.setShader(cOUISpotLightEffect.getRuntimeShader());
            this.mPaint.setBlendMode(cOUISpotLightEffect.getBlendMode());
            canvas.drawPaint(this.mPaint);
            this.mIsDirty = false;
        }
    }

    public final void extinguish() {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.animate(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    public final void glow() {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.animate(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mBounds.set(rect);
        setResolution(rect.width(), rect.height());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (iArr[i] == 16842919) {
                z = true;
                break;
            }
            i++;
        }
        if (z && !this.mIsPressed) {
            this.mIsPressed = true;
            COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
            if (cOUISpotLightEffect != null) {
                cOUISpotLightEffect.animate(true);
            }
        } else if (!z && this.mIsPressed) {
            this.mIsPressed = false;
            COUISpotLightEffect cOUISpotLightEffect2 = this.mEffect;
            if (cOUISpotLightEffect2 != null) {
                cOUISpotLightEffect2.animate(false);
            }
        }
        return super.onStateChange(iArr);
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        if (this.mEnabled) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mPointerId = motionEvent.getPointerId(0);
                setLightPositionByPointerIndex(motionEvent, 0);
                glow();
                return;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mPointerId);
                if (iFindPointerIndex < 0) {
                    Log.e(TAG, "Error processing spotlight position; pointer index for id " + this.mPointerId + " not found. Did any MotionEvents get skipped?");
                } else {
                    setLightPositionByPointerIndex(motionEvent, iFindPointerIndex);
                }
                extinguish();
                this.mPointerId = -1;
                return;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mPointerId);
                if (iFindPointerIndex2 >= 0) {
                    setLightPositionByPointerIndex(motionEvent, iFindPointerIndex2);
                    return;
                }
                Log.e(TAG, "Error processing spotlight position; pointer index for id " + this.mPointerId + " not found. Did any MotionEvents get skipped?");
                return;
            }
            if (actionMasked == 3) {
                extinguish();
                this.mPointerId = -1;
                return;
            }
            if (actionMasked == 5) {
                this.mPointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                setLightPositionByPointerIndex(motionEvent, motionEvent.getActionIndex());
            } else {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == this.mPointerId) {
                    int i = actionIndex == 0 ? 1 : 0;
                    if (i < motionEvent.getPointerCount()) {
                        this.mPointerId = motionEvent.getPointerId(i);
                        setLightPositionByPointerIndex(motionEvent, i);
                    }
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    public final COUISpotLightEffectDrawable setAmbientStrength(float f) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setAmbientStrength(f);
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public final COUISpotLightEffectDrawable setDiffuseStrength(float f) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setDiffuseStrength(f);
        }
        return this;
    }

    public final COUISpotLightEffectDrawable setDitherN(float f) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setDitherN(f);
        }
        return this;
    }

    public final COUISpotLightEffectDrawable setEnableMovingAnimation(boolean z) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setEnableMovingAnimation(z);
        }
        return this;
    }

    public final void setEnabled(boolean z) {
        this.mEnabled = z;
        if (z) {
            return;
        }
        cancel();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
        if (this.mBounds.width() <= 0 || this.mBounds.height() <= 0) {
            return;
        }
        setLightPosition(f / this.mBounds.width(), f2 / this.mBounds.height());
        invalidateSelf();
    }

    public final COUISpotLightEffectDrawable setIntensityRange(float f, float f2) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setIntensityRange(f, f2);
        }
        return this;
    }

    public final COUISpotLightEffectDrawable setLightColor(float f, float f2, float f3) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setLightColor(f, f2, f3);
        }
        invalidateSelf();
        return this;
    }

    public final COUISpotLightEffectDrawable setLightHeight(float f) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setLightHeight(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUISpotLightEffectDrawable setLightPosition(float f, float f2) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setLightPosition(f, f2);
        }
        invalidateSelf();
        return this;
    }

    public final void setLightPositionByPointerIndex(MotionEvent motionEvent, int i) {
        int iWidth = this.mBounds.width();
        int iHeight = this.mBounds.height();
        if (iWidth <= 0 || iHeight <= 0) {
            return;
        }
        setLightPosition(motionEvent.getX(i) / iWidth, motionEvent.getY(i) / iHeight);
    }

    public final COUISpotLightEffectDrawable setNoise(float f) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setNoise(f);
        }
        return this;
    }

    public final COUISpotLightEffectDrawable setPaintBlendMode(BlendMode blendMode) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect == null) {
            return this;
        }
        cOUISpotLightEffect.setBlendMode(blendMode);
        return this;
    }

    public final COUISpotLightEffectDrawable setRadiusRange(float f, float f2) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setRadiusRange(f, f2);
        }
        return this;
    }

    public final COUISpotLightEffectDrawable setResolution(float f, float f2) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setResolution(f, f2);
        }
        invalidateSelf();
        return this;
    }

    public final void setSpotLightProgressScopeListener(COUISpotLightEffect.OnSpotLightProgressScopeListener onSpotLightProgressScopeListener) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setSpotLightProgressScopeListener(onSpotLightProgressScopeListener);
        }
    }

    public final COUISpotLightEffectDrawable setSpotLightType(Context context, COUISpotLightEffect.SpotLightType spotLightType) {
        COUISpotLightEffect cOUISpotLightEffect = this.mEffect;
        if (cOUISpotLightEffect != null) {
            cOUISpotLightEffect.setSpotLightType(context, spotLightType);
        }
        return this;
    }
}
