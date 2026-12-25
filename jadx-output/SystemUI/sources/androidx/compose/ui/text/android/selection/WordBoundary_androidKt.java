package androidx.compose.ui.text.android.selection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WordBoundary_androidKt {
    public static final int getWordEnd(WordIterator wordIterator, int i) {
        int iNextBoundary;
        int iNextBoundary2;
        if (wordIterator.isAfterPunctuation(wordIterator.nextBoundary(i))) {
            wordIterator.checkOffsetIsValid(i);
            iNextBoundary = i;
            while (iNextBoundary != -1 && (wordIterator.isOnPunctuation(iNextBoundary) || !wordIterator.isAfterPunctuation(iNextBoundary))) {
                iNextBoundary = wordIterator.nextBoundary(iNextBoundary);
            }
        } else {
            wordIterator.checkOffsetIsValid(i);
            if (wordIterator.isAfterLetterOrDigitOrEmoji(i)) {
                if (!wordIterator.isBoundary(i) || wordIterator.isOnLetterOrDigitOrEmoji(i)) {
                    iNextBoundary2 = wordIterator.nextBoundary(i);
                    iNextBoundary = iNextBoundary2;
                } else {
                    iNextBoundary = i;
                }
            } else if (wordIterator.isOnLetterOrDigitOrEmoji(i)) {
                iNextBoundary2 = wordIterator.nextBoundary(i);
                iNextBoundary = iNextBoundary2;
            } else {
                iNextBoundary = -1;
            }
        }
        return iNextBoundary == -1 ? i : iNextBoundary;
    }

    public static final int getWordStart(WordIterator wordIterator, int i) {
        int iPrevBoundary;
        int iPrevBoundary2;
        if (wordIterator.isOnPunctuation(wordIterator.prevBoundary(i))) {
            wordIterator.checkOffsetIsValid(i);
            iPrevBoundary = i;
            while (iPrevBoundary != -1 && (!wordIterator.isOnPunctuation(iPrevBoundary) || wordIterator.isAfterPunctuation(iPrevBoundary))) {
                iPrevBoundary = wordIterator.prevBoundary(iPrevBoundary);
            }
        } else {
            wordIterator.checkOffsetIsValid(i);
            if (wordIterator.isOnLetterOrDigitOrEmoji(i)) {
                if (!wordIterator.isBoundary(i) || wordIterator.isAfterLetterOrDigitOrEmoji(i)) {
                    iPrevBoundary2 = wordIterator.prevBoundary(i);
                    iPrevBoundary = iPrevBoundary2;
                } else {
                    iPrevBoundary = i;
                }
            } else if (wordIterator.isAfterLetterOrDigitOrEmoji(i)) {
                iPrevBoundary2 = wordIterator.prevBoundary(i);
                iPrevBoundary = iPrevBoundary2;
            } else {
                iPrevBoundary = -1;
            }
        }
        return iPrevBoundary == -1 ? i : iPrevBoundary;
    }
}
