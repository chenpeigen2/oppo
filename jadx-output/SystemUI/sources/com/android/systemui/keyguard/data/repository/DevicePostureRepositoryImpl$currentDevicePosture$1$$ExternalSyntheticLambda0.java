package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        DevicePosture posture = DevicePosture.Companion.toPosture(((Integer) obj).intValue());
        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, posture, DevicePostureRepositoryImpl.TAG, "Error sending posture update to " + posture);
        return Unit.INSTANCE;
    }
}
