package com.android.systemui.bouncer.ui.viewmodel;

import androidx.compose.foundation.text.input.TextObfuscationMode;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PasswordBouncerViewModel$textObfuscationMode$2 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        PasswordBouncerViewModel$textObfuscationMode$2 passwordBouncerViewModel$textObfuscationMode$2 = new PasswordBouncerViewModel$textObfuscationMode$2(3, (Continuation) obj3);
        passwordBouncerViewModel$textObfuscationMode$2.Z$0 = zBooleanValue;
        passwordBouncerViewModel$textObfuscationMode$2.Z$1 = zBooleanValue2;
        return passwordBouncerViewModel$textObfuscationMode$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iM822getVisiblevTwcZD0 = z ? TextObfuscationMode.Companion.m822getVisiblevTwcZD0() : z2 ? TextObfuscationMode.Companion.m820getHiddenvTwcZD0() : TextObfuscationMode.Companion.m821getRevealLastTypedvTwcZD0();
        TextObfuscationMode textObfuscationMode = new TextObfuscationMode();
        textObfuscationMode.value = iM822getVisiblevTwcZD0;
        VarHandle.storeStoreFence();
        return textObfuscationMode;
    }
}
