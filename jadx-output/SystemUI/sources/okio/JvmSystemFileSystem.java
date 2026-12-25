package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class JvmSystemFileSystem extends FileSystem {
    public static List list$1(Path path, boolean z) throws IOException {
        File file = path.toFile();
        String[] list = file.list();
        if (list == null) {
            if (!z) {
                return null;
            }
            if (!file.exists()) {
                throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("no such file: ", path));
            }
            Path$$ExternalSyntheticBUOutline0.m$2(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("failed to list ", path));
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(path.resolve(str));
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z) throws IOException {
        if (!z || exists(path)) {
            return Okio.sink(path.toFile(), true);
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " doesn't exist.");
        return null;
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        if (path.toFile().renameTo(path2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + path + " to " + path2);
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) throws IOException {
        File canonicalFile = path.toFile().getCanonicalFile();
        if (canonicalFile.exists()) {
            return Path.Companion.get(canonicalFile, false);
        }
        throw new FileNotFoundException("no such file");
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z) throws IOException {
        if (path.toFile().mkdir()) {
            return;
        }
        FileMetadata fileMetadataMetadataOrNull = metadataOrNull(path);
        if (fileMetadataMetadataOrNull == null || !fileMetadataMetadataOrNull.isDirectory) {
            Path$$ExternalSyntheticBUOutline0.m$2(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("failed to create directory: ", path));
        } else if (z) {
            Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " already exists.");
        }
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        throw new IOException("unsupported");
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            Path$$ExternalSyntheticBUOutline0.m$2(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("failed to delete ", path));
        } else if (z) {
            throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("no such file: ", path));
        }
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws IOException {
        List<Path> listList$1 = list$1(path, true);
        listList$1.getClass();
        return listList$1;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        return list$1(path, false);
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new FileMetadata(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) {
        return new JvmFileHandle(false, new RandomAccessFile(path.toFile(), "r"));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot require mustCreate and mustExist at the same time.");
            return null;
        }
        if (z && exists(path)) {
            Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " already exists.");
            return null;
        }
        if (!z2 || exists(path)) {
            return new JvmFileHandle(true, new RandomAccessFile(path.toFile(), "rw"));
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " doesn't exist.");
        return null;
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z) throws IOException {
        if (z && exists(path)) {
            Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " already exists.");
            return null;
        }
        File file = path.toFile();
        Logger logger = Okio__JvmOkioKt.logger;
        return Okio.sink(file, false);
    }

    @Override // okio.FileSystem
    public Source source(Path path) {
        return Okio.source(path.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
