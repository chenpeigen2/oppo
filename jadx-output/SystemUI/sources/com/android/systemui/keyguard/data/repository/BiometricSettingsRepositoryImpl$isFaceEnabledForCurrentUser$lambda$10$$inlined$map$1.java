package com.android.systemui.keyguard.data.repository;

import android.content.pm.UserInfo;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ UserInfo $userInfo$inlined;
    public /* synthetic */ BiometricSettingsRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ UserInfo $userInfo$inlined;
        public /* synthetic */ BiometricSettingsRepositoryImpl this$0;

        /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r7 instanceof com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1$2$1 r5 = (com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L84
            L31:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                r2 = r6
                kotlin.Triple r2 = (kotlin.Triple) r2
                com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl r2 = r5.this$0
                java.util.Map r2 = com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl.access$getFaceEnabledForUser$p(r2)
                android.content.pm.UserInfo r5 = r5.$userInfo$inlined
                int r5 = r5.id
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                java.lang.Object r5 = r2.get(r5)
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                r2 = 0
                if (r5 == 0) goto L5c
                boolean r5 = r5.booleanValue()
                goto L5d
            L5c:
                r5 = r2
            L5d:
                java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r4
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r6
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L84
                return r1
            L84:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnabledForCurrentUser$lambda$10$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl = this.this$0;
                UserInfo userInfo = this.$userInfo$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = biometricSettingsRepositoryImpl;
                anonymousClass2.$userInfo$inlined = userInfo;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl2 = this.this$0;
                UserInfo userInfo2 = this.$userInfo$inlined;
                BiometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2 biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2 = new BiometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2();
                biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.this$0 = biometricSettingsRepositoryImpl2;
                biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.$userInfo$inlined = userInfo2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
