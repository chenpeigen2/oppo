package androidx.compose.foundation.text;

import androidx.compose.ui.text.Placeholder;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InlineTextContent {
    private final Function3 children;
    private final Placeholder placeholder;

    public InlineTextContent(Placeholder placeholder, Function3 function3) {
        this.placeholder = placeholder;
        this.children = function3;
    }

    public final Function3 getChildren() {
        return this.children;
    }

    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }
}
