package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnapshotStateList$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ Collection f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        Collection collection = this.f$1;
        SnapshotStateList.Companion companion = SnapshotStateList.Companion;
        return Boolean.valueOf(((List) obj).addAll(i, collection));
    }
}
