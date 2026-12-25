package okio.internal;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: okio.internal.-Path, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class Path {
    private static final ByteString ANY_SLASH;
    private static final ByteString BACKSLASH;
    private static final ByteString DOT;
    private static final ByteString DOT_DOT;
    private static final ByteString SLASH;

    static {
        ByteString.Companion companion = ByteString.Companion;
        SLASH = companion.encodeUtf8("/");
        BACKSLASH = companion.encodeUtf8("\\");
        ANY_SLASH = companion.encodeUtf8("/\\");
        DOT = companion.encodeUtf8(".");
        DOT_DOT = companion.encodeUtf8("..");
    }

    public static final int access$getIndexOfLastSlash(okio.Path path) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(path.getBytes$external__okio__android_common__okio_lib(), SLASH);
        return iLastIndexOf$default != -1 ? iLastIndexOf$default : ByteString.lastIndexOf$default(path.getBytes$external__okio__android_common__okio_lib(), BACKSLASH);
    }

    public static final boolean access$lastSegmentIsDotDot(okio.Path path) {
        return path.getBytes$external__okio__android_common__okio_lib().endsWith(DOT_DOT) && (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == 2 || path.getBytes$external__okio__android_common__okio_lib().rangeEquals(path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() + (-3), SLASH, 0, 1) || path.getBytes$external__okio__android_common__okio_lib().rangeEquals(path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() + (-3), BACKSLASH, 0, 1));
    }

    public static final int access$rootLength(okio.Path path) {
        if (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() != 0) {
            if (path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(0) != 47) {
                if (path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(0) == 92) {
                    if (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() > 2 && path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(1) == 92) {
                        int iIndexOf = path.getBytes$external__okio__android_common__okio_lib().indexOf(BACKSLASH, 2);
                        return iIndexOf == -1 ? path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() : iIndexOf;
                    }
                } else if (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() > 2 && path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(1) == 58 && path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(2) == 92) {
                    char cInternalGet$external__okio__android_common__okio_lib = (char) path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(0);
                    if ('a' <= cInternalGet$external__okio__android_common__okio_lib && cInternalGet$external__okio__android_common__okio_lib < '{') {
                        return 3;
                    }
                    if ('A' <= cInternalGet$external__okio__android_common__okio_lib && cInternalGet$external__okio__android_common__okio_lib < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final int commonCompareTo(okio.Path path, okio.Path path2) {
        return path.getBytes$external__okio__android_common__okio_lib().compareTo(path2.getBytes$external__okio__android_common__okio_lib());
    }

    public static final boolean commonEquals(okio.Path path, Object obj) {
        return (obj instanceof okio.Path) && Intrinsics.areEqual(((okio.Path) obj).getBytes$external__okio__android_common__okio_lib(), path.getBytes$external__okio__android_common__okio_lib());
    }

    public static final int commonHashCode(okio.Path path) {
        return path.getBytes$external__okio__android_common__okio_lib().hashCode();
    }

    public static final boolean commonIsAbsolute(okio.Path path) {
        return access$rootLength(path) != -1;
    }

    public static final boolean commonIsRelative(okio.Path path) {
        return access$rootLength(path) == -1;
    }

    public static final boolean commonIsRoot(okio.Path path) {
        return access$rootLength(path) == path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib();
    }

    public static final String commonName(okio.Path path) {
        return path.nameBytes().utf8();
    }

    public static final ByteString commonNameBytes(okio.Path path) {
        int iAccess$getIndexOfLastSlash = access$getIndexOfLastSlash(path);
        if (iAccess$getIndexOfLastSlash != -1) {
            return ByteString.substring$default(iAccess$getIndexOfLastSlash + 1, path.getBytes$external__okio__android_common__okio_lib(), 0, 2);
        }
        return (path.volumeLetter() == null || path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() != 2) ? path.getBytes$external__okio__android_common__okio_lib() : ByteString.EMPTY;
    }

    public static final okio.Path commonNormalized(okio.Path path) {
        return okio.Path.Companion.get(path.toString(), true);
    }

    public static final okio.Path commonParent(okio.Path path) {
        ByteString bytes$external__okio__android_common__okio_lib = path.getBytes$external__okio__android_common__okio_lib();
        ByteString byteString = DOT;
        if (Intrinsics.areEqual(bytes$external__okio__android_common__okio_lib, byteString) || Intrinsics.areEqual(path.getBytes$external__okio__android_common__okio_lib(), SLASH)) {
            return null;
        }
        ByteString bytes$external__okio__android_common__okio_lib2 = path.getBytes$external__okio__android_common__okio_lib();
        ByteString byteString2 = BACKSLASH;
        if (Intrinsics.areEqual(bytes$external__okio__android_common__okio_lib2, byteString2) || access$lastSegmentIsDotDot(path)) {
            return null;
        }
        int iAccess$getIndexOfLastSlash = access$getIndexOfLastSlash(path);
        if (iAccess$getIndexOfLastSlash == 2 && path.volumeLetter() != null) {
            if (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == 3) {
                return null;
            }
            return new okio.Path(ByteString.substring$default(0, path.getBytes$external__okio__android_common__okio_lib(), 3, 1));
        }
        if (iAccess$getIndexOfLastSlash == 1 && path.getBytes$external__okio__android_common__okio_lib().startsWith(byteString2)) {
            return null;
        }
        if (iAccess$getIndexOfLastSlash != -1 || path.volumeLetter() == null) {
            return iAccess$getIndexOfLastSlash == -1 ? new okio.Path(byteString) : iAccess$getIndexOfLastSlash == 0 ? new okio.Path(ByteString.substring$default(0, path.getBytes$external__okio__android_common__okio_lib(), 1, 1)) : new okio.Path(ByteString.substring$default(0, path.getBytes$external__okio__android_common__okio_lib(), iAccess$getIndexOfLastSlash, 1));
        }
        if (path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == 2) {
            return null;
        }
        return new okio.Path(ByteString.substring$default(0, path.getBytes$external__okio__android_common__okio_lib(), 2, 1));
    }

    public static final okio.Path commonRelativeTo(okio.Path path, okio.Path path2) {
        if (!Intrinsics.areEqual(path.getRoot(), path2.getRoot())) {
            Path$$ExternalSyntheticBUOutline0.m("Paths of different roots cannot be relative to each other: ", path, " and ", path2);
            return null;
        }
        List<ByteString> segmentsBytes = path.getSegmentsBytes();
        List<ByteString> segmentsBytes2 = path2.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && Intrinsics.areEqual(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() == path2.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            return okio.Path.Companion.get(".", false);
        }
        if (segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(DOT_DOT) != -1) {
            Path$$ExternalSyntheticBUOutline0.m("Impossible relative path to resolve: ", path, " and ", path2);
            return null;
        }
        if (Intrinsics.areEqual(path2.getBytes$external__okio__android_common__okio_lib(), DOT)) {
            return path;
        }
        Buffer buffer = new Buffer();
        ByteString slash = getSlash(path2);
        if (slash == null && (slash = getSlash(path)) == null) {
            slash = toSlash(okio.Path.DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        for (int i2 = i; i2 < size; i2++) {
            buffer.write(DOT_DOT);
            buffer.write(slash);
        }
        int size2 = segmentsBytes.size();
        while (i < size2) {
            buffer.write(segmentsBytes.get(i));
            buffer.write(slash);
            i++;
        }
        return toPath(buffer, false);
    }

    public static final okio.Path commonResolve(okio.Path path, okio.Path path2, boolean z) {
        path2.getClass();
        if (access$rootLength(path2) != -1 || path2.volumeLetter() != null) {
            return path2;
        }
        ByteString slash = getSlash(path);
        if (slash == null && (slash = getSlash(path2)) == null) {
            slash = toSlash(okio.Path.DIRECTORY_SEPARATOR);
        }
        Buffer buffer = new Buffer();
        buffer.write(path.getBytes$external__okio__android_common__okio_lib());
        if (buffer.size > 0) {
            buffer.write(slash);
        }
        buffer.write(path2.getBytes$external__okio__android_common__okio_lib());
        return toPath(buffer, z);
    }

    public static final okio.Path commonRoot(okio.Path path) {
        int iAccess$rootLength = access$rootLength(path);
        if (iAccess$rootLength == -1) {
            return null;
        }
        return new okio.Path(path.getBytes$external__okio__android_common__okio_lib().substring(0, iAccess$rootLength));
    }

    public static final List<String> commonSegments(okio.Path path) {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = access$rootLength(path);
        int i = 0;
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() && path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size$external__okio__android_common__okio_lib = path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib();
        int i2 = iAccess$rootLength;
        while (iAccess$rootLength < size$external__okio__android_common__okio_lib) {
            if (path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 47 || path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
                arrayList.add(path.getBytes$external__okio__android_common__okio_lib().substring(i2, iAccess$rootLength));
                i2 = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i2 < path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            arrayList.add(path.getBytes$external__okio__android_common__okio_lib().substring(i2, path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()));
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

    public static final List<ByteString> commonSegmentsBytes(okio.Path path) {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = access$rootLength(path);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() && path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size$external__okio__android_common__okio_lib = path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib();
        int i = iAccess$rootLength;
        while (iAccess$rootLength < size$external__okio__android_common__okio_lib) {
            if (path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 47 || path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(iAccess$rootLength) == 92) {
                arrayList.add(path.getBytes$external__okio__android_common__okio_lib().substring(i, iAccess$rootLength));
                i = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i < path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()) {
            arrayList.add(path.getBytes$external__okio__android_common__okio_lib().substring(i, path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib()));
        }
        return arrayList;
    }

    public static final okio.Path commonToPath(String str, boolean z) {
        return toPath(new Buffer().writeUtf8(str), z);
    }

    public static final String commonToString(okio.Path path) {
        return path.getBytes$external__okio__android_common__okio_lib().utf8();
    }

    public static final Character commonVolumeLetter(okio.Path path) {
        if (path.getBytes$external__okio__android_common__okio_lib().indexOf(SLASH, 0) != -1 || path.getBytes$external__okio__android_common__okio_lib().getSize$external__okio__android_common__okio_lib() < 2 || path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(1) != 58) {
            return null;
        }
        char cInternalGet$external__okio__android_common__okio_lib = (char) path.getBytes$external__okio__android_common__okio_lib().internalGet$external__okio__android_common__okio_lib(0);
        if (('a' > cInternalGet$external__okio__android_common__okio_lib || cInternalGet$external__okio__android_common__okio_lib >= '{') && ('A' > cInternalGet$external__okio__android_common__okio_lib || cInternalGet$external__okio__android_common__okio_lib >= '[')) {
            return null;
        }
        return Character.valueOf(cInternalGet$external__okio__android_common__okio_lib);
    }

    public static final ByteString getSlash(okio.Path path) {
        ByteString bytes$external__okio__android_common__okio_lib = path.getBytes$external__okio__android_common__okio_lib();
        ByteString byteString = SLASH;
        if (bytes$external__okio__android_common__okio_lib.indexOf(byteString, 0) != -1) {
            return byteString;
        }
        ByteString bytes$external__okio__android_common__okio_lib2 = path.getBytes$external__okio__android_common__okio_lib();
        ByteString byteString2 = BACKSLASH;
        if (bytes$external__okio__android_common__okio_lib2.indexOf(byteString2, 0) != -1) {
            return byteString2;
        }
        return null;
    }

    public static final okio.Path toPath(Buffer buffer, boolean z) {
        ByteString byteString;
        char c;
        ByteString byteString2;
        Buffer buffer2 = new Buffer();
        ByteString slash = null;
        int i = 0;
        while (true) {
            if (!buffer.rangeEquals(0L, SLASH)) {
                byteString = BACKSLASH;
                if (!buffer.rangeEquals(0L, byteString)) {
                    break;
                }
            }
            byte b = buffer.readByte();
            if (slash == null) {
                slash = toSlash(b);
            }
            i++;
        }
        boolean z2 = i >= 2 && Intrinsics.areEqual(slash, byteString);
        if (z2) {
            slash.getClass();
            buffer2.write(slash);
            buffer2.write(slash);
        } else if (i > 0) {
            slash.getClass();
            buffer2.write(slash);
        } else {
            long jIndexOfElement = buffer.indexOfElement(ANY_SLASH);
            if (slash == null) {
                slash = jIndexOfElement == -1 ? toSlash(okio.Path.DIRECTORY_SEPARATOR) : toSlash(buffer.getByte(jIndexOfElement));
            }
            if (Intrinsics.areEqual(slash, byteString) && buffer.size >= 2 && buffer.getByte(1L) == 58 && (('a' <= (c = (char) buffer.getByte(0L)) && c < '{') || ('A' <= c && c < '['))) {
                if (jIndexOfElement == 2) {
                    buffer2.write(buffer, 3L);
                } else {
                    buffer2.write(buffer, 2L);
                }
            }
        }
        boolean z3 = buffer2.size > 0;
        ArrayList arrayList = new ArrayList();
        while (!buffer.exhausted()) {
            long jIndexOfElement2 = buffer.indexOfElement(ANY_SLASH);
            if (jIndexOfElement2 == -1) {
                byteString2 = buffer.readByteString();
            } else {
                byteString2 = buffer.readByteString(jIndexOfElement2);
                buffer.readByte();
            }
            ByteString byteString3 = DOT_DOT;
            if (Intrinsics.areEqual(byteString2, byteString3)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) arrayList), byteString3)))) {
                        arrayList.add(byteString2);
                    } else if (!z2 || arrayList.size() != 1) {
                        CollectionsKt__MutableCollectionsKt.removeLastOrNull(arrayList);
                    }
                }
            } else if (!Intrinsics.areEqual(byteString2, DOT) && !Intrinsics.areEqual(byteString2, ByteString.EMPTY)) {
                arrayList.add(byteString2);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                buffer2.write(slash);
            }
            buffer2.write((ByteString) arrayList.get(i2));
        }
        if (buffer2.size == 0) {
            buffer2.write(DOT);
        }
        return new okio.Path(buffer2.readByteString());
    }

    public static final ByteString toSlash(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return SLASH;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return BACKSLASH;
        }
        Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("not a directory separator: ", str));
        return null;
    }

    public static final ByteString toSlash(byte b) {
        if (b == 47) {
            return SLASH;
        }
        if (b == 92) {
            return BACKSLASH;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(b, "not a directory separator: "));
        return null;
    }

    public static final okio.Path commonResolve(okio.Path path, ByteString byteString, boolean z) {
        return commonResolve(path, toPath(new Buffer().write(byteString), false), z);
    }

    public static final okio.Path commonResolve(okio.Path path, Buffer buffer, boolean z) {
        return commonResolve(path, toPath(buffer, false), z);
    }

    public static final okio.Path commonResolve(okio.Path path, String str, boolean z) {
        return commonResolve(path, toPath(new Buffer().writeUtf8(str), false), z);
    }
}
