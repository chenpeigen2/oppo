package androidx.window.area;

import androidx.core.util.Consumer;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowAreaControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ WindowAreaControllerImpl f$1;

    public /* synthetic */ WindowAreaControllerImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Consumer) this.f$0).accept(CollectionsKt___CollectionsKt.toList(this.f$1.currentWindowAreaMap.values()));
                break;
            default:
                ((Consumer) ((Pair) this.f$0).getSecond()).accept(CollectionsKt___CollectionsKt.toList(this.f$1.currentWindowAreaMap.values()));
                break;
        }
    }
}
