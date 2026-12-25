package com.android.systemui.statusbar.policy;

import android.hardware.camera2.CameraAccessException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FlashlightControllerImpl$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ FlashlightControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        FlashlightControllerImpl flashlightControllerImpl = this.f$0;
        boolean z2 = this.f$1;
        if (flashlightControllerImpl.mCameraId.get() == null) {
            return;
        }
        synchronized (flashlightControllerImpl) {
            if (flashlightControllerImpl.mFlashlightEnabled != z2) {
                try {
                    flashlightControllerImpl.mCameraManager.setTorchMode((String) flashlightControllerImpl.mCameraId.get(), z2);
                } catch (CameraAccessException e) {
                    Log.e("FlashlightController", "Couldn't set torch mode", e);
                    z = true;
                } catch (IllegalArgumentException e2) {
                    Log.e("FlashlightController", "Couldn't set torch mode is IllegalArgumentException", e2);
                }
                z = false;
            } else {
                z = false;
            }
        }
        if (z) {
            flashlightControllerImpl.dispatchListeners(1, false);
        }
    }
}
