package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FileStorage implements Storage {
    public static final Companion Companion = new Companion();
    private static final Set<String> activeFiles = new LinkedHashSet();
    private static final Object activeFilesLock = new Object();
    private final Function1 coordinatorProducer;
    private final Function0 produceFile;
    private final Serializer serializer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<String> getActiveFiles$datastore_core() {
            return FileStorage.activeFiles;
        }

        public final Object getActiveFilesLock$datastore_core() {
            return FileStorage.activeFilesLock;
        }
    }

    /* renamed from: $r8$lambda$fPmjIaA4Btu-4GC3ES8ha5FoTMw, reason: not valid java name */
    public static Unit m4631$r8$lambda$fPmjIaA4Btu4GC3ES8ha5FoTMw(File file) {
        synchronized (activeFilesLock) {
            activeFiles.remove(file.getAbsolutePath());
        }
        return Unit.INSTANCE;
    }

    public FileStorage(Serializer serializer, Function1 function1, Function0 function0) {
        this.serializer = serializer;
        this.coordinatorProducer = function1;
        this.produceFile = function0;
    }

    @Override // androidx.datastore.core.Storage
    public StorageConnection createConnection() throws IOException {
        File canonicalFile = ((File) this.produceFile.invoke()).getCanonicalFile();
        synchronized (activeFilesLock) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set<String> set = activeFiles;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            absolutePath.getClass();
            set.add(absolutePath);
        }
        Serializer serializer = this.serializer;
        InterProcessCoordinator interProcessCoordinator = (InterProcessCoordinator) this.coordinatorProducer.invoke(canonicalFile);
        FileStorage$$ExternalSyntheticLambda0 fileStorage$$ExternalSyntheticLambda0 = new FileStorage$$ExternalSyntheticLambda0();
        fileStorage$$ExternalSyntheticLambda0.f$0 = canonicalFile;
        VarHandle.storeStoreFence();
        return new FileStorageConnection(canonicalFile, serializer, interProcessCoordinator, fileStorage$$ExternalSyntheticLambda0);
    }

    public /* synthetic */ FileStorage(Serializer serializer, Function0 function0) {
        this(serializer, new FileStorage$$ExternalSyntheticLambda1(), function0);
    }
}
