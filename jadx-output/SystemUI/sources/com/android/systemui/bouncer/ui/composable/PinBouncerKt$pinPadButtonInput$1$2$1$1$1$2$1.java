package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AwaitPointerEventScope $$this$awaitPointerEventScope;
    final /* synthetic */ Ref$ObjectRef<PressInteraction.Press> $downInteraction;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ Ref$BooleanRef $longClicked;
    final /* synthetic */ Function0 $onLongPressed;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1(AwaitPointerEventScope awaitPointerEventScope, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, Function0 function0, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
        super(2, continuation);
        this.$$this$awaitPointerEventScope = awaitPointerEventScope;
        this.$longClicked = ref$BooleanRef;
        this.$downInteraction = ref$ObjectRef;
        this.$onLongPressed = function0;
        this.$interactionSource = mutableInteractionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1 pinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1 = new PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1(this.$$this$awaitPointerEventScope, this.$longClicked, this.$downInteraction, this.$onLongPressed, this.$interactionSource, continuation);
        pinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1.L$0 = obj;
        return pinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long longPressTimeoutMillis = this.$$this$awaitPointerEventScope.getViewConfiguration().getLongPressTimeoutMillis();
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(longPressTimeoutMillis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$longClicked.element = true;
        BuildersKt.launch$default(coroutineScope, null, null, new PinBouncerKt$pinPadButtonInput$1$2$1$1$1$2$1$1$1(this.$interactionSource, this.$downInteraction.element, null), 3);
        this.$onLongPressed.invoke();
        return Unit.INSTANCE;
    }
}
