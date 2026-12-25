package androidx.media3.session;

import androidx.media3.common.util.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LibraryResult {
    public static final String FIELD_COMPLETION_TIME_MS;
    public static final String FIELD_PARAMS;
    public static final String FIELD_RESULT_CODE;
    public static final String FIELD_SESSION_ERROR;
    public static final String FIELD_VALUE;
    public static final String FIELD_VALUE_TYPE;
    public final Object value;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_RESULT_CODE = Integer.toString(0, 36);
        FIELD_COMPLETION_TIME_MS = Integer.toString(1, 36);
        FIELD_PARAMS = Integer.toString(2, 36);
        FIELD_VALUE = Integer.toString(3, 36);
        FIELD_VALUE_TYPE = Integer.toString(4, 36);
        FIELD_SESSION_ERROR = Integer.toString(5, 36);
    }

    public LibraryResult(int i, long j, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, SessionError sessionError, Object obj, int i2) {
        this.value = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.session.LibraryResult fromUnknownBundle(android.os.Bundle r13) {
        /*
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_RESULT_CODE
            r1 = 0
            int r3 = r13.getInt(r0, r1)
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_COMPLETION_TIME_MS
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r13.getLong(r0, r4)
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_PARAMS
            android.os.Bundle r0 = r13.getBundle(r0)
            r2 = 0
            if (r0 != 0) goto L1c
            r6 = r2
            goto L21
        L1c:
            androidx.media3.session.MediaLibraryService$LibraryParams r0 = androidx.media3.session.MediaLibraryService$LibraryParams.fromBundle(r0)
            r6 = r0
        L21:
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_SESSION_ERROR
            android.os.Bundle r0 = r13.getBundle(r0)
            if (r0 == 0) goto L2f
            androidx.media3.session.SessionError r0 = androidx.media3.session.SessionError.fromBundle(r0)
        L2d:
            r7 = r0
            goto L38
        L2f:
            if (r3 == 0) goto L37
            androidx.media3.session.SessionError r0 = new androidx.media3.session.SessionError
            r0.<init>(r3)
            goto L2d
        L37:
            r7 = r2
        L38:
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_VALUE_TYPE
            int r9 = r13.getInt(r0)
            r0 = 1
            if (r9 == r0) goto L92
            java.lang.String r0 = androidx.media3.session.LibraryResult.FIELD_VALUE
            r8 = 2
            if (r9 == r8) goto L94
            r8 = 4
            r10 = 3
            if (r9 == r10) goto L51
            if (r9 != r8) goto L4d
            goto L92
        L4d:
            androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0.m()
            return r2
        L51:
            android.os.IBinder r13 = r13.getBinder(r0)
            if (r13 != 0) goto L58
            goto L92
        L58:
            com.google.common.collect.ImmutableList r13 = androidx.media3.common.BundleListRetriever.getList(r13)
            com.google.common.collect.ImmutableList$Itr r0 = com.google.common.collect.ImmutableList.EMPTY_ITR
            java.lang.String r0 = "initialCapacity"
            com.google.common.collect.CollectPreconditions.checkNonnegative(r8, r0)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r2 = r1
        L66:
            int r8 = r13.size()
            if (r1 >= r8) goto L8e
            java.lang.Object r8 = r13.get(r1)
            android.os.Bundle r8 = (android.os.Bundle) r8
            r8.getClass()
            androidx.media3.common.MediaItem r8 = androidx.media3.common.MediaItem.fromBundle(r8)
            int r10 = r0.length
            int r11 = r2 + 1
            int r10 = com.google.common.collect.ImmutableList.Builder.expandedCapacity(r10, r11)
            int r12 = r0.length
            if (r10 > r12) goto L84
            goto L88
        L84:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r10)
        L88:
            r0[r2] = r8
            int r1 = r1 + 1
            r2 = r11
            goto L66
        L8e:
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.asImmutableList(r2, r0)
        L92:
            r8 = r2
            goto La0
        L94:
            android.os.Bundle r13 = r13.getBundle(r0)
            if (r13 != 0) goto L9b
            goto L92
        L9b:
            androidx.media3.common.MediaItem r2 = androidx.media3.common.MediaItem.fromBundle(r13)
            goto L92
        La0:
            androidx.media3.session.LibraryResult r2 = new androidx.media3.session.LibraryResult
            r2.<init>(r3, r4, r6, r7, r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.LibraryResult.fromUnknownBundle(android.os.Bundle):androidx.media3.session.LibraryResult");
    }
}
