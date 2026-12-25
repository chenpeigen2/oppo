package com.android.systemui.common.ui;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 implements Flow {
    public /* synthetic */ int $id$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ConfigurationStateImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ int $id$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ConfigurationStateImpl this$0;

        /* renamed from: com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2$1 r0 = (com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2$1 r0 = new com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2$1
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
                com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1$2$1 r4 = (com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L78
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                r2 = r5
                kotlin.Unit r2 = (kotlin.Unit) r2
                com.android.systemui.common.ui.ConfigurationStateImpl r2 = r4.this$0
                android.content.Context r2 = com.android.systemui.common.ui.ConfigurationStateImpl.access$getContext$p(r2)
                android.content.res.Resources r2 = r2.getResources()
                int r4 = r4.$id$inlined
                int r4 = r2.getDimensionPixelSize(r4)
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r6.emit(r4, r0)
                if (r4 != r1) goto L78
                return r1
            L78:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                ConfigurationStateImpl configurationStateImpl = this.this$0;
                int i = this.$id$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = configurationStateImpl;
                anonymousClass2.$id$inlined = i;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                ConfigurationStateImpl configurationStateImpl2 = this.this$0;
                int i2 = this.$id$inlined;
                ConfigurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2 configurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2 = new ConfigurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2();
                configurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                configurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2.this$0 = configurationStateImpl2;
                configurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2.$id$inlined = i2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(configurationStateImpl$getDimensionPixelOffset$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
