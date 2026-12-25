package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextRangeLayoutMeasureResult {
    public final int height;
    private final Function0 place;
    public final int width;

    public TextRangeLayoutMeasureResult(int i, int i2, Function0 function0) {
        this.width = i;
        this.height = i2;
        this.place = function0;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Function0 getPlace() {
        return this.place;
    }

    public final int getWidth() {
        return this.width;
    }
}
