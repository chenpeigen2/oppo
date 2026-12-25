package com.android.systemui.volume.domain.interactor;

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
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioOutputInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioOutputInteractor this$0;

        /* renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L32
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1 r5 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6c
            L32:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r3
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                r2 = r6
                android.media.AudioDeviceInfo r2 = (android.media.AudioDeviceInfo) r2
                if (r2 == 0) goto L48
                com.android.systemui.volume.domain.interactor.AudioOutputInteractor r5 = r5.this$0
                com.android.systemui.volume.domain.model.AudioOutputDevice r3 = com.android.systemui.volume.domain.interactor.AudioOutputInteractor.access$toAudioOutputDevice(r5, r2)
            L48:
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r4
                java.lang.Object r5 = r7.emit(r3, r0)
                if (r5 != r1) goto L6c
                return r1
            L6c:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = audioOutputInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow = this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor2 = this.this$0;
                AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2 audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2 = new AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2();
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.this$0 = audioOutputInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor3 = this.this$0;
                AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 = new AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2();
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.this$0 = audioOutputInteractor3;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow2.collect(audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
