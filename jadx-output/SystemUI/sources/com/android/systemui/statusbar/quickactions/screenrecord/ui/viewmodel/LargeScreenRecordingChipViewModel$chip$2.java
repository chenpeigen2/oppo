package com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class LargeScreenRecordingChipViewModel$chip$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ LargeScreenRecordingChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeScreenRecordingChipViewModel$chip$2(LargeScreenRecordingChipViewModel largeScreenRecordingChipViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = largeScreenRecordingChipViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LargeScreenRecordingChipViewModel$chip$2 largeScreenRecordingChipViewModel$chip$2 = new LargeScreenRecordingChipViewModel$chip$2(this.this$0, (Continuation) obj3);
        largeScreenRecordingChipViewModel$chip$2.L$0 = (ScreenRecordingStatus) obj;
        largeScreenRecordingChipViewModel$chip$2.L$1 = (Long) obj2;
        return largeScreenRecordingChipViewModel$chip$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) this.L$0;
        Long l = (Long) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return LargeScreenRecordingChipViewModel.access$toPopupChipModel(this.this$0, screenRecordingStatus, l);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
