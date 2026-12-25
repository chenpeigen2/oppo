package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PathRelativizer {
    public static final PathRelativizer INSTANCE = new PathRelativizer();
    public static final Path emptyPath = Paths.get("", new String[0]);
    public static final Path parentPath = Paths.get("..", new String[0]);

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.nio.file.Path tryRelativeTo(java.nio.file.Path r6, java.nio.file.Path r7) {
        /*
            r5 = this;
            java.nio.file.Path r5 = r7.normalize()
            java.nio.file.Path r6 = r6.normalize()
            java.nio.file.Path r7 = r5.relativize(r6)
            int r0 = r5.getNameCount()
            int r1 = r6.getNameCount()
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L1a:
            if (r2 >= r0) goto L3c
            java.nio.file.Path r3 = r5.getName(r2)
            java.nio.file.Path r4 = kotlin.io.path.PathRelativizer.parentPath
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L3c
            java.nio.file.Path r3 = r6.getName(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L35
            int r2 = r2 + 1
            goto L1a
        L35:
            java.lang.String r5 = "Unable to compute relative path"
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            r5 = 0
            return r5
        L3c:
            boolean r0 = r6.equals(r5)
            if (r0 != 0) goto L4b
            java.nio.file.Path r0 = kotlin.io.path.PathRelativizer.emptyPath
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4b
            goto L79
        L4b:
            java.lang.String r5 = r7.toString()
            java.nio.file.FileSystem r6 = r7.getFileSystem()
            java.lang.String r6 = r6.getSeparator()
            boolean r6 = kotlin.text.StringsKt__StringsJVMKt.endsWith(r5, r6, r1)
            if (r6 == 0) goto L78
            java.nio.file.FileSystem r6 = r7.getFileSystem()
            java.nio.file.FileSystem r7 = r7.getFileSystem()
            java.lang.String r7 = r7.getSeparator()
            int r7 = r7.length()
            java.lang.String r5 = kotlin.text.StringsKt___StringsKt.dropLast(r5, r7)
            java.lang.String[] r7 = new java.lang.String[r1]
            java.nio.file.Path r6 = r6.getPath(r5, r7)
            goto L79
        L78:
            r6 = r7
        L79:
            r6.getClass()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathRelativizer.tryRelativeTo(java.nio.file.Path, java.nio.file.Path):java.nio.file.Path");
    }
}
