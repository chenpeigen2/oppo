package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockSource;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceUnlockedInteractor$handleUnlockEvents$2 implements FlowCollector {
    public /* synthetic */ DeviceUnlockedInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        DeviceUnlockSource deviceUnlockSource = (DeviceUnlockSource) obj;
        Log.i(DeviceUnlockedInteractor.TAG, "unlocking due to \"" + deviceUnlockSource + "\"");
        this.this$0.repository.getDeviceUnlockStatus().setValue(new DeviceUnlockStatus(true, deviceUnlockSource));
        return Unit.INSTANCE;
    }
}
