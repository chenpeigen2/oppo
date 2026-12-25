package androidx.datastore.core;

import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class InterProcessCoordinator_jvmKt {
    public static final InterProcessCoordinator createSingleProcessCoordinator(File file) {
        return InterProcessCoordinatorKt.createSingleProcessCoordinator(file.getCanonicalFile().getAbsolutePath());
    }
}
