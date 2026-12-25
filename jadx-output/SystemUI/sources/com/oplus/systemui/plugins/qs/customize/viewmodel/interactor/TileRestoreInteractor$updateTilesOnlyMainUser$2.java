package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileRestoreInteractor$updateTilesOnlyMainUser$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $showLargeSize;
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ TileRestoreInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileRestoreInteractor$updateTilesOnlyMainUser$2(TileRestoreInteractor tileRestoreInteractor, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tileRestoreInteractor;
        this.$showLargeSize = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TileRestoreInteractor$updateTilesOnlyMainUser$2 tileRestoreInteractor$updateTilesOnlyMainUser$2 = new TileRestoreInteractor$updateTilesOnlyMainUser$2(this.this$0, this.$showLargeSize, continuation);
        tileRestoreInteractor$updateTilesOnlyMainUser$2.I$0 = ((Number) obj).intValue();
        return tileRestoreInteractor$updateTilesOnlyMainUser$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileRestoreInteractor$updateTilesOnlyMainUser$2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i == 1) {
                TileRestoreInteractor tileRestoreInteractor = this.this$0;
                boolean z = this.$showLargeSize;
                this.I$0 = i;
                this.label = 1;
                if (tileRestoreInteractor.updateTiles(z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Job job = this.this$0.restoreJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        return Unit.INSTANCE;
    }
}
