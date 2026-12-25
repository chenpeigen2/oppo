package com.android.systemui.accessibility;

import android.R;
import android.annotation.NonNull;
import android.graphics.Rect;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.accessibility.IMagnificationConnection;
import android.view.accessibility.IMagnificationConnectionCallback;
import android.view.accessibility.IRemoteMagnificationAnimationCallback;
import com.android.systemui.accessibility.MagnificationImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class MagnificationConnectionImpl extends IMagnificationConnection.Stub {
    private static final String TAG = "WindowMagnificationConnectionImpl";
    private IMagnificationConnectionCallback mConnectionCallback;
    private final Handler mHandler;
    private final Magnification mMagnification;

    public MagnificationConnectionImpl(@NonNull Magnification magnification, Handler handler) {
        this.mMagnification = magnification;
        this.mHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$disableWindowMagnification$3(int i, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        MagnificationImpl magnificationImpl = (MagnificationImpl) this.mMagnification;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationImpl.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            windowMagnificationController.mAnimationController.deleteWindowMagnification(iRemoteMagnificationAnimationCallback);
            magnificationImpl.notifyEnabledListeners(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$enableWindowMagnification$1(int i, float f, float f2, float f3, float f4, float f5, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        MagnificationImpl magnificationImpl = (MagnificationImpl) this.mMagnification;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationImpl.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            windowMagnificationController.mAnimationController.enableWindowMagnification(f, f2, f3, f4, f5, iRemoteMagnificationAnimationCallback);
            magnificationImpl.notifyEnabledListeners(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$moveWindowMagnifier$4(int i, float f, float f2) {
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) ((MagnificationImpl) this.mMagnification).mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            windowMagnificationController.moveWindowMagnifier(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$moveWindowMagnifierToPosition$5(int i, float f, float f2, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) ((MagnificationImpl) this.mMagnification).mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController == null || windowMagnificationController.mMirrorSurfaceView == null) {
            return;
        }
        WindowMagnificationAnimationController windowMagnificationAnimationController = windowMagnificationController.mAnimationController;
        int i2 = windowMagnificationAnimationController.mState;
        if (i2 == 1) {
            windowMagnificationAnimationController.mValueAnimator.setDuration(windowMagnificationAnimationController.mContext.getResources().getInteger(R.integer.config_shortAnimTime));
            windowMagnificationAnimationController.enableWindowMagnification(Float.NaN, f, f2, Float.NaN, Float.NaN, iRemoteMagnificationAnimationCallback);
        } else if (i2 == 3) {
            windowMagnificationAnimationController.sendAnimationCallback(false);
            windowMagnificationAnimationController.mAnimationCallback = iRemoteMagnificationAnimationCallback;
            windowMagnificationAnimationController.mValueAnimator.setDuration(windowMagnificationAnimationController.mContext.getResources().getInteger(R.integer.config_shortAnimTime));
            windowMagnificationAnimationController.setupEnableAnimationSpecs(Float.NaN, f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onFullscreenMagnificationActivationChanged$0(int i, boolean z) {
        MagnificationImpl magnificationImpl = (MagnificationImpl) this.mMagnification;
        FullscreenMagnificationController fullscreenMagnificationController = (FullscreenMagnificationController) magnificationImpl.mFullscreenMagnificationControllerSupplier.get(i);
        if (fullscreenMagnificationController != null) {
            fullscreenMagnificationController.onFullscreenMagnificationActivationChanged(z);
            magnificationImpl.notifyEnabledListeners(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onUserMagnificationScaleChanged$9(int i, int i2, float f) {
        MagnificationImpl magnificationImpl = (MagnificationImpl) this.mMagnification;
        SparseArray<Float> sparseArray = magnificationImpl.mUsersScales.get(i);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            magnificationImpl.mUsersScales.put(i, sparseArray);
        }
        if (sparseArray.contains(i2) && sparseArray.get(i2).floatValue() == f) {
            return;
        }
        sparseArray.put(i2, Float.valueOf(f));
        MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationImpl.mMagnificationSettingsSupplier.get(i2);
        if (magnificationSettingsController != null) {
            magnificationSettingsController.setMagnificationScale(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$removeMagnificationButton$7(int i) {
        MagnificationImpl magnificationImpl = (MagnificationImpl) this.mMagnification;
        magnificationImpl.mHandler.removeMessages(1);
        MagnificationModeSwitch magnificationModeSwitch = (MagnificationModeSwitch) magnificationImpl.mModeSwitchesController.mSwitchSupplier.get(i);
        if (magnificationModeSwitch == null) {
            return;
        }
        magnificationModeSwitch.removeButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$removeMagnificationSettingsPanel$8(int i) {
        MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) ((MagnificationImpl) this.mMagnification).mMagnificationSettingsSupplier.get(i);
        if (magnificationSettingsController != null) {
            magnificationSettingsController.mContext.unregisterComponentCallbacks(magnificationSettingsController);
            magnificationSettingsController.mWindowMagnificationSettings.hideSettingPanel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setScaleForWindowMagnification$2(int i, float f) {
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) ((MagnificationImpl) this.mMagnification).mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            windowMagnificationController.setScale(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMagnificationButton$6(int i, int i2) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = ((MagnificationImpl) this.mMagnification).mHandler;
        if (anonymousClass1.hasMessages(1)) {
            return;
        }
        anonymousClass1.sendMessageDelayed(anonymousClass1.obtainMessage(1, i, i2), 300L);
    }

    public void disableWindowMagnification(int i, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda8 magnificationConnectionImpl$$ExternalSyntheticLambda8 = new MagnificationConnectionImpl$$ExternalSyntheticLambda8();
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$2 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda8);
    }

    public void enableWindowMagnification(int i, float f, float f2, float f3, float f4, float f5, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda9 magnificationConnectionImpl$$ExternalSyntheticLambda9 = new MagnificationConnectionImpl$$ExternalSyntheticLambda9();
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$3 = f2;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$4 = f3;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$5 = f4;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$6 = f5;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$7 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda9);
    }

    public void moveWindowMagnifier(int i, float f, float f2) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda4 magnificationConnectionImpl$$ExternalSyntheticLambda4 = new MagnificationConnectionImpl$$ExternalSyntheticLambda4();
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$3 = f2;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda4);
    }

    public void moveWindowMagnifierToPosition(int i, float f, float f2, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda5 magnificationConnectionImpl$$ExternalSyntheticLambda5 = new MagnificationConnectionImpl$$ExternalSyntheticLambda5();
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$3 = f2;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$4 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda5);
    }

    public void onAccessibilityActionPerformed(int i) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onAccessibilityActionPerformed(i);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform an accessibility action is already performed", e);
            }
        }
    }

    public void onChangeMagnificationMode(int i, int i2) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onChangeMagnificationMode(i, i2);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform changing magnification mode", e);
            }
        }
    }

    public void onFullscreenMagnificationActivationChanged(int i, boolean z) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda3 magnificationConnectionImpl$$ExternalSyntheticLambda3 = new MagnificationConnectionImpl$$ExternalSyntheticLambda3();
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda3);
    }

    public void onMove(int i) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onMove(i);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform taking control by a user", e);
            }
        }
    }

    public void onPerformScaleAction(int i, float f, boolean z) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onPerformScaleAction(i, f, z);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform performing scale action", e);
            }
        }
    }

    public void onSourceBoundsChanged(int i, Rect rect) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onSourceBoundsChanged(i, rect);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform source bounds changed", e);
            }
        }
    }

    public void onUserMagnificationScaleChanged(int i, int i2, float f) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda0 magnificationConnectionImpl$$ExternalSyntheticLambda0 = new MagnificationConnectionImpl$$ExternalSyntheticLambda0();
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$2 = i2;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$3 = f;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda0);
    }

    public void onWindowMagnifierBoundsChanged(int i, Rect rect) {
        IMagnificationConnectionCallback iMagnificationConnectionCallback = this.mConnectionCallback;
        if (iMagnificationConnectionCallback != null) {
            try {
                iMagnificationConnectionCallback.onWindowMagnifierBoundsChanged(i, rect);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to inform bounds changed", e);
            }
        }
    }

    public void removeMagnificationButton(int i) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda1 magnificationConnectionImpl$$ExternalSyntheticLambda1 = new MagnificationConnectionImpl$$ExternalSyntheticLambda1(1);
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda1);
    }

    public void removeMagnificationSettingsPanel(int i) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda1 magnificationConnectionImpl$$ExternalSyntheticLambda1 = new MagnificationConnectionImpl$$ExternalSyntheticLambda1(0);
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda1);
    }

    public void setConnectionCallback(IMagnificationConnectionCallback iMagnificationConnectionCallback) {
        this.mConnectionCallback = iMagnificationConnectionCallback;
    }

    public void setScaleForWindowMagnification(int i, float f) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda2 magnificationConnectionImpl$$ExternalSyntheticLambda2 = new MagnificationConnectionImpl$$ExternalSyntheticLambda2();
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$2 = f;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda2);
    }

    public void showMagnificationButton(int i, int i2) {
        Handler handler = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda7 magnificationConnectionImpl$$ExternalSyntheticLambda7 = new MagnificationConnectionImpl$$ExternalSyntheticLambda7();
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$2 = i2;
        VarHandle.storeStoreFence();
        handler.post(magnificationConnectionImpl$$ExternalSyntheticLambda7);
    }
}
