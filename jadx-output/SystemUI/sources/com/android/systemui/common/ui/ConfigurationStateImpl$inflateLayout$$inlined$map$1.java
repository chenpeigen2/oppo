package com.android.systemui.common.ui;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConfigurationStateImpl$inflateLayout$$inlined$map$1 implements Flow {
    public /* synthetic */ boolean $attachToRoot$inlined;
    public /* synthetic */ int $id$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewGroup $root$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ConfigurationStateImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ boolean $attachToRoot$inlined;
        public /* synthetic */ int $id$inlined;
        public /* synthetic */ ViewGroup $root$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ConfigurationStateImpl this$0;

        /* renamed from: com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r8 instanceof com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2$1 r0 = (com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2$1 r0 = new com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2$1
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
                com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1$2$1 r6 = (com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L72
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                kotlin.Unit r2 = (kotlin.Unit) r2
                com.android.systemui.common.ui.ConfigurationStateImpl r2 = r6.this$0
                android.view.LayoutInflater r2 = r2.layoutInflater
                int r4 = r6.$id$inlined
                android.view.ViewGroup r5 = r6.$root$inlined
                boolean r6 = r6.$attachToRoot$inlined
                android.view.View r6 = r2.inflate(r4, r5, r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r6 = r8.emit(r6, r0)
                if (r6 != r1) goto L72
                return r1
            L72:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.ConfigurationStateImpl$inflateLayout$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ ConfigurationStateImpl$inflateLayout$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                ConfigurationStateImpl configurationStateImpl = this.this$0;
                int i = this.$id$inlined;
                ViewGroup viewGroup = this.$root$inlined;
                boolean z = this.$attachToRoot$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = configurationStateImpl;
                anonymousClass2.$id$inlined = i;
                anonymousClass2.$root$inlined = viewGroup;
                anonymousClass2.$attachToRoot$inlined = z;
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
                ViewGroup viewGroup2 = this.$root$inlined;
                boolean z2 = this.$attachToRoot$inlined;
                ConfigurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2 configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2 = new ConfigurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2();
                configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2.this$0 = configurationStateImpl2;
                configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2.$id$inlined = i2;
                configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2.$root$inlined = viewGroup2;
                configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2.$attachToRoot$inlined = z2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(configurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
