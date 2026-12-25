package com.android.systemui.qs.tiles.impl.work.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkModeTileDataInteractor$tileData$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ WorkModeTileDataInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ WorkModeTileDataInteractor this$0;

        /* renamed from: com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1$2$1 r4 = (com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L7e
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                r2 = r5
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L58
                com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel$HasActiveProfile r2 = new com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel$HasActiveProfile
                com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor r4 = r4.this$0
                com.android.systemui.statusbar.phone.ManagedProfileController r4 = com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor.access$getProfileController$p(r4)
                com.android.systemui.statusbar.phone.ManagedProfileControllerImpl r4 = (com.android.systemui.statusbar.phone.ManagedProfileControllerImpl) r4
                boolean r4 = r4.isWorkModeEnabled()
                r2.<init>(r4)
                goto L5a
            L58:
                com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel$NoActiveProfile r2 = com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel.NoActiveProfile.INSTANCE
            L5a:
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r4
                r4 = 0
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r4 = r6.emit(r2, r0)
                if (r4 != r1) goto L7e
                return r1
            L7e:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        WorkModeTileDataInteractor workModeTileDataInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = workModeTileDataInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
