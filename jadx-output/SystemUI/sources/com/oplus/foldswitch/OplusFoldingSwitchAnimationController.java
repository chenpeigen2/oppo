package com.oplus.foldswitch;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.OplusWindowManager;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.window.TransitionInfo;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.TransitionLog;
import com.oplus.transition.OplusShellLightOSTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusFoldingSwitchAnimationController {
    public static final int DEVICE_STATE_CLOSE = 0;
    public static final int DEVICE_STATE_CLOSE_ALL = 100;
    private static final Object DEVICE_STATE_LOCK = new Object();
    public static final int DEVICE_STATE_TENT = 1;
    private static final float FOLD_SWITCHING_ANIMATION_SCALE = 1.2f;
    public static final int FOLD_SWITCHING_TRANSITION_CLOSE = 1;
    public static final int FOLD_SWITCHING_TRANSITION_INVALID = -1;
    public static final int FOLD_SWITCHING_TRANSITION_OPEN = 2;
    private static final long RESET_TIME_OUT = 1500;
    public static final String TAG = "FSS_OplusFoldSwitchStateObserver";
    private Context mContext;
    private ShellExecutor mMainExecutor;
    private final OplusFoldSwitchStateObserver mFoldSwitchStateObserver = new OplusFoldSwitchStateObserver() { // from class: com.oplus.foldswitch.OplusFoldingSwitchAnimationController.1
        public void onFoldingSwitchStateChanged(Bundle bundle) {
            if (bundle.containsKey("FSS_deviceFolding")) {
                OplusFoldingSwitchAnimationController.this.updateDeviceFolding(bundle.getBoolean("FSS_deviceFolding"));
            }
        }
    };
    private final DeviceStateManager.DeviceStateCallback mDeviceStateCallback = new DeviceStateManager.DeviceStateCallback() { // from class: com.oplus.foldswitch.OplusFoldingSwitchAnimationController.2
        public void onDeviceStateChanged(DeviceState deviceState) {
            Log.d(OplusFoldingSwitchAnimationController.TAG, "onStateChanged: state = " + deviceState);
            if (deviceState == null) {
                return;
            }
            OplusFoldingSwitchAnimationController.this.setDeviceState(deviceState.getIdentifier());
        }
    };
    private boolean mDeviceFolding = false;
    private int mDeviceState = -1;
    private final OplusWindowManager mOplusWindowManager = new OplusWindowManager();

    public OplusFoldingSwitchAnimationController(Context context, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        registerDeviceStateCallback();
    }

    private boolean isFoldedDeviceState(int i) {
        return i == 0 || i == 1 || i == 100;
    }

    private boolean isFoldedState(int i) {
        return TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isFlipDevice() && isFoldedDeviceState(i);
    }

    private void registerDeviceStateCallback() {
        ((DeviceStateManager) this.mContext.getSystemService("device_state")).registerCallback(this.mMainExecutor, this.mDeviceStateCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceState(int i) {
        synchronized (DEVICE_STATE_LOCK) {
            this.mDeviceState = i;
        }
    }

    private void setScale(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, TransitionInfo transitionInfo, int i, int i2) {
        if (getFoldChangeType(transitionInfo) == 2) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            matrix.setScale(FOLD_SWITCHING_ANIMATION_SCALE, FOLD_SWITCHING_ANIMATION_SCALE);
            matrix.getValues(fArr);
            float f = i * (-0.100000024f);
            float f2 = i2 * (-0.100000024f);
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("setScale: x = ", f, ", y = ", f2, ", startWidth = ");
            sbM.append(i);
            sbM.append(", startHeight = ");
            sbM.append(i2);
            Log.d(TAG, sbM.toString());
            transaction.setPosition(surfaceControl, f, f2);
            transaction.setMatrix(surfaceControl, fArr[0], fArr[3], fArr[1], fArr[4]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDeviceFolding(boolean z) {
        if (this.mDeviceFolding == z) {
            return;
        }
        Log.d(TAG, "updateDeviceFolding old = " + this.mDeviceFolding + ", new = " + z);
        this.mDeviceFolding = z;
    }

    public boolean cancelAnimationIfNeedWhenFolding(TransitionInfo transitionInfo) {
        int foldChangeType = getFoldChangeType(transitionInfo);
        Log.d(TAG, "cancelAnimationIfNeedWhenFolding: foldChangeType = " + foldChangeType);
        return !((transitionInfo.getFlags() & 1024) == 0 || foldChangeType == 2) || foldChangeType == 1;
    }

    public boolean getDeviceFolded() {
        boolean zIsFoldedState;
        synchronized (DEVICE_STATE_LOCK) {
            zIsFoldedState = isFoldedState(this.mDeviceState);
        }
        return zIsFoldedState;
    }

    public boolean getDeviceFolding() {
        TransitionLog.debug("getDeviceFolding: mDeviceFolding = " + this.mDeviceFolding);
        return this.mDeviceFolding;
    }

    public Animation[] getDeviceFoldingRotationAnimations(int i, int i2, int i3, int i4, int i5) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getDeviceFoldingRotationAnimations ==> delta =:", i, i2, ",originWidth =:", ",originHeight =:");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ",finalWidth =:", ",finalHeight =:", sbM);
        sbM.append(i5);
        TransitionLog.debug(sbM.toString());
        PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        Animation[] animationArr = new Animation[2];
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setFillBefore(true);
        animationSet.setFillAfter(true);
        animationSet.setFillEnabled(true);
        animationSet.addAnimation(new AlphaAnimation(this, 1.0f, 0.0f, 100) { // from class: com.oplus.foldswitch.OplusFoldingSwitchAnimationController.3
            final /* synthetic */ int val$rotateExitDuration;

            {
                this.val$rotateExitDuration = i;
                setDuration(i);
            }
        });
        animationSet.setStartOffset(100L);
        AnimationSet animationSet2 = new AnimationSet(false);
        animationSet2.setFillBefore(true);
        animationSet2.setFillAfter(true);
        animationSet2.setFillEnabled(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(600L);
        alphaAnimation.setInterpolator(pathInterpolator);
        Animation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, i4, i5), new Rect(0, 0, i4, i5));
        clipRectAnimation.setDuration(600L);
        animationSet2.addAnimation(clipRectAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(FOLD_SWITCHING_ANIMATION_SCALE, 1.0f, FOLD_SWITCHING_ANIMATION_SCALE, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setInterpolator(pathInterpolator2);
        animationSet2.addAnimation(alphaAnimation);
        if (!getDeviceFolded()) {
            animationSet2.addAnimation(scaleAnimation);
        }
        boolean z = OplusShellLightOSTransition.IS_LIGHTOS;
        TransitionAnimationUtil.setAnimationHasRoundedCorners(animationSet, !z);
        TransitionAnimationUtil.setAnimationHasRoundedCorners(animationSet2, !z);
        animationArr[0] = animationSet;
        animationArr[1] = animationSet2;
        return animationArr;
    }

    public int getFoldChangeType(TransitionInfo transitionInfo) {
        return ReflectionHelper.oplusTransitionExtendedInfoGetFoldChangeType(transitionInfo);
    }

    public void initAnimLayerWhenFolding(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, TransitionInfo transitionInfo, int i, int i2) {
        setScale(transaction, surfaceControl, transitionInfo, i, i2);
    }

    public void registerOplusFoldSwitchStateObserver() {
        try {
            this.mOplusWindowManager.registerFoldSwitchStateObserver(this.mFoldSwitchStateObserver);
        } catch (RemoteException e) {
            Log.d(TAG, "failed to register fold switch observer, error = " + e);
        }
    }

    public boolean skipDefaultTransitionIfNeed(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        int foldChangeType = getFoldChangeType(transitionInfo);
        if ((transitionInfo.getFlags() & 1024) == 0 || foldChangeType != 2 || !change.hasFlags(512)) {
            return false;
        }
        Log.d(TAG, "skip DefaultTransition");
        return true;
    }

    public void unregisterOplusFoldSwitchStateObserver() {
        try {
            this.mOplusWindowManager.unregisterFoldSwitchStateObserver(this.mFoldSwitchStateObserver);
        } catch (RemoteException e) {
            Log.d(TAG, "failed to unregister fold switch observer, error = " + e);
        }
    }
}
