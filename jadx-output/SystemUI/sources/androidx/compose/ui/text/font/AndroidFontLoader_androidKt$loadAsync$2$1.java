package androidx.compose.ui.text.font;

import androidx.core.content.res.ResourcesCompat;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidFontLoader_androidKt$loadAsync$2$1 extends ResourcesCompat.FontCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ ResourceFont $this_loadAsync;

    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
    public final void onFontRetrievalFailed(int i) {
        this.$continuation.cancel(new IllegalStateException("Unable to load font " + this.$this_loadAsync + " (reason=" + i + ')'));
    }

    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
    public final void onFontRetrieved(android.graphics.Typeface typeface) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(typeface));
    }
}
