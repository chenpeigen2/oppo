package com.android.systemui.statusbar.policy;

import android.hardware.SensorPrivacyManager;
import android.util.ArraySet;
import android.util.SparseBooleanArray;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.util.ListenerSet;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IndividualSensorPrivacyControllerImpl implements IndividualSensorPrivacyController {
    public static final int[] SENSORS = {2, 1};
    public ListenerSet mCallbacks;
    public SparseBooleanArray mHardwareToggleState;
    public SensorPrivacyManager mSensorPrivacyManager;
    public SparseBooleanArray mSoftwareToggleState;
    public UserTracker mUserTracker;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mCallbacks.addIfAbsent((IndividualSensorPrivacyController.Callback) obj);
    }

    public final boolean isSensorBlocked(int i) {
        return this.mSoftwareToggleState.get(i, false) || this.mHardwareToggleState.get(i, false);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((IndividualSensorPrivacyController.Callback) obj);
    }

    public final void setSensorBlocked(int i, int i2, boolean z) {
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "IndividualSensorPrivacyController", FloatList$$ExternalSyntheticOutline0.m("setSensorBlocked: source=", i, i2, ", sensor=", ", blocked="), z);
        this.mSensorPrivacyManager.setSensorPrivacyForProfileGroup(i, i2, z, this.mUserTracker.getUserId());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
        public /* synthetic */ IndividualSensorPrivacyControllerImpl this$0;

        public final void onSensorPrivacyChanged(SensorPrivacyManager.OnSensorPrivacyChangedListener.SensorPrivacyChangedParams sensorPrivacyChangedParams) {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = this.this$0;
            int sensor = sensorPrivacyChangedParams.getSensor();
            int toggleType = sensorPrivacyChangedParams.getToggleType();
            boolean zIsEnabled = sensorPrivacyChangedParams.isEnabled();
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "IndividualSensorPrivacyController", FloatList$$ExternalSyntheticOutline0.m("onSensorPrivacyChanged: sensor=", sensor, toggleType, ", toggleType=", ", enabled="), zIsEnabled);
            if (toggleType == 1) {
                individualSensorPrivacyControllerImpl.mSoftwareToggleState.put(sensor, zIsEnabled);
            } else if (toggleType == 2) {
                individualSensorPrivacyControllerImpl.mHardwareToggleState.put(sensor, zIsEnabled);
            }
            Iterator it = new ArraySet(individualSensorPrivacyControllerImpl.mCallbacks).iterator();
            while (it.hasNext()) {
                ((IndividualSensorPrivacyController.Callback) it.next()).onSensorBlockedChanged(sensor, individualSensorPrivacyControllerImpl.isSensorBlocked(sensor));
            }
        }

        public final void onSensorPrivacyChanged(int i, boolean z) {
        }
    }
}
