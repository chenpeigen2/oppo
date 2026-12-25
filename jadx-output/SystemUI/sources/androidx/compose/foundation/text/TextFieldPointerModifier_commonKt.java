package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.text.input.OffsetMapping;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldPointerModifier_commonKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.TextFieldPointerModifier_commonKt$defaultTextFieldPointer$3, reason: invalid class name */
    public final class AnonymousClass3 implements PointerInputEventHandler {
        public /* synthetic */ TextFieldSelectionManager $manager;

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            TextFieldSelectionManager textFieldSelectionManager = this.$manager;
            Object objAwaitSelectionGestures = SelectionGesturesKt.awaitSelectionGestures(pointerInputScope, textFieldSelectionManager.getMouseSelectionObserver$foundation(), textFieldSelectionManager.getTouchSelectionObserver$foundation(), continuation);
            return objAwaitSelectionGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitSelectionGestures : Unit.INSTANCE;
        }
    }

    public static final Modifier defaultTextFieldPointer(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, boolean z, MutableInteractionSource mutableInteractionSource, LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z2, OffsetMapping offsetMapping) {
        TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda0 textFieldPointerModifier_commonKt$$ExternalSyntheticLambda0 = new TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda0();
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda0.f$0 = legacyTextFieldState;
        VarHandle.storeStoreFence();
        Modifier modifierUpdateSelectionTouchMode = SelectionGesturesKt.updateSelectionTouchMode(modifier, textFieldPointerModifier_commonKt$$ExternalSyntheticLambda0);
        TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda1 textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1 = new TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda1();
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$0 = legacyTextFieldState;
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$1 = focusRequester;
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$2 = z2;
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$3 = z;
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$4 = textFieldSelectionManager;
        textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1.f$5 = offsetMapping;
        VarHandle.storeStoreFence();
        Modifier modifierTapPressTextFieldModifier = TextFieldPressGestureFilterKt.tapPressTextFieldModifier(modifierUpdateSelectionTouchMode, mutableInteractionSource, z, textFieldPointerModifier_commonKt$$ExternalSyntheticLambda1);
        MouseSelectionObserver mouseSelectionObserver$foundation = textFieldSelectionManager.getMouseSelectionObserver$foundation();
        TextDragObserver touchSelectionObserver$foundation = textFieldSelectionManager.getTouchSelectionObserver$foundation();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$manager = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        return PointerIconKt.pointerHoverIcon(SuspendingPointerInputFilterKt.pointerInput(modifierTapPressTextFieldModifier, mouseSelectionObserver$foundation, touchSelectionObserver$foundation, anonymousClass3), PointerIcon.Companion.getText(), false);
    }
}
