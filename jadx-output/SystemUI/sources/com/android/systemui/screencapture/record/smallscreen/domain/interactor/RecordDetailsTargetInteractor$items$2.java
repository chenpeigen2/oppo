package com.android.systemui.screencapture.record.smallscreen.domain.interactor;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class RecordDetailsTargetInteractor$items$2 extends SuspendLambda implements Function4 {
    int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ RecordDetailsTargetInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsTargetInteractor$items$2(RecordDetailsTargetInteractor recordDetailsTargetInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = recordDetailsTargetInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        RecordDetailsTargetInteractor$items$2 recordDetailsTargetInteractor$items$2 = new RecordDetailsTargetInteractor$items$2(this.this$0, (Continuation) obj4);
        recordDetailsTargetInteractor$items$2.L$0 = (List) obj;
        recordDetailsTargetInteractor$items$2.L$1 = (List) obj2;
        recordDetailsTargetInteractor$items$2.L$2 = (ScreenCaptureRecentTask) obj3;
        return recordDetailsTargetInteractor$items$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4 A[LOOP:0: B:24:0x00be->B:26:0x00c4, LOOP_END] */
    /* JADX WARN: Type inference failed for: r13v10, types: [com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel$SingleApp] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$items$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
