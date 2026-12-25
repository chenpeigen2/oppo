package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExceptionsCollector {
    private final List<Exception> collectedExceptions = new ArrayList();
    private Path path;
    public int totalExceptions;

    public final void collect(Exception exc) {
        this.totalExceptions++;
        if (this.collectedExceptions.size() < 64) {
            if (this.path != null) {
                exc = (FileSystemException) new FileSystemException(String.valueOf(this.path)).initCause(exc);
            }
            this.collectedExceptions.add(exc);
        }
    }

    public final void enterEntry(Path path) {
        Path path2 = this.path;
        this.path = path2 != null ? path2.resolve(path) : null;
    }

    public final void exitEntry(Path path) {
        Path path2 = this.path;
        if (!Intrinsics.areEqual(path, path2 != null ? path2.getFileName() : null)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        } else {
            Path path3 = this.path;
            this.path = path3 != null ? path3.getParent() : null;
        }
    }

    public final List<Exception> getCollectedExceptions() {
        return this.collectedExceptions;
    }

    public final Path getPath() {
        return this.path;
    }

    public final int getTotalExceptions() {
        return this.totalExceptions;
    }

    public final void setPath(Path path) {
        this.path = path;
    }
}
