package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SharedPreferencesExt$observeValue$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $fetchValue;
    final /* synthetic */ String $key;
    final /* synthetic */ SharedPreferences $this_observeValue;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesExt$observeValue$1(Function1 function1, SharedPreferences sharedPreferences, String str, Continuation continuation) {
        super(2, continuation);
        this.$fetchValue = function1;
        this.$this_observeValue = sharedPreferences;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SharedPreferencesExt$observeValue$1 sharedPreferencesExt$observeValue$1 = new SharedPreferencesExt$observeValue$1(this.$fetchValue, this.$this_observeValue, this.$key, continuation);
        sharedPreferencesExt$observeValue$1.L$0 = obj;
        return sharedPreferencesExt$observeValue$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedPreferencesExt$observeValue$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$key;
            Function1 function1 = this.$fetchValue;
            SharedPreferences sharedPreferences = this.$this_observeValue;
            SharedPreferencesExt$observeValue$1$listener$1 sharedPreferencesExt$observeValue$1$listener$1 = new SharedPreferencesExt$observeValue$1$listener$1();
            sharedPreferencesExt$observeValue$1$listener$1.$key = str;
            sharedPreferencesExt$observeValue$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            sharedPreferencesExt$observeValue$1$listener$1.$fetchValue = function1;
            sharedPreferencesExt$observeValue$1$listener$1.$this_observeValue = sharedPreferences;
            VarHandle.storeStoreFence();
            producerScope.mo11133trySendJP2dKIU(function1.invoke(sharedPreferences));
            this.$this_observeValue.registerOnSharedPreferenceChangeListener(sharedPreferencesExt$observeValue$1$listener$1);
            SharedPreferences sharedPreferences2 = this.$this_observeValue;
            SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 = new SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0(1);
            sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$0 = sharedPreferences2;
            sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$1 = sharedPreferencesExt$observeValue$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(sharedPreferencesExt$observeValue$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
