package androidx.compose.runtime.tooling;

import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CompositionErrorContextKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final CompositionLocal LocalCompositionErrorContext = CompositionLocalKt.staticCompositionLocalOf(new CompositionErrorContextKt$$ExternalSyntheticLambda0());

    public static final CompositionLocal getLocalCompositionErrorContext() {
        return LocalCompositionErrorContext;
    }
}
