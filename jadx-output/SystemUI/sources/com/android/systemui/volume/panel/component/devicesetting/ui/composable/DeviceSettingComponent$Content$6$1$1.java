package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DeviceSettingComponent$Content$6$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DeviceSettingModel $it;
    int label;
    final /* synthetic */ DeviceSettingComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingComponent$Content$6$1$1(DeviceSettingComponent deviceSettingComponent, DeviceSettingModel deviceSettingModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingComponent;
        this.$it = deviceSettingModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceSettingComponent$Content$6$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingComponent$Content$6$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.volumePanelLogger.receivedUnsupportedDeviceSetting(Reflection.getOrCreateKotlinClass(this.$it.getClass()).getSimpleName());
        return Unit.INSTANCE;
    }
}
