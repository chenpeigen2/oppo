package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsPopupType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SmallScreenCaptureRecordViewModel$markupEnabled$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenCaptureRecordViewModel$markupEnabled$2(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = smallScreenCaptureRecordViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SmallScreenCaptureRecordViewModel$markupEnabled$2 smallScreenCaptureRecordViewModel$markupEnabled$2 = new SmallScreenCaptureRecordViewModel$markupEnabled$2(this.this$0, continuation);
        smallScreenCaptureRecordViewModel$markupEnabled$2.Z$0 = ((Boolean) obj).booleanValue();
        return smallScreenCaptureRecordViewModel$markupEnabled$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((SmallScreenCaptureRecordViewModel$markupEnabled$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z && this.this$0.getDetailsPopup() == RecordDetailsPopupType.ColorSelector) {
            this.this$0.resetDetailsPopup();
        }
        return Unit.INSTANCE;
    }
}
