package kotlin.io;

import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NoSuchFileException extends FileSystemException {
    public /* synthetic */ NoSuchFileException(File file) {
        this(file, null, "The source file doesn't exist.");
    }

    public NoSuchFileException(File file, File file2, String str) {
        super(file, file2, str);
    }
}
