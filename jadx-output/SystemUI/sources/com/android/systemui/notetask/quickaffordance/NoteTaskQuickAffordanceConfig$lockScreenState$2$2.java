package com.android.systemui.notetask.quickaffordance;

import android.os.Build;
import android.util.Log;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NoteTaskQuickAffordanceConfig$lockScreenState$2$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NoteTaskQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfig$lockScreenState$2$2(NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = noteTaskQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskQuickAffordanceConfig$lockScreenState$2$2 noteTaskQuickAffordanceConfig$lockScreenState$2$2 = new NoteTaskQuickAffordanceConfig$lockScreenState$2$2(this.this$0, continuation);
        noteTaskQuickAffordanceConfig$lockScreenState$2$2.L$0 = obj;
        return noteTaskQuickAffordanceConfig$lockScreenState$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskQuickAffordanceConfig$lockScreenState$2$2) create((KeyguardQuickAffordanceConfig.LockScreenState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardQuickAffordanceConfig.LockScreenState lockScreenState = (KeyguardQuickAffordanceConfig.LockScreenState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig = this.this$0;
        if (Build.IS_DEBUGGABLE) {
            Log.d(noteTaskQuickAffordanceConfig.getClass().getSimpleName(), "lockScreenState=" + lockScreenState);
        }
        return Unit.INSTANCE;
    }
}
