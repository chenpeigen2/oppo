package androidx.core.text;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BidiFormatter {
    public static final BidiFormatter DEFAULT_LTR_INSTANCE;
    public static final BidiFormatter DEFAULT_RTL_INSTANCE;
    public static final TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal DEFAULT_TEXT_DIRECTION_HEURISTIC = null;
    public static final String LRM_STRING;
    public static final String RLM_STRING;
    public final TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal mDefaultTextDirectionHeuristicCompat;
    public final boolean mIsRtlContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DirectionalityEstimator {
        public static final byte[] DIR_TYPE_CACHE = new byte[1792];
        public int charIndex;
        public char lastChar;
        public final int length;
        public final CharSequence text;

        static {
            for (int i = 0; i < 1792; i++) {
                DIR_TYPE_CACHE[i] = Character.getDirectionality(i);
            }
        }

        public DirectionalityEstimator(CharSequence charSequence) {
            this.text = charSequence;
            this.length = charSequence.length();
        }

        public final byte dirTypeBackward() {
            char cCharAt = this.text.charAt(this.charIndex - 1);
            this.lastChar = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.text, this.charIndex);
                this.charIndex -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.charIndex--;
            char c = this.lastChar;
            return c < 1792 ? DIR_TYPE_CACHE[c] : Character.getDirectionality(c);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
        
            if (r1 != 0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
        
            if (r2 == 0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
        
            if (r9.charIndex <= 0) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0079, code lost:
        
            switch(dirTypeBackward()) {
                case 14: goto L66;
                case 15: goto L66;
                case 16: goto L65;
                case 17: goto L65;
                case 18: goto L64;
                default: goto L70;
            };
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
        
            r3 = r3 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0080, code lost:
        
            if (r1 != r3) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
        
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
        
            r3 = r3 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
        
            if (r1 != r3) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
        
            return 0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int getEntryDir() {
            /*
                r9 = this;
                r0 = 0
                r9.charIndex = r0
                r1 = r0
                r2 = r1
                r3 = r2
            L6:
                int r4 = r9.charIndex
                int r5 = r9.length
                r6 = -1
                r7 = 1
                if (r4 >= r5) goto L6b
                if (r1 != 0) goto L6b
                java.lang.CharSequence r5 = r9.text
                char r4 = r5.charAt(r4)
                r9.lastChar = r4
                boolean r4 = java.lang.Character.isHighSurrogate(r4)
                if (r4 == 0) goto L34
                java.lang.CharSequence r4 = r9.text
                int r5 = r9.charIndex
                int r4 = java.lang.Character.codePointAt(r4, r5)
                int r5 = r9.charIndex
                int r8 = java.lang.Character.charCount(r4)
                int r8 = r8 + r5
                r9.charIndex = r8
                byte r4 = java.lang.Character.getDirectionality(r4)
                goto L48
            L34:
                int r4 = r9.charIndex
                int r4 = r4 + r7
                r9.charIndex = r4
                char r4 = r9.lastChar
                r5 = 1792(0x700, float:2.511E-42)
                if (r4 >= r5) goto L44
                byte[] r5 = androidx.core.text.BidiFormatter.DirectionalityEstimator.DIR_TYPE_CACHE
                r4 = r5[r4]
                goto L48
            L44:
                byte r4 = java.lang.Character.getDirectionality(r4)
            L48:
                if (r4 == 0) goto L66
                if (r4 == r7) goto L63
                r5 = 2
                if (r4 == r5) goto L63
                r5 = 9
                if (r4 == r5) goto L6
                switch(r4) {
                    case 14: goto L5f;
                    case 15: goto L5f;
                    case 16: goto L5b;
                    case 17: goto L5b;
                    case 18: goto L57;
                    default: goto L56;
                }
            L56:
                goto L69
            L57:
                int r3 = r3 + (-1)
                r2 = r0
                goto L6
            L5b:
                int r3 = r3 + 1
                r2 = r7
                goto L6
            L5f:
                int r3 = r3 + 1
                r2 = r6
                goto L6
            L63:
                if (r3 != 0) goto L69
                goto L82
            L66:
                if (r3 != 0) goto L69
                goto L88
            L69:
                r1 = r3
                goto L6
            L6b:
                if (r1 != 0) goto L6e
                goto L89
            L6e:
                if (r2 == 0) goto L71
                return r2
            L71:
                int r2 = r9.charIndex
                if (r2 <= 0) goto L89
                byte r2 = r9.dirTypeBackward()
                switch(r2) {
                    case 14: goto L86;
                    case 15: goto L86;
                    case 16: goto L80;
                    case 17: goto L80;
                    case 18: goto L7d;
                    default: goto L7c;
                }
            L7c:
                goto L71
            L7d:
                int r3 = r3 + 1
                goto L71
            L80:
                if (r1 != r3) goto L83
            L82:
                return r7
            L83:
                int r3 = r3 + (-1)
                goto L71
            L86:
                if (r1 != r3) goto L83
            L88:
                return r6
            L89:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.getEntryDir():int");
        }

        public int getExitDir() {
            this.charIndex = this.length;
            int i = 0;
            while (true) {
                int i2 = i;
                while (this.charIndex > 0) {
                    byte bDirTypeBackward = dirTypeBackward();
                    if (bDirTypeBackward != 0) {
                        if (bDirTypeBackward == 1 || bDirTypeBackward == 2) {
                            if (i == 0) {
                                return 1;
                            }
                            if (i2 == 0) {
                                break;
                            }
                        } else if (bDirTypeBackward != 9) {
                            switch (bDirTypeBackward) {
                                case 14:
                                case 15:
                                    if (i2 == i) {
                                        return -1;
                                    }
                                    i--;
                                    break;
                                case 16:
                                case 17:
                                    if (i2 == i) {
                                        return 1;
                                    }
                                    i--;
                                    break;
                                case 18:
                                    i++;
                                    break;
                                default:
                                    if (i2 != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        if (i == 0) {
                            return -1;
                        }
                        if (i2 == 0) {
                            break;
                        }
                    }
                }
                return 0;
            }
        }
    }

    static {
        TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal textDirectionHeuristicInternal = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        LRM_STRING = Character.toString((char) 8206);
        RLM_STRING = Character.toString((char) 8207);
        DEFAULT_LTR_INSTANCE = new BidiFormatter(false, textDirectionHeuristicInternal);
        DEFAULT_RTL_INSTANCE = new BidiFormatter(true, textDirectionHeuristicInternal);
    }

    public BidiFormatter(boolean z, TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal textDirectionHeuristicInternal) {
        this.mIsRtlContext = z;
        this.mDefaultTextDirectionHeuristicCompat = textDirectionHeuristicInternal;
    }

    public static BidiFormatter getInstance() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? DEFAULT_RTL_INSTANCE : DEFAULT_LTR_INSTANCE;
    }

    public boolean getStereoReset() {
        return true;
    }

    public final CharSequence unicodeWrap(CharSequence charSequence, TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal textDirectionHeuristicInternal) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = textDirectionHeuristicInternal.isRtl(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean stereoReset = getStereoReset();
        String str = "";
        String str2 = RLM_STRING;
        String str3 = LRM_STRING;
        boolean z = this.mIsRtlContext;
        if (stereoReset) {
            boolean zIsRtl2 = (zIsRtl ? TextDirectionHeuristicsCompat.RTL : TextDirectionHeuristicsCompat.LTR).isRtl(charSequence.length(), charSequence);
            spannableStringBuilder.append((CharSequence) ((z || !(zIsRtl2 || new DirectionalityEstimator(charSequence).getEntryDir() == 1)) ? (!z || (zIsRtl2 && new DirectionalityEstimator(charSequence).getEntryDir() != -1)) ? "" : str2 : str3));
        }
        if (zIsRtl != z) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zIsRtl3 = (zIsRtl ? TextDirectionHeuristicsCompat.RTL : TextDirectionHeuristicsCompat.LTR).isRtl(charSequence.length(), charSequence);
        if (!z && (zIsRtl3 || new DirectionalityEstimator(charSequence).getExitDir() == 1)) {
            str = str3;
        } else if (z && (!zIsRtl3 || new DirectionalityEstimator(charSequence).getExitDir() == -1)) {
            str = str2;
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
