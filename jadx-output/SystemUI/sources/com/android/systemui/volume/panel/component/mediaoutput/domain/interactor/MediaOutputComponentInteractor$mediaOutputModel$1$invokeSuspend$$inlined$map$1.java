package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import com.android.systemui.volume.domain.model.AudioOutputDevice;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 implements Flow {
    public /* synthetic */ AudioOutputDevice $currentAudioDevice$inlined;
    public /* synthetic */ boolean $isInAudioSharing$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ AudioOutputDevice $currentAudioDevice$inlined;
        public /* synthetic */ boolean $isInAudioSharing$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r14
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r12 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r0.L$1
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r12 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto L87
            L31:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                r12 = 0
                return r12
            L38:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r14 = r12.$this_unsafeFlow
                r2 = r13
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.SessionWithPlaybackState r2 = (com.android.systemui.volume.panel.component.mediaoutput.shared.model.SessionWithPlaybackState) r2
                if (r2 != 0) goto L4f
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$Idle r2 = new com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$Idle
                com.android.systemui.volume.domain.model.AudioOutputDevice r4 = r12.$currentAudioDevice$inlined
                boolean r12 = r12.$isInAudioSharing$inlined
                boolean r5 = r4 instanceof com.android.systemui.volume.domain.model.AudioOutputDevice.Unknown
                r5 = r5 ^ r3
                r2.<init>(r4, r12, r5)
                goto L63
            L4f:
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$MediaSession r6 = new com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$MediaSession
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r7 = r2.getSession()
                boolean r8 = r2.isPlaybackActive
                com.android.systemui.volume.domain.model.AudioOutputDevice r9 = r12.$currentAudioDevice$inlined
                boolean r10 = r12.$isInAudioSharing$inlined
                boolean r12 = r9 instanceof com.android.systemui.volume.domain.model.AudioOutputDevice.Unknown
                r11 = r12 ^ 1
                r6.<init>(r7, r8, r9, r10, r11)
                r2 = r6
            L63:
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$0 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
                r0.L$3 = r12
                r12 = 0
                r0.I$0 = r12
                r0.label = r3
                java.lang.Object r12 = r14.emit(r2, r0)
                if (r12 != r1) goto L87
                return r1
            L87:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        AudioOutputDevice audioOutputDevice = this.$currentAudioDevice$inlined;
        boolean z = this.$isInAudioSharing$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$currentAudioDevice$inlined = audioOutputDevice;
        anonymousClass2.$isInAudioSharing$inlined = z;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
