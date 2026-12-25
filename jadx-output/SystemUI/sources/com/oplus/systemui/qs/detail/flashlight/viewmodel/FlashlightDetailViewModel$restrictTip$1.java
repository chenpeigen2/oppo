package com.oplus.systemui.qs.detail.flashlight.viewmodel;

import com.android.systemui.R;
import com.oplus.systemui.qs.detail.flashlight.ProgressSyncState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FlashlightDetailViewModel$restrictTip$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ FlashlightDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightDetailViewModel$restrictTip$1(FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = flashlightDetailViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        FlashlightDetailViewModel$restrictTip$1 flashlightDetailViewModel$restrictTip$1 = new FlashlightDetailViewModel$restrictTip$1(this.this$0, (Continuation) obj4);
        flashlightDetailViewModel$restrictTip$1.L$0 = (ProgressSyncState) obj;
        flashlightDetailViewModel$restrictTip$1.I$0 = iIntValue;
        flashlightDetailViewModel$restrictTip$1.Z$0 = zBooleanValue;
        return flashlightDetailViewModel$restrictTip$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProgressSyncState progressSyncState = (ProgressSyncState) this.L$0;
        int i = this.I$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (progressSyncState.getVerticalProgress() > 0.0f) {
            this.this$0.temporaryHorizontal = progressSyncState.getHorizontalProgress();
            this.this$0.temporaryVertical = progressSyncState.getVerticalProgress();
        }
        if (progressSyncState.getVerticalProgress() >= this.this$0.currentVerticalMaxProgress()) {
            if (z) {
                return Integer.valueOf(R.string.qs_flashlight_super_power_saving);
            }
            if (i > 0) {
                return Integer.valueOf(R.string.qs_flashlight_high_temperature);
            }
        }
        return null;
    }
}
