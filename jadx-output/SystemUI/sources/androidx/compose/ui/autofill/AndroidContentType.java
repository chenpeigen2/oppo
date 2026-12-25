package androidx.compose.ui.autofill;

import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidContentType implements ContentType {
    private final Set<String> androidAutofillHints;

    public AndroidContentType(Set<String> set) {
        this.androidAutofillHints = set;
    }

    public final Set<String> getAndroidAutofillHints() {
        return this.androidAutofillHints;
    }

    @Override // androidx.compose.ui.autofill.ContentType
    public ContentType plus(ContentType contentType) {
        return new AndroidContentType(SetsKt___SetsKt.plus((Set) this.androidAutofillHints, (Iterable) ((AndroidContentType) contentType).androidAutofillHints));
    }
}
