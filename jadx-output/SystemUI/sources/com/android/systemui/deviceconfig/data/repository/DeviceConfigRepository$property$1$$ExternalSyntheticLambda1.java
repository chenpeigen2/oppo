package com.android.systemui.deviceconfig.data.repository;

import android.provider.DeviceConfig;
import com.android.systemui.util.DeviceConfigProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DeviceConfigRepository$property$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DeviceConfigRepository f$0;
    public /* synthetic */ DeviceConfigRepository$property$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceConfigRepository deviceConfigRepository = this.f$0;
        DeviceConfigRepository$property$1$$ExternalSyntheticLambda0 deviceConfigRepository$property$1$$ExternalSyntheticLambda0 = this.f$1;
        DeviceConfigProxy deviceConfigProxy = deviceConfigRepository.dataSource;
        DeviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0 deviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0 = new DeviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0(deviceConfigRepository$property$1$$ExternalSyntheticLambda0);
        deviceConfigProxy.getClass();
        DeviceConfig.removeOnPropertiesChangedListener(deviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0);
        return Unit.INSTANCE;
    }
}
