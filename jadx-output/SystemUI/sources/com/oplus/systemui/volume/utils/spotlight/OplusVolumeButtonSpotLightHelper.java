package com.oplus.systemui.volume.utils.spotlight;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeButtonSpotLightHelper {
    private static final Companion Companion = new Companion();
    private final View host;
    private final Runnable invalidateRunnable;
    public int lastHeight;
    public int lastWidth;
    public boolean pendingInvalidate;
    private final OplusVolumeButtonSpotLightHelper$spotLightCallback$1 spotLightCallback;
    private COUISpotLightEffectDrawable spotLightDrawable;
    private final Path clipPath = new Path();
    private final RectF clipRect = new RectF();
    public float lastMotionX = Float.NaN;
    public float lastMotionY = Float.NaN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusVolumeButtonSpotLightHelper(View view) {
        this.host = view;
        OplusVolumeButtonSpotLightHelper$invalidateRunnable$1 oplusVolumeButtonSpotLightHelper$invalidateRunnable$1 = new OplusVolumeButtonSpotLightHelper$invalidateRunnable$1();
        oplusVolumeButtonSpotLightHelper$invalidateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.invalidateRunnable = oplusVolumeButtonSpotLightHelper$invalidateRunnable$1;
        OplusVolumeButtonSpotLightHelper$spotLightCallback$1 oplusVolumeButtonSpotLightHelper$spotLightCallback$1 = new OplusVolumeButtonSpotLightHelper$spotLightCallback$1();
        oplusVolumeButtonSpotLightHelper$spotLightCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.spotLightCallback = oplusVolumeButtonSpotLightHelper$spotLightCallback$1;
    }

    public final void drawSpotLightEffect(Canvas canvas) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable != null && cOUISpotLightEffectDrawable.mEnabled) {
            int width = this.host.getWidth();
            int height = this.host.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            syncDrawableBoundsAndClipPath(width, height);
            Path path = this.clipPath;
            int iSave = canvas.save();
            canvas.clipPath(path);
            try {
                cOUISpotLightEffectDrawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public final void ensureDrawable() {
        if (this.spotLightDrawable != null) {
            return;
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        OplusVolumeSpotLightEffectParams.apply(VolumeSpotLightTarget.SMALL_BUTTON, this.host.getContext(), cOUISpotLightEffectDrawable);
        cOUISpotLightEffectDrawable.setEnabled(this.host.isEnabled());
        cOUISpotLightEffectDrawable.setCallback(this.spotLightCallback);
        this.spotLightDrawable = cOUISpotLightEffectDrawable;
    }

    public final void handleMotionEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable != null && cOUISpotLightEffectDrawable.mEnabled && cOUISpotLightEffectDrawable.getBounds().width() > 0 && cOUISpotLightEffectDrawable.getBounds().height() > 0) {
            cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
            scheduleInvalidateOnAnimation();
            this.lastMotionX = motionEvent.getX();
            this.lastMotionY = motionEvent.getY();
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.lastMotionX = Float.NaN;
                this.lastMotionY = Float.NaN;
            }
        }
    }

    public final void refreshSpotLightType() {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable == null) {
            return;
        }
        OplusVolumeSpotLightEffectParams.apply(VolumeSpotLightTarget.SMALL_BUTTON, this.host.getContext(), cOUISpotLightEffectDrawable);
        this.host.invalidate();
    }

    public final void releaseDrawable() {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(null);
            cOUISpotLightEffectDrawable.cancel();
        }
        this.spotLightDrawable = null;
        this.host.removeCallbacks(this.invalidateRunnable);
        this.pendingInvalidate = false;
        this.lastWidth = 0;
        this.lastHeight = 0;
        this.lastMotionX = Float.NaN;
        this.lastMotionY = Float.NaN;
        this.clipPath.reset();
    }

    public final void scheduleInvalidateOnAnimation() {
        if (this.pendingInvalidate) {
            return;
        }
        this.pendingInvalidate = true;
        this.host.postOnAnimation(this.invalidateRunnable);
    }

    public final boolean shouldHandleMotionEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable == null || cOUISpotLightEffectDrawable == null || !cOUISpotLightEffectDrawable.mEnabled) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (!Float.isNaN(this.lastMotionX) && !Float.isNaN(this.lastMotionY) && ((float) Math.hypot(x - this.lastMotionX, y - this.lastMotionY)) < 3.0f) {
                return false;
            }
        }
        return true;
    }

    public final boolean syncDrawableBoundsAndClipPath(int i, int i2) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable == null || i <= 0 || i2 <= 0 || (i == this.lastWidth && i2 == this.lastHeight)) {
            return false;
        }
        this.lastWidth = i;
        this.lastHeight = i2;
        cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
        this.clipPath.rewind();
        float f = i;
        float f2 = i2;
        this.clipRect.set(0.0f, 0.0f, f, f2);
        float fMin = Math.min(f, f2) / 2.0f;
        this.clipPath.addRoundRect(this.clipRect, fMin, fMin, Path.Direction.CW);
        return true;
    }

    public final void syncDrawableEnabledFromHost() {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.spotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setEnabled(this.host.isEnabled());
        }
        this.host.invalidate();
    }

    public final void updateDrawableBounds(int i, int i2) {
        if (syncDrawableBoundsAndClipPath(i, i2)) {
            this.host.invalidate();
        }
    }
}
