package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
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
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SharedPreferencesExt {
    public static final SharedPreferencesExt INSTANCE = new SharedPreferencesExt();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.SharedPreferencesExt$observe$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedPreferences $this_observe;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedPreferences sharedPreferences, Continuation continuation) {
            super(2, continuation);
            this.$this_observe = sharedPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_observe, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedPreferencesExt$observe$1$listener$1 sharedPreferencesExt$observe$1$listener$1 = new SharedPreferencesExt$observe$1$listener$1();
                sharedPreferencesExt$observe$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$this_observe.registerOnSharedPreferenceChangeListener(sharedPreferencesExt$observe$1$listener$1);
                SharedPreferences sharedPreferences = this.$this_observe;
                SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 = new SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0(0);
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$0 = sharedPreferences;
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$1 = sharedPreferencesExt$observe$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(sharedPreferencesExt$observe$1$listener$1);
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

    public final Flow observe(SharedPreferences sharedPreferences) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(sharedPreferences, null));
    }

    public final Flow observeBoolean(SharedPreferences sharedPreferences, String str, boolean z) {
        SharedPreferencesExt$$ExternalSyntheticLambda2 sharedPreferencesExt$$ExternalSyntheticLambda2 = new SharedPreferencesExt$$ExternalSyntheticLambda2();
        sharedPreferencesExt$$ExternalSyntheticLambda2.f$0 = str;
        sharedPreferencesExt$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        return FlowConflatedKt.conflatedCallbackFlow(new SharedPreferencesExt$observeValue$1(sharedPreferencesExt$$ExternalSyntheticLambda2, sharedPreferences, str, null));
    }

    public final Flow observeLong(SharedPreferences sharedPreferences, String str, long j) {
        SharedPreferencesExt$$ExternalSyntheticLambda1 sharedPreferencesExt$$ExternalSyntheticLambda1 = new SharedPreferencesExt$$ExternalSyntheticLambda1();
        sharedPreferencesExt$$ExternalSyntheticLambda1.f$0 = str;
        sharedPreferencesExt$$ExternalSyntheticLambda1.f$1 = j;
        VarHandle.storeStoreFence();
        return FlowConflatedKt.conflatedCallbackFlow(new SharedPreferencesExt$observeValue$1(sharedPreferencesExt$$ExternalSyntheticLambda1, sharedPreferences, str, null));
    }

    public final Flow observeString(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferencesExt$$ExternalSyntheticLambda0 sharedPreferencesExt$$ExternalSyntheticLambda0 = new SharedPreferencesExt$$ExternalSyntheticLambda0();
        sharedPreferencesExt$$ExternalSyntheticLambda0.f$0 = str;
        sharedPreferencesExt$$ExternalSyntheticLambda0.f$1 = str2;
        VarHandle.storeStoreFence();
        return FlowConflatedKt.conflatedCallbackFlow(new SharedPreferencesExt$observeValue$1(sharedPreferencesExt$$ExternalSyntheticLambda0, sharedPreferences, str, null));
    }
}
