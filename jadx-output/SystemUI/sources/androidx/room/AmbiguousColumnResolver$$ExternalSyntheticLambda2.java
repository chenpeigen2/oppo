package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbiguousColumnResolver$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.room.AmbiguousColumnResolver$Solution] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ?? Build = AmbiguousColumnResolver.Solution.Companion.build((List) obj);
        if (Build.compareTo((AmbiguousColumnResolver.Solution) ref$ObjectRef.element) < 0) {
            ref$ObjectRef.element = Build;
        }
        return Unit.INSTANCE;
    }
}
