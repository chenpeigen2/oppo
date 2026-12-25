package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisableFlagsRepositoryImpl$disableFlags$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CommandQueue $commandQueue;
    final /* synthetic */ RemoteInputQuickSettingsDisabler $remoteInputQuickSettingsDisabler;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DisableFlagsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableFlagsRepositoryImpl$disableFlags$1(CommandQueue commandQueue, DisableFlagsRepositoryImpl disableFlagsRepositoryImpl, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, Continuation continuation) {
        super(2, continuation);
        this.$commandQueue = commandQueue;
        this.this$0 = disableFlagsRepositoryImpl;
        this.$remoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisableFlagsRepositoryImpl$disableFlags$1 disableFlagsRepositoryImpl$disableFlags$1 = new DisableFlagsRepositoryImpl$disableFlags$1(this.$commandQueue, this.this$0, this.$remoteInputQuickSettingsDisabler, continuation);
        disableFlagsRepositoryImpl$disableFlags$1.L$0 = obj;
        return disableFlagsRepositoryImpl$disableFlags$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisableFlagsRepositoryImpl$disableFlags$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisableFlagsRepositoryImpl disableFlagsRepositoryImpl = this.this$0;
            RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler = this.$remoteInputQuickSettingsDisabler;
            DisableFlagsRepositoryImpl$disableFlags$1$callback$1 disableFlagsRepositoryImpl$disableFlags$1$callback$1 = new DisableFlagsRepositoryImpl$disableFlags$1$callback$1();
            disableFlagsRepositoryImpl$disableFlags$1$callback$1.this$0 = disableFlagsRepositoryImpl;
            disableFlagsRepositoryImpl$disableFlags$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            disableFlagsRepositoryImpl$disableFlags$1$callback$1.$remoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
            VarHandle.storeStoreFence();
            this.$commandQueue.addCallback((CommandQueue.Callbacks) disableFlagsRepositoryImpl$disableFlags$1$callback$1);
            CommandQueue commandQueue = this.$commandQueue;
            DisableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0 disableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0 = new DisableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0();
            disableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0.f$0 = commandQueue;
            disableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0.f$1 = disableFlagsRepositoryImpl$disableFlags$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(disableFlagsRepositoryImpl$disableFlags$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, disableFlagsRepositoryImpl$disableFlags$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
