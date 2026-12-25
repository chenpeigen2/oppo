package com.oplus.systemui.statusbar.pipeline.mobile.data;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusMobileConnectionsRepositoryImpl$simState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BroadcastDispatcher $broadcastDispatcher;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        final /* synthetic */ Ref$ObjectRef<SimStateModel> $model;
        int label;
        final /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$model = ref$ObjectRef;
            this.this$0 = oplusMobileConnectionsRepositoryImpl;
            this.$$this$conflatedCallbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$model, this.this$0, this.$$this$conflatedCallbackFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef<SimStateModel> ref$ObjectRef = this.$model;
            OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
            ref$ObjectRef.element = SimStateModel.Companion.from(ref$ObjectRef.element, oplusMobileConnectionsRepositoryImpl.resolveSlotCount());
            this.this$0.updateSimState(this.$model.element, -1);
            Ref$ObjectRef<SimStateModel> ref$ObjectRef2 = this.$model;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("handleSimStatusChange init:", ref$ObjectRef2.element, "OplusMobileConnectionsRepository-->", "SystemUi--Statusbar");
            }
            this.this$0.mobileSummaryLog.logChange("OplusMobileConnectionsRepository", "handleSimStatusChange_init", this.$model.element.toString());
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.$model.element);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMobileConnectionsRepositoryImpl$simState$1(OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, BroadcastDispatcher broadcastDispatcher, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusMobileConnectionsRepositoryImpl;
        this.$broadcastDispatcher = broadcastDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusMobileConnectionsRepositoryImpl$simState$1 oplusMobileConnectionsRepositoryImpl$simState$1 = new OplusMobileConnectionsRepositoryImpl$simState$1(this.this$0, this.$broadcastDispatcher, continuation);
        oplusMobileConnectionsRepositoryImpl$simState$1.L$0 = obj;
        return oplusMobileConnectionsRepositoryImpl$simState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusMobileConnectionsRepositoryImpl$simState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [android.content.BroadcastReceiver, com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.BroadcastReceiver, com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$receiver$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            final Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ref$ObjectRefM.element = SimStateModel.Companion.create(this.this$0.resolveSlotCount());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.setPriority(1000);
            intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
            final OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
            ?? r8 = new BroadcastReceiver() { // from class: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$receiver$1
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
                /* JADX WARN: Type inference failed for: r4v2, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel] */
                @Override // android.content.BroadcastReceiver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onReceive(android.content.Context r8, android.content.Intent r9) {
                    /*
                        Method dump skipped, instructions count: 442
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$receiver$1.onReceive(android.content.Context, android.content.Intent):void");
                }
            };
            BroadcastDispatcher.registerReceiver$default(this.$broadcastDispatcher, r8, intentFilter, ExecutorsKt.asExecutor(this.this$0.bgDispatcher), null, 0, 56);
            IntentFilter intentFilter2 = new IntentFilter("android.intent.action.SERVICE_STATE");
            final OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl2 = this.this$0;
            final BroadcastDispatcher broadcastDispatcher = this.$broadcastDispatcher;
            ?? r11 = new BroadcastReceiver() { // from class: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v4, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel] */
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.SERVICE_STATE")) {
                        oplusMobileConnectionsRepositoryImpl2.logger.logMobileConnectionBroadcast("android.intent.action.SERVICE_STATE");
                        Ref$ObjectRef ref$ObjectRef = ref$ObjectRefM;
                        ref$ObjectRef.element = SimStateModel.Companion.from((SimStateModel) ref$ObjectRef.element, oplusMobileConnectionsRepositoryImpl2.resolveSlotCount());
                        oplusMobileConnectionsRepositoryImpl2.updateSimState((SimStateModel) ref$ObjectRefM.element, -1);
                        broadcastDispatcher.unregisterReceiver(this);
                        oplusMobileConnectionsRepositoryImpl2.mobileSummaryLog.logChange("OplusMobileConnectionsRepository", "action_service_state", ((SimStateModel) ref$ObjectRefM.element).toString());
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRefM;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("handleSimStatusChange service state changed ", ref$ObjectRef2.element, "OplusMobileConnectionsRepository-->", "SystemUi--Statusbar");
                        }
                        producerScope.mo11133trySendJP2dKIU(ref$ObjectRefM.element);
                    }
                }
            };
            BroadcastDispatcher.registerReceiver$default(this.$broadcastDispatcher, r11, intentFilter2, ExecutorsKt.asExecutor(this.this$0.bgDispatcher), null, 0, 56);
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(this.this$0.bgDispatcher), null, null, new AnonymousClass1(ref$ObjectRefM, this.this$0, producerScope, null), 3);
            BroadcastDispatcher broadcastDispatcher2 = this.$broadcastDispatcher;
            OplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0 oplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0 = new OplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0();
            oplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0.f$0 = broadcastDispatcher2;
            oplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0.f$1 = r8;
            oplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0.f$2 = r11;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.L$2 = SpillingKt.nullOutSpilledVariable(intentFilter);
            this.L$3 = SpillingKt.nullOutSpilledVariable(r8);
            this.L$4 = SpillingKt.nullOutSpilledVariable(intentFilter2);
            this.L$5 = SpillingKt.nullOutSpilledVariable(r11);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
