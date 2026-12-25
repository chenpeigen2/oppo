package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryForegroundViewModel$viewModel$1 extends SuspendLambda implements Function5 {
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        DeviceEntryForegroundViewModel$viewModel$1 deviceEntryForegroundViewModel$viewModel$1 = new DeviceEntryForegroundViewModel$viewModel$1(5, (Continuation) obj5);
        deviceEntryForegroundViewModel$viewModel$1.L$0 = (DeviceEntryIconView.IconType) obj;
        deviceEntryForegroundViewModel$viewModel$1.Z$0 = zBooleanValue;
        deviceEntryForegroundViewModel$viewModel$1.I$0 = iIntValue;
        deviceEntryForegroundViewModel$viewModel$1.I$1 = iIntValue2;
        return deviceEntryForegroundViewModel$viewModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DeviceEntryIconView.IconType iconType = (DeviceEntryIconView.IconType) this.L$0;
        boolean z = this.Z$0;
        int i = this.I$0;
        int i2 = this.I$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new DeviceEntryForegroundViewModel.ForegroundIconViewModel(iconType, z, i, i2);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
