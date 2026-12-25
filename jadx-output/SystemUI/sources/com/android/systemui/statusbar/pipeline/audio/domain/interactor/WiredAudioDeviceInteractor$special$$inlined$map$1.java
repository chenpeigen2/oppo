package com.android.systemui.statusbar.pipeline.audio.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WiredAudioDeviceInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ WiredAudioDeviceInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ WiredAudioDeviceInteractor this$0;

        /* renamed from: com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c4 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0079 A[EDGE_INSN: B:50:0x0079->B:30:0x0079 BREAK  A[LOOP:0: B:15:0x0047->B:54:?], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:0: B:15:0x0047->B:54:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2$1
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
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1$2$1 r9 = (com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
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
                java.util.List r11 = (java.util.List) r11
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.Iterator r2 = r11.iterator()
            L47:
                boolean r5 = r2.hasNext()
                r6 = 11
                if (r5 == 0) goto L78
                java.lang.Object r5 = r2.next()
                android.media.AudioDeviceInfo r5 = (android.media.AudioDeviceInfo) r5
                int r7 = r5.getType()
                r8 = 3
                if (r7 == r8) goto L70
                if (r7 == r6) goto L64
                r5 = 22
                if (r7 == r5) goto L70
            L62:
                r5 = r3
                goto L75
            L64:
                boolean r5 = r5.isSource()
                if (r5 == 0) goto L62
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice r5 = new com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice
                r5.<init>(r4)
                goto L75
            L70:
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice r5 = new com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice
                r5.<init>(r4)
            L75:
                if (r5 == 0) goto L47
                goto L79
            L78:
                r5 = r3
            L79:
                r2 = 0
                if (r5 != 0) goto La1
                java.util.Iterator r11 = r11.iterator()
            L80:
                boolean r5 = r11.hasNext()
                if (r5 == 0) goto La2
                java.lang.Object r5 = r11.next()
                android.media.AudioDeviceInfo r5 = (android.media.AudioDeviceInfo) r5
                int r5 = r5.getType()
                r7 = 4
                if (r5 == r7) goto L9a
                r7 = 5
                if (r5 == r7) goto L9a
                if (r5 == r6) goto L9a
                r5 = r3
                goto L9f
            L9a:
                com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice r5 = new com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice
                r5.<init>(r2)
            L9f:
                if (r5 == 0) goto L80
            La1:
                r3 = r5
            La2:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r0.I$0 = r2
                r0.label = r4
                java.lang.Object r9 = r9.emit(r3, r0)
                if (r9 != r1) goto Lc5
                return r1
            Lc5:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        WiredAudioDeviceInteractor wiredAudioDeviceInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = wiredAudioDeviceInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
