package androidx.window.area;

import androidx.core.util.Consumer;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmptyWindowAreaControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Consumer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Consumer consumer = this.f$0;
        int i = EmptyWindowAreaControllerImpl.$r8$clinit;
        consumer.accept(CollectionsKt__CollectionsKt.emptyList());
    }
}
