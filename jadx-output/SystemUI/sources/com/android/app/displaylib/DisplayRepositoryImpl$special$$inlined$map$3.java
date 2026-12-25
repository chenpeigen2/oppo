package com.android.app.displaylib;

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
public final class DisplayRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DisplayRepositoryImpl this$0;

        /* renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r14
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1 r0 = new com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r12 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r0.L$1
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3$2$1 r12 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto Lb4
            L33:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r14 = r12.$this_unsafeFlow
                r2 = r13
                java.util.Set r2 = (java.util.Set) r2
                r5 = 4096(0x1000, double:2.0237E-320)
                boolean r7 = android.os.Trace.isTagEnabled(r5)
                if (r7 == 0) goto L4b
                java.lang.String r3 = "DisplayRepository#filteringExternalDisplays"
            L4b:
                r7 = 0
                if (r3 == 0) goto L50
                r8 = r4
                goto L51
            L50:
                r8 = r7
            L51:
                if (r8 == 0) goto L56
                com.android.app.tracing.TraceUtilsKt.beginSlice(r5, r3)
            L56:
                java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L86
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L86
                r3.<init>()     // Catch: java.lang.Throwable -> L86
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L86
            L61:
                boolean r9 = r2.hasNext()     // Catch: java.lang.Throwable -> L86
                if (r9 == 0) goto L88
                java.lang.Object r9 = r2.next()     // Catch: java.lang.Throwable -> L86
                r10 = r9
                java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Throwable -> L86
                int r10 = r10.intValue()     // Catch: java.lang.Throwable -> L86
                com.android.app.displaylib.DisplayRepositoryImpl r11 = r12.this$0     // Catch: java.lang.Throwable -> L86
                java.lang.Integer r10 = com.android.app.displaylib.DisplayRepositoryImpl.access$getDisplayType(r11, r10)     // Catch: java.lang.Throwable -> L86
                if (r10 != 0) goto L7b
                goto L61
            L7b:
                int r10 = r10.intValue()     // Catch: java.lang.Throwable -> L86
                r11 = 2
                if (r10 != r11) goto L61
                r3.add(r9)     // Catch: java.lang.Throwable -> L86
                goto L61
            L86:
                r12 = move-exception
                goto Lb7
            L88:
                java.util.Set r12 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r3)     // Catch: java.lang.Throwable -> L86
                if (r8 == 0) goto L91
                android.os.Trace.traceEnd(r5)
            L91:
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$2 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
                r0.L$3 = r13
                r0.I$0 = r7
                r0.label = r4
                java.lang.Object r12 = r14.emit(r12, r0)
                if (r12 != r1) goto Lb4
                return r1
            Lb4:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            Lb7:
                if (r8 == 0) goto Lbc
                android.os.Trace.traceEnd(r5)
            Lbc:
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DisplayRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl = (DisplayRepositoryImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = displayRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow = this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = (DisplayRepositoryImpl$mapElementsLazily$State) this.this$0;
                DisplayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2 displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2 = new DisplayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2();
                displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2.$emptyInitialState$inlined = displayRepositoryImpl$mapElementsLazily$State;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(displayRepositoryImpl$mapElementsLazily$$inlined$filter$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$4 = (DisplayRepositoryImpl$special$$inlined$map$4) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl2 = (DisplayRepositoryImpl) this.this$0;
                DisplayRepositoryImpl$special$$inlined$map$6$2 displayRepositoryImpl$special$$inlined$map$6$2 = new DisplayRepositoryImpl$special$$inlined$map$6$2();
                displayRepositoryImpl$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$special$$inlined$map$6$2.this$0 = displayRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect3 = displayRepositoryImpl$special$$inlined$map$4.collect(displayRepositoryImpl$special$$inlined$map$6$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$42 = (DisplayRepositoryImpl$special$$inlined$map$4) this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl3 = (DisplayRepositoryImpl) this.this$0;
                DisplayRepositoryImpl$special$$inlined$map$7$2 displayRepositoryImpl$special$$inlined$map$7$2 = new DisplayRepositoryImpl$special$$inlined$map$7$2();
                displayRepositoryImpl$special$$inlined$map$7$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$special$$inlined$map$7$2.this$0 = displayRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect4 = displayRepositoryImpl$special$$inlined$map$42.collect(displayRepositoryImpl$special$$inlined$map$7$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
