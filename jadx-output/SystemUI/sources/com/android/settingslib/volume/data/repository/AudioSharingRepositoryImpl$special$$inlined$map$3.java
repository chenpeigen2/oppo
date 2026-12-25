package com.android.settingslib.volume.data.repository;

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
public final class AudioSharingRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioSharingRepositoryImpl this$0;

        /* renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        
            if (r7.emit(r9, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r0 = new com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L3b
                if (r2 == r5) goto L33
                if (r2 != r4) goto L2d
                kotlin.ResultKt.throwOnFailure(r9)
                goto L61
            L2d:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L33:
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L56
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl r7 = r7.this$0
                r0.L$0 = r9
                r0.label = r5
                java.lang.Object r7 = com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl.access$getCachedDeviceFromGroupId(r7, r8, r0)
                if (r7 != r1) goto L53
                goto L60
            L53:
                r6 = r9
                r9 = r7
                r7 = r6
            L56:
                r0.L$0 = r3
                r0.label = r4
                java.lang.Object r7 = r7.emit(r9, r0)
                if (r7 != r1) goto L61
            L60:
                return r1
            L61:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AudioSharingRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = audioSharingRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                StateFlow stateFlow2 = (StateFlow) this.$this_unsafeTransform$inlined;
                AudioSharingRepositoryImpl audioSharingRepositoryImpl2 = this.this$0;
                AudioSharingRepositoryImpl$special$$inlined$map$5$2 audioSharingRepositoryImpl$special$$inlined$map$5$2 = new AudioSharingRepositoryImpl$special$$inlined$map$5$2();
                audioSharingRepositoryImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                audioSharingRepositoryImpl$special$$inlined$map$5$2.this$0 = audioSharingRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(audioSharingRepositoryImpl$special$$inlined$map$5$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                AudioSharingRepositoryImpl$special$$inlined$map$6 audioSharingRepositoryImpl$special$$inlined$map$6 = (AudioSharingRepositoryImpl$special$$inlined$map$6) this.$this_unsafeTransform$inlined;
                AudioSharingRepositoryImpl audioSharingRepositoryImpl3 = this.this$0;
                AudioSharingRepositoryImpl$special$$inlined$map$4$2 audioSharingRepositoryImpl$special$$inlined$map$4$2 = new AudioSharingRepositoryImpl$special$$inlined$map$4$2();
                audioSharingRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                audioSharingRepositoryImpl$special$$inlined$map$4$2.this$0 = audioSharingRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect3 = audioSharingRepositoryImpl$special$$inlined$map$6.collect(audioSharingRepositoryImpl$special$$inlined$map$4$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
