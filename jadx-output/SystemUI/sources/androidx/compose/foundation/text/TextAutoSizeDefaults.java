package androidx.compose.foundation.text;

import androidx.compose.ui.unit.TextUnitKt;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextAutoSizeDefaults {
    public static final TextAutoSizeDefaults INSTANCE = new TextAutoSizeDefaults();
    public static final long MinFontSize = TextUnitKt.getSp(12);
    public static final long MaxFontSize = TextUnitKt.getSp(AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);

    /* renamed from: getMaxFontSize-XSAIIZE, reason: not valid java name */
    public final long m754getMaxFontSizeXSAIIZE() {
        return MaxFontSize;
    }

    /* renamed from: getMinFontSize-XSAIIZE, reason: not valid java name */
    public final long m755getMinFontSizeXSAIIZE() {
        return MinFontSize;
    }
}
