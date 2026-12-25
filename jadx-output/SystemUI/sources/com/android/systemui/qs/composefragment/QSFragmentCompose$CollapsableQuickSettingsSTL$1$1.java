package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.composefragment.QSFragmentCompose$QuickSettingsElement$1$1$1$1;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QSFragmentCompose$CollapsableQuickSettingsSTL$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ QSFragmentCompose this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.$sceneState = mutableSceneTransitionLayoutState;
            this.this$0 = qSFragmentCompose;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$sceneState, this.this$0, continuation);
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
                MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState;
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0.viewModel;
                if (qSFragmentComposeViewModel == null) {
                    qSFragmentComposeViewModel = null;
                }
                StateFlow stateFlowIsEditing = qSFragmentComposeViewModel.getContainerViewModel().getEditModeViewModel().isEditing();
                QSFragmentCompose qSFragmentCompose = this.this$0;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda1 = new QSFragmentCompose$$ExternalSyntheticLambda1(4);
                qSFragmentCompose$$ExternalSyntheticLambda1.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda1);
                QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1 qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1 = new QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1();
                qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
                VarHandle.storeStoreFence();
                this.label = 1;
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new QSFragmentComposeKt$synchronizeQsState$2(stateFlowIsEditing, qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1, mutableSceneTransitionLayoutState, null), this);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentCompose;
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
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentCompose qSFragmentCompose = this.this$0;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda1 = new QSFragmentCompose$$ExternalSyntheticLambda1(5);
                qSFragmentCompose$$ExternalSyntheticLambda1.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda1);
                QSFragmentCompose qSFragmentCompose2 = this.this$0;
                QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2 anonymousClass2 = new QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2(i2);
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentCompose;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentCompose qSFragmentCompose = this.this$0;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda1 = new QSFragmentCompose$$ExternalSyntheticLambda1(6);
                qSFragmentCompose$$ExternalSyntheticLambda1.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda1);
                QSFragmentCompose qSFragmentCompose2 = this.this$0;
                QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2 anonymousClass2 = new QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2(2);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$CollapsableQuickSettingsSTL$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, QSFragmentCompose qSFragmentCompose, Continuation continuation) {
        super(2, continuation);
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.this$0 = qSFragmentCompose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentCompose$CollapsableQuickSettingsSTL$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$1$1 = new QSFragmentCompose$CollapsableQuickSettingsSTL$1$1(this.$sceneState, this.this$0, continuation);
        qSFragmentCompose$CollapsableQuickSettingsSTL$1$1.L$0 = obj;
        return qSFragmentCompose$CollapsableQuickSettingsSTL$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentCompose$CollapsableQuickSettingsSTL$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$sceneState, this.this$0, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3);
        return Unit.INSTANCE;
    }
}
