package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Path f$2;
    public /* synthetic */ Path f$3;
    public /* synthetic */ Path f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ArrayList arrayList = this.f$0;
        Function3 function3 = this.f$1;
        Path path = this.f$2;
        Path path2 = this.f$3;
        Path path3 = this.f$4;
        Path path4 = (Path) obj;
        IOException iOException = (IOException) obj2;
        CollectionsKt__MutableCollectionsKt.removeLast(arrayList);
        return iOException == null ? FileVisitResult.CONTINUE : PathsKt__PathRecursiveFunctionsKt.copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(function3, path, path2, path3, path4, iOException);
    }
}
