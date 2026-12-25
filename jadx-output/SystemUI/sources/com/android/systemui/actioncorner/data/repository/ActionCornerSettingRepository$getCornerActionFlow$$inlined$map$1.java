package com.android.systemui.actioncorner.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ActionCornerSettingRepository receiver$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ActionCornerSettingRepository receiver$inlined;

        /* renamed from: com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2$1 r0 = (com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2$1 r0 = new com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2$1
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
                com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1$2$1 r4 = (com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L82
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                r6 = r5
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                switch(r6) {
                    case 1: goto L5c;
                    case 2: goto L59;
                    case 3: goto L56;
                    case 4: goto L53;
                    case 5: goto L50;
                    case 6: goto L4d;
                    case 7: goto L4a;
                    default: goto L47;
                }
            L47:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.NONE
                goto L5e
            L4a:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.NONE
                goto L5e
            L4d:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.NONE
                goto L5e
            L50:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.LOCKSCREEN
                goto L5e
            L53:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.QUICK_SETTINGS
                goto L5e
            L56:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.NOTIFICATIONS
                goto L5e
            L59:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.OVERVIEW
                goto L5e
            L5c:
                com.android.systemui.actioncorner.data.model.ActionType r6 = com.android.systemui.actioncorner.data.model.ActionType.HOME
            L5e:
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L82
                return r1
            L82:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        ActionCornerSettingRepository actionCornerSettingRepository = this.receiver$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.receiver$inlined = actionCornerSettingRepository;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
