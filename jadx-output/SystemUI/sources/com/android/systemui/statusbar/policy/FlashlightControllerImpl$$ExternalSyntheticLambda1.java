package com.android.systemui.statusbar.policy;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlashlightControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashlightControllerImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ FlashlightControllerImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.$r8$classId) {
            case 0:
                FlashlightControllerImpl flashlightControllerImpl = this.f$0;
                int i = this.f$1;
                if (flashlightControllerImpl.mCameraId.get() == null) {
                    return;
                }
                synchronized (flashlightControllerImpl) {
                    if (flashlightControllerImpl.mFlashlightLevel != i) {
                        try {
                            CameraManager cameraManager = flashlightControllerImpl.mCameraManager;
                            String str = (String) flashlightControllerImpl.mCameraId.get();
                            if (FlashlightControllerImpl.mStrengthMaxLevel.get() > 4) {
                                if (i == 1) {
                                    i = 1;
                                } else if (i == 2) {
                                    i = 6;
                                } else if (i == 3) {
                                    i = 16;
                                } else if (i == 4) {
                                    i = 26;
                                } else if (i == 6) {
                                    i = 2;
                                } else if (i == 16) {
                                    i = 3;
                                } else if (i == 26) {
                                    i = 4;
                                }
                            }
                            cameraManager.turnOnTorchWithStrengthLevel(str, i);
                        } catch (CameraAccessException e) {
                            Log.e("FlashlightController", "Couldn't set level", e);
                            z = true;
                        } catch (IllegalArgumentException e2) {
                            Log.e("FlashlightController", "Couldn't set level is IllegalArgumentException", e2);
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    flashlightControllerImpl.dispatchListeners(1, false);
                    return;
                }
                return;
            default:
                FlashlightControllerImpl flashlightControllerImpl2 = this.f$0;
                int i2 = this.f$1;
                if (flashlightControllerImpl2.mCameraId.get() == null) {
                    return;
                }
                synchronized (flashlightControllerImpl2) {
                    try {
                        LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "turnOnTorchWithStrengthLevel");
                        flashlightControllerImpl2.mCameraManager.turnOnTorchWithStrengthLevel((String) flashlightControllerImpl2.mCameraId.get(), i2);
                    } catch (CameraAccessException e3) {
                        Log.e("FlashlightController", "Couldn't set level", e3);
                        z2 = true;
                    } catch (IllegalArgumentException e4) {
                        Log.e("FlashlightController", "Couldn't set level is IllegalArgumentException", e4);
                    }
                    z2 = false;
                }
                if (z2) {
                    flashlightControllerImpl2.dispatchListeners(1, false);
                    return;
                }
                return;
        }
    }
}
