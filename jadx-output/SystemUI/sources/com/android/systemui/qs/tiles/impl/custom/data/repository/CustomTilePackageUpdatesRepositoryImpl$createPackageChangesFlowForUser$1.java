package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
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
/* loaded from: classes6.dex */
final class CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $user;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CustomTilePackageUpdatesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1(CustomTilePackageUpdatesRepositoryImpl customTilePackageUpdatesRepositoryImpl, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = customTilePackageUpdatesRepositoryImpl;
        this.$user = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1 customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1 = new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1(this.this$0, this.$user, continuation);
        customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1.L$0 = obj;
        return customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.BroadcastReceiver, com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$receiver$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r5 = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    ProducerScope producerScope2 = producerScope;
                    CoroutineTracingKt.launchTraced$default(producerScope2, null, null, null, new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$receiver$1$onReceive$1(producerScope2, intent, null), 7);
                }
            };
            this.this$0.context.registerReceiverAsUser(r5, this.$user, CustomTilePackageUpdatesRepositoryImpl.Companion.getINTENT_FILTER(), null, this.this$0.bgHandler);
            CustomTilePackageUpdatesRepositoryImpl customTilePackageUpdatesRepositoryImpl = this.this$0;
            CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0 customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0 = new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0();
            customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0.f$0 = customTilePackageUpdatesRepositoryImpl;
            customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0.f$1 = r5;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r5);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
