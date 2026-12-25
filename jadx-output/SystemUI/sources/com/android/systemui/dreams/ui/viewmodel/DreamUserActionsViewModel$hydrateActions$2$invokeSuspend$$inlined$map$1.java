package com.android.systemui.dreams.ui.viewmodel;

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
public final class DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ boolean $twoFingerSwipeEnabled$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ boolean $twoFingerSwipeEnabled$inlined;

        /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r10 instanceof com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1$2$1 r8 = (com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lce
            L33:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                com.android.systemui.shade.shared.model.ShadeMode r2 = (com.android.systemui.shade.shared.model.ShadeMode) r2
                java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsJVMKt.createListBuilder()
                r6 = r5
                java.util.Collection r6 = (java.util.Collection) r6
                com.android.systemui.shade.shared.model.ShadeMode$Single r7 = com.android.systemui.shade.shared.model.ShadeMode.Single.INSTANCE
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                if (r7 == 0) goto L56
                r8 = 2
                kotlin.Pair[] r8 = com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt.singleShadeActions$default(r8)
                goto L71
            L56:
                com.android.systemui.shade.shared.model.ShadeMode$Split r7 = com.android.systemui.shade.shared.model.ShadeMode.Split.INSTANCE
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                if (r7 == 0) goto L63
                kotlin.Pair[] r8 = com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt.splitShadeActions()
                goto L71
            L63:
                com.android.systemui.shade.shared.model.ShadeMode$Dual r7 = com.android.systemui.shade.shared.model.ShadeMode.Dual.INSTANCE
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                if (r2 == 0) goto Ld1
                boolean r8 = r8.$twoFingerSwipeEnabled$inlined
                kotlin.Pair[] r8 = com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt.dualShadeActions(r8)
            L71:
                kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r6, r8)
                java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsJVMKt.build(r5)
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                r2 = 10
                int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r8, r2)
                int r2 = kotlin.collections.MapsKt__MapsJVMKt.mapCapacity(r2)
                r3 = 16
                if (r2 >= r3) goto L89
                r2 = r3
            L89:
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                r3.<init>(r2)
                java.util.Iterator r8 = r8.iterator()
            L92:
                boolean r2 = r8.hasNext()
                if (r2 == 0) goto Laa
                java.lang.Object r2 = r8.next()
                kotlin.Pair r2 = (kotlin.Pair) r2
                java.lang.Object r5 = r2.getFirst()
                java.lang.Object r2 = r2.getSecond()
                r3.put(r5, r2)
                goto L92
            Laa:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r8 = r10.emit(r3, r0)
                if (r8 != r1) goto Lce
                return r1
            Lce:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            Ld1:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        boolean z = this.$twoFingerSwipeEnabled$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$twoFingerSwipeEnabled$inlined = z;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
