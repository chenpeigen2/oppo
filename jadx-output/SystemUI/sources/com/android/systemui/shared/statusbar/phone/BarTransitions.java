package com.android.systemui.shared.statusbar.phone;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.OplusBarBackgroundDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BarTransitions {
    public static final boolean DEBUG = LogUtil.getNormalDebug();
    public boolean mAlwaysOpaque = false;
    public final BarBackgroundDrawable mBarBackground;
    public int mMode;
    public final String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class BarBackgroundDrawable extends Drawable {
        public boolean mAnimating;
        public int mColor;
        public int mColorStart;
        public long mEndTime;
        public Rect mFrame;
        public Drawable mGradient;
        public int mGradientAlpha;
        public int mGradientAlphaStart;
        public int mMode;
        public int mOpaqueDark;
        public int mOpaqueLight;
        public float mOverrideAlpha;
        public Paint mPaint;
        public int mSemiTransparent;
        public long mStartTime;
        public PorterDuffColorFilter mTintFilter;
        public int mTranslucentOpaque;
        public int mWarning;

        /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
        @Override // android.graphics.drawable.Drawable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void draw(android.graphics.Canvas r10) {
            /*
                Method dump skipped, instructions count: 332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.statusbar.phone.BarTransitions.BarBackgroundDrawable.draw(android.graphics.Canvas):void");
        }

        public int getColor() {
            return this.mColor;
        }

        public Rect getFrame() {
            return this.mFrame;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        public float getOverrideAlpha() {
            return this.mOverrideAlpha;
        }

        @Override // android.graphics.drawable.Drawable
        public final void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            this.mGradient.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public void setFrame(Rect rect) {
            this.mFrame = rect;
        }

        public void setOverrideAlpha(float f) {
            this.mOverrideAlpha = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setTint(int i) {
            PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
            PorterDuff.Mode mode = porterDuffColorFilter == null ? PorterDuff.Mode.SRC_IN : porterDuffColorFilter.getMode();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mTintFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getColor() != i) {
                this.mTintFilter = new PorterDuffColorFilter(i, mode);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintMode(PorterDuff.Mode mode) {
            PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
            int color = porterDuffColorFilter == null ? 0 : porterDuffColorFilter.getColor();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mTintFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getMode() != mode) {
                this.mTintFilter = new PorterDuffColorFilter(color, mode);
            }
            invalidateSelf();
        }
    }

    public BarTransitions(View view, int i) {
        this.mTag = "BarTransitions.".concat(view.getClass().getSimpleName());
        OplusBarBackgroundDrawable barBackground = getBarBackground(view.getContext(), i, view);
        this.mBarBackground = barBackground;
        view.setBackground(barBackground);
    }

    public static String modeToString$1(int i) {
        if (i == 4) {
            return "MODE_OPAQUE_DARK";
        }
        if (i == 1) {
            return "MODE_SEMI_TRANSPARENT";
        }
        if (i == 2) {
            return "MODE_TRANSLUCENT";
        }
        if (i == 3) {
            return "MODE_LIGHTS_OUT";
        }
        if (i == 0) {
            return "MODE_TRANSPARENT";
        }
        if (i == 5) {
            return "MODE_WARNING";
        }
        if (i == 6) {
            return "MODE_LIGHTS_OUT_TRANSPARENT";
        }
        if (i == 7) {
            return "MODE_OPAQUE_LIGHT";
        }
        if (i == 8) {
            return "MODE_SHADOW_TRANSPARENT";
        }
        if (i == 9) {
            return "MODE_TRANSLUCENT_OPAQUE_NAVIGATION_BARS";
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Unknown mode ", "BarTransitions");
        return "MODE_UNKNOWN";
    }

    public final void applyModeBackground(int i, int i2, boolean z) {
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m(this.mTag, ExifInterface$$ExternalSyntheticOutline1.m("applyModeBackground oldMode=", modeToString$1(i), " newMode=", modeToString$1(i2), " animate="), z);
        }
        BarBackgroundDrawable barBackgroundDrawable = this.mBarBackground;
        barBackgroundDrawable.getClass();
        if (((OplusBarBackgroundDrawable) barBackgroundDrawable).isNavBarDrawable) {
            z = false;
        }
        if (barBackgroundDrawable.mMode == i2) {
            return;
        }
        barBackgroundDrawable.mMode = i2;
        barBackgroundDrawable.mAnimating = z;
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            barBackgroundDrawable.mStartTime = jElapsedRealtime;
            barBackgroundDrawable.mEndTime = jElapsedRealtime + 200;
            barBackgroundDrawable.mGradientAlphaStart = barBackgroundDrawable.mGradientAlpha;
            barBackgroundDrawable.mColorStart = barBackgroundDrawable.mColor;
        }
        barBackgroundDrawable.invalidateSelf();
    }

    public abstract OplusBarBackgroundDrawable getBarBackground(Context context, int i, View view);

    public int getMode() {
        return this.mMode;
    }

    public abstract void onTransition(int i, int i2, boolean z);

    public void setAlwaysOpaque(boolean z) {
        this.mAlwaysOpaque = z;
    }

    public void setAutoDim(boolean z) {
    }

    public final void transitionTo(int i, boolean z) {
        boolean z2 = this.mAlwaysOpaque;
        if (z2 && (i == 1 || i == 2 || i == 0)) {
            i = 4;
        }
        if (z2 && i == 6) {
            i = 3;
        }
        int i2 = this.mMode;
        if (i2 == i) {
            return;
        }
        this.mMode = i;
        if (DEBUG) {
            Log.d(this.mTag, modeToString$1(i2) + " -> " + modeToString$1(i) + " animate=" + z);
        }
        onTransition(i2, this.mMode, z);
    }
}
