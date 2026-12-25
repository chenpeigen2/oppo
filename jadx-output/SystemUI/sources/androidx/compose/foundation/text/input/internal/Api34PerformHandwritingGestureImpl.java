package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Api34PerformHandwritingGestureImpl {
    public static final Api34PerformHandwritingGestureImpl INSTANCE = new Api34PerformHandwritingGestureImpl();

    public final void performHandwritingGesture(TextInputSession textInputSession, HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        int iPerformHandwritingGesture = ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) textInputSession).performHandwritingGesture(handwritingGesture);
        if (intConsumer == null) {
            return;
        }
        if (executor == null) {
            intConsumer.accept(iPerformHandwritingGesture);
            return;
        }
        Api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0 api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0 = new Api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0();
        api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0.f$0 = intConsumer;
        api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0.f$1 = iPerformHandwritingGesture;
        VarHandle.storeStoreFence();
        executor.execute(api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0);
    }

    public final boolean previewHandwritingGesture(TextInputSession textInputSession, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) textInputSession).previewHandwritingGesture(previewableHandwritingGesture, cancellationSignal);
    }
}
