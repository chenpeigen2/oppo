package com.coui.appcompat.seekbar.effect;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpotLightEffectRenderer implements IEffectRenderer {
    private final Context context;
    private Drawable.Callback mCallback;
    public boolean mEnabled;
    public int mHeight;
    private COUISpotLightEffectDrawable mSpotLight;
    public int mWidth;
    private EffectParams mParams = new EffectParams();
    private final Path mClipPath = new Path();

    public SpotLightEffectRenderer(Context context) {
        this.context = context;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
        COUISeekBarCore view;
        if (this.mEnabled && (view = seekBarState.getView()) != null) {
            RectF backgroundRect = view.getBackgroundRect();
            if (backgroundRect.isEmpty()) {
                return;
            }
            float backgroundDrawRadius = view.getBackgroundDrawRadius();
            canvas.save();
            this.mClipPath.reset();
            this.mClipPath.addRoundRect(backgroundRect, backgroundDrawRadius, backgroundDrawRadius, Path.Direction.CW);
            canvas.clipPath(this.mClipPath);
            drawSpotLight(canvas);
            canvas.restore();
        }
    }

    public final void drawSpotLight(Canvas canvas) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.draw(canvas);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return DrawPhase.OVERLAY;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return this.mEnabled;
    }

    public final void onAttachedToWindow(Drawable.Callback callback) {
        this.mCallback = callback;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable == null) {
            return;
        }
        cOUISpotLightEffectDrawable.setCallback(callback);
    }

    public final void onDetachedFromWindow() {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(null);
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable2 = this.mSpotLight;
        if (cOUISpotLightEffectDrawable2 != null) {
            cOUISpotLightEffectDrawable2.cancel();
        }
        this.mCallback = null;
    }

    public final void onSizeChanged(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
        }
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        if (this.mEnabled && (cOUISpotLightEffectDrawable = this.mSpotLight) != null) {
            cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        this.mParams = effectParams;
    }

    public final void setEnabled(boolean z) {
        int i;
        if (this.mEnabled == z) {
            return;
        }
        this.mEnabled = z;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (!z) {
            if (cOUISpotLightEffectDrawable != null) {
                cOUISpotLightEffectDrawable.cancel();
            }
        } else {
            if (cOUISpotLightEffectDrawable != null) {
                cOUISpotLightEffectDrawable.setCallback(this.mCallback);
                return;
            }
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable2 = new COUISpotLightEffectDrawable();
            cOUISpotLightEffectDrawable2.setSpotLightType(this.context, COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_1);
            int i2 = this.mWidth;
            if (i2 > 0 && (i = this.mHeight) > 0) {
                cOUISpotLightEffectDrawable2.setBounds(0, 0, i2, i);
            }
            Drawable.Callback callback = this.mCallback;
            if (callback != null) {
                cOUISpotLightEffectDrawable2.setCallback(callback);
            }
            this.mSpotLight = cOUISpotLightEffectDrawable2;
        }
    }
}
