package com.android.systemui.keyguard.ui.composable;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LockscreenContent$Content$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableFloatState $lockscreenAlpha$delegate;
    final /* synthetic */ LockscreenContentViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenContent$Content$1$1(LockscreenContentViewModel lockscreenContentViewModel, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = lockscreenContentViewModel;
        this.$lockscreenAlpha$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenContent$Content$1$1(this.$viewModel, this.$lockscreenAlpha$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenContent$Content$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ((SnapshotMutableFloatStateImpl) this.$lockscreenAlpha$delegate).setFloatValue(this.$viewModel.getAlpha());
        return Unit.INSTANCE;
    }
}
