package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableIntState $contentHeight;
    final /* synthetic */ MutableIntState $minScrimHeight;
    final /* synthetic */ Animatable $scrimOffset;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$3$1(MutableIntState mutableIntState, MutableIntState mutableIntState2, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$contentHeight = mutableIntState;
        this.$minScrimHeight = mutableIntState2;
        this.$scrimOffset = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$3$1(this.$contentHeight, this.$minScrimHeight, this.$scrimOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableIntState mutableIntState = this.$contentHeight;
            MutableIntState mutableIntState2 = this.$minScrimHeight;
            Animatable animatable = this.$scrimOffset;
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14(1);
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14.f$1 = mutableIntState;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14.f$2 = mutableIntState2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14.f$0 = animatable;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14);
            Animatable animatable2 = this.$scrimOffset;
            SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1.AnonymousClass2 anonymousClass2 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1.AnonymousClass2(1);
            anonymousClass2.$viewModel = animatable2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowSnapshotFlow.collect(anonymousClass2, this) == coroutine_suspended) {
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
