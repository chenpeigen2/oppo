package com.oplus.posteffect;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import com.oplus.posteffect.manager.BlurDrawableManager;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Blur {
    public static final List<HardwareBuffer> blurBuffers(Context context, List<HardwareBuffer> list, float f) {
        BlurDrawableManager companion = BlurDrawableManager.Companion.getInstance(context);
        int size = list.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = f;
        }
        return companion.blurBuffers(list, fArr);
    }

    public static final int getBlurFrequency(Context context) {
        return BlurDrawableManager.Companion.getInstance(context).getBlurFrequency();
    }

    public static final void initBlur(Context context) {
        BlurDrawableManager.Companion.getInstance(context).init();
    }

    public static final boolean isBlurPreemptive(Context context) {
        return BlurDrawableManager.Companion.getInstance(context).windowBlurPreemptive;
    }

    public static final void pauseWindowBlur(Context context) {
        BlurDrawableManager.Companion.getInstance(context).pauseWindowBlur();
    }

    public static final void resumeWindowBlur(Context context) {
        BlurDrawableManager.Companion.getInstance(context).resumeWindowBlur();
    }

    public static final void setBlurFrequency(Context context, int i) {
        BlurDrawableManager.Companion.getInstance(context).setBlurFrequency(i);
    }

    public static final void setBlurPreemptive(Context context, boolean z) {
        BlurDrawableManager.Companion.getInstance(context).setPreemptive(z);
    }

    public static final void setCaptureTarget(Context context, String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i) {
        if (StringsKt__StringsKt.isBlank(str)) {
            Path$$ExternalSyntheticBUOutline0.m("Capture target window name must not be blank");
        } else {
            BlurDrawableManager.Companion.getInstance(context).setCaptureTarget(str, surfaceControl, rect, z, i);
        }
    }

    public static /* synthetic */ void setCaptureTarget$default(Context context, String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i) {
        if ((i & 8) != 0) {
            rect = new Rect();
        }
        Rect rect2 = rect;
        if ((i & 16) != 0) {
            z = false;
        }
        setCaptureTarget(context, str, surfaceControl, rect2, z, 2);
    }

    public static final void updateCapture(Context context, SurfaceControl surfaceControl) {
        BlurDrawableManager.Companion.getInstance(context).updateCapture(surfaceControl);
    }

    public static final void setCaptureTarget(Context context, String str, SurfaceControl surfaceControl, Rect rect) {
        setCaptureTarget$default(context, str, surfaceControl, rect, false, 48);
    }

    public static final void setCaptureTarget(Context context, String str, SurfaceControl surfaceControl, Rect rect, boolean z) {
        setCaptureTarget$default(context, str, surfaceControl, rect, z, 32);
    }

    public static final void setCaptureTarget(Context context, String str, SurfaceControl surfaceControl) {
        setCaptureTarget$default(context, str, surfaceControl, null, false, 56);
    }

    public static final List<HardwareBuffer> blurBuffers(Context context, List<HardwareBuffer> list, float[] fArr) {
        return BlurDrawableManager.Companion.getInstance(context).blurBuffers(list, fArr);
    }
}
