package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SecureTextFieldController {
    private final CodepointTransformation codepointTransformation;
    private final Modifier focusChangeModifier;
    private final State obfuscationMaskState;
    private final PasswordInputTransformation passwordInputTransformation = new PasswordInputTransformation(new SecureTextFieldController$passwordInputTransformation$1(0, this, SecureTextFieldController.class, "scheduleHide", "scheduleHide()V", 0));
    private final Channel resetTimerSignal;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecureTextFieldController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            SecureTextFieldController.this.getPasswordInputTransformation().hide();
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$e8FBw66ru2OMgABntI5S8oOCnio(SecureTextFieldController secureTextFieldController, FocusState focusState) {
        if (!((FocusStateImpl) focusState).isFocused()) {
            secureTextFieldController.passwordInputTransformation.hide();
        }
        return Unit.INSTANCE;
    }

    public static int $r8$lambda$wjxjT7beRmVJ3_Qp45r4KrJUPx4(SecureTextFieldController secureTextFieldController, int i, int i2) {
        return i == secureTextFieldController.passwordInputTransformation.getRevealCodepointIndex$foundation() ? i2 : ((Character) secureTextFieldController.obfuscationMaskState.getValue()).charValue();
    }

    public SecureTextFieldController(State state) {
        this.obfuscationMaskState = state;
        SecureTextFieldController$$ExternalSyntheticLambda0 secureTextFieldController$$ExternalSyntheticLambda0 = new SecureTextFieldController$$ExternalSyntheticLambda0();
        secureTextFieldController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.codepointTransformation = secureTextFieldController$$ExternalSyntheticLambda0;
        Modifier.Companion companion = Modifier.Companion;
        SecureTextFieldController$$ExternalSyntheticLambda1 secureTextFieldController$$ExternalSyntheticLambda1 = new SecureTextFieldController$$ExternalSyntheticLambda1();
        secureTextFieldController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.focusChangeModifier = FocusChangedModifierKt.onFocusChanged(companion, secureTextFieldController$$ExternalSyntheticLambda1);
        this.resetTimerSignal = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    }

    public static final void access$scheduleHide(SecureTextFieldController secureTextFieldController) {
        if (secureTextFieldController.resetTimerSignal.mo11133trySendJP2dKIU(Unit.INSTANCE) instanceof ChannelResult.Failed) {
            secureTextFieldController.passwordInputTransformation.hide();
        }
    }

    public final CodepointTransformation getCodepointTransformation() {
        return this.codepointTransformation;
    }

    public final Modifier getFocusChangeModifier() {
        return this.focusChangeModifier;
    }

    public final PasswordInputTransformation getPasswordInputTransformation() {
        return this.passwordInputTransformation;
    }

    public final Object observeHideEvents(Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.consumeAsFlow(this.resetTimerSignal), new AnonymousClass2(null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }
}
