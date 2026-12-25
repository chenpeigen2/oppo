package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayRepositoryImpl$special$$inlined$map$5 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DisplayRepositoryImpl this$0;

        /* renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.app.displaylib.DisplayRepositoryImpl r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r1 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r1 = new com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3b
                if (r3 != r5) goto L35
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r7 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lac
            L35:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r4
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                java.lang.Integer r9 = (java.lang.Integer) r9
                if (r9 == 0) goto L88
                int r9 = r9.intValue()
                android.view.Display r3 = r0.getDisplay(r9)
                if (r3 != 0) goto L57
                android.hardware.display.DisplayManager r3 = com.android.app.displaylib.DisplayRepositoryImpl.access$getDisplayManager$p(r0)
                android.view.Display r3 = r3.getDisplay(r9)
            L57:
                if (r3 == 0) goto L88
                java.lang.String r3 = r3.getUniqueId()
                if (r3 != 0) goto L60
                goto L88
            L60:
                android.hardware.display.DisplayManager r4 = com.android.app.displaylib.DisplayRepositoryImpl.access$getDisplayManager$p(r0)
                int r4 = r4.getExternalDisplayConnectionPreference(r3)
                com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1 r6 = new com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1
                r6.<init>()
                r6.$id = r9
                r6.this$0 = r0
                r6.$uniqueId = r3
                r6.id = r9
                if (r4 == r5) goto L80
                r9 = 2
                if (r4 == r9) goto L7d
                com.android.app.displaylib.ExternalDisplayConnectionType r9 = com.android.app.displaylib.ExternalDisplayConnectionType.NOT_SPECIFIED
                goto L82
            L7d:
                com.android.app.displaylib.ExternalDisplayConnectionType r9 = com.android.app.displaylib.ExternalDisplayConnectionType.MIRROR
                goto L82
            L80:
                com.android.app.displaylib.ExternalDisplayConnectionType r9 = com.android.app.displaylib.ExternalDisplayConnectionType.DESKTOP
            L82:
                r6.connectionType = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                r4 = r6
            L88:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$3 = r8
                r8 = 0
                r1.I$0 = r8
                r1.label = r5
                java.lang.Object r7 = r7.emit(r4, r1)
                if (r7 != r2) goto Lac
                return r2
            Lac:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DisplayRepositoryImpl$special$$inlined$map$5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = displayRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                DisplayRepositoryImpl displayRepositoryImpl2 = this.this$0;
                DisplayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2 displayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2 = new DisplayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2();
                displayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                displayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2.this$0 = displayRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(displayRepositoryImpl$mirroringSettingFlow$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
