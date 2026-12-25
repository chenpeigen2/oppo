package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticOutline0 {
    public static boolean m(Function2 function2, Composer composer, int i) {
        function2.invoke(composer, Integer.valueOf(i));
        return ComposerKt.isTraceInProgress();
    }

    public static FocusRequester m(Composer composer) {
        FocusRequester focusRequester = new FocusRequester();
        composer.updateRememberedValue(focusRequester);
        return focusRequester;
    }
}
