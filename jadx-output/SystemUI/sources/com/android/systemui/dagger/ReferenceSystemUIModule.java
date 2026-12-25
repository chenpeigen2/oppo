package com.android.systemui.dagger;

import android.content.Context;
import android.hardware.SensorPrivacyManager;
import android.util.SparseBooleanArray;
import com.android.systemui.CoreStartable;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.recents.Recents;
import com.android.systemui.recents.RecentsImplementation;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.SensorPrivacyController;
import com.android.systemui.statusbar.policy.SensorPrivacyControllerImpl;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ReferenceSystemUIModule {
    public static DeviceProvisionedController bindDeviceProvisionedController(DeviceProvisionedControllerImpl deviceProvisionedControllerImpl) {
        deviceProvisionedControllerImpl.init();
        return deviceProvisionedControllerImpl;
    }

    public static Optional<MinModeManager> bindMinModeManager(Provider provider) {
        return Optional.of((MinModeManager) provider.get());
    }

    public static boolean provideAllowNotificationLongPress() {
        return true;
    }

    public static IndividualSensorPrivacyController provideIndividualSensorPrivacyController(SensorPrivacyManager sensorPrivacyManager, UserTracker userTracker) {
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = new IndividualSensorPrivacyControllerImpl();
        individualSensorPrivacyControllerImpl.mSoftwareToggleState = new SparseBooleanArray();
        individualSensorPrivacyControllerImpl.mHardwareToggleState = new SparseBooleanArray();
        individualSensorPrivacyControllerImpl.mCallbacks = new ListenerSet();
        individualSensorPrivacyControllerImpl.mSensorPrivacyManager = sensorPrivacyManager;
        individualSensorPrivacyControllerImpl.mUserTracker = userTracker;
        VarHandle.storeStoreFence();
        IndividualSensorPrivacyControllerImpl.AnonymousClass1 anonymousClass1 = new IndividualSensorPrivacyControllerImpl.AnonymousClass1();
        anonymousClass1.this$0 = individualSensorPrivacyControllerImpl;
        VarHandle.storeStoreFence();
        sensorPrivacyManager.addSensorPrivacyListener(anonymousClass1);
        for (int i = 0; i < 2; i++) {
            int i2 = IndividualSensorPrivacyControllerImpl.SENSORS[i];
            boolean zIsSensorPrivacyEnabled = individualSensorPrivacyControllerImpl.mSensorPrivacyManager.isSensorPrivacyEnabled(1, i2);
            boolean zIsSensorPrivacyEnabled2 = individualSensorPrivacyControllerImpl.mSensorPrivacyManager.isSensorPrivacyEnabled(2, i2);
            individualSensorPrivacyControllerImpl.mSoftwareToggleState.put(i2, zIsSensorPrivacyEnabled);
            individualSensorPrivacyControllerImpl.mHardwareToggleState.put(i2, zIsSensorPrivacyEnabled2);
        }
        return individualSensorPrivacyControllerImpl;
    }

    public static String provideLeakReportEmail() {
        return "";
    }

    public static Recents provideRecents(Context context, RecentsImplementation recentsImplementation, CommandQueue commandQueue) {
        Recents recents = new Recents();
        recents.mContext = context;
        recents.mImpl = recentsImplementation;
        recents.mCommandQueue = commandQueue;
        VarHandle.storeStoreFence();
        return recents;
    }

    public static SensorPrivacyController provideSensorPrivacyController(SensorPrivacyManager sensorPrivacyManager) {
        SensorPrivacyControllerImpl sensorPrivacyControllerImpl = new SensorPrivacyControllerImpl();
        sensorPrivacyControllerImpl.mListeners = new ArrayList(1);
        sensorPrivacyControllerImpl.mLock = new Object();
        VarHandle.storeStoreFence();
        sensorPrivacyControllerImpl.mSensorPrivacyEnabled = sensorPrivacyManager.isAllSensorPrivacyEnabled();
        sensorPrivacyManager.addAllSensorPrivacyListener(sensorPrivacyControllerImpl);
        return sensorPrivacyControllerImpl;
    }

    public static Set<Class<? extends CoreStartable>> providesStatusBarStateControllerDeps() {
        return Set.of(CentralSurfaces.class);
    }
}
