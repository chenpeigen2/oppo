package androidx.media3.common.text;

import androidx.media3.common.util.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RubySpan {
    public static final String FIELD_POSITION;
    public static final String FIELD_TEXT;
    public String rubyText;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_TEXT = Integer.toString(0, 36);
        FIELD_POSITION = Integer.toString(1, 36);
    }
}
