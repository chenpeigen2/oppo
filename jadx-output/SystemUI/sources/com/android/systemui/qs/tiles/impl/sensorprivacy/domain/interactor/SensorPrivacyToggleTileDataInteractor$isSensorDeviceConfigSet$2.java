package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import android.provider.DeviceConfig;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SensorPrivacyToggleTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2(SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sensorPrivacyToggleTileDataInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor = this.this$0;
            int i = sensorPrivacyToggleTileDataInteractor.sensorId;
            sensorPrivacyToggleTileDataInteractor.getClass();
            if (i == 1) {
                str = "mic_toggle_enabled";
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("getDeviceConfigName: unexpected sensorId: " + i);
                }
                str = "camera_toggle_enabled";
            }
            return Boxing.boxBoolean(DeviceConfig.getBoolean("privacy", str, true));
        } catch (IllegalArgumentException e) {
            Log.w(SensorPrivacyToggleTileDataInteractor.TAG, "isDeviceConfigSet for sensorId " + this.this$0.sensorId + ": Defaulting to true due to exception. ", e);
            return Boxing.boxBoolean(true);
        }
    }
}
