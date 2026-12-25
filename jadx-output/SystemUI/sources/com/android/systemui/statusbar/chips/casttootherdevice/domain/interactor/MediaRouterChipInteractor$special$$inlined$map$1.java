package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRouterChipInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ MediaRouterChipInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MediaRouterChipInteractor this$0;

        /* renamed from: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r12
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2$1
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L39
                if (r2 != r3) goto L33
                java.lang.Object r10 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r0.L$1
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1$2$1 r10 = (com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lc6
            L33:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                return r4
            L39:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r12 = r10.$this_unsafeFlow
                r2 = r11
                com.android.systemui.statusbar.policy.CastDevice r2 = (com.android.systemui.statusbar.policy.CastDevice) r2
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor r5 = r10.this$0
                if (r2 == 0) goto L84
                com.android.systemui.log.LogBuffer r5 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.access$getLogger$p(r5)
                java.lang.String r6 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.access$getTAG$cp()
                com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.INFO
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2 r8 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2.INSTANCE
                com.android.systemui.log.LogBuffer$Companion r9 = com.android.systemui.log.LogBuffer.Companion
                r9.getClass()
                boolean r9 = com.android.systemui.log.LogBuffer.isLogBufferDisabled
                if (r9 != 0) goto L68
                com.android.systemui.log.core.LogMessage r6 = r5.obtain(r6, r7, r8, r4)
                java.lang.String r7 = r2.getName()
                r6.setStr1(r7)
                r5.commit(r6)
            L68:
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor r10 = r10.this$0
                com.android.systemui.statusbar.policy.CastDevice$CastOrigin r5 = r2.getOrigin()
                com.android.systemui.statusbar.policy.CastDevice$CastOrigin r6 = com.android.systemui.statusbar.policy.CastDevice.CastOrigin.MediaProjection
                if (r5 != r6) goto L76
                java.lang.String r4 = r2.getId()
            L76:
                java.lang.String r10 = r10.resolveCastPackageName(r4)
                com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$Casting r4 = new com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$Casting
                java.lang.String r2 = r2.getName()
                r4.<init>(r10, r2)
                goto La2
            L84:
                com.android.systemui.log.LogBuffer r10 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.access$getLogger$p(r5)
                java.lang.String r2 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.access$getTAG$cp()
                com.android.systemui.log.core.LogLevel r5 = com.android.systemui.log.core.LogLevel.INFO
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2 r6 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2.INSTANCE$1
                com.android.systemui.log.LogBuffer$Companion r7 = com.android.systemui.log.LogBuffer.Companion
                r7.getClass()
                boolean r7 = com.android.systemui.log.LogBuffer.isLogBufferDisabled
                if (r7 != 0) goto La0
                com.android.systemui.log.core.LogMessage r2 = r10.obtain(r2, r5, r6, r4)
                r10.commit(r2)
            La0:
                com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$DoingNothing r4 = com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel.DoingNothing.INSTANCE
            La2:
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$3 = r10
                r10 = 0
                r0.I$0 = r10
                r0.label = r3
                java.lang.Object r10 = r12.emit(r4, r0)
                if (r10 != r1) goto Lc6
                return r1
            Lc6:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        MediaRouterChipInteractor mediaRouterChipInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = mediaRouterChipInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
