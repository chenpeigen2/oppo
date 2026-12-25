package com.android.settingslib.bluetooth.devicesettings.data.repository;

import java.util.concurrent.Executor;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0 implements Executor {
    public /* synthetic */ ProducerScope f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        BuildersKt.launch$default(this.f$0, null, null, new DeviceSettingServiceConnection$getService$1$1$1(runnable, null), 3);
    }
}
