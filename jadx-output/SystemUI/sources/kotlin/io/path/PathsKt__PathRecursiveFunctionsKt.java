package kotlin.io.path;

import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PathsKt__PathRecursiveFunctionsKt extends PathsKt__PathReadWriteKt {
    public static final void checkFileName(Path path) throws IllegalFileNameException {
        String name = PathsKt__PathUtilsKt.getName(path);
        int iHashCode = name.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !name.equals("./")) {
                                return;
                            }
                        } else if (!name.equals("..")) {
                            return;
                        }
                    } else if (!name.equals("..\\")) {
                        return;
                    }
                } else if (!name.equals("../")) {
                    return;
                }
            } else if (!name.equals(".\\")) {
                return;
            }
        } else if (!name.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    public static final void checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2) throws FileSystemLoopException {
        if (!Files.isSymbolicLink(path) && Files.isSameFile(path, path2)) {
            throw new FileSystemLoopException(path.toString());
        }
    }

    public static final Path copyToRecursively(Path path, Path path2, Function3 function3, boolean z, Function3 function32) throws IOException {
        LinkOption[] linkOptions = LinkFollowing.INSTANCE.toLinkOptions(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            throw new NoSuchFileException(path.toString(), path2.toString(), "The source file doesn't exist.");
        }
        boolean zStartsWith = false;
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z || !Files.isSymbolicLink(path))) {
            boolean z2 = Files.exists(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(path2);
            if (!z2 || !Files.isSameFile(path, path2)) {
                if (Intrinsics.areEqual(path.getFileSystem(), path2.getFileSystem())) {
                    if (z2) {
                        zStartsWith = path2.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                    } else {
                        Path parent = path2.getParent();
                        if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                            zStartsWith = true;
                        }
                    }
                }
                if (zStartsWith) {
                    throw new FileSystemException(path.toString(), path2.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        Path pathNormalize = path2.normalize();
        ArrayList arrayList = new ArrayList();
        PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1 pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1 = new PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1();
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$0 = arrayList;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$1 = function32;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$2 = path;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$3 = path2;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$4 = pathNormalize;
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1.f$5 = function3;
        VarHandle.storeStoreFence();
        PathsKt__PathUtilsKt.visitFileTree(path, Integer.MAX_VALUE, z, pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda1);
        return path2;
    }

    public static final FileVisitResult copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(ArrayList arrayList, Function3 function3, Path path, Path path2, Path path3, Function3 function32, Path path4) throws IllegalFileNameException {
        try {
            if (!arrayList.isEmpty()) {
                checkFileName(path4);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path4, (Path) CollectionsKt___CollectionsKt.last((List) arrayList));
            }
            DefaultCopyActionContext defaultCopyActionContext = DefaultCopyActionContext.INSTANCE;
            Path pathResolve = path2.resolve(PathsKt__PathUtilsKt.relativeTo(path4, path).toString());
            if (!pathResolve.normalize().startsWith(path3)) {
                throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
            }
            int iOrdinal = ((CopyActionResult) function3.invoke(defaultCopyActionContext, path4, pathResolve)).ordinal();
            if (iOrdinal == 0) {
                return FileVisitResult.CONTINUE;
            }
            if (iOrdinal == 1) {
                return FileVisitResult.SKIP_SUBTREE;
            }
            if (iOrdinal == 2) {
                return FileVisitResult.TERMINATE;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(function32, path, path2, path3, path4, e);
        }
    }

    public static final FileVisitResult copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Function3 function3, Path path, Path path2, Path path3, Path path4, Exception exc) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(PathsKt__PathUtilsKt.relativeTo(path4, path).toString());
        if (!pathResolve.normalize().startsWith(path3)) {
            throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        int iOrdinal = ((OnErrorResult) function3.invoke(path4, pathResolve, exc)).ordinal();
        if (iOrdinal == 0) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        if (iOrdinal == 1) {
            return FileVisitResult.TERMINATE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final void deleteRecursively(Path path) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        ExceptionsCollector exceptionsCollector = new ExceptionsCollector();
        Path fileName = path.getFileName();
        boolean z = true;
        if (fileName != null) {
            Path parent = path.getParent();
            if (parent == null) {
                parent = path.getFileSystem().getPath("", new String[0]);
            }
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    if (directoryStreamNewDirectoryStream instanceof SecureDirectoryStream) {
                        exceptionsCollector.setPath(parent);
                        handleEntry$PathsKt__PathRecursiveFunctionsKt((SecureDirectoryStream) directoryStreamNewDirectoryStream, fileName, null, exceptionsCollector);
                        z = false;
                    }
                    CloseableKt.closeFinally(directoryStreamNewDirectoryStream, null);
                } finally {
                }
            }
        }
        if (z) {
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(path, null, exceptionsCollector);
        }
        List<Exception> collectedExceptions = exceptionsCollector.getCollectedExceptions();
        if (collectedExceptions.isEmpty()) {
            return;
        }
        FileSystemException fileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator<T> it = collectedExceptions.iterator();
        while (it.hasNext()) {
            ExceptionsKt__ExceptionsKt.addSuppressed(fileSystemException, (Exception) it.next());
        }
        throw fileSystemException;
    }

    public static final void enterDirectory$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream secureDirectoryStream, Path path, ExceptionsCollector exceptionsCollector) throws IOException {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e) {
                exceptionsCollector.collect(e);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            Iterator it = secureDirectoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                handleEntry$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStreamNewDirectoryStream, ((Path) it.next()).getFileName(), exceptionsCollector.getPath(), exceptionsCollector);
            }
            CloseableKt.closeFinally(secureDirectoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[Catch: Exception -> 0x0013, TRY_ENTER, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:8:0x001d, B:12:0x003b, B:14:0x0041, B:16:0x004e, B:17:0x0052), top: B:26:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:8:0x001d, B:12:0x003b, B:14:0x0041, B:16:0x004e, B:17:0x0052), top: B:26:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x0059, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x0059, blocks: (B:16:0x004e, B:17:0x0052), top: B:24:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void handleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream r3, java.nio.file.Path r4, java.nio.file.Path r5, kotlin.io.path.ExceptionsCollector r6) throws java.io.IOException {
        /*
            r6.enterEntry(r4)
            if (r5 == 0) goto L15
            java.nio.file.Path r0 = r6.getPath()     // Catch: java.lang.Exception -> L13
            r0.getClass()     // Catch: java.lang.Exception -> L13
            checkFileName(r0)     // Catch: java.lang.Exception -> L13
            checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(r0, r5)     // Catch: java.lang.Exception -> L13
            goto L15
        L13:
            r3 = move-exception
            goto L56
        L15:
            r5 = 1
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r5]     // Catch: java.lang.Exception -> L13
            java.nio.file.LinkOption r1 = java.nio.file.LinkOption.NOFOLLOW_LINKS     // Catch: java.lang.Exception -> L13
            r2 = 0
            r0[r2] = r1     // Catch: java.lang.Exception -> L13
            java.lang.Class<java.nio.file.attribute.BasicFileAttributeView> r1 = java.nio.file.attribute.BasicFileAttributeView.class
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r0, r5)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            java.nio.file.attribute.FileAttributeView r5 = r3.getFileAttributeView(r4, r1, r5)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            java.nio.file.attribute.BasicFileAttributeView r5 = (java.nio.file.attribute.BasicFileAttributeView) r5     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            java.nio.file.attribute.BasicFileAttributes r5 = r5.readAttributes()     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            boolean r5 = r5.isDirectory()     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L38
            goto L39
        L38:
            r5 = 0
        L39:
            if (r5 == 0) goto L3f
            boolean r2 = r5.booleanValue()     // Catch: java.lang.Exception -> L13
        L3f:
            if (r2 == 0) goto L52
            int r5 = r6.getTotalExceptions()     // Catch: java.lang.Exception -> L13
            enterDirectory$PathsKt__PathRecursiveFunctionsKt(r3, r4, r6)     // Catch: java.lang.Exception -> L13
            int r0 = r6.getTotalExceptions()     // Catch: java.lang.Exception -> L13
            if (r5 != r0) goto L59
            r3.deleteDirectory(r4)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L59
            goto L59
        L52:
            r3.deleteFile(r4)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L59
            goto L59
        L56:
            r6.collect(r3)
        L59:
            r6.exitEntry(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.handleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream, java.nio.file.Path, java.nio.file.Path, kotlin.io.path.ExceptionsCollector):void");
    }

    public static final void insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2, ExceptionsCollector exceptionsCollector) throws IOException {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        if (path2 != null) {
            try {
                checkFileName(path);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path, path2);
            } catch (Exception e) {
                exceptionsCollector.collect(e);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int totalExceptions = exceptionsCollector.getTotalExceptions();
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e2) {
                exceptionsCollector.collect(e2);
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream != null) {
            try {
                for (Path path3 : directoryStreamNewDirectoryStream) {
                    path3.getClass();
                    insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(path3, path, exceptionsCollector);
                }
                CloseableKt.closeFinally(directoryStreamNewDirectoryStream, null);
            } finally {
            }
        }
        if (totalExceptions == exceptionsCollector.getTotalExceptions()) {
            Files.deleteIfExists(path);
        }
    }

    public static final Path copyToRecursively(Path path, Path path2, Function3 function3, boolean z, boolean z2) {
        if (z2) {
            PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0 pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0 = new PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0(0);
            pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0.f$0 = z;
            VarHandle.storeStoreFence();
            return copyToRecursively(path, path2, function3, z, pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0);
        }
        PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0 pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda02 = new PathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda0(1);
        pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda02.f$0 = z;
        VarHandle.storeStoreFence();
        return copyToRecursively(path, path2, function3, z, pathsKt__PathRecursiveFunctionsKt$$ExternalSyntheticLambda02);
    }
}
