package com.android.systemui.statusbar.policy;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.devicestate.DeviceStateUtil;
import android.util.SparseIntArray;
import com.android.app.tracing.ListenersTracing;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DevicePostureControllerImpl implements DevicePostureController {
    public DeviceState mCurrentDeviceState;
    public final List mSupportedStates;
    public final List mListeners = new CopyOnWriteArrayList();
    public int mCurrentDevicePosture = 0;
    public final SparseIntArray mDeviceStateToPostureMap = new SparseIntArray();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DevicePostureControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements DeviceStateManager.DeviceStateCallback {
        public /* synthetic */ DevicePostureControllerImpl this$0;

        public final void onDeviceStateChanged(DeviceState deviceState) {
            this.this$0.mCurrentDeviceState = deviceState;
            Assert.isMainThread();
            int i = this.this$0.mDeviceStateToPostureMap.get(deviceState.getIdentifier(), 0);
            DevicePostureControllerImpl devicePostureControllerImpl = this.this$0;
            if (i != devicePostureControllerImpl.mCurrentDevicePosture || i == 1000) {
                devicePostureControllerImpl.mCurrentDevicePosture = i;
                synchronized (devicePostureControllerImpl.mListeners) {
                    ListenersTracing listenersTracing = ListenersTracing.INSTANCE;
                    List list = this.this$0.mListeners;
                    DevicePostureControllerImpl$1$$ExternalSyntheticLambda0 devicePostureControllerImpl$1$$ExternalSyntheticLambda0 = new DevicePostureControllerImpl$1$$ExternalSyntheticLambda0();
                    devicePostureControllerImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    listenersTracing.forEachTraced(list, "DevicePostureControllerImpl", devicePostureControllerImpl$1$$ExternalSyntheticLambda0);
                }
            }
        }
    }

    public DevicePostureControllerImpl(Context context, DeviceStateManager deviceStateManager, Executor executor) throws Resources.NotFoundException, NumberFormatException {
        for (String str : context.getResources().getStringArray(R.array.config_displayWhiteBalanceHighLightAmbientBrightnessesStrong)) {
            String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            if (strArrSplit.length == 2) {
                try {
                    this.mDeviceStateToPostureMap.put(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.mSupportedStates = deviceStateManager.getSupportedDeviceStates();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(executor, anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        DevicePostureController.Callback callback = (DevicePostureController.Callback) obj;
        synchronized (this.mListeners) {
            ((CopyOnWriteArrayList) this.mListeners).add(callback);
        }
    }

    @Override // com.android.systemui.statusbar.policy.DevicePostureController
    public int getDevicePosture() {
        int i = this.mCurrentDevicePosture;
        return i == 1000 ? DeviceStateUtil.calculateBaseStateIdentifier(this.mCurrentDeviceState, this.mSupportedStates) : i;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        DevicePostureController.Callback callback = (DevicePostureController.Callback) obj;
        synchronized (this.mListeners) {
            ((CopyOnWriteArrayList) this.mListeners).remove(callback);
        }
    }
}
