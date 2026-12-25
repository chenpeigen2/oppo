package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CoreTextFieldKt$CoreTextField$5$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ImeOptions $imeOptions;
    final /* synthetic */ TextFieldSelectionManager $manager;
    final /* synthetic */ LegacyTextFieldState $state;
    final /* synthetic */ TextInputService $textInputService;
    final /* synthetic */ State $writeable$delegate;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ImeOptions $imeOptions;
        public /* synthetic */ TextFieldSelectionManager $manager;
        public /* synthetic */ LegacyTextFieldState $state;
        public /* synthetic */ TextInputService $textInputService;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            TextFieldSelectionManager textFieldSelectionManager = this.$manager;
            LegacyTextFieldState legacyTextFieldState = this.$state;
            if (zBooleanValue && legacyTextFieldState.getHasFocus()) {
                TextInputService textInputService = this.$textInputService;
                TextFieldValue value$foundation = textFieldSelectionManager.getValue$foundation();
                ImeOptions imeOptions = this.$imeOptions;
                OffsetMapping offsetMapping$foundation = textFieldSelectionManager.getOffsetMapping$foundation();
                legacyTextFieldState.setInputSession(TextFieldDelegate.Companion.onFocus$foundation(textInputService, value$foundation, legacyTextFieldState.getProcessor(), imeOptions, legacyTextFieldState.getOnValueChange(), legacyTextFieldState.getOnImeActionPerformed()));
                CoreTextFieldKt.notifyFocusedRect(legacyTextFieldState, value$foundation, offsetMapping$foundation);
            } else {
                CoreTextFieldKt.endInputSession(legacyTextFieldState);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$5$1(LegacyTextFieldState legacyTextFieldState, State state, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, Continuation continuation) {
        super(2, continuation);
        this.$state = legacyTextFieldState;
        this.$writeable$delegate = state;
        this.$textInputService = textInputService;
        this.$manager = textFieldSelectionManager;
        this.$imeOptions = imeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$5$1(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$5$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                State state = this.$writeable$delegate;
                CoreTextFieldKt$$ExternalSyntheticLambda6 coreTextFieldKt$$ExternalSyntheticLambda6 = new CoreTextFieldKt$$ExternalSyntheticLambda6(2);
                coreTextFieldKt$$ExternalSyntheticLambda6.f$0 = state;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(coreTextFieldKt$$ExternalSyntheticLambda6);
                LegacyTextFieldState legacyTextFieldState = this.$state;
                TextInputService textInputService = this.$textInputService;
                TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                ImeOptions imeOptions = this.$imeOptions;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$state = legacyTextFieldState;
                anonymousClass2.$textInputService = textInputService;
                anonymousClass2.$manager = textFieldSelectionManager;
                anonymousClass2.$imeOptions = imeOptions;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowSnapshotFlow.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CoreTextFieldKt.endInputSession(this.$state);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            CoreTextFieldKt.endInputSession(this.$state);
            throw th;
        }
    }
}
