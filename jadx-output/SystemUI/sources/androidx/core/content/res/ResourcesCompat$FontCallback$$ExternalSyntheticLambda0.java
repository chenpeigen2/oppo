package androidx.core.content.res;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ResourcesCompat$FontCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ResourcesCompat.FontCallback f$0;
    public /* synthetic */ Typeface f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onFontRetrieved(this.f$1);
    }
}
