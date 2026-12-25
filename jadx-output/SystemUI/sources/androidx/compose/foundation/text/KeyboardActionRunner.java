package androidx.compose.foundation.text;

import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyboardActionRunner implements KeyboardActionScope {
    public FocusManager focusManager;
    public KeyboardActions keyboardActions;
    private final SoftwareKeyboardController keyboardController;

    public KeyboardActionRunner(SoftwareKeyboardController softwareKeyboardController) {
        this.keyboardController = softwareKeyboardController;
    }

    public final FocusManager getFocusManager() {
        FocusManager focusManager = this.focusManager;
        if (focusManager != null) {
            return focusManager;
        }
        return null;
    }

    public final KeyboardActions getKeyboardActions() {
        KeyboardActions keyboardActions = this.keyboardActions;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        return null;
    }

    /* renamed from: runAction-KlQnJC8, reason: not valid java name */
    public final boolean m733runActionKlQnJC8(int i) {
        Function1 onSend;
        SoftwareKeyboardController softwareKeyboardController;
        ImeAction.Companion companion = ImeAction.Companion;
        if (i == companion.m4314getDoneeUduSuo()) {
            onSend = getKeyboardActions().getOnDone();
        } else if (i == companion.m4315getGoeUduSuo()) {
            onSend = getKeyboardActions().getOnGo();
        } else if (i == companion.m4316getNexteUduSuo()) {
            onSend = getKeyboardActions().getOnNext();
        } else if (i == companion.m4318getPreviouseUduSuo()) {
            onSend = getKeyboardActions().getOnPrevious();
        } else if (i == companion.m4319getSearcheUduSuo()) {
            onSend = getKeyboardActions().getOnSearch();
        } else if (i == companion.m4320getSendeUduSuo()) {
            onSend = getKeyboardActions().getOnSend();
        } else {
            if (i != companion.m4313getDefaulteUduSuo() && i != companion.m4317getNoneeUduSuo()) {
                Path$$ExternalSyntheticBUOutline0.m$1("invalid ImeAction");
                return false;
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            return true;
        }
        if (i == companion.m4316getNexteUduSuo()) {
            ((FocusOwnerImpl) getFocusManager()).m2776moveFocusaToIllA(FocusDirection.Companion.m2763getNextdhqQ8s(), true);
            return true;
        }
        if (i == companion.m4318getPreviouseUduSuo()) {
            ((FocusOwnerImpl) getFocusManager()).m2776moveFocusaToIllA(FocusDirection.Companion.m2764getPreviousdhqQ8s(), true);
            return true;
        }
        if (i != companion.m4314getDoneeUduSuo() || (softwareKeyboardController = this.keyboardController) == null) {
            return false;
        }
        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
        return true;
    }

    public final void setFocusManager(FocusManager focusManager) {
        this.focusManager = focusManager;
    }

    public final void setKeyboardActions(KeyboardActions keyboardActions) {
        this.keyboardActions = keyboardActions;
    }
}
