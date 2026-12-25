package com.android.systemui.display.data.repository;

import android.content.Context;
import android.util.DisplayMetrics;
import com.android.systemui.statusbar.policy.ConfigurationController;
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
final class DisplayMetricsRepository$displayMetrics$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConfigurationController $configurationController;
    final /* synthetic */ Context $context;
    final /* synthetic */ DisplayMetrics $displayMetricsHolder;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayMetricsRepository$displayMetrics$1(ConfigurationController configurationController, Context context, DisplayMetrics displayMetrics, Continuation continuation) {
        super(2, continuation);
        this.$configurationController = configurationController;
        this.$context = context;
        this.$displayMetricsHolder = displayMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplayMetricsRepository$displayMetrics$1 displayMetricsRepository$displayMetrics$1 = new DisplayMetricsRepository$displayMetrics$1(this.$configurationController, this.$context, this.$displayMetricsHolder, continuation);
        displayMetricsRepository$displayMetrics$1.L$0 = obj;
        return displayMetricsRepository$displayMetrics$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayMetricsRepository$displayMetrics$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            DisplayMetrics displayMetrics = this.$displayMetricsHolder;
            DisplayMetricsRepository$displayMetrics$1$callback$1 displayMetricsRepository$displayMetrics$1$callback$1 = new DisplayMetricsRepository$displayMetrics$1$callback$1();
            displayMetricsRepository$displayMetrics$1$callback$1.$context = context;
            displayMetricsRepository$displayMetrics$1$callback$1.$displayMetricsHolder = displayMetrics;
            displayMetricsRepository$displayMetrics$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$configurationController.addCallback(displayMetricsRepository$displayMetrics$1$callback$1);
            ConfigurationController configurationController = this.$configurationController;
            DisplayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0 displayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0 = new DisplayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0();
            displayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0.f$0 = configurationController;
            displayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0.f$1 = displayMetricsRepository$displayMetrics$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(displayMetricsRepository$displayMetrics$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displayMetricsRepository$displayMetrics$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
