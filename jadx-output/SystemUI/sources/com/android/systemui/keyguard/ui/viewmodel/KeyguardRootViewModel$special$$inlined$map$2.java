package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRootViewModel$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2$1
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
                com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2$2$1 r6 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7c
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.keyguard.shared.model.TransitionStep r8 = (com.android.systemui.keyguard.shared.model.TransitionStep) r8
                com.android.systemui.keyguard.shared.model.TransitionState r2 = r8.getTransitionState()
                com.android.systemui.keyguard.shared.model.TransitionState r4 = com.android.systemui.keyguard.shared.model.TransitionState.STARTED
                r5 = 0
                if (r2 == r4) goto L54
                com.android.systemui.keyguard.shared.model.TransitionState r8 = r8.getTransitionState()
                com.android.systemui.keyguard.shared.model.TransitionState r2 = com.android.systemui.keyguard.shared.model.TransitionState.RUNNING
                if (r8 != r2) goto L52
                goto L54
            L52:
                r8 = r5
                goto L55
            L54:
                r8 = r3
            L55:
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r7
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L7c
                return r1
            L7c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardRootViewModel$special$$inlined$map$2(int i) {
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
                KeyguardRootViewModel$dozingToLockscreenAlpha$$inlined$map$1$2 keyguardRootViewModel$dozingToLockscreenAlpha$$inlined$map$1$2 = new KeyguardRootViewModel$dozingToLockscreenAlpha$$inlined$map$1$2();
                keyguardRootViewModel$dozingToLockscreenAlpha$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(keyguardRootViewModel$dozingToLockscreenAlpha$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$isPulseExpandingAnimated$$inlined$map$1$2 keyguardRootViewModel$isPulseExpandingAnimated$$inlined$map$1$2 = new KeyguardRootViewModel$isPulseExpandingAnimated$$inlined$map$1$2();
                keyguardRootViewModel$isPulseExpandingAnimated$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(keyguardRootViewModel$isPulseExpandingAnimated$$inlined$map$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Flow flow4 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$10$2 keyguardRootViewModel$special$$inlined$map$10$2 = new KeyguardRootViewModel$special$$inlined$map$10$2();
                keyguardRootViewModel$special$$inlined$map$10$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow4.collect(keyguardRootViewModel$special$$inlined$map$10$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Flow flow5 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$11$2 keyguardRootViewModel$special$$inlined$map$11$2 = new KeyguardRootViewModel$special$$inlined$map$11$2();
                keyguardRootViewModel$special$$inlined$map$11$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = flow5.collect(keyguardRootViewModel$special$$inlined$map$11$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                Flow flow6 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$12$2 keyguardRootViewModel$special$$inlined$map$12$2 = new KeyguardRootViewModel$special$$inlined$map$12$2();
                keyguardRootViewModel$special$$inlined$map$12$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = flow6.collect(keyguardRootViewModel$special$$inlined$map$12$2, continuation);
                if (objCollect6 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 6:
                Flow flow7 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$3$2 keyguardRootViewModel$special$$inlined$map$3$2 = new KeyguardRootViewModel$special$$inlined$map$3$2();
                keyguardRootViewModel$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = flow7.collect(keyguardRootViewModel$special$$inlined$map$3$2, continuation);
                if (objCollect7 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 7:
                Flow flow8 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$5$2 keyguardRootViewModel$special$$inlined$map$5$2 = new KeyguardRootViewModel$special$$inlined$map$5$2();
                keyguardRootViewModel$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = flow8.collect(keyguardRootViewModel$special$$inlined$map$5$2, continuation);
                if (objCollect8 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 8:
                Flow flow9 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$special$$inlined$map$6$2 keyguardRootViewModel$special$$inlined$map$6$2 = new KeyguardRootViewModel$special$$inlined$map$6$2();
                keyguardRootViewModel$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect9 = flow9.collect(keyguardRootViewModel$special$$inlined$map$6$2, continuation);
                if (objCollect9 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow10 = this.$this_unsafeTransform$inlined;
                KeyguardRootViewModel$zoomOutFromGlanceableHub$1$invokeSuspend$$inlined$map$1$2 keyguardRootViewModel$zoomOutFromGlanceableHub$1$invokeSuspend$$inlined$map$1$2 = new KeyguardRootViewModel$zoomOutFromGlanceableHub$1$invokeSuspend$$inlined$map$1$2();
                keyguardRootViewModel$zoomOutFromGlanceableHub$1$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect10 = flow10.collect(keyguardRootViewModel$zoomOutFromGlanceableHub$1$invokeSuspend$$inlined$map$1$2, continuation);
                if (objCollect10 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
