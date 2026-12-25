package kotlin.io;

import androidx.core.os.BundleKt$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FilesKt__UtilsKt extends FilesKt__FileTreeWalkKt {
    public static final boolean copyRecursively(File file, File file2, boolean z, Function2 function2) {
        if (!file.exists()) {
            return function2.invoke(file, new NoSuchFileException(file)) != OnErrorAction.TERMINATE;
        }
        try {
            FileTreeWalk fileTreeWalkWalkTopDown = FilesKt__FileTreeWalkKt.walkTopDown(file);
            FilesKt__UtilsKt$$ExternalSyntheticLambda0 filesKt__UtilsKt$$ExternalSyntheticLambda0 = new FilesKt__UtilsKt$$ExternalSyntheticLambda0();
            filesKt__UtilsKt$$ExternalSyntheticLambda0.f$0 = function2;
            VarHandle.storeStoreFence();
            Iterator<File> it = fileTreeWalkWalkTopDown.onFail(filesKt__UtilsKt$$ExternalSyntheticLambda0).iterator();
            while (it.hasNext()) {
                File next = it.next();
                if (next.exists()) {
                    File file3 = new File(file2, toRelativeString(next, file));
                    if (file3.exists() && (!next.isDirectory() || !file3.isDirectory())) {
                        if (z) {
                            if (file3.isDirectory()) {
                                if (!deleteRecursively(file3)) {
                                }
                            } else if (!file3.delete()) {
                            }
                        }
                        if (function2.invoke(file3, new FileAlreadyExistsException(next, file3, "The destination file already exists.")) == OnErrorAction.TERMINATE) {
                            return false;
                        }
                    }
                    if (next.isDirectory()) {
                        file3.mkdirs();
                    } else if (copyTo$default(next, file3, z, 4).length() != next.length() && function2.invoke(next, new IOException("Source file wasn't copied completely, length of destination file differs.")) == OnErrorAction.TERMINATE) {
                        return false;
                    }
                } else if (function2.invoke(next, new NoSuchFileException(next)) == OnErrorAction.TERMINATE) {
                    return false;
                }
            }
            return true;
        } catch (TerminateException unused) {
            return false;
        }
    }

    public static final File copyTo(File file, File file2, boolean z, int i) throws FileSystemException {
        if (!file.exists()) {
            throw new NoSuchFileException(file);
        }
        if (file2.exists()) {
            if (!z) {
                throw new FileAlreadyExistsException(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new FileAlreadyExistsException(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (file2.mkdirs()) {
                return file2;
            }
            throw new FileSystemException(file, file2, "Failed to create target directory.");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, i);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(fileInputStream, null);
                return file2;
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ File copyTo$default(File file, File file2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return copyTo(file, file2, z, 8192);
    }

    @Deprecated
    public static final File createTempDir(String str, String str2, File file) throws IOException {
        File fileCreateTempFile = File.createTempFile(str, str2, file);
        fileCreateTempFile.delete();
        if (fileCreateTempFile.mkdir()) {
            return fileCreateTempFile;
        }
        throw new IOException("Unable to create temporary directory " + fileCreateTempFile + '.');
    }

    @Deprecated
    public static final File createTempFile(String str, String str2, File file) {
        return File.createTempFile(str, str2, file);
    }

    public static boolean deleteRecursively(File file) {
        while (true) {
            boolean z = true;
            for (File file2 : FilesKt__FileTreeWalkKt.walkBottomUp(file)) {
                if (!file2.delete() && file2.exists()) {
                    z = false;
                } else {
                    if (z) {
                        break;
                    }
                    z = false;
                }
            }
            return z;
        }
    }

    public static final boolean endsWith(File file, File file2) {
        FilePathComponents components = FilesKt__FilePathComponentsKt.toComponents(file);
        FilePathComponents components2 = FilesKt__FilePathComponentsKt.toComponents(file2);
        if (components2.isRooted()) {
            return Intrinsics.areEqual(file, file2);
        }
        int size = components.getSize() - components2.getSize();
        if (size < 0) {
            return false;
        }
        return components.getSegments().subList(size, components.getSize()).equals(components2.getSegments());
    }

    public static String getExtension(File file) {
        return StringsKt__StringsKt.substringAfterLast(file.getName(), '.', "");
    }

    public static final String getInvariantSeparatorsPath(File file) {
        char c = File.separatorChar;
        String path = file.getPath();
        return c != '/' ? StringsKt__StringsJVMKt.replace(path, c, '/', false) : path;
    }

    public static final String getNameWithoutExtension(File file) {
        String name = file.getName();
        return StringsKt__StringsKt.substringBeforeLast(name, ".", name);
    }

    public static final File normalize(File file) {
        FilePathComponents components = FilesKt__FilePathComponentsKt.toComponents(file);
        return resolve(components.getRoot(), CollectionsKt___CollectionsKt.joinToString$default(normalize$FilesKt__UtilsKt(components.getSegments()), File.separator, null, null, null, 62));
    }

    public static final List normalize$FilesKt__UtilsKt(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String name = file.getName();
            if (!Intrinsics.areEqual(name, ".")) {
                if (!Intrinsics.areEqual(name, "..")) {
                    arrayList.add(file);
                } else if (arrayList.isEmpty() || Intrinsics.areEqual(((File) CollectionsKt___CollectionsKt.last((List) arrayList)).getName(), "..")) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    public static final File relativeTo(File file, File file2) {
        return new File(toRelativeString(file, file2));
    }

    public static final File relativeToOrNull(File file, File file2) {
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        if (relativeStringOrNull$FilesKt__UtilsKt != null) {
            return new File(relativeStringOrNull$FilesKt__UtilsKt);
        }
        return null;
    }

    public static final File relativeToOrSelf(File file, File file2) {
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        return relativeStringOrNull$FilesKt__UtilsKt != null ? new File(relativeStringOrNull$FilesKt__UtilsKt) : file;
    }

    public static final File resolve(File file, File file2) {
        if (FilesKt__FilePathComponentsKt.isRooted(file2)) {
            return file2;
        }
        String string = file.toString();
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!StringsKt__StringsKt.endsWith((CharSequence) string, c, false)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }

    public static final File resolveSibling(File file, File file2) {
        FilePathComponents components = FilesKt__FilePathComponentsKt.toComponents(file);
        return resolve(resolve(components.getRoot(), components.getSize() == 0 ? new File("..") : components.subPath(0, components.getSize() - 1)), file2);
    }

    public static final boolean startsWith(File file, File file2) {
        FilePathComponents components = FilesKt__FilePathComponentsKt.toComponents(file);
        FilePathComponents components2 = FilesKt__FilePathComponentsKt.toComponents(file2);
        if (Intrinsics.areEqual(components.getRoot(), components2.getRoot()) && components.getSize() >= components2.getSize()) {
            return components.getSegments().subList(0, components2.getSize()).equals(components2.getSegments());
        }
        return false;
    }

    public static final String toRelativeString(File file, File file2) {
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        if (relativeStringOrNull$FilesKt__UtilsKt != null) {
            return relativeStringOrNull$FilesKt__UtilsKt;
        }
        BundleKt$$ExternalSyntheticBUOutline0.m("this and base files have different roots: ", file, " and ", file2, 46);
        return null;
    }

    public static final String toRelativeStringOrNull$FilesKt__UtilsKt(File file, File file2) {
        FilePathComponents components = FilesKt__FilePathComponentsKt.toComponents(file);
        FilePathComponents filePathComponents = new FilePathComponents(components.getRoot(), normalize$FilesKt__UtilsKt(components.getSegments()));
        FilePathComponents components2 = FilesKt__FilePathComponentsKt.toComponents(file2);
        FilePathComponents filePathComponents2 = new FilePathComponents(components2.getRoot(), normalize$FilesKt__UtilsKt(components2.getSegments()));
        if (Intrinsics.areEqual(filePathComponents.getRoot(), filePathComponents2.getRoot())) {
            int size = filePathComponents2.getSize();
            int size2 = filePathComponents.getSize();
            int iMin = Math.min(size2, size);
            int i = 0;
            while (i < iMin && Intrinsics.areEqual(filePathComponents.getSegments().get(i), filePathComponents2.getSegments().get(i))) {
                i++;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = size - 1;
            if (i <= i2) {
                while (!Intrinsics.areEqual(filePathComponents2.getSegments().get(i2).getName(), "..")) {
                    sb.append("..");
                    if (i2 != i) {
                        sb.append(File.separatorChar);
                    }
                    if (i2 != i) {
                        i2--;
                    }
                }
            }
            if (i < size2) {
                if (i < size) {
                    sb.append(File.separatorChar);
                }
                CollectionsKt___CollectionsKt.joinTo$default(CollectionsKt___CollectionsKt.drop(filePathComponents.getSegments(), i), sb, File.separator, null, 124);
            }
            return sb.toString();
        }
        return null;
    }

    public static final File resolveSibling(File file, String str) {
        return resolveSibling(file, new File(str));
    }

    public static final boolean endsWith(File file, String str) {
        return endsWith(file, new File(str));
    }

    public static final boolean startsWith(File file, String str) {
        return startsWith(file, new File(str));
    }

    public static final File resolve(File file, String str) {
        return resolve(file, new File(str));
    }
}
