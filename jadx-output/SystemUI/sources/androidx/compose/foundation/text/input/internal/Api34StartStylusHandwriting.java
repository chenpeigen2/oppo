package androidx.compose.foundation.text.input.internal;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Api34StartStylusHandwriting {
    public static final Api34StartStylusHandwriting INSTANCE = new Api34StartStylusHandwriting();

    public final void startStylusHandwriting(android.view.inputmethod.InputMethodManager inputMethodManager, View view) {
        inputMethodManager.startStylusHandwriting(view);
    }
}
