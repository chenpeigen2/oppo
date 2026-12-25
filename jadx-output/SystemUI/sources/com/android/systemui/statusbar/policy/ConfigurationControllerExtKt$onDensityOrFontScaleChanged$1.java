package com.android.systemui.statusbar.policy;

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
/* loaded from: classes4.dex */
final class ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConfigurationController $this_onDensityOrFontScaleChanged;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1(ConfigurationController configurationController, Continuation continuation) {
        super(2, continuation);
        this.$this_onDensityOrFontScaleChanged = configurationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1 configurationControllerExtKt$onDensityOrFontScaleChanged$1 = new ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1(this.$this_onDensityOrFontScaleChanged, continuation);
        configurationControllerExtKt$onDensityOrFontScaleChanged$1.L$0 = obj;
        return configurationControllerExtKt$onDensityOrFontScaleChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1 configurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1 = new ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1();
            configurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_onDensityOrFontScaleChanged.addCallback(configurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1);
            ConfigurationController configurationController = this.$this_onDensityOrFontScaleChanged;
            ConfigurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0 configurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0 = new ConfigurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0(2);
            configurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0.f$0 = configurationController;
            configurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0.f$1 = configurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(configurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, configurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
