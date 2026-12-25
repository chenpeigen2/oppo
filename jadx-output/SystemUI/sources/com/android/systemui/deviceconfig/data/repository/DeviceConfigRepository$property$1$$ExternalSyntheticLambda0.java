package com.android.systemui.deviceconfig.data.repository;

import android.provider.DeviceConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DeviceConfigRepository$property$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ ProducerScope f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        ProducerScope producerScope = this.f$1;
        boolean z = this.f$2;
        DeviceConfig.Properties properties = (DeviceConfig.Properties) obj;
        if (properties.getKeyset().contains(str)) {
            producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(properties.getBoolean(str, z)));
        }
        return Unit.INSTANCE;
    }
}
