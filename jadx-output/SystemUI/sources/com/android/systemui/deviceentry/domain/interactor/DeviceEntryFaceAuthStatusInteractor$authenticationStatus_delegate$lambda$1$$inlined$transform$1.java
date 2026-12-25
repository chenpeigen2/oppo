package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthStatusInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ DeviceEntryFaceAuthStatusInteractor this$0;

        /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes6.dex */
        public final class C01731 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C01731(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ba, code lost:
        
            if (r9.emit(r0, r1) == r2) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00dd, code lost:
        
            if (r9.emit(r11, r1) == r2) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00df, code lost:
        
            return r2;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1.AnonymousClass1.C01731
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1$1$1 r1 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1.AnonymousClass1.C01731) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1$1$1 r1 = new com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1$1$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L47
                if (r3 == r5) goto L32
                if (r3 != r4) goto L2b
                goto L36
            L2b:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L32:
                java.lang.Object r9 = r1.L$4
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r9 = (com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus) r9
            L36:
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$2
                com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus r9 = (com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus) r9
                java.lang.Object r9 = r1.L$1
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Le0
            L47:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$$this$flow
                r11 = r10
                com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus r11 = (com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus) r11
                boolean r3 = r11 instanceof com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus
                if (r3 == 0) goto L67
                r3 = r11
                com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus r3 = (com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus) r3
                int r6 = r3.getAcquiredInfo()
                r7 = 20
                if (r6 != r7) goto L67
                com.android.systemui.biometrics.FaceHelpMessageDebouncer r6 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor.access$getFaceHelpMessageDebouncer$p(r0)
                long r7 = r3.createdAt
                r6.startNewFaceAuthSession(r7)
            L67:
                boolean r3 = r11 instanceof com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus
                r6 = 0
                if (r3 == 0) goto Lbd
                java.util.Set r3 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor.access$getFaceAcquiredInfoIgnoreList$p(r0)
                r4 = r11
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r4 = (com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus) r4
                int r7 = r4.getMsgId()
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
                boolean r3 = r3.contains(r7)
                if (r3 != 0) goto L88
                com.android.systemui.biometrics.FaceHelpMessageDebouncer r3 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor.access$getFaceHelpMessageDebouncer$p(r0)
                r3.addMessage(r4)
            L88:
                com.android.systemui.biometrics.FaceHelpMessageDebouncer r0 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor.access$getFaceHelpMessageDebouncer$p(r0)
                long r3 = r4.createdAt
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r0 = r0.getMessageToShow(r3)
                if (r0 == 0) goto Le0
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r1.L$4 = r10
                r1.I$0 = r6
                r1.label = r5
                java.lang.Object r9 = r9.emit(r0, r1)
                if (r9 != r2) goto Le0
                goto Ldf
            Lbd:
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r10
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r9 = r9.emit(r11, r1)
                if (r9 != r2) goto Le0
            Ldf:
                return r2
            Le0:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1(Flow flow, Continuation continuation, DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = deviceEntryFaceAuthStatusInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1 deviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1 = new DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        deviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1.L$0 = obj;
        return deviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = deviceEntryFaceAuthStatusInteractor;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
