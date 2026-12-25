package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $contentScrollState;
    final /* synthetic */ Animatable $scrimOffset;
    final /* synthetic */ NotificationsPlaceholderViewModel $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((NotificationsPlaceholderViewModel) this.$viewModel).setScrollState((ShadeScrollState) obj);
                    break;
                default:
                    if (!((Boolean) obj).booleanValue() || (r7 = Animatable.animateTo$default((Animatable) this.$viewModel, Boxing.boxFloat(0.0f), null, null, null, continuation, 14)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1(Animatable animatable, ScrollState scrollState, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, Continuation continuation) {
        super(2, continuation);
        this.$scrimOffset = animatable;
        this.$contentScrollState = scrollState;
        this.$viewModel = notificationsPlaceholderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1(this.$scrimOffset, this.$contentScrollState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = this.$scrimOffset;
            ScrollState scrollState = this.$contentScrollState;
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15(1);
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15.f$0 = animatable;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15.f$1 = scrollState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15);
            NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.$viewModel = notificationsPlaceholderViewModel;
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
