package com.android.systemui.screencapture.record.smallscreen.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsTargetInteractor$special$$inlined$map$2 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ RecordDetailsTargetInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ RecordDetailsTargetInteractor this$0;

        /* renamed from: com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2$1 r0 = (com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2$1 r0 = new com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2$2$1 r8 = (com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto La1
            L31:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L38:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                java.util.Set r2 = (java.util.Set) r2
                com.android.systemui.mediaprojection.permission.MediaProjectionPermissionUtils r4 = com.android.systemui.mediaprojection.permission.MediaProjectionPermissionUtils.INSTANCE
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.List r2 = r4.filterProjectableConnectedDisplays(r2)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r2 = r2.iterator()
            L53:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L74
                java.lang.Object r5 = r2.next()
                r6 = r5
                android.view.Display r6 = (android.view.Display) r6
                int r6 = r6.getDisplayId()
                com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor r7 = r8.this$0
                android.view.Display r7 = com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor.access$getDisplay$p(r7)
                int r7 = r7.getDisplayId()
                if (r6 == r7) goto L53
                r4.add(r5)
                goto L53
            L74:
                com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$items$lambda$3$$inlined$sortedBy$1 r8 = new com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$items$lambda$3$$inlined$sortedBy$1
                r8.<init>()
                java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r4, r8)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r9
                r9 = 0
                r0.I$0 = r9
                r0.label = r3
                java.lang.Object r8 = r10.emit(r8, r0)
                if (r8 != r1) goto La1
                return r1
            La1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        RecordDetailsTargetInteractor recordDetailsTargetInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = recordDetailsTargetInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
