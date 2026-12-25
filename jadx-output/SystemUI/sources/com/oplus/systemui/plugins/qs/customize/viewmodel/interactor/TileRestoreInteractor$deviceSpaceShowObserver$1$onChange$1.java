package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileRestoreInteractor$deviceSpaceShowObserver$1$onChange$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $showDeviceSpace;
    int label;
    final /* synthetic */ TileRestoreInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileRestoreInteractor$deviceSpaceShowObserver$1$onChange$1(TileRestoreInteractor tileRestoreInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tileRestoreInteractor;
        this.$showDeviceSpace = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileRestoreInteractor$deviceSpaceShowObserver$1$onChange$1(this.this$0, this.$showDeviceSpace, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileRestoreInteractor$deviceSpaceShowObserver$1$onChange$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TileRestoreInteractor tileRestoreInteractor = this.this$0;
            boolean z = !Intrinsics.areEqual(this.$showDeviceSpace, "false");
            this.label = 1;
            if (TileRestoreInteractor.access$updateTilesOnlyMainUser(tileRestoreInteractor, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
