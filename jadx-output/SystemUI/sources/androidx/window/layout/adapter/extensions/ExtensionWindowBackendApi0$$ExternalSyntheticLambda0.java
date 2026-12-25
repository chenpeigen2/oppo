package androidx.window.layout.adapter.extensions;

import androidx.core.util.Consumer;
import androidx.window.layout.WindowLayoutInfo;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExtensionWindowBackendApi0$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Consumer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.accept(new WindowLayoutInfo(CollectionsKt__CollectionsKt.emptyList()));
    }
}
