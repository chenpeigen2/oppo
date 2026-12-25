package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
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
final class QSFragmentCompose$QuickSettingsElement$1$1$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ QSFragmentCompose this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$QuickSettingsElement$1$1$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QSFragmentCompose this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    if (!((Boolean) obj).booleanValue() || (r2 = this.this$0.scrollState.scrollTo(0, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    }
                    break;
                case 1:
                    if (!((Boolean) obj).booleanValue()) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0.viewModel;
                        (qSFragmentComposeViewModel != null ? qSFragmentComposeViewModel : null).getContainerViewModel().getEditModeViewModel().stopEditing();
                    }
                    break;
                default:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    QSFragmentCompose qSFragmentCompose = this.this$0;
                    if (!zBooleanValue) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                        if (qSFragmentComposeViewModel2 == null) {
                            qSFragmentComposeViewModel2 = null;
                        }
                        if (qSFragmentComposeViewModel2.isEditing()) {
                            QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                            (qSFragmentComposeViewModel3 != null ? qSFragmentComposeViewModel3 : null).getContainerViewModel().getEditModeViewModel().stopEditing();
                        }
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$QuickSettingsElement$1$1$1$1(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSFragmentCompose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QSFragmentCompose$QuickSettingsElement$1$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentCompose$QuickSettingsElement$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QSFragmentCompose qSFragmentCompose = this.this$0;
            QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda1 = new QSFragmentCompose$$ExternalSyntheticLambda1(7);
            qSFragmentCompose$$ExternalSyntheticLambda1.f$0 = qSFragmentCompose;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda1);
            QSFragmentCompose qSFragmentCompose2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = qSFragmentCompose2;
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
