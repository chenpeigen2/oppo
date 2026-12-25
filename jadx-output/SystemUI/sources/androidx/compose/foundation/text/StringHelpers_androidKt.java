package androidx.compose.foundation.text;

import androidx.emoji2.text.EmojiCompat;
import java.text.BreakIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StringHelpers_androidKt {
    public static final int findCodePointOrEmojiStartBefore(String str, int i, int i2) {
        if (i > 0) {
            EmojiCompat emojiCompatIfLoaded = getEmojiCompatIfLoaded();
            if (emojiCompatIfLoaded != null) {
                int emojiStart = emojiCompatIfLoaded.getEmojiStart(i - 1, str);
                if (emojiStart >= 0) {
                    return emojiStart;
                }
                if (i > 0) {
                    return Character.offsetByCodePoints(str, i, -1);
                }
            } else if (i > 0) {
                return Character.offsetByCodePoints(str, i, -1);
            }
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int findFollowingBreak(java.lang.String r9, int r10) {
        /*
            androidx.emoji2.text.EmojiCompat r0 = getEmojiCompatIfLoaded()
            r1 = 0
            if (r0 == 0) goto L71
            boolean r2 = r0.isInitialized()
            java.lang.String r3 = "Not initialized yet"
            androidx.core.util.Preconditions.checkState(r3, r2)
            java.lang.String r2 = "charSequence cannot be null"
            androidx.core.util.Preconditions.checkNotNull(r9, r2)
            androidx.emoji2.text.EmojiCompat$CompatInternal r0 = r0.mHelper
            androidx.emoji2.text.EmojiProcessor r2 = r0.mProcessor
            r2.getClass()
            r0 = -1
            if (r10 < 0) goto L25
            int r3 = r9.length()
            if (r10 < r3) goto L27
        L25:
            r3 = r9
            goto L67
        L27:
            boolean r3 = r9 instanceof android.text.Spanned
            r4 = 0
            if (r3 == 0) goto L44
            r3 = r9
            android.text.Spanned r3 = (android.text.Spanned) r3
            int r5 = r10 + 1
            java.lang.Class<androidx.emoji2.text.EmojiSpan> r6 = androidx.emoji2.text.EmojiSpan.class
            java.lang.Object[] r5 = r3.getSpans(r10, r5, r6)
            androidx.emoji2.text.EmojiSpan[] r5 = (androidx.emoji2.text.EmojiSpan[]) r5
            int r6 = r5.length
            if (r6 <= 0) goto L44
            r2 = r5[r4]
            int r2 = r3.getSpanEnd(r2)
            r3 = r9
            goto L68
        L44:
            int r3 = r10 + (-16)
            int r4 = java.lang.Math.max(r4, r3)
            int r3 = r9.length()
            int r5 = r10 + 16
            int r5 = java.lang.Math.min(r3, r5)
            androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback r8 = new androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback
            r8.<init>(r10)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r7 = 1
            r3 = r9
            java.lang.Object r9 = r2.process(r3, r4, r5, r6, r7, r8)
            androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback r9 = (androidx.emoji2.text.EmojiProcessor.EmojiProcessLookupCallback) r9
            int r2 = r9.end
            goto L68
        L67:
            r2 = r0
        L68:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            if (r2 != r0) goto L6f
            goto L72
        L6f:
            r1 = r9
            goto L72
        L71:
            r3 = r9
        L72:
            if (r1 == 0) goto L79
            int r9 = r1.intValue()
            return r9
        L79:
            java.text.BreakIterator r9 = java.text.BreakIterator.getCharacterInstance()
            r9.setText(r3)
            int r9 = r9.following(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(java.lang.String, int):int");
    }

    public static final int findPrecedingBreak(String str, int i) {
        EmojiCompat emojiCompatIfLoaded = getEmojiCompatIfLoaded();
        Integer num = null;
        if (emojiCompatIfLoaded != null) {
            Integer numValueOf = Integer.valueOf(emojiCompatIfLoaded.getEmojiStart(Math.max(0, i - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    private static final EmojiCompat getEmojiCompatIfLoaded() {
        if (EmojiCompat.isConfigured()) {
            EmojiCompat emojiCompat = EmojiCompat.get();
            if (emojiCompat.getLoadState() == 1) {
                return emojiCompat;
            }
        }
        return null;
    }
}
