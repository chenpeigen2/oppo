package com.oplus.systemui.notification.lockscreen.effect;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ int $user$inlined;
    public /* synthetic */ NotificationEffectRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ int $user$inlined;
        public /* synthetic */ NotificationEffectRepository this$0;

        /* renamed from: com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2$1 r0 = (com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2$1 r0 = new com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1$2$1 r7 = (com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L94
            L31:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r2 = r8
                kotlin.Unit r2 = (kotlin.Unit) r2
                com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository r2 = r7.this$0
                int r7 = r7.$user$inlined
                boolean r7 = com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository.access$iSupportStrokeSettingEnabled(r2, r7)
                boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.getEnableLightFeature()
                r4 = 0
                if (r2 == 0) goto L53
                if (r7 == 0) goto L53
                r2 = r3
                goto L54
            L53:
                r2 = r4
            L54:
                com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository.isSupportBlurStroke = r2
                boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r2 == 0) goto L6d
                java.lang.String r2 = "Notification"
                boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
                if (r2 == 0) goto L6d
                java.lang.String r2 = "isSupportStrokeLine: enabled: "
                java.lang.String r5 = "CapsuleEffectRepository-->"
                java.lang.String r6 = "SystemUi--Notification"
                com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r2, r5, r6, r7)
            L6d:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r8
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto L94
                return r1
            L94:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository$isStrokeLineEnable$lambda$2$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        NotificationEffectRepository notificationEffectRepository = this.this$0;
        int i = this.$user$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = notificationEffectRepository;
        anonymousClass2.$user$inlined = i;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
