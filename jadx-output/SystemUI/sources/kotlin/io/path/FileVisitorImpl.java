package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FileVisitorImpl extends SimpleFileVisitor {
    private final Function2 onPostVisitDirectory;
    private final Function2 onPreVisitDirectory;
    private final Function2 onVisitFile;
    private final Function2 onVisitFileFailed;

    public FileVisitorImpl(Function2 function2, Function2 function22, Function2 function23, Function2 function24) {
        this.onPreVisitDirectory = function2;
        this.onVisitFile = function22;
        this.onVisitFileFailed = function23;
        this.onPostVisitDirectory = function24;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult postVisitDirectory(Path path, IOException iOException) {
        FileVisitResult fileVisitResult;
        Function2 function2 = this.onPostVisitDirectory;
        return (function2 == null || (fileVisitResult = (FileVisitResult) function2.invoke(path, iOException)) == null) ? super.postVisitDirectory((FileVisitorImpl) path, iOException) : fileVisitResult;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        FileVisitResult fileVisitResult;
        Function2 function2 = this.onPreVisitDirectory;
        return (function2 == null || (fileVisitResult = (FileVisitResult) function2.invoke(path, basicFileAttributes)) == null) ? super.preVisitDirectory((FileVisitorImpl) path, basicFileAttributes) : fileVisitResult;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        FileVisitResult fileVisitResult;
        Function2 function2 = this.onVisitFile;
        return (function2 == null || (fileVisitResult = (FileVisitResult) function2.invoke(path, basicFileAttributes)) == null) ? super.visitFile((FileVisitorImpl) path, basicFileAttributes) : fileVisitResult;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult visitFileFailed(Path path, IOException iOException) {
        FileVisitResult fileVisitResult;
        Function2 function2 = this.onVisitFileFailed;
        return (function2 == null || (fileVisitResult = (FileVisitResult) function2.invoke(path, iOException)) == null) ? super.visitFileFailed((FileVisitorImpl) path, iOException) : fileVisitResult;
    }
}
