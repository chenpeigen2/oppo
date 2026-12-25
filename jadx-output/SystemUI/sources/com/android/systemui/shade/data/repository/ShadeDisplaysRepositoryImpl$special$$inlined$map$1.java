package com.android.systemui.shade.data.repository;

import com.android.systemui.shade.display.ShadeDisplayPolicy;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeDisplaysRepositoryImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ShadeDisplayPolicy $defaultPolicy$inlined;
    public /* synthetic */ Set $policies$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ShadeDisplaysRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ShadeDisplayPolicy $defaultPolicy$inlined;
        public /* synthetic */ Set $policies$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ShadeDisplaysRepositoryImpl this$0;

        /* renamed from: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.shade.display.ShadeDisplayPolicy r0 = r9.$defaultPolicy$inlined
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl r1 = r9.this$0
                boolean r2 = r11 instanceof com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r11
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r2 = (com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r2 = new com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1
                r2.<init>(r11)
            L1c:
                java.lang.Object r11 = r2.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3c
                if (r4 != r5) goto L35
                java.lang.Object r9 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r2.L$1
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r9 = (com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto L9c
            L35:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L3c:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r4 = r10
                kotlin.Unit r4 = (kotlin.Unit) r4
                com.android.systemui.util.settings.GlobalSettings r4 = com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl.access$getGlobalSettings$p(r1)
                java.lang.String r6 = "shade_display_awareness"
                java.lang.String r4 = r4.getString(r6)
                java.util.Set r9 = r9.$policies$inlined
                java.util.Iterator r9 = r9.iterator()
            L55:
                boolean r7 = r9.hasNext()
                if (r7 == 0) goto L6d
                java.lang.Object r7 = r9.next()
                com.android.systemui.shade.display.ShadeDisplayPolicy r7 = (com.android.systemui.shade.display.ShadeDisplayPolicy) r7
                java.lang.String r8 = r7.getName()
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
                if (r8 == 0) goto L55
                r0 = r7
                goto L78
            L6d:
                com.android.systemui.util.settings.GlobalSettings r9 = com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl.access$getGlobalSettings$p(r1)
                java.lang.String r1 = r0.getName()
                r9.putString(r6, r1)
            L78:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r2.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r2.L$1 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r2.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r2.L$3 = r9
                r9 = 0
                r2.I$0 = r9
                r2.label = r5
                java.lang.Object r9 = r11.emit(r0, r2)
                if (r9 != r3) goto L9c
                return r3
            L9c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl = this.this$0;
        Set set = this.$policies$inlined;
        ShadeDisplayPolicy shadeDisplayPolicy = this.$defaultPolicy$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = shadeDisplaysRepositoryImpl;
        anonymousClass2.$policies$inlined = set;
        anonymousClass2.$defaultPolicy$inlined = shadeDisplayPolicy;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
