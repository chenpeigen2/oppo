package androidx.media3.common.text;

import androidx.media3.common.util.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CustomSpanBundler {
    public static final String FIELD_END_INDEX;
    public static final String FIELD_FLAGS;
    public static final String FIELD_PARAMS;
    public static final String FIELD_START_INDEX;
    public static final String FIELD_TYPE;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_START_INDEX = Integer.toString(0, 36);
        FIELD_END_INDEX = Integer.toString(1, 36);
        FIELD_FLAGS = Integer.toString(2, 36);
        FIELD_TYPE = Integer.toString(3, 36);
        FIELD_PARAMS = Integer.toString(4, 36);
    }
}
