package androidx.compose.ui.platform;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AccessibilityIterators$AbstractTextSegmentIterator implements AccessibilityIterators$TextSegmentIterator {
    private final int[] segment = new int[2];
    public String text;

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public abstract /* synthetic */ int[] following(int i);

    public final int[] getRange(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = this.segment;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public final String getText() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        return null;
    }

    public void initialize(String str) {
        setText(str);
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public abstract /* synthetic */ int[] preceding(int i);

    public final void setText(String str) {
        this.text = str;
    }
}
