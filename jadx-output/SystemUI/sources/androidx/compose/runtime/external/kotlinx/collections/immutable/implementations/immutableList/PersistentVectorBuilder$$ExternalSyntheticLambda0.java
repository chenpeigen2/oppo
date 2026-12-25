package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PersistentVectorBuilder$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Collection f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection collection = this.f$0;
        int i = PersistentVectorBuilder.$r8$clinit;
        return Boolean.valueOf(collection.contains(obj));
    }
}
