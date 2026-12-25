package com.android.systemui.smartspace.preconditions;

import android.util.Log;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController$preconditionListener$1;
import com.android.systemui.smartspace.SmartspacePrecondition;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenPrecondition implements SmartspacePrecondition {
    private final DeviceProvisionedController deviceProvisionedController;
    private final LockscreenPrecondition$deviceProvisionedListener$1 deviceProvisionedListener;
    public boolean deviceReady;
    private final Execution execution;
    private Set<SmartspacePrecondition.Listener> listeners = new LinkedHashSet();

    public LockscreenPrecondition(DeviceProvisionedController deviceProvisionedController, Execution execution) {
        this.deviceProvisionedController = deviceProvisionedController;
        this.execution = execution;
        LockscreenPrecondition$deviceProvisionedListener$1 lockscreenPrecondition$deviceProvisionedListener$1 = new LockscreenPrecondition$deviceProvisionedListener$1();
        lockscreenPrecondition$deviceProvisionedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceProvisionedListener = lockscreenPrecondition$deviceProvisionedListener$1;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) lockscreenPrecondition$deviceProvisionedListener$1);
        updateDeviceReadiness();
    }

    @Override // com.android.systemui.smartspace.SmartspacePrecondition
    public void addListener(SmartspacePrecondition.Listener listener) {
        synchronized (this.listeners) {
            this.listeners.add(listener);
        }
        CommunalSmartspaceController communalSmartspaceController = ((CommunalSmartspaceController$preconditionListener$1) listener).this$0;
        if (communalSmartspaceController.session != null || !communalSmartspaceController.hasActiveSessionListeners()) {
            communalSmartspaceController.reloadSmartspace();
        } else {
            Log.d("CommunalSmartspaceCtrlr", "Precondition criteria changed. Attempting to connect session.");
            communalSmartspaceController.connectSession();
        }
    }

    public final boolean conditionsMet() {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        return this.deviceReady;
    }

    public final boolean getDeviceReady() {
        return this.deviceReady;
    }

    @Override // com.android.systemui.smartspace.SmartspacePrecondition
    public void removeListener(SmartspacePrecondition.Listener listener) {
        synchronized (this.listeners) {
            this.listeners.remove(listener);
        }
    }

    public final void updateDeviceReadiness() {
        if (this.deviceReady) {
            return;
        }
        boolean z = ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned() && ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup();
        this.deviceReady = z;
        if (z) {
            DeviceProvisionedController deviceProvisionedController = this.deviceProvisionedController;
            LockscreenPrecondition$deviceProvisionedListener$1 lockscreenPrecondition$deviceProvisionedListener$1 = this.deviceProvisionedListener;
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
            deviceProvisionedControllerImpl.getClass();
            deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) lockscreenPrecondition$deviceProvisionedListener$1);
            synchronized (this.listeners) {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    CommunalSmartspaceController communalSmartspaceController = ((CommunalSmartspaceController$preconditionListener$1) ((SmartspacePrecondition.Listener) it.next())).this$0;
                    if (communalSmartspaceController.session == null && communalSmartspaceController.hasActiveSessionListeners()) {
                        Log.d("CommunalSmartspaceCtrlr", "Precondition criteria changed. Attempting to connect session.");
                        communalSmartspaceController.connectSession();
                    } else {
                        communalSmartspaceController.reloadSmartspace();
                    }
                }
            }
        }
    }
}
