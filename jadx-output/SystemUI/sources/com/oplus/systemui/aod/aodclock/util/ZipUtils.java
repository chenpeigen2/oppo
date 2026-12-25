package com.oplus.systemui.aod.aodclock.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ZipUtils {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean unzipChildFile(java.io.File r2, java.util.List r3, java.util.zip.ZipFile r4, java.util.zip.ZipEntry r5, java.lang.String r6) throws java.io.IOException {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r6)
            r3.add(r0)
            boolean r2 = r5.isDirectory()
            r3 = 1
            r6 = 0
            if (r2 == 0) goto L25
            boolean r2 = r0.exists()
            if (r2 == 0) goto L1d
            boolean r2 = r0.isDirectory()
            if (r2 == 0) goto L24
            goto L23
        L1d:
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L24
        L23:
            return r3
        L24:
            return r6
        L25:
            boolean r2 = r0.exists()
            if (r2 == 0) goto L30
            boolean r2 = r0.isFile()
            goto L53
        L30:
            java.io.File r2 = r0.getParentFile()
            if (r2 == 0) goto L52
            boolean r1 = r2.exists()
            if (r1 == 0) goto L43
            boolean r2 = r2.isDirectory()
            if (r2 == 0) goto L52
            goto L49
        L43:
            boolean r2 = r2.mkdirs()
            if (r2 == 0) goto L52
        L49:
            boolean r2 = r0.createNewFile()     // Catch: java.io.IOException -> L4e
            goto L53
        L4e:
            r2 = move-exception
            r2.printStackTrace()
        L52:
            r2 = r6
        L53:
            if (r2 != 0) goto L56
            return r6
        L56:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream
            java.io.InputStream r4 = r4.getInputStream(r5)
            r2.<init>(r4)
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L81
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L81
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L81
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L81
            r5 = 8192(0x2000, float:1.148E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L78
        L6d:
            int r0 = r2.read(r5)     // Catch: java.lang.Throwable -> L78
            r1 = -1
            if (r0 == r1) goto L7a
            r4.write(r5, r6, r0)     // Catch: java.lang.Throwable -> L78
            goto L6d
        L78:
            r3 = move-exception
            goto L83
        L7a:
            r4.close()     // Catch: java.lang.Throwable -> L81
            r2.close()
            return r3
        L81:
            r3 = move-exception
            goto L8c
        L83:
            r4.close()     // Catch: java.lang.Throwable -> L87
            goto L8b
        L87:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch: java.lang.Throwable -> L81
        L8b:
            throw r3     // Catch: java.lang.Throwable -> L81
        L8c:
            r2.close()     // Catch: java.lang.Throwable -> L90
            goto L94
        L90:
            r2 = move-exception
            r3.addSuppressed(r2)
        L94:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.util.ZipUtils.unzipChildFile(java.io.File, java.util.List, java.util.zip.ZipFile, java.util.zip.ZipEntry, java.lang.String):boolean");
    }
}
