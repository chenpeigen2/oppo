package androidx.compose.ui.text.android.selection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Api34SegmentFinder {
    public static final Api34SegmentFinder INSTANCE = new Api34SegmentFinder();

    public final android.text.SegmentFinder toAndroidSegmentFinder$ui_text(final SegmentFinder segmentFinder) {
        return new android.text.SegmentFinder() { // from class: androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1
            @Override // android.text.SegmentFinder
            public final int nextEndBoundary(int i) {
                return ((WordSegmentFinder) segmentFinder).nextEndBoundary(i);
            }

            @Override // android.text.SegmentFinder
            public final int nextStartBoundary(int i) {
                return ((WordSegmentFinder) segmentFinder).nextStartBoundary(i);
            }

            @Override // android.text.SegmentFinder
            public final int previousEndBoundary(int i) {
                return ((WordSegmentFinder) segmentFinder).previousEndBoundary(i);
            }

            @Override // android.text.SegmentFinder
            public final int previousStartBoundary(int i) {
                return ((WordSegmentFinder) segmentFinder).previousStartBoundary(i);
            }
        };
    }
}
