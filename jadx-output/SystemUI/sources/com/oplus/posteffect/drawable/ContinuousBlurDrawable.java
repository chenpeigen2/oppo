package com.oplus.posteffect.drawable;

import android.content.Context;
import android.view.SurfaceControl;
import android.view.View;
import com.oplus.posteffect.BlurParam;
import com.oplus.posteffect.ForegroundBlurParam;
import com.oplus.posteffect.interfaces.IBlurable;
import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.posteffect.manager.BlurStateListener;
import com.oplus.posteffect.util.Log;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ContinuousBlurDrawable extends BlendDrawable implements IBlurable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ContinuousBlurDrawable";
    private final Lazy blurDrawableManager$delegate;
    private final BlurStateListener blurStateListener;
    private final AtomicBoolean exclusive;
    public boolean isRegistered;
    private final SurfaceControl surfaceControl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ContinuousBlurDrawable(SurfaceControl surfaceControl, Context context, boolean z) {
        super(context, z);
        this.surfaceControl = surfaceControl;
        this.exclusive = new AtomicBoolean(false);
        this.blurDrawableManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.drawable.ContinuousBlurDrawable$blurDrawableManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final BlurDrawableManager invoke() {
                return BlurDrawableManager.Companion.getInstance(this.this$0.getAppContext());
            }
        });
        ContinuousBlurDrawable$blurStateListener$1 continuousBlurDrawable$blurStateListener$1 = new ContinuousBlurDrawable$blurStateListener$1();
        continuousBlurDrawable$blurStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.blurStateListener = continuousBlurDrawable$blurStateListener$1;
    }

    private final BlurDrawableManager getBlurDrawableManager() {
        return (BlurDrawableManager) this.blurDrawableManager$delegate.getValue();
    }

    private final boolean setForeColorParams(ForegroundBlurParam foregroundBlurParam) {
        boolean zAreEqual = Intrinsics.areEqual(getForegroundBlurParams(), foregroundBlurParam);
        boolean z = !zAreEqual;
        if (!zAreEqual) {
            setForegroundBlurParams(foregroundBlurParam);
            invalidate();
        }
        return z;
    }

    private final void setShaderBlendTypeValue(int i) {
        synchronized (getDataLock()) {
            if (getEnableShader()) {
                getDrawableShader().setEnableBlend((i == 0 || i == 2) ? false : true);
                if (this.isRegistered) {
                    invalidate();
                }
            }
        }
    }

    public final void addBlurDrawable() {
        if (Log.DEBUG) {
            Log.d(TAG, "addBlurDrawable sfc=" + this.surfaceControl);
        }
        if (this.isRegistered) {
            return;
        }
        getBlurDrawableManager().addBlurDrawable(this.surfaceControl, getDrawableId(), getDrawingParam(), this.exclusive.get(), this.blurStateListener, getEnableShader());
        if (Log.DEBUG) {
            setShaderBlendTypeValue(BlurDrawableManager.Companion.getSBlendTypeValue());
        }
        this.isRegistered = true;
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public BlurParam getBlurParams() {
        BlurParam blurParamDetachedCopy$app_sdk_release;
        synchronized (getDataLock()) {
            blurParamDetachedCopy$app_sdk_release = getDrawingParam().detachedCopy$app_sdk_release();
        }
        return blurParamDetachedCopy$app_sdk_release;
    }

    public final SurfaceControl getSurfaceControl() {
        return this.surfaceControl;
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable
    public View getWindowOwnerView() {
        return super.getWindowOwnerView();
    }

    public void onBlurDrawableRemoved() {
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable
    public void onPositionStateChanged(PositionState positionState, PositionState positionState2) {
        if (getCurPositionState() == PositionState.LOST) {
            removeBlurDrawable(false);
        } else if (getDrawingParam().getBlurRadius() > 0) {
            addBlurDrawable();
        }
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable
    public final boolean preDrawContent() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (super.preDrawContent()) {
            if (this.isRegistered) {
                return true;
            }
            releaseDrawingBitmap();
            releaseDrawableBitmapShader();
        }
        return false;
    }

    public final void removeBlurDrawable(boolean z) {
        if (this.isRegistered) {
            if (!z) {
                getBlurDrawableManager().removeBlurDrawable(getDrawableId());
            }
            if (getDrawingParam().getBlurRadius() > 0) {
                getCurPosition().set(BaseDrawableKt.getLOST_POSITION_RECT());
                setCurPositionState(PositionState.LOST);
            } else {
                clearContent();
            }
            this.isRegistered = false;
            onBlurDrawableRemoved();
            resetBlurUpdateFlagForPath();
        }
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public void setBlurParams(BlurParam blurParam) {
        setBlurParams(blurParam, null);
    }

    public final void setBlurParamsInternal(BlurParam blurParam, ForegroundBlurParam foregroundBlurParam, boolean z) {
        synchronized (getDataLock()) {
            try {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                boolean z2 = true;
                ref$BooleanRef.element = true;
                boolean foreColorParams = setForeColorParams(foregroundBlurParam);
                if (!Intrinsics.areEqual(getDrawingParam(), blurParam) || foreColorParams) {
                    if (getEnableShader()) {
                        ref$BooleanRef.element = getDrawingParam().isDiffBlur(blurParam);
                        if (getDrawingParam().getBaseParam().getZoomScale() != blurParam.getBaseParam().getZoomScale()) {
                            setMatrixDirty(true);
                        }
                        if (getDrawingParam().isDiffBlend(blurParam) || foreColorParams) {
                            getDrawableShader().setBgAndFgBlendParams(blurParam.getBlendParam(), getForegroundBlurParams());
                        }
                        invalidate();
                    }
                    getDrawingParam().copyFrom(blurParam);
                    if (getDrawingParam().getBlurRadius() <= 0) {
                        z2 = false;
                    }
                    if (!z2) {
                        invalidate();
                        Log.w(TAG, "[setBlurParamsInternal] drawable " + getDrawableId() + " blurRadius is 0, removeBlurDrawable");
                        removeBlurDrawable(false);
                        releasePendingBitmap();
                        return;
                    }
                    if (Log.DEBUG) {
                        Log.d(TAG, "[setBlurParamsInternal] drawable=" + getDrawableId() + " params=" + getDrawingParam() + " requestUpdate=" + ref$BooleanRef.element);
                    }
                    syncBlurParams(ref$BooleanRef.element, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public void setBlurParamsSync(BlurParam blurParam) {
        setBlurParamsInternal(blurParam, null, true);
    }

    public final void setExclusive(boolean z) {
        synchronized (getDataLock()) {
            if (this.exclusive.compareAndSet(!z, z) && Log.DEBUG) {
                Log.d(TAG, "[setExclusive] drawable=" + getDrawableId() + " isExclusive=" + z);
            }
        }
    }

    public final void syncBlurParams(boolean z, boolean z2) {
        if (this.isRegistered) {
            if (z) {
                getBlurDrawableManager().updateDrawableParams(getDrawableId(), new BlurDrawableManager.FloatArrayWrapper(getDrawingParam().toFloatArray(getEnableShader())), this.exclusive.get(), z2);
            }
        } else {
            if (getCurPositionState() == PositionState.LOST || getDrawingParam().getBlurRadius() <= 0) {
                return;
            }
            addBlurDrawable();
        }
    }

    public final void setBlurParams(BlurParam blurParam, ForegroundBlurParam foregroundBlurParam) {
        setBlurParamsInternal(blurParam, foregroundBlurParam, false);
    }

    public final void setBlurParamsSync(BlurParam blurParam, ForegroundBlurParam foregroundBlurParam) {
        setBlurParamsInternal(blurParam, foregroundBlurParam, true);
    }
}
