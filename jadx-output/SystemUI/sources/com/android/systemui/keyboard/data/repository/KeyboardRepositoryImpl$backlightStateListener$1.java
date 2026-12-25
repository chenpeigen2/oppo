package com.android.systemui.keyboard.data.repository;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
final class KeyboardRepositoryImpl$backlightStateListener$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyboardRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$backlightStateListener$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardRepositoryImpl$backlightStateListener$1(KeyboardRepositoryImpl keyboardRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyboardRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyboardRepositoryImpl$backlightStateListener$1 keyboardRepositoryImpl$backlightStateListener$1 = new KeyboardRepositoryImpl$backlightStateListener$1(this.this$0, continuation);
        keyboardRepositoryImpl$backlightStateListener$1.L$0 = obj;
        return keyboardRepositoryImpl$backlightStateListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyboardRepositoryImpl$backlightStateListener$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
            KeyboardRepositoryImpl$backlightStateListener$1$listener$1 keyboardRepositoryImpl$backlightStateListener$1$listener$1 = new KeyboardRepositoryImpl$backlightStateListener$1$listener$1();
            keyboardRepositoryImpl$backlightStateListener$1$listener$1.this$0 = keyboardRepositoryImpl;
            keyboardRepositoryImpl$backlightStateListener$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            keyboardRepositoryImpl.inputManager.registerKeyboardBacklightListener(AnonymousClass1.INSTANCE, keyboardRepositoryImpl$backlightStateListener$1$listener$1);
            KeyboardRepositoryImpl keyboardRepositoryImpl2 = this.this$0;
            KeyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0 keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0 = new KeyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0();
            keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0.f$0 = keyboardRepositoryImpl2;
            keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0.f$1 = keyboardRepositoryImpl$backlightStateListener$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(keyboardRepositoryImpl$backlightStateListener$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
