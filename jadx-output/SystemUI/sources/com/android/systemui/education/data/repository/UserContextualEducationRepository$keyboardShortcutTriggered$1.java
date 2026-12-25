package com.android.systemui.education.data.repository;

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
final class UserContextualEducationRepository$keyboardShortcutTriggered$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UserContextualEducationRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$keyboardShortcutTriggered$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserContextualEducationRepository$keyboardShortcutTriggered$1(UserContextualEducationRepository userContextualEducationRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userContextualEducationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserContextualEducationRepository$keyboardShortcutTriggered$1 userContextualEducationRepository$keyboardShortcutTriggered$1 = new UserContextualEducationRepository$keyboardShortcutTriggered$1(this.this$0, continuation);
        userContextualEducationRepository$keyboardShortcutTriggered$1.L$0 = obj;
        return userContextualEducationRepository$keyboardShortcutTriggered$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserContextualEducationRepository$keyboardShortcutTriggered$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserContextualEducationRepository$keyboardShortcutTriggered$1$listener$1 userContextualEducationRepository$keyboardShortcutTriggered$1$listener$1 = new UserContextualEducationRepository$keyboardShortcutTriggered$1$listener$1();
            userContextualEducationRepository$keyboardShortcutTriggered$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.inputManager.registerKeyGestureEventListener(AnonymousClass1.INSTANCE, userContextualEducationRepository$keyboardShortcutTriggered$1$listener$1);
            UserContextualEducationRepository userContextualEducationRepository = this.this$0;
            UserContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0 userContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0 = new UserContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0();
            userContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0.f$0 = userContextualEducationRepository;
            userContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0.f$1 = userContextualEducationRepository$keyboardShortcutTriggered$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(userContextualEducationRepository$keyboardShortcutTriggered$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, userContextualEducationRepository$keyboardShortcutTriggered$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
