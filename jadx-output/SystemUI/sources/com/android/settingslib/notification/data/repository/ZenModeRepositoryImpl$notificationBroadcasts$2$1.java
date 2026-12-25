package com.android.settingslib.notification.data.repository;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ZenModeRepositoryImpl$notificationBroadcasts$2$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ZenModeRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZenModeRepositoryImpl$notificationBroadcasts$2$1(ZenModeRepositoryImpl zenModeRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = zenModeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ZenModeRepositoryImpl$notificationBroadcasts$2$1 zenModeRepositoryImpl$notificationBroadcasts$2$1 = new ZenModeRepositoryImpl$notificationBroadcasts$2$1(this.this$0, continuation);
        zenModeRepositoryImpl$notificationBroadcasts$2$1.L$0 = obj;
        return zenModeRepositoryImpl$notificationBroadcasts$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZenModeRepositoryImpl$notificationBroadcasts$2$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl$notificationBroadcasts$2$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    if (intent != null) {
                        ProducerScope producerScope2 = producerScope;
                        BuildersKt.launch$default(producerScope2, null, null, new ZenModeRepositoryImpl$notificationBroadcasts$2$1$receiver$1$onReceive$1$1(producerScope2, intent, null), 3);
                    }
                }
            };
            Context context = this.this$0.context;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.app.action.INTERRUPTION_FILTER_CHANGED");
            intentFilter.addAction("android.app.action.NOTIFICATION_POLICY_CHANGED");
            intentFilter.addAction("android.app.action.CONSOLIDATED_NOTIFICATION_POLICY_CHANGED");
            context.registerReceiver(broadcastReceiver, intentFilter, null, this.this$0.getBackgroundHandler());
            ZenModeRepositoryImpl zenModeRepositoryImpl = this.this$0;
            ZenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0 zenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0 = new ZenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0(i2);
            zenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0.f$0 = zenModeRepositoryImpl;
            zenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0.f$1 = broadcastReceiver;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, zenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
