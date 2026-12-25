package okio;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Path implements Comparable {
    public static final Companion Companion = new Companion();
    public static final String DIRECTORY_SEPARATOR = File.separator;
    private final ByteString bytes;

    public Path(ByteString byteString) {
        this.bytes = byteString;
    }

    public static final Path get(File file) {
        return Companion.get(file);
    }

    @Override // java.lang.Comparable
    public int compareTo(Path path) {
        return getBytes$external__okio__android_common__okio_lib().compareTo(path.getBytes$external__okio__android_common__okio_lib());
    }

    public boolean equals(Object obj) {
        return (obj instanceof Path) && Intrinsics.areEqual(((Path) obj).getBytes$external__okio__android_common__okio_lib(), getBytes$external__okio__android_common__okio_lib());
    }

    public final ByteString getBytes$external__okio__android_common__okio_lib() {
        return this.bytes;
    }

    public final Path getRoot() {
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            return null;
        }
        return new Path(getBytes$external__okio__android_common__okio_lib().substring(0, iAccess$rootLength));
    }

    public final List<String> getSegments() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        int i = 0;
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() && getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size$external__okio__android_common__okio_lib = getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib();
        int i2 = iAccess$rootLength;
        while (iAccess$rootLength < size$external__okio__android_common__okio_lib) {
            if (getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 47 || getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
                arrayList.add(getBytes$external__okio__android_common__okio_lib().substring(i2, iAccess$rootLength));
                i2 = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i2 < getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            arrayList.add(getBytes$external__okio__android_common__okio_lib().substring(i2, getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((ByteString) obj).utf8());
        }
        return arrayList2;
    }

    public final List<ByteString> getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() && getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size$external__okio__android_common__okio_lib = getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib();
        int i = iAccess$rootLength;
        while (iAccess$rootLength < size$external__okio__android_common__okio_lib) {
            if (getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 47 || getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
                arrayList.add(getBytes$external__okio__android_common__okio_lib().substring(i, iAccess$rootLength));
                i = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i < getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            arrayList.add(getBytes$external__okio__android_common__okio_lib().substring(i, getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()));
        }
        return arrayList;
    }

    public final int hashCode() {
        return getBytes$external__okio__android_common__okio_lib().hashCode();
    }

    public final String name() {
        return nameBytes().utf8();
    }

    public final ByteString nameBytes() {
        int iAccess$getIndexOfLastSlash = okio.internal.Path.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash != -1) {
            return ByteString.substring$default(iAccess$getIndexOfLastSlash + 1, getBytes$external__okio__android_common__okio_lib(), 0, 2);
        }
        return (volumeLetter() == null || getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() != 2) ? getBytes$external__okio__android_common__okio_lib() : ByteString.EMPTY;
    }

    public final Path normalized() {
        return Companion.get(toString(), true);
    }

    public final Path parent() {
        if (Intrinsics.areEqual(getBytes$external__okio__android_common__okio_lib(), okio.internal.Path.DOT) || Intrinsics.areEqual(getBytes$external__okio__android_common__okio_lib(), okio.internal.Path.SLASH) || Intrinsics.areEqual(getBytes$external__okio__android_common__okio_lib(), okio.internal.Path.BACKSLASH) || okio.internal.Path.access$lastSegmentIsDotDot(this)) {
            return null;
        }
        int iAccess$getIndexOfLastSlash = okio.internal.Path.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash == 2 && volumeLetter() != null) {
            if (getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == 3) {
                return null;
            }
            return new Path(ByteString.substring$default(0, getBytes$external__okio__android_common__okio_lib(), 3, 1));
        }
        if (iAccess$getIndexOfLastSlash == 1 && getBytes$external__okio__android_common__okio_lib().startsWith(okio.internal.Path.BACKSLASH)) {
            return null;
        }
        if (iAccess$getIndexOfLastSlash != -1 || volumeLetter() == null) {
            return iAccess$getIndexOfLastSlash == -1 ? new Path(okio.internal.Path.DOT) : iAccess$getIndexOfLastSlash == 0 ? new Path(ByteString.substring$default(0, getBytes$external__okio__android_common__okio_lib(), 1, 1)) : new Path(ByteString.substring$default(0, getBytes$external__okio__android_common__okio_lib(), iAccess$getIndexOfLastSlash, 1));
        }
        if (getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == 2) {
            return null;
        }
        return new Path(ByteString.substring$default(0, getBytes$external__okio__android_common__okio_lib(), 2, 1));
    }

    public final Path relativeTo(Path path) {
        if (!Intrinsics.areEqual(getRoot(), path.getRoot())) {
            Path$$ExternalSyntheticBUOutline0.m("Paths of different roots cannot be relative to each other: ", this, " and ", path);
            return null;
        }
        List<ByteString> segmentsBytes = getSegmentsBytes();
        List<ByteString> segmentsBytes2 = path.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && Intrinsics.areEqual(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            return Companion.get(".", false);
        }
        if (segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(okio.internal.Path.DOT_DOT) != -1) {
            Path$$ExternalSyntheticBUOutline0.m("Impossible relative path to resolve: ", this, " and ", path);
            return null;
        }
        if (Intrinsics.areEqual(path.getBytes$external__okio__android_common__okio_lib(), okio.internal.Path.DOT)) {
            return this;
        }
        Buffer buffer = new Buffer();
        ByteString slash = okio.internal.Path.getSlash(path);
        if (slash == null && (slash = okio.internal.Path.getSlash(this)) == null) {
            slash = okio.internal.Path.toSlash(DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        for (int i2 = i; i2 < size; i2++) {
            buffer.write(okio.internal.Path.DOT_DOT);
            buffer.write(slash);
        }
        int size2 = segmentsBytes.size();
        while (i < size2) {
            buffer.write(segmentsBytes.get(i));
            buffer.write(slash);
            i++;
        }
        return okio.internal.Path.toPath(buffer, false);
    }

    public final Path resolve(String str) {
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(str), false), false);
    }

    public final File toFile() {
        return new File(toString());
    }

    public final java.nio.file.Path toNioPath() {
        return Paths.get(toString(), new String[0]);
    }

    public String toString() {
        return getBytes$external__okio__android_common__okio_lib().utf8();
    }

    public final Character volumeLetter() {
        if (getBytes$external__okio__android_common__okio_lib().indexOf(okio.internal.Path.SLASH, 0) != -1 || getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() < 2 || getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(1) != 58) {
            return null;
        }
        char cInternalGet$external__okio__android_common__okio_lib = (char) getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(0);
        if (('a' > cInternalGet$external__okio__android_common__okio_lib || cInternalGet$external__okio__android_common__okio_lib >= '{') && ('A' > cInternalGet$external__okio__android_common__okio_lib || cInternalGet$external__okio__android_common__okio_lib >= '[')) {
            return null;
        }
        return Character.valueOf(cInternalGet$external__okio__android_common__okio_lib);
    }

    public static final Path get(File file, boolean z) {
        return Companion.get(file, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Path get(File file, boolean z) {
            return get(file.toString(), z);
        }

        public final Path get(String str, boolean z) {
            return okio.internal.Path.commonToPath(str, z);
        }

        public final Path get(File file) {
            return get(file, false);
        }

        public final Path get(String str) {
            return get(str, false);
        }

        public final Path get(java.nio.file.Path path) {
            return get(path, false);
        }

        public final Path get(java.nio.file.Path path, boolean z) {
            return get(path.toString(), z);
        }
    }

    public static final Path get(String str) {
        return Companion.get(str);
    }

    public static final Path get(String str, boolean z) {
        return Companion.get(str, z);
    }

    public static final Path get(java.nio.file.Path path) {
        return Companion.get(path);
    }

    public static final Path get(java.nio.file.Path path, boolean z) {
        return Companion.get(path, z);
    }

    public final Path resolve(Path path, boolean z) {
        return okio.internal.Path.commonResolve(this, path, z);
    }

    public final Path resolve(Path path) {
        return okio.internal.Path.commonResolve(this, path, false);
    }

    public final Path resolve(ByteString byteString) {
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(byteString), false), false);
    }

    public final Path resolve(String str, boolean z) {
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(str), false), z);
    }

    public final Path resolve(ByteString byteString, boolean z) {
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(byteString), false), z);
    }
}
