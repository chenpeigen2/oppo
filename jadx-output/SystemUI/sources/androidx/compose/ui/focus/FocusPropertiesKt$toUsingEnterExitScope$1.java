package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class FocusPropertiesKt$toUsingEnterExitScope$1 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $this_toUsingEnterExitScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusPropertiesKt$toUsingEnterExitScope$1(Function1 function1) {
        super(1);
        this.$this_toUsingEnterExitScope = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = (CancelIndicatingFocusBoundaryScope) ((FocusEnterExitScope) obj);
        FocusRequester focusRequester = (FocusRequester) this.$this_toUsingEnterExitScope.invoke(FocusDirection.m2757boximpl(cancelIndicatingFocusBoundaryScope.mo2756getRequestedFocusDirectiondhqQ8s()));
        FocusRequester.Companion companion = FocusRequester.Companion;
        if (focusRequester == companion.getCancel()) {
            cancelIndicatingFocusBoundaryScope.isCanceled = true;
        } else if (focusRequester != companion.getDefault()) {
            FocusRequester.m2779requestFocus3ESFkO8$default(focusRequester);
        }
        return Unit.INSTANCE;
    }
}
