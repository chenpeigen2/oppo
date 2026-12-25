package androidx.compose.ui.window;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Api33Impl$$ExternalSyntheticLambda0 implements OnBackInvokedCallback {
    public /* synthetic */ Function0 f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Function0 function0 = this.f$0;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
