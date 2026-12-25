package com.android.systemui.statusbar.pipeline.satellite.data.demo;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ DemoDeviceBasedSatelliteDataSource this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DemoDeviceBasedSatelliteDataSource this$0;

        /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r9 = (com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lc5
            L33:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                android.os.Bundle r11 = (android.os.Bundle) r11
                int r2 = com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource.$r8$clinit
                java.lang.String r2 = "satellite"
                java.lang.String r2 = r11.getString(r2)
                r5 = 0
                if (r2 != 0) goto L4d
                goto La2
            L4d:
                java.lang.String r6 = "show"
                boolean r2 = r2.equals(r6)
                if (r2 != 0) goto L56
                goto La2
            L56:
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$DemoSatelliteEvent r3 = new com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$DemoSatelliteEvent
                java.lang.String r2 = "connection"
                java.lang.String r2 = r11.getString(r2)
                if (r2 != 0) goto L63
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r2 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.Unknown
                goto L91
            L63:
                int r6 = r2.length()     // Catch: java.lang.IllegalArgumentException -> L8f
                if (r6 <= 0) goto L8a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L8f
                r6.<init>()     // Catch: java.lang.IllegalArgumentException -> L8f
                char r7 = r2.charAt(r5)     // Catch: java.lang.IllegalArgumentException -> L8f
                java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.IllegalArgumentException -> L8f
                java.util.Locale r8 = java.util.Locale.ROOT     // Catch: java.lang.IllegalArgumentException -> L8f
                java.lang.String r7 = r7.toUpperCase(r8)     // Catch: java.lang.IllegalArgumentException -> L8f
                r6.append(r7)     // Catch: java.lang.IllegalArgumentException -> L8f
                java.lang.String r2 = r2.substring(r4)     // Catch: java.lang.IllegalArgumentException -> L8f
                r6.append(r2)     // Catch: java.lang.IllegalArgumentException -> L8f
                java.lang.String r2 = r6.toString()     // Catch: java.lang.IllegalArgumentException -> L8f
            L8a:
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r2 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.valueOf(r2)     // Catch: java.lang.IllegalArgumentException -> L8f
                goto L91
            L8f:
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r2 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.Unknown
            L91:
                java.lang.String r6 = "level"
                java.lang.String r11 = r11.getString(r6)
                if (r11 == 0) goto L9e
                int r11 = java.lang.Integer.parseInt(r11)
                goto L9f
            L9e:
                r11 = r5
            L9f:
                r3.<init>(r2, r11)
            La2:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r0.I$0 = r5
                r0.label = r4
                java.lang.Object r9 = r9.emit(r3, r0)
                if (r9 != r1) goto Lc5
                return r1
            Lc5:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        DemoDeviceBasedSatelliteDataSource demoDeviceBasedSatelliteDataSource = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = demoDeviceBasedSatelliteDataSource;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
