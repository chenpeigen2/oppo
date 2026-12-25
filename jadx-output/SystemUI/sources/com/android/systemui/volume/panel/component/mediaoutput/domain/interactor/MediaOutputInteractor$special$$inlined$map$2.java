package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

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
public final class MediaOutputInteractor$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ MediaOutputInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MediaOutputInteractor this$0;

        /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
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
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2$1 r1 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2$1 r1 = new com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3a
                if (r3 != r5) goto L34
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2$2$1 r7 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L81
            L34:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r4
            L3a:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$MediaControllers r9 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor.MediaControllers) r9
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions r3 = new com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions
                android.media.session.MediaController r6 = r9.getLocal()
                if (r6 == 0) goto L4f
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r6 = com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor.access$mediaDeviceSession(r0, r6)
                goto L50
            L4f:
                r6 = r4
            L50:
                android.media.session.MediaController r9 = r9.getRemote()
                if (r9 == 0) goto L5a
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r4 = com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor.access$mediaDeviceSession(r0, r9)
            L5a:
                r3.<init>(r6, r4)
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
                java.lang.Object r7 = r7.emit(r3, r1)
                if (r7 != r2) goto L81
                return r2
            L81:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ MediaOutputInteractor$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = this.$this_unsafeTransform$inlined;
                MediaOutputInteractor mediaOutputInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = mediaOutputInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow2 = this.$this_unsafeTransform$inlined;
                MediaOutputInteractor mediaOutputInteractor2 = this.this$0;
                MediaOutputInteractor$special$$inlined$map$3$2 mediaOutputInteractor$special$$inlined$map$3$2 = new MediaOutputInteractor$special$$inlined$map$3$2();
                mediaOutputInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                mediaOutputInteractor$special$$inlined$map$3$2.this$0 = mediaOutputInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(mediaOutputInteractor$special$$inlined$map$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
