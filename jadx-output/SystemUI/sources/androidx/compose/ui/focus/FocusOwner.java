package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableObjectList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FocusOwner extends FocusManager {
    boolean dispatchIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent);

    /* renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo, reason: not valid java name */
    boolean mo2770dispatchInterceptedSoftKeyboardEventZmokQxo(KeyEvent keyEvent);

    /* renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    boolean mo2771dispatchKeyEventYhN2O0w(KeyEvent keyEvent, Function0 function0);

    boolean dispatchRotaryEvent(RotaryScrollEvent rotaryScrollEvent, Function0 function0);

    /* renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    Boolean mo2772focusSearchULY8qGw(int i, Rect rect, Function1 function1);

    FocusTargetNode getActiveFocusTargetNode();

    Rect getFocusRect();

    MutableObjectList getListeners();

    Modifier getModifier();

    FocusState getRootState();

    /* renamed from: requestOwnerFocus-7o62pno, reason: not valid java name */
    boolean mo2773requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect rect);

    void scheduleInvalidation(FocusEventModifierNode focusEventModifierNode);

    void scheduleInvalidation(FocusTargetNode focusTargetNode);

    void setActiveFocusTargetNode(FocusTargetNode focusTargetNode);

    void setFocusCaptured(boolean z);

    /* renamed from: takeFocus-aToIllA, reason: not valid java name */
    boolean mo2774takeFocusaToIllA(int i, Rect rect);
}
