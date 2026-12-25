package com.oplus.posteffect;

import android.content.Context;
import android.view.SurfaceControl;
import com.oplus.posteffect.drawable.ContinuousBlurDrawable;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.util.Log;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BlurDrawable extends ContinuousBlurDrawable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BlurDrawable";
    private Function1 onRemovedAction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public BlurDrawable(SurfaceControl surfaceControl, Context context, boolean z, Function1 function1) {
        super(surfaceControl, context, true);
        this.onRemovedAction = function1;
    }

    public BlurDrawable copy(Context context) {
        BlurDrawable blurDrawable = new BlurDrawable(context, getSurfaceControl());
        blurDrawable.setPathType(getPathType());
        blurDrawable.setSmoothCornerWeight(getSmoothCornerWeight());
        blurDrawable.setBounds(getBounds());
        synchronized (getDataLock()) {
            BlurParam drawingParam = getDrawingParam();
            ForegroundBlurParam foregroundBlurParams = getForegroundBlurParams();
            blurDrawable.setBlurParams(drawingParam, foregroundBlurParams != null ? foregroundBlurParams.copy(foregroundBlurParams.blendMode, foregroundBlurParams.blendColorA, foregroundBlurParams.blendColorB) : null);
            blurDrawable.setPaintAlpha(getPaintAlpha());
            blurDrawable.setPositionDrawThresholdPx(getPositionDrawThresholdPx());
            CornerParams cornerParams = new CornerParams(7);
            cornerParams.copyFrom(getDrawableShader().getCornerParams());
            blurDrawable.setCornerParams(cornerParams);
            blurDrawable.getDrawableShader().copyAllEffectsFrom(getDrawableShader());
        }
        if (Log.DEBUG) {
            Log.d(TAG, "[copy] " + getDrawableId() + " -> " + blurDrawable.getDrawableId());
        }
        return blurDrawable;
    }

    public final Function1 getOnRemovedAction() {
        return this.onRemovedAction;
    }

    @Override // com.oplus.posteffect.drawable.ContinuousBlurDrawable
    public final void onBlurDrawableRemoved() {
        Function1 function1 = this.onRemovedAction;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public final void setOnRemovedAction(Function1 function1) {
        this.onRemovedAction = function1;
    }

    public /* synthetic */ BlurDrawable(Context context, SurfaceControl surfaceControl) {
        this(surfaceControl, context, true, null);
    }
}
