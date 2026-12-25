package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldFocusModifier_androidKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ FocusManager $focusManager;
        public /* synthetic */ LegacyTextFieldState $state;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
            FocusManager focusManager = this.$focusManager;
            InputDevice device = keyEventM3704unboximpl.getDevice();
            boolean zM2776moveFocusaToIllA = false;
            if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEventM3704unboximpl.getSource() == 33554433) && KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3706getKeyDownCS__XNY() && keyEventM3704unboximpl.getSource() != 257)) {
                if (TextFieldFocusModifier_androidKt.m772access$isKeyCodeYhN2O0w(19, keyEventM3704unboximpl)) {
                    zM2776moveFocusaToIllA = ((FocusOwnerImpl) focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2766getUpdhqQ8s(), true);
                } else if (TextFieldFocusModifier_androidKt.m772access$isKeyCodeYhN2O0w(20, keyEventM3704unboximpl)) {
                    zM2776moveFocusaToIllA = ((FocusOwnerImpl) focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2759getDowndhqQ8s(), true);
                } else if (TextFieldFocusModifier_androidKt.m772access$isKeyCodeYhN2O0w(21, keyEventM3704unboximpl)) {
                    zM2776moveFocusaToIllA = ((FocusOwnerImpl) focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2762getLeftdhqQ8s(), true);
                } else if (TextFieldFocusModifier_androidKt.m772access$isKeyCodeYhN2O0w(22, keyEventM3704unboximpl)) {
                    zM2776moveFocusaToIllA = ((FocusOwnerImpl) focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2765getRightdhqQ8s(), true);
                } else if (TextFieldFocusModifier_androidKt.m772access$isKeyCodeYhN2O0w(23, keyEventM3704unboximpl)) {
                    SoftwareKeyboardController keyboardController = this.$state.getKeyboardController();
                    if (keyboardController != null) {
                        ((DelegatingSoftwareKeyboardController) keyboardController).show();
                    }
                    zM2776moveFocusaToIllA = true;
                }
            }
            return Boolean.valueOf(zM2776moveFocusaToIllA);
        }
    }

    /* renamed from: access$isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m772access$isKeyCodeYhN2O0w(int i, KeyEvent keyEvent) {
        return ((int) (KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent) >> 32)) == i;
    }

    public static final Modifier interceptDPadAndMoveFocus(Modifier modifier, LegacyTextFieldState legacyTextFieldState, FocusManager focusManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$focusManager = focusManager;
        anonymousClass1.$state = legacyTextFieldState;
        VarHandle.storeStoreFence();
        return KeyInputModifierKt.onPreviewKeyEvent(modifier, anonymousClass1);
    }
}
