package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipFilesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZipFileSystem extends FileSystem {
    private static final Companion Companion = new Companion();
    private static final Path ROOT = Path.Companion.get("/", false);
    private final String comment;
    private final Map<Path, ZipEntry> entries;
    private final FileSystem fileSystem;
    private final Path zipPath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Path getROOT() {
            return ZipFileSystem.ROOT;
        }
    }

    public ZipFileSystem(Path path, FileSystem fileSystem, Map<Path, ZipEntry> map, String str) {
        this.zipPath = path;
        this.fileSystem = fileSystem;
        this.entries = map;
        this.comment = str;
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) throws FileNotFoundException {
        Path pathResolve = ROOT.resolve(path, true);
        if (this.entries.containsKey(pathResolve)) {
            return pathResolve;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws IOException {
        List<Path> listList$2 = list$2(path, true);
        listList$2.getClass();
        return listList$2;
    }

    public final List list$2(Path path, boolean z) throws IOException {
        ZipEntry zipEntry = this.entries.get(ROOT.resolve(path, true));
        if (zipEntry != null) {
            return CollectionsKt___CollectionsKt.toList(zipEntry.getChildren());
        }
        if (!z) {
            return null;
        }
        Path$$ExternalSyntheticBUOutline0.m$2(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("not a directory: ", path));
        return null;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        return list$2(path, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005b A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:8:0x0025, B:32:0x005b, B:22:0x0048, B:19:0x0043, B:9:0x0031), top: B:56:0x0025, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okio.FileSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okio.FileMetadata metadataOrNull(okio.Path r11) throws java.lang.Throwable {
        /*
            r10 = this;
            okio.Path r0 = okio.ZipFileSystem.ROOT
            r1 = 1
            okio.Path r11 = r0.resolve(r11, r1)
            java.util.Map<okio.Path, okio.internal.ZipEntry> r0 = r10.entries
            java.lang.Object r11 = r0.get(r11)
            okio.internal.ZipEntry r11 = (okio.internal.ZipEntry) r11
            r1 = 0
            if (r11 != 0) goto L13
            return r1
        L13:
            long r2 = r11.getOffset()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L6d
            okio.FileSystem r0 = r10.fileSystem
            okio.Path r10 = r10.zipPath
            okio.FileHandle r10 = r0.openReadOnly(r10)
            long r2 = r11.getOffset()     // Catch: java.lang.Throwable -> L4c
            okio.Source r0 = r10.source(r2)     // Catch: java.lang.Throwable -> L4c
            okio.BufferedSource r2 = okio.Okio.buffer(r0)     // Catch: java.lang.Throwable -> L4c
            okio.internal.ZipEntry r11 = okio.internal.ZipFilesKt.readLocalHeader(r2, r11)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L3d
            r2.close()     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r0 = move-exception
            goto L51
        L3d:
            r0 = r1
            goto L51
        L3f:
            r0 = move-exception
            r11 = r0
            if (r2 == 0) goto L4f
            r2.close()     // Catch: java.lang.Throwable -> L47
            goto L4f
        L47:
            r0 = move-exception
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r11, r0)     // Catch: java.lang.Throwable -> L4c
            goto L4f
        L4c:
            r0 = move-exception
            r11 = r0
            goto L5c
        L4f:
            r0 = r11
            r11 = r1
        L51:
            if (r0 != 0) goto L5b
            r10.close()     // Catch: java.lang.Throwable -> L58
            r10 = r1
            goto L69
        L58:
            r0 = move-exception
            r10 = r0
            goto L69
        L5b:
            throw r0     // Catch: java.lang.Throwable -> L4c
        L5c:
            if (r10 == 0) goto L67
            r10.close()     // Catch: java.lang.Throwable -> L62
            goto L67
        L62:
            r0 = move-exception
            r10 = r0
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r11, r10)
        L67:
            r10 = r11
            r11 = r1
        L69:
            if (r10 != 0) goto L6c
            goto L6d
        L6c:
            throw r10
        L6d:
            okio.FileMetadata r2 = new okio.FileMetadata
            boolean r4 = r11.isDirectory
            r3 = r4 ^ 1
            if (r4 == 0) goto L77
        L75:
            r6 = r1
            goto L80
        L77:
            long r0 = r11.getSize()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L75
        L80:
            java.lang.Long r7 = r11.getCreatedAtMillis$external__okio__android_common__okio_lib()
            java.lang.Long r8 = r11.getLastModifiedAtMillis$external__okio__android_common__okio_lib()
            java.lang.Long r9 = r11.getLastAccessedAtMillis$external__okio__android_common__okio_lib()
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ZipFileSystem.metadataOrNull(okio.Path):okio.FileMetadata");
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // okio.FileSystem
    public Source source(Path path) throws FileNotFoundException {
        ZipEntry zipEntry = this.entries.get(ROOT.resolve(path, true));
        if (zipEntry == null) {
            throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("no such file: ", path));
        }
        FileHandle fileHandleOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        BufferedSource th = null;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(zipEntry.getOffset()));
            try {
                fileHandleOpenReadOnly.close();
            } catch (Throwable th2) {
                th = th2;
            }
            th = th;
            th = bufferedSourceBuffer;
        } catch (Throwable th3) {
            th = th3;
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th4) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        ZipFilesKt.skipLocalHeader(th);
        return zipEntry.getCompressionMethod() == 0 ? new FixedLengthSource(th, zipEntry.getSize(), true) : new FixedLengthSource(new InflaterSource(new FixedLengthSource(th, zipEntry.getCompressedSize(), true), new Inflater(true)), zipEntry.getSize(), false);
    }
}
