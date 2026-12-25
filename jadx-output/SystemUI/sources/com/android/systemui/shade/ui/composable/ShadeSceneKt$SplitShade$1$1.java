package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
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
final class ShadeSceneKt$SplitShade$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $contentAlpha$delegate;
    final /* synthetic */ NotificationsPlaceholderViewModel $notificationsPlaceholderViewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.composable.ShadeSceneKt$SplitShade$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ HydratedActivatable $notificationsPlaceholderViewModel;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((NotificationsPlaceholderViewModel) this.$notificationsPlaceholderViewModel).setAlphaForBrightnessMirror(((Number) obj).floatValue());
                    break;
                case 1:
                    ((ShadeSceneContentViewModel) this.$notificationsPlaceholderViewModel).setTileSquishiness(((Number) obj).floatValue());
                    break;
                default:
                    ((ShadeSceneContentViewModel) this.$notificationsPlaceholderViewModel).setTileSquishiness(((Number) obj).floatValue());
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeSceneKt$SplitShade$1$1(NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$notificationsPlaceholderViewModel = notificationsPlaceholderViewModel;
        this.$contentAlpha$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeSceneKt$SplitShade$1$1(this.$notificationsPlaceholderViewModel, this.$contentAlpha$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeSceneKt$SplitShade$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                State state = this.$contentAlpha$delegate;
                ShadeSceneKt$$ExternalSyntheticLambda11 shadeSceneKt$$ExternalSyntheticLambda11 = new ShadeSceneKt$$ExternalSyntheticLambda11(2);
                shadeSceneKt$$ExternalSyntheticLambda11.f$0 = state;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(shadeSceneKt$$ExternalSyntheticLambda11);
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.$notificationsPlaceholderViewModel;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$notificationsPlaceholderViewModel = notificationsPlaceholderViewModel;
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
            this.$notificationsPlaceholderViewModel.setAlphaForBrightnessMirror(1.0f);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.$notificationsPlaceholderViewModel.setAlphaForBrightnessMirror(1.0f);
            throw th;
        }
    }
}
