package kotlin.io.path;

import java.lang.invoke.VarHandle;
import java.nio.file.Path;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Path f$2;
    public /* synthetic */ Path f$3;
    public /* synthetic */ Path f$4;
    public /* synthetic */ Function3 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList = this.f$0;
        Function3 function3 = this.f$1;
        Path path = this.f$2;
        Path path2 = this.f$3;
        Path path3 = this.f$4;
        Function3 function32 = this.f$5;
        PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3 pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3 = new PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3();
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$0 = arrayList;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$1 = function3;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$2 = path;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$3 = path2;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$4 = path3;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3.f$5 = function32;
        VarHandle.storeStoreFence();
        FileVisitorBuilderImpl fileVisitorBuilderImpl = (FileVisitorBuilderImpl) ((FileVisitorBuilder) obj);
        fileVisitorBuilderImpl.onPreVisitDirectory(pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda3);
        fileVisitorBuilderImpl.onVisitFile(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2(arrayList, function3, path, path2, path3, function32));
        fileVisitorBuilderImpl.onVisitFileFailed(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3(function32, path, path2, path3));
        PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4 pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4 = new PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4();
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4.f$0 = arrayList;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4.f$1 = function32;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4.f$2 = path;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4.f$3 = path2;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4.f$4 = path3;
        VarHandle.storeStoreFence();
        fileVisitorBuilderImpl.onPostVisitDirectory(pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda4);
        return Unit.INSTANCE;
    }
}
