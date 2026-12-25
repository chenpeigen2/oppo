package com.android.settingslib.volume.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1 implements Flow {
    public /* synthetic */ int $audioStream$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ int $audioStream$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioRepositoryImpl this$0;

        /* renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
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
        public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
            /*
                r3 = this;
                boolean r4 = r5 instanceof com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r4 == 0) goto L13
                r4 = r5
                com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1$2$1 r4 = (com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                int r0 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r0 & r1
                if (r2 == 0) goto L13
                int r0 = r0 - r1
                r4.label = r0
                goto L18
            L13:
                com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1$2$1 r4 = new com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStream-tLTdkI8$$inlined$map$1$2$1
                r4.<init>(r5)
            L18:
                java.lang.Object r5 = r4.result
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L30
                if (r1 != r2) goto L29
                kotlin.ResultKt.throwOnFailure(r5)
                goto L46
            L29:
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r3)
                r3 = 0
                return r3
            L30:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.flow.FlowCollector r5 = r3.$this_unsafeFlow
                com.android.settingslib.volume.data.repository.AudioRepositoryImpl r1 = r3.this$0
                int r3 = r3.$audioStream$inlined
                com.android.settingslib.volume.shared.model.AudioStreamModel r3 = com.android.settingslib.volume.data.repository.AudioRepositoryImpl.m5383access$getCurrentAudioStreamtLTdkI8(r1, r3)
                r4.label = r2
                java.lang.Object r3 = r5.emit(r3, r4)
                if (r3 != r0) goto L46
                return r0
            L46:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        AudioRepositoryImpl audioRepositoryImpl = this.this$0;
        int i = this.$audioStream$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = audioRepositoryImpl;
        anonymousClass2.$audioStream$inlined = i;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
