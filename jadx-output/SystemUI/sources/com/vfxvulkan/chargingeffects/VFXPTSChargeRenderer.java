package com.vfxvulkan.chargingeffects;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.particlesystemcore.VFXPTSRender;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VFXPTSChargeRenderer extends VFXPTSRender {
    public static final String mChargingVersion = "[ChargingEffects-0.1.14]";
    private final String TAG;
    private boolean chargingArgsChanged;
    private volatile int mChargingType;
    private boolean mIsRunInLoop;

    public VFXPTSChargeRenderer(Context context, int i) {
        super(context, i);
        this.TAG = getClass().getSimpleName();
        this.mVulkanNativeSceneHandle = 0L;
        this.mChargingType = 0;
        this.mIsRunInLoop = false;
        this.chargingArgsChanged = false;
    }

    private static native void nativeDestroyScene(long j);

    private static native void nativeDraw(long j, float f);

    private native void nativeExitAnimation(long j);

    private static native long nativeSceneInit(Surface surface, int i, int i2, boolean z, float f);

    private native void nativeSetChargingType(long j, int i);

    @Override // com.oplus.particlesystemcore.VFXPTSRender
    public long createScene(Surface surface, int i) {
        Trace.beginSection("chargeSceneInit");
        long jNativeSceneInit = nativeSceneInit(surface, this.mSceneDefine, this.mChargingType, this.mIsRunInLoop, this.mDensityScale);
        Trace.endSection();
        return jNativeSceneInit;
    }

    @Override // com.oplus.particlesystemcore.VFXPTSRender
    public void drawFrame(float f) {
        if (this.chargingArgsChanged) {
            updateChargingType();
        }
        nativeDraw(this.mVulkanNativeSceneHandle, f);
    }

    public void exitAnimation() {
        long j = this.mVulkanNativeSceneHandle;
        if (j != 0) {
            nativeExitAnimation(j);
        }
    }

    @Override // com.oplus.particlesystemcore.VFXPTSRender
    public void onDestroy() {
        nativeDestroyScene(this.mVulkanNativeSceneHandle);
        this.mVulkanNativeSceneHandle = 0L;
    }

    public void setChargingType(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "setChargingType: ", this.TAG);
        if (this.mChargingType == i) {
            return;
        }
        this.mChargingType = i;
        this.chargingArgsChanged = true;
    }

    public void setChargingTypeAndRunFromLoopFlag(int i, boolean z) {
        this.mChargingType = i;
        this.mIsRunInLoop = z;
        this.chargingArgsChanged = false;
    }

    public void updateChargingType() {
        long j = this.mVulkanNativeSceneHandle;
        if (j != 0) {
            nativeSetChargingType(j, this.mChargingType);
        } else {
            Log.i(this.TAG, "updateChargingType[" + this.mChargingType + "]:NativeInstance not created");
        }
        this.chargingArgsChanged = false;
    }
}
