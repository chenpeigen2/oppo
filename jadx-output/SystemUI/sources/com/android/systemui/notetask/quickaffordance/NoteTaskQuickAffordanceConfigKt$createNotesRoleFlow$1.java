package com.android.systemui.notetask.quickaffordance;

import android.app.role.RoleManager;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ RoleManager $this_createNotesRoleFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(RoleManager roleManager, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.$this_createNotesRoleFlow = roleManager;
        this.$executor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(this.$this_createNotesRoleFlow, this.$executor, continuation);
        noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1.L$0 = obj;
        return noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1();
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ChannelsKt.trySendBlocking(producerScope, Unit.INSTANCE);
            this.$this_createNotesRoleFlow.addOnRoleHoldersChangedListenerAsUser(this.$executor, noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1, UserHandle.ALL);
            RoleManager roleManager = this.$this_createNotesRoleFlow;
            NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0(0);
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$0 = roleManager;
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$1 = noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
