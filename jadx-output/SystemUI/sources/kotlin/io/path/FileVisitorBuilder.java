package kotlin.io.path;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface FileVisitorBuilder {
    void onPostVisitDirectory(Function2 function2);

    void onPreVisitDirectory(Function2 function2);

    void onVisitFile(Function2 function2);

    void onVisitFileFailed(Function2 function2);
}
