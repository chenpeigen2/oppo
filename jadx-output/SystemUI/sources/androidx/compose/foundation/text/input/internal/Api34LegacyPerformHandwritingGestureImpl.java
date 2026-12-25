package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.ViewConfiguration;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Api34LegacyPerformHandwritingGestureImpl {
    public static final Api34LegacyPerformHandwritingGestureImpl INSTANCE = new Api34LegacyPerformHandwritingGestureImpl();

    public final void performHandwritingGesture(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, HandwritingGesture handwritingGesture, ViewConfiguration viewConfiguration, Executor executor, IntConsumer intConsumer, Function1 function1) {
        int iPerformHandwritingGesture$foundation = legacyTextFieldState != null ? HandwritingGestureApi34.INSTANCE.performHandwritingGesture$foundation(legacyTextFieldState, handwritingGesture, textFieldSelectionManager, viewConfiguration, function1) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor == null) {
            intConsumer.accept(iPerformHandwritingGesture$foundation);
            return;
        }
        Api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0 api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0 = new Api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0();
        api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0.f$0 = intConsumer;
        api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0.f$1 = iPerformHandwritingGesture$foundation;
        VarHandle.storeStoreFence();
        executor.execute(api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0);
    }

    public final boolean previewHandwritingGesture(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (legacyTextFieldState != null) {
            return HandwritingGestureApi34.INSTANCE.previewHandwritingGesture$foundation(legacyTextFieldState, previewableHandwritingGesture, textFieldSelectionManager, cancellationSignal);
        }
        return false;
    }
}
