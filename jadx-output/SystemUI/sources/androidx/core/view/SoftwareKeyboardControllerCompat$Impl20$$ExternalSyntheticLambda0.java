package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ View f$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }
}
