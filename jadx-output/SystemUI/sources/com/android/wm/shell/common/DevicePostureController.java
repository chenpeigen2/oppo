package com.android.wm.shell.common;

import android.R;
import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.util.SparseIntArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DevicePostureController {
    public static final int DEVICE_POSTURE_CLOSED = 1;
    public static final int DEVICE_POSTURE_FLIPPED = 4;
    public static final int DEVICE_POSTURE_HALF_OPENED = 2;
    public static final int DEVICE_POSTURE_OPENED = 3;
    public static final int DEVICE_POSTURE_UNKNOWN = 0;
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private final List<OnDevicePostureChangedListener> mListeners = new ArrayList();
    private final SparseIntArray mDeviceStateToPostureMap = new SparseIntArray();
    private int mDevicePosture = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface DevicePostureInt {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDevicePostureChangedListener {
        void onDevicePostureChanged(int i);
    }

    public DevicePostureController(Context context, ShellInit shellInit, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        DevicePostureController$$ExternalSyntheticLambda1 devicePostureController$$ExternalSyntheticLambda1 = new DevicePostureController$$ExternalSyntheticLambda1();
        devicePostureController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(devicePostureController$$ExternalSyntheticLambda1, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDevicePostureChanged$1(OnDevicePostureChangedListener onDevicePostureChangedListener) {
        onDevicePostureChangedListener.onDevicePostureChanged(this.mDevicePosture);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(DeviceState deviceState) {
        onDevicePostureChanged(this.mDeviceStateToPostureMap.get(deviceState.getIdentifier(), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() throws Resources.NotFoundException, NumberFormatException {
        for (String str : this.mContext.getResources().getStringArray(R.array.config_displayWhiteBalanceHighLightAmbientBrightnessesStrong)) {
            String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            if (strArrSplit.length == 2) {
                try {
                    this.mDeviceStateToPostureMap.put(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                } catch (NumberFormatException unused) {
                }
            }
        }
        DeviceStateManager deviceStateManager = (DeviceStateManager) this.mContext.getSystemService(DeviceStateManager.class);
        if (deviceStateManager != null) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            DevicePostureController$$ExternalSyntheticLambda0 devicePostureController$$ExternalSyntheticLambda0 = new DevicePostureController$$ExternalSyntheticLambda0();
            devicePostureController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            deviceStateManager.registerCallback(shellExecutor, devicePostureController$$ExternalSyntheticLambda0);
        }
    }

    @VisibleForTesting
    public void onDevicePostureChanged(int i) {
        if (i == this.mDevicePosture) {
            return;
        }
        this.mDevicePosture = i;
        List<OnDevicePostureChangedListener> list = this.mListeners;
        DevicePostureController$$ExternalSyntheticLambda2 devicePostureController$$ExternalSyntheticLambda2 = new DevicePostureController$$ExternalSyntheticLambda2();
        devicePostureController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        list.forEach(devicePostureController$$ExternalSyntheticLambda2);
    }

    public void registerOnDevicePostureChangedListener(@NonNull OnDevicePostureChangedListener onDevicePostureChangedListener) {
        if (this.mListeners.contains(onDevicePostureChangedListener)) {
            return;
        }
        this.mListeners.add(onDevicePostureChangedListener);
        onDevicePostureChangedListener.onDevicePostureChanged(this.mDevicePosture);
    }

    public void unregisterOnDevicePostureChangedListener(@NonNull OnDevicePostureChangedListener onDevicePostureChangedListener) {
        this.mListeners.remove(onDevicePostureChangedListener);
    }
}
