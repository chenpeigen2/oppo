package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingServiceConnection$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ DeviceSettingServiceConnection$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (Flow) ((DeviceSettingServiceConnection$$ExternalSyntheticLambda0) this.f$0).invoke(obj);
            case 1:
                return ((DeviceSettingServiceConnection.EndPoint) obj).toIntent();
            default:
                return (StateFlow) ((DeviceSettingServiceConnection$$ExternalSyntheticLambda0) this.f$0).invoke(obj);
        }
    }
}
