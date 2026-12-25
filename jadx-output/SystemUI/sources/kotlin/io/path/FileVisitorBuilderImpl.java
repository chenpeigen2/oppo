package kotlin.io.path;

import java.nio.file.FileVisitor;
import java.nio.file.Path;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FileVisitorBuilderImpl implements FileVisitorBuilder {
    public boolean isBuilt;
    private Function2 onPostVisitDirectory;
    private Function2 onPreVisitDirectory;
    private Function2 onVisitFile;
    private Function2 onVisitFileFailed;

    public static void checkNotDefined(Object obj, String str) {
        if (obj == null) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(str.concat(" was already defined"));
    }

    public final FileVisitor<Path> build() {
        checkIsNotBuilt();
        this.isBuilt = true;
        return new FileVisitorImpl(this.onPreVisitDirectory, this.onVisitFile, this.onVisitFileFailed, this.onPostVisitDirectory);
    }

    public final void checkIsNotBuilt() {
        if (this.isBuilt) {
            Path$$ExternalSyntheticBUOutline0.m$1("This builder was already built");
        }
    }

    @Override // kotlin.io.path.FileVisitorBuilder
    public void onPostVisitDirectory(Function2 function2) {
        checkIsNotBuilt();
        checkNotDefined(this.onPostVisitDirectory, "onPostVisitDirectory");
        this.onPostVisitDirectory = function2;
    }

    @Override // kotlin.io.path.FileVisitorBuilder
    public void onPreVisitDirectory(Function2 function2) {
        checkIsNotBuilt();
        checkNotDefined(this.onPreVisitDirectory, "onPreVisitDirectory");
        this.onPreVisitDirectory = function2;
    }

    @Override // kotlin.io.path.FileVisitorBuilder
    public void onVisitFile(Function2 function2) {
        checkIsNotBuilt();
        checkNotDefined(this.onVisitFile, "onVisitFile");
        this.onVisitFile = function2;
    }

    @Override // kotlin.io.path.FileVisitorBuilder
    public void onVisitFileFailed(Function2 function2) {
        checkIsNotBuilt();
        checkNotDefined(this.onVisitFileFailed, "onVisitFileFailed");
        this.onVisitFileFailed = function2;
    }
}
