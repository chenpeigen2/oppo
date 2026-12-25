package androidx.core.text;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextDirectionHeuristicsCompat {
    public static final TextDirectionHeuristicInternal FIRSTSTRONG_LTR;
    public static final TextDirectionHeuristicInternal FIRSTSTRONG_RTL;
    public static final TextDirectionHeuristicInternal LTR = new TextDirectionHeuristicInternal(null, false);
    public static final TextDirectionHeuristicInternal RTL = new TextDirectionHeuristicInternal(null, true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FirstStrong {
        public static final FirstStrong INSTANCE = new FirstStrong();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextDirectionHeuristicInternal {
        public final FirstStrong mAlgorithm;
        public final boolean mDefaultIsRtl;

        public TextDirectionHeuristicInternal(FirstStrong firstStrong, boolean z) {
            this.mAlgorithm = firstStrong;
            this.mDefaultIsRtl = z;
        }

        public final boolean defaultIsRtl() {
            return this.mDefaultIsRtl;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isRtl(int r7, java.lang.CharSequence r8) {
            /*
                r6 = this;
                r0 = 0
                if (r8 == 0) goto L43
                if (r7 < 0) goto L43
                int r1 = r8.length()
                int r1 = r1 - r7
                if (r1 < 0) goto L43
                androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong r1 = r6.mAlgorithm
                if (r1 != 0) goto L15
                boolean r6 = r6.defaultIsRtl()
                return r6
            L15:
                r1 = 2
                r2 = r0
                r3 = r1
            L18:
                r4 = 1
                if (r2 >= r7) goto L38
                if (r3 != r1) goto L38
                char r3 = r8.charAt(r2)
                byte r3 = java.lang.Character.getDirectionality(r3)
                androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal r5 = androidx.core.text.TextDirectionHeuristicsCompat.LTR
                if (r3 == 0) goto L34
                if (r3 == r4) goto L32
                if (r3 == r1) goto L32
                switch(r3) {
                    case 14: goto L34;
                    case 15: goto L34;
                    case 16: goto L32;
                    case 17: goto L32;
                    default: goto L30;
                }
            L30:
                r3 = r1
                goto L35
            L32:
                r3 = r0
                goto L35
            L34:
                r3 = r4
            L35:
                int r2 = r2 + 1
                goto L18
            L38:
                if (r3 == 0) goto L42
                if (r3 == r4) goto L41
                boolean r6 = r6.defaultIsRtl()
                return r6
            L41:
                return r0
            L42:
                return r4
            L43:
                okio.Path$$ExternalSyntheticBUOutline0.m$1()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal.isRtl(int, java.lang.CharSequence):boolean");
        }
    }

    static {
        FirstStrong firstStrong = FirstStrong.INSTANCE;
        FIRSTSTRONG_LTR = new TextDirectionHeuristicInternal(firstStrong, false);
        FIRSTSTRONG_RTL = new TextDirectionHeuristicInternal(firstStrong, true);
    }
}
