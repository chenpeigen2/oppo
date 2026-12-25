package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricMessageInteractor$special$$inlined$map$7 implements Flow {
    public /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
    public /* synthetic */ FaceHelpMessageDeferralInteractor $faceHelpMessageDeferralInteractor$inlined;
    public /* synthetic */ BiometricMessageInteractor$special$$inlined$filter$1 $this_unsafeTransform$inlined;
    public /* synthetic */ BiometricMessageInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
        public /* synthetic */ FaceHelpMessageDeferralInteractor $faceHelpMessageDeferralInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BiometricMessageInteractor this$0;

        /* renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:34:0x00d2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r6 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Ld3
            L32:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L39:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                kotlin.Pair r2 = (kotlin.Pair) r2
                java.lang.Object r2 = r2.component1()
                com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus r2 = (com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus) r2
                int r4 = r2.msgId
                r5 = 3
                if (r4 != r5) goto L69
                com.android.systemui.deviceentry.domain.interactor.FaceHelpMessageDeferralInteractor r6 = r6.$faceHelpMessageDeferralInteractor$inlined
                java.lang.CharSequence r6 = r6.getDeferredMessage()
                if (r6 == 0) goto L5e
                com.android.systemui.deviceentry.shared.model.FaceMessage r2 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                java.lang.String r6 = r6.toString()
                r2.<init>(r6)
                goto Laf
            L5e:
                com.android.systemui.deviceentry.shared.model.FaceTimeoutMessage r6 = new com.android.systemui.deviceentry.shared.model.FaceTimeoutMessage
                java.lang.String r2 = r2.getMsg()
                r6.<init>(r2)
            L67:
                r2 = r6
                goto Laf
            L69:
                boolean r4 = r2.isLockoutError()
                if (r4 == 0) goto L79
                com.android.systemui.deviceentry.shared.model.FaceLockoutMessage r6 = new com.android.systemui.deviceentry.shared.model.FaceLockoutMessage
                java.lang.String r2 = r2.getMsg()
                r6.<init>(r2)
                goto L67
            L79:
                int r4 = r2.msgId
                if (r4 == r3) goto L80
                r5 = 2
                if (r4 != r5) goto La5
            L80:
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor r4 = r6.$faceAuthInteractor$inlined
                kotlinx.coroutines.flow.StateFlow r4 = r4.isCameraPrivacyInterfering()
                java.lang.Object r4 = r4.getValue()
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto La5
                com.android.systemui.deviceentry.shared.model.FaceMessage r2 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor r6 = r6.this$0
                android.content.res.Resources r6 = com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor.access$getResources$p(r6)
                r4 = 2131953997(0x7f13094d, float:1.954448E38)
                java.lang.String r6 = r6.getString(r4)
                r2.<init>(r6)
                goto Laf
            La5:
                com.android.systemui.deviceentry.shared.model.FaceMessage r6 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                java.lang.String r2 = r2.getMsg()
                r6.<init>(r2)
                goto L67
            Laf:
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r8.emit(r2, r0)
                if (r6 != r1) goto Ld3
                return r1
            Ld3:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = this.$this_unsafeTransform$inlined;
        FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor = this.$faceHelpMessageDeferralInteractor$inlined;
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.$faceAuthInteractor$inlined;
        BiometricMessageInteractor biometricMessageInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$faceHelpMessageDeferralInteractor$inlined = faceHelpMessageDeferralInteractor;
        anonymousClass2.$faceAuthInteractor$inlined = deviceEntryFaceAuthInteractor;
        anonymousClass2.this$0 = biometricMessageInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = biometricMessageInteractor$special$$inlined$filter$1.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
