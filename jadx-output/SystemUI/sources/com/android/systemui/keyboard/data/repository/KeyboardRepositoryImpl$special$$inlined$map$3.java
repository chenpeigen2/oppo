package com.android.systemui.keyboard.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ KeyboardRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ KeyboardRepositoryImpl this$0;

        /* renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2$1 r0 = new com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3$2$1 r7 = (com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L8f
            L31:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r2 = r8
                java.util.List r2 = (java.util.List) r2
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r2 = r2.iterator()
            L4b:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L67
                java.lang.Object r5 = r2.next()
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl r6 = r7.this$0
                com.android.systemui.keyboard.data.model.Keyboard r5 = com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl.access$deviceIdToKeyboard(r6, r5)
                if (r5 == 0) goto L4b
                r4.add(r5)
                goto L4b
            L67:
                java.util.Set r7 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r4)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto L8f
                return r1
            L8f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyboardRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = keyboardRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl2 = this.this$0;
                KeyboardRepositoryImpl$special$$inlined$map$4$2 keyboardRepositoryImpl$special$$inlined$map$4$2 = new KeyboardRepositoryImpl$special$$inlined$map$4$2();
                keyboardRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                keyboardRepositoryImpl$special$$inlined$map$4$2.this$0 = keyboardRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(keyboardRepositoryImpl$special$$inlined$map$4$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl3 = this.this$0;
                KeyboardRepositoryImpl$special$$inlined$mapNotNull$1$2 keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2 = new KeyboardRepositoryImpl$special$$inlined$mapNotNull$1$2();
                keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2.this$0 = keyboardRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$1 = (KeyboardRepositoryImpl$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl4 = this.this$0;
                KeyboardRepositoryImpl$special$$inlined$map$2$2 keyboardRepositoryImpl$special$$inlined$map$2$2 = new KeyboardRepositoryImpl$special$$inlined$map$2$2();
                keyboardRepositoryImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                keyboardRepositoryImpl$special$$inlined$map$2$2.this$0 = keyboardRepositoryImpl4;
                VarHandle.storeStoreFence();
                Object objCollect4 = keyboardRepositoryImpl$special$$inlined$map$1.collect(keyboardRepositoryImpl$special$$inlined$map$2$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
