package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IllegalFileNameException extends FileSystemException {
    public IllegalFileNameException(Path path, Path path2, String str) {
        super(path.toString(), path2 != null ? path2.toString() : null, str);
    }

    public IllegalFileNameException(Path path) {
        this(path, null, null);
    }
}
