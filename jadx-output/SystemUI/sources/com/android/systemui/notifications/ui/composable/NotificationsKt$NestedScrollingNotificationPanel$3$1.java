package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationsKt$NestedScrollingNotificationPanel$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $contentScrollState;
    final /* synthetic */ MutableFloatState $imeTop;
    final /* synthetic */ State $isRemoteInputActive$delegate;
    final /* synthetic */ NestedScrollDispatcher $nestedScrollDispatcher;
    final /* synthetic */ State $remoteInputRowBottom$delegate;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsKt$NestedScrollingNotificationPanel$3$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ScrollState $contentScrollState;
        public /* synthetic */ State $isRemoteInputActive$delegate;
        public /* synthetic */ NestedScrollDispatcher $nestedScrollDispatcher;
        public /* synthetic */ State $remoteInputRowBottom$delegate;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            float fFloatValue = ((Number) obj).floatValue();
            State state = this.$remoteInputRowBottom$delegate;
            State state2 = this.$isRemoteInputActive$delegate;
            int i = NotificationsKt.$r8$clinit;
            if (!((Boolean) state2.getValue()).booleanValue() || fFloatValue <= 0.0f || ((Number) state.getValue()).floatValue() <= fFloatValue) {
                return Unit.INSTANCE;
            }
            Object objM6156scrollStackByM_7yMNQ = NotificationsKt.m6156scrollStackByM_7yMNQ((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(((Number) state.getValue()).floatValue() - fFloatValue) & 4294967295L), this.$nestedScrollDispatcher, this.$contentScrollState, continuation);
            return objM6156scrollStackByM_7yMNQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6156scrollStackByM_7yMNQ : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsKt$NestedScrollingNotificationPanel$3$1(MutableFloatState mutableFloatState, NestedScrollDispatcher nestedScrollDispatcher, ScrollState scrollState, State state, State state2, Continuation continuation) {
        super(2, continuation);
        this.$imeTop = mutableFloatState;
        this.$nestedScrollDispatcher = nestedScrollDispatcher;
        this.$contentScrollState = scrollState;
        this.$isRemoteInputActive$delegate = state;
        this.$remoteInputRowBottom$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsKt$NestedScrollingNotificationPanel$3$1(this.$imeTop, this.$nestedScrollDispatcher, this.$contentScrollState, this.$isRemoteInputActive$delegate, this.$remoteInputRowBottom$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationsKt$NestedScrollingNotificationPanel$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ((SnapshotMutableFloatStateImpl) this.$imeTop).setFloatValue(0.0f);
            MutableFloatState mutableFloatState = this.$imeTop;
            NotificationsKt$$ExternalSyntheticLambda10 notificationsKt$$ExternalSyntheticLambda10 = new NotificationsKt$$ExternalSyntheticLambda10(3);
            notificationsKt$$ExternalSyntheticLambda10.f$0 = mutableFloatState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(notificationsKt$$ExternalSyntheticLambda10);
            NestedScrollDispatcher nestedScrollDispatcher = this.$nestedScrollDispatcher;
            ScrollState scrollState = this.$contentScrollState;
            State state = this.$isRemoteInputActive$delegate;
            State state2 = this.$remoteInputRowBottom$delegate;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$nestedScrollDispatcher = nestedScrollDispatcher;
            anonymousClass2.$contentScrollState = scrollState;
            anonymousClass2.$isRemoteInputActive$delegate = state;
            anonymousClass2.$remoteInputRowBottom$delegate = state2;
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
