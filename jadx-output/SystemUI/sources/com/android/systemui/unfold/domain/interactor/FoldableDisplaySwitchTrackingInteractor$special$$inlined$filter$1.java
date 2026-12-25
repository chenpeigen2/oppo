package com.android.systemui.unfold.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

        /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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

        /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r0 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r0 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r6 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L87
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
                java.lang.Object r2 = r8.previousValue
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r2
                java.lang.Object r8 = r8.newValue
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r8
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r4 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.FOLDED
                if (r2 != r4) goto L57
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$Companion r5 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.Companion
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r5 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.HALF_FOLDED
                if (r8 == r5) goto L63
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r5 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.UNFOLDED
                if (r8 != r5) goto L57
                goto L63
            L57:
                if (r8 != r4) goto L87
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$Companion r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.Companion
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.HALF_FOLDED
                if (r2 == r8) goto L63
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.UNFOLDED
                if (r2 != r8) goto L87
            L63:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L87
                return r1
            L87:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
                FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2();
                foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2.$this_unsafeFlow = flowCollector;
                foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2.this$0 = foldableDisplaySwitchTrackingInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor2 = this.this$0;
                FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2 foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2 = new FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2();
                foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2.this$0 = foldableDisplaySwitchTrackingInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect3 = stateFlow.collect(foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
