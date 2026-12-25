package com.android.systemui.qs.composefragment.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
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
final class QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ QSFragmentComposeViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentComposeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentComposeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(13);
                qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.this$0;
                QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(1);
                qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentComposeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentComposeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(14);
                qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.this$0;
                QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(2);
                qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSFragmentComposeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2 qSFragmentComposeViewModel$hydrateMediaDisappearParameters$2 = new QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2(this.this$0, continuation);
        qSFragmentComposeViewModel$hydrateMediaDisappearParameters$2.L$0 = obj;
        return qSFragmentComposeViewModel$hydrateMediaDisappearParameters$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.this$0, null), 7);
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null), 7);
    }
}
