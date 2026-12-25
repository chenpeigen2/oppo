package androidx.compose.foundation.text.input.internal;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ComposeInputMethodManager_androidKt {
    private static Function1 ComposeInputMethodManagerFactory = new ComposeInputMethodManager_androidKt$$ExternalSyntheticLambda0();

    public static final ComposeInputMethodManager ComposeInputMethodManager(View view) {
        return (ComposeInputMethodManager) ComposeInputMethodManagerFactory.invoke(view);
    }

    public static final Function1 overrideComposeInputMethodManagerFactoryForTests(Function1 function1) {
        Function1 function12 = ComposeInputMethodManagerFactory;
        ComposeInputMethodManagerFactory = function1;
        return function12;
    }
}
