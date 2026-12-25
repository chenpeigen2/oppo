package androidx.datastore.core;

import java.io.File;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FileMoves_androidKt {
    public static final void atomicMoveTo(File file, File file2) throws IOException {
        Api26Impl.INSTANCE.move(file, file2);
    }
}
