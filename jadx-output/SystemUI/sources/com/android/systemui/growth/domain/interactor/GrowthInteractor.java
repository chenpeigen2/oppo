package com.android.systemui.growth.domain.interactor;

import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import dagger.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GrowthInteractor extends ExclusiveActivatable {
    public static final String ACTION_DEVICE_ENTERED_DIRECTLY = "com.android.systemui.growth.action.DEVICE_ENTERED_DIRECTLY";
    public static final Companion Companion = new Companion();
    private final BroadcastSender broadcastSender;
    private final Lazy deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final String growthAppPackageName;
    public final int growthBroadcastDelayMillis;
    private final String growthReceiverClassName;
    private final Resources resources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getACTION_DEVICE_ENTERED_DIRECTLY$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrowthInteractor.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = GrowthInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (FlowCollector) obj;
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r0.emit(r9, r8) != r2) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                boolean r1 = r8.Z$0
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r8.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L23
                if (r3 == r5) goto L1f
                if (r3 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r9)
                goto L4d
            L18:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L1f:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3a
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                if (r1 == 0) goto L4d
                com.android.systemui.growth.domain.interactor.GrowthInteractor r9 = com.android.systemui.growth.domain.interactor.GrowthInteractor.this
                int r9 = r9.growthBroadcastDelayMillis
                long r6 = (long) r9
                r8.L$0 = r0
                r8.Z$0 = r1
                r8.label = r5
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                if (r9 != r2) goto L3a
                goto L4c
            L3a:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r3
                r8.Z$0 = r1
                r8.label = r4
                java.lang.Object r8 = r0.emit(r9, r8)
                if (r8 != r2) goto L4d
            L4c:
                return r2
            L4d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.growth.domain.interactor.GrowthInteractor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ GrowthInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Unit unitAccess$sendBroadcast = GrowthInteractor.access$sendBroadcast(this.this$0);
            return unitAccess$sendBroadcast == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unitAccess$sendBroadcast : Unit.INSTANCE;
        }
    }

    public GrowthInteractor(Resources resources, Lazy lazy, DeviceProvisioningInteractor deviceProvisioningInteractor, BroadcastSender broadcastSender) {
        this.resources = resources;
        this.deviceEntryInteractor = lazy;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.broadcastSender = broadcastSender;
        this.growthAppPackageName = resources.getString(R.string.config_growthAppPackageName);
        this.growthReceiverClassName = resources.getString(R.string.config_growthReceiverClassName);
        this.growthBroadcastDelayMillis = resources.getInteger(R.integer.config_growthBroadcastDelayMillis);
    }

    public static final Unit access$sendBroadcast(GrowthInteractor growthInteractor) {
        if (!growthInteractor.deviceProvisioningInteractor.m6859isDeviceProvisioned()) {
            return Unit.INSTANCE;
        }
        Intent intent = new Intent();
        intent.setAction(ACTION_DEVICE_ENTERED_DIRECTLY);
        if (growthInteractor.growthAppPackageName.length() > 0 && growthInteractor.growthReceiverClassName.length() > 0) {
            intent.setComponent(new ComponentName(growthInteractor.growthAppPackageName, growthInteractor.growthReceiverClassName));
        }
        growthInteractor.broadcastSender.sendBroadcastAsUser(intent, UserHandle.CURRENT);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.growth.domain.interactor.GrowthInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1 r0 = (com.android.systemui.growth.domain.interactor.GrowthInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1 r0 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            dagger.Lazy r6 = r5.deviceEntryInteractor
            java.lang.Object r6 = r6.get()
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor r6 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor) r6
            kotlinx.coroutines.flow.StateFlow r6 = r6.isDeviceEnteredDirectly()
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2 r2 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2
            r2.<init>(r3)
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.transformLatest(r6, r2)
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3 r2 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            java.lang.String r5 = "isDeviceEnteredDirectly flow completed unexpectedly"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.growth.domain.interactor.GrowthInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
