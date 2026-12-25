package androidx.media3.common.text;

import androidx.media3.common.util.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextEmphasisSpan {
    public static final String FIELD_MARK_FILL;
    public static final String FIELD_MARK_SHAPE;
    public static final String FIELD_POSITION;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_MARK_SHAPE = Integer.toString(0, 36);
        FIELD_MARK_FILL = Integer.toString(1, 36);
        FIELD_POSITION = Integer.toString(2, 36);
    }
}
