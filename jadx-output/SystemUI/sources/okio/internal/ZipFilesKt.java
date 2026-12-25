package okio.internal;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.BufferedSource;
import okio.Path;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ZipFilesKt {
    public static final Map buildIndex(List list) {
        Path path = Path.Companion.get("/", false);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(path, new ZipEntry(path, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (ZipEntry zipEntry : CollectionsKt___CollectionsKt.sortedWith(list, new ZipFilesKt$buildIndex$$inlined$sortedBy$1())) {
            if (((ZipEntry) mapMutableMapOf.put(zipEntry.getCanonicalPath(), zipEntry)) == null) {
                while (true) {
                    Path pathParent = zipEntry.getCanonicalPath().parent();
                    if (pathParent != null) {
                        ZipEntry zipEntry2 = (ZipEntry) mapMutableMapOf.get(pathParent);
                        if (zipEntry2 != null) {
                            zipEntry2.getChildren().add(zipEntry.getCanonicalPath());
                            break;
                        }
                        ZipEntry zipEntry3 = new ZipEntry(pathParent, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        mapMutableMapOf.put(pathParent, zipEntry3);
                        zipEntry3.getChildren().add(zipEntry.getCanonicalPath());
                        zipEntry = zipEntry3;
                    }
                }
            }
        }
        return mapMutableMapOf;
    }

    public static final Long dosDateTimeToEpochMillis(int i, int i2) {
        if (i2 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i >> 9) & 127) + 1980, ((i >> 5) & 15) - 1, i & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (i2 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    public static final String getHex(int i) {
        CharsKt__CharJVMKt.checkRadix(16);
        return FileProvider$$ExternalSyntheticOutline0.m("0x", Integer.toString(i, 16));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c5, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ce, code lost:
    
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (r13 != (r10.readShortLe() & 65535)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        if (r0 != 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r5 != 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        r10.skip(4);
        r12 = new okio.internal.EocdRecord(r13, 4294967295L & r10.readIntLe(), r10.readShortLe() & 65535);
        r4 = r10.readUtf8(r12.getCommentByteCount());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
    
        r10.close();
        r6 = r6 - 20;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0084, code lost:
    
        if (r6 <= r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        r5 = okio.Okio.buffer(r3.source(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r5.readIntLe() != 117853008) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        r6 = r5.readIntLe();
        r13 = r5.readLongLe();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        if (r5.readIntLe() != 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (r6 != 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a8, code lost:
    
        r6 = okio.Okio.buffer(r3.source(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b0, code lost:
    
        r7 = r6.readIntLe();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b7, code lost:
    
        if (r7 != 101075792) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b9, code lost:
    
        r6.skip(12);
        r7 = r6.readIntLe();
        r11 = r6.readIntLe();
        r14 = r6.readLongLe();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d0, code lost:
    
        if (r14 != r6.readLongLe()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d2, code lost:
    
        if (r7 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
    
        if (r11 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d6, code lost:
    
        r6.skip(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00eb, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ed, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f5, code lost:
    
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011e, code lost:
    
        throw new java.io.IOException("bad zip: expected " + getHex(101075792) + " but was " + getHex(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0121, code lost:
    
        if (r6 != null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0127, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0128, code lost:
    
        kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x012c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012f, code lost:
    
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0139, code lost:
    
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        if (r5 != null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0147, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0148, code lost:
    
        kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0150, code lost:
    
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0154, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0155, code lost:
    
        r5 = new java.util.ArrayList();
        r6 = okio.Okio.buffer(r3.source(r12.getCentralDirectoryOffset()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0166, code lost:
    
        r7 = r12.getEntryCount();
        r19 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0170, code lost:
    
        r0 = readCentralDirectoryZipEntry(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017e, code lost:
    
        if (r0.getOffset() < r12.getCentralDirectoryOffset()) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018c, code lost:
    
        if (((java.lang.Boolean) r23.invoke(r0)).booleanValue() != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018e, code lost:
    
        r5.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0192, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0195, code lost:
    
        r19 = r19 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a1, code lost:
    
        throw new java.io.IOException("bad zip: local file header offset >= central directory offset");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a2, code lost:
    
        if (r6 != null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a9, code lost:
    
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ab, code lost:
    
        if (r6 != null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b2, code lost:
    
        kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b5, code lost:
    
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b6, code lost:
    
        if (r10 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b8, code lost:
    
        r5 = new okio.ZipFileSystem(r21, r22, buildIndex(r5), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c1, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01c4, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r0 = r10.readShortLe() & 65535;
        r5 = r10.readShortLe() & 65535;
        r13 = r10.readShortLe() & 65535;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133 A[Catch: all -> 0x012c, TryCatch #8 {all -> 0x012c, blocks: (B:19:0x008e, B:21:0x0097, B:24:0x00a8, B:53:0x0133, B:47:0x0128, B:54:0x0134, B:55:0x0139, B:44:0x0123, B:25:0x00b0, B:27:0x00b9, B:31:0x00d6, B:36:0x00f0, B:37:0x00f5, B:39:0x00f8, B:40:0x011e), top: B:138:0x008e, outer: #9, inners: #6, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0154 A[Catch: all -> 0x014c, TryCatch #9 {all -> 0x014c, blocks: (B:3:0x000a, B:5:0x0018, B:6:0x0020, B:16:0x007b, B:18:0x0086, B:70:0x0154, B:64:0x0148, B:71:0x0155, B:97:0x01b8, B:100:0x01c5, B:94:0x01b2, B:107:0x01d1, B:110:0x01df, B:111:0x01e6, B:112:0x01e7, B:113:0x01ea, B:114:0x01eb, B:115:0x0200, B:91:0x01ad, B:72:0x0166, B:75:0x0170, B:77:0x0180, B:79:0x018e, B:82:0x0195, B:83:0x019a, B:84:0x01a1, B:7:0x0028, B:9:0x0031, B:15:0x0058, B:104:0x01c9, B:105:0x01ce, B:61:0x0143, B:19:0x008e, B:21:0x0097, B:24:0x00a8, B:53:0x0133, B:47:0x0128, B:54:0x0134, B:55:0x0139, B:44:0x0123, B:25:0x00b0, B:27:0x00b9, B:31:0x00d6, B:36:0x00f0, B:37:0x00f5, B:39:0x00f8, B:40:0x011e), top: B:139:0x000a, inners: #0, #1, #3, #5, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final okio.ZipFileSystem openZip(okio.Path r21, okio.FileSystem r22, kotlin.jvm.functions.Function1 r23) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ZipFilesKt.openZip(okio.Path, okio.FileSystem, kotlin.jvm.functions.Function1):okio.ZipFileSystem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ZipEntry readCentralDirectoryZipEntry(BufferedSource bufferedSource) throws IOException {
        int intLe = bufferedSource.readIntLe();
        if (intLe != 33639248) {
            Path$$ExternalSyntheticBUOutline0.m$2(CursorUtil$$ExternalSyntheticOutline0.m("bad zip: expected ", getHex(33639248), " but was ", getHex(intLe)));
            return null;
        }
        bufferedSource.skip(4L);
        short shortLe = bufferedSource.readShortLe();
        int i = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            Path$$ExternalSyntheticBUOutline0.m$2("unsupported zip: general purpose bit flag=".concat(getHex(i)));
            return null;
        }
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        int shortLe3 = bufferedSource.readShortLe() & 65535;
        int shortLe4 = bufferedSource.readShortLe() & 65535;
        long intLe2 = bufferedSource.readIntLe() & 4294967295L;
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = bufferedSource.readIntLe() & 4294967295L;
        Ref$LongRef ref$LongRef2 = new Ref$LongRef();
        ref$LongRef2.element = bufferedSource.readIntLe() & 4294967295L;
        int shortLe5 = bufferedSource.readShortLe() & 65535;
        int shortLe6 = bufferedSource.readShortLe() & 65535;
        int shortLe7 = 65535 & bufferedSource.readShortLe();
        bufferedSource.skip(8L);
        Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        ref$LongRef3.element = bufferedSource.readIntLe() & 4294967295L;
        String utf8 = bufferedSource.readUtf8(shortLe5);
        if (StringsKt__StringsKt.contains((CharSequence) utf8, (char) 0, false)) {
            Path$$ExternalSyntheticBUOutline0.m$2("bad zip: filename contains 0x00");
            return null;
        }
        long j = ref$LongRef2.element == 4294967295L ? 8L : 0L;
        if (ref$LongRef.element == 4294967295L) {
            j += 8;
        }
        if (ref$LongRef3.element == 4294967295L) {
            j += 8;
        }
        long j2 = j;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ZipFilesKt$$ExternalSyntheticLambda2 zipFilesKt$$ExternalSyntheticLambda2 = new ZipFilesKt$$ExternalSyntheticLambda2();
        zipFilesKt$$ExternalSyntheticLambda2.f$0 = ref$BooleanRef;
        zipFilesKt$$ExternalSyntheticLambda2.f$1 = j2;
        zipFilesKt$$ExternalSyntheticLambda2.f$2 = ref$LongRef2;
        zipFilesKt$$ExternalSyntheticLambda2.f$3 = bufferedSource;
        zipFilesKt$$ExternalSyntheticLambda2.f$4 = ref$LongRef;
        zipFilesKt$$ExternalSyntheticLambda2.f$5 = ref$LongRef3;
        zipFilesKt$$ExternalSyntheticLambda2.f$6 = ref$ObjectRef;
        zipFilesKt$$ExternalSyntheticLambda2.f$7 = ref$ObjectRef2;
        zipFilesKt$$ExternalSyntheticLambda2.f$8 = ref$ObjectRef3;
        VarHandle.storeStoreFence();
        readExtra(bufferedSource, shortLe6, zipFilesKt$$ExternalSyntheticLambda2);
        if (j2 <= 0 || ref$BooleanRef.element) {
            return new ZipEntry(Path.Companion.get("/", false).resolve(utf8), StringsKt__StringsJVMKt.endsWith(utf8, "/", false), bufferedSource.readUtf8(shortLe7), intLe2, ref$LongRef.element, ref$LongRef2.element, shortLe2, ref$LongRef3.element, shortLe4, shortLe3, (Long) ref$ObjectRef.element, (Long) ref$ObjectRef2.element, (Long) ref$ObjectRef3.element, 57344);
        }
        Path$$ExternalSyntheticBUOutline0.m$2("bad zip: zip64 extra required but absent");
        return null;
    }

    public static final void readExtra(BufferedSource bufferedSource, int i, Function2 function2) throws IOException {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                Path$$ExternalSyntheticBUOutline0.m$2("bad zip: truncated header in extra field");
                return;
            }
            int shortLe = bufferedSource.readShortLe() & 65535;
            long shortLe2 = bufferedSource.readShortLe() & 65535;
            long j2 = j - 4;
            if (j2 < shortLe2) {
                Path$$ExternalSyntheticBUOutline0.m$2("bad zip: truncated value in extra field");
                return;
            }
            bufferedSource.require(shortLe2);
            long j3 = bufferedSource.getBuffer().size;
            function2.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
            long j4 = (bufferedSource.getBuffer().size + shortLe2) - j3;
            if (j4 < 0) {
                Path$$ExternalSyntheticBUOutline0.m$2(ListPopupWindow$$ExternalSyntheticOutline0.m(shortLe, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    bufferedSource.getBuffer().skip(j4);
                }
                j = j2 - shortLe2;
            }
        }
    }

    public static final ZipEntry readLocalHeader(BufferedSource bufferedSource, ZipEntry zipEntry) throws IOException {
        ZipEntry orSkipLocalHeader = readOrSkipLocalHeader(bufferedSource, zipEntry);
        orSkipLocalHeader.getClass();
        return orSkipLocalHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ZipEntry readOrSkipLocalHeader(BufferedSource bufferedSource, ZipEntry zipEntry) throws IOException {
        int intLe = bufferedSource.readIntLe();
        if (intLe != 67324752) {
            Path$$ExternalSyntheticBUOutline0.m$2(CursorUtil$$ExternalSyntheticOutline0.m("bad zip: expected ", getHex(67324752), " but was ", getHex(intLe)));
            return null;
        }
        bufferedSource.skip(2L);
        short shortLe = bufferedSource.readShortLe();
        int i = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            Path$$ExternalSyntheticBUOutline0.m$2("unsupported zip: general purpose bit flag=".concat(getHex(i)));
            return null;
        }
        bufferedSource.skip(18L);
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        bufferedSource.skip(bufferedSource.readShortLe() & 65535);
        if (zipEntry == null) {
            bufferedSource.skip(shortLe2);
            return null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        ZipFilesKt$$ExternalSyntheticLambda1 zipFilesKt$$ExternalSyntheticLambda1 = new ZipFilesKt$$ExternalSyntheticLambda1(0);
        zipFilesKt$$ExternalSyntheticLambda1.f$0 = bufferedSource;
        zipFilesKt$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef;
        zipFilesKt$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef2;
        zipFilesKt$$ExternalSyntheticLambda1.f$3 = ref$ObjectRef3;
        VarHandle.storeStoreFence();
        readExtra(bufferedSource, shortLe2, zipFilesKt$$ExternalSyntheticLambda1);
        return zipEntry.copy$external__okio__android_common__okio_lib((Integer) ref$ObjectRef.element, (Integer) ref$ObjectRef2.element, (Integer) ref$ObjectRef3.element);
    }

    public static final void skipLocalHeader(BufferedSource bufferedSource) {
        readOrSkipLocalHeader(bufferedSource, null);
    }
}
