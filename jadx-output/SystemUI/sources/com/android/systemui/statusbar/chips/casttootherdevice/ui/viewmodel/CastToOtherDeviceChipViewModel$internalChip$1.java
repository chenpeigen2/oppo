package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CastToOtherDeviceChipViewModel$internalChip$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CastToOtherDeviceChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastToOtherDeviceChipViewModel$internalChip$1(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = castToOtherDeviceChipViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CastToOtherDeviceChipViewModel$internalChip$1 castToOtherDeviceChipViewModel$internalChip$1 = new CastToOtherDeviceChipViewModel$internalChip$1(this.this$0, (Continuation) obj3);
        castToOtherDeviceChipViewModel$internalChip$1.L$0 = (OngoingActivityChipModel) obj;
        castToOtherDeviceChipViewModel$internalChip$1.L$1 = (OngoingActivityChipModel) obj2;
        return castToOtherDeviceChipViewModel$internalChip$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
        OngoingActivityChipModel ongoingActivityChipModel2 = (OngoingActivityChipModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.logger;
        String str = CastToOtherDeviceChipViewModel.TAG;
        LogLevel logLevel = LogLevel.INFO;
        CastToOtherDeviceChipViewModel$internalChip$1$$ExternalSyntheticLambda0 castToOtherDeviceChipViewModel$internalChip$1$$ExternalSyntheticLambda0 = new CastToOtherDeviceChipViewModel$internalChip$1$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, castToOtherDeviceChipViewModel$internalChip$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(ongoingActivityChipModel.getLogName());
            logMessageObtain.setStr2(ongoingActivityChipModel2.getLogName());
            logBuffer.commit(logMessageObtain);
        }
        StatusBarFeatureOption.INSTANCE.getClass();
        return !StatusBarFeatureOption.isStatusBarChipSupport ? new OngoingActivityChipModel.Inactive(3) : ongoingActivityChipModel instanceof OngoingActivityChipModel.Active ? ongoingActivityChipModel : ongoingActivityChipModel2;
    }
}
