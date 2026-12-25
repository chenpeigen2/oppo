package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnapshotStateSet$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Collection f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((Set) obj).retainAll(CollectionsKt___CollectionsKt.toSet(this.f$0)));
    }
}
