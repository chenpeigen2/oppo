package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.fonts.FontVariationAxis;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.ListUtilsKt;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PlatformFontVariationSettings_androidKt {
    public static final int getFontWeightAdjustment(Context context) {
        if (context == null || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) {
            return 0;
        }
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }

    public static final FontVariationAxis[] toAndroidArray(FontVariation$Settings fontVariation$Settings, Density density, int i) {
        if (i == 0) {
            int size = fontVariation$Settings.getSettings().size();
            FontVariationAxis[] fontVariationAxisArr = new FontVariationAxis[size];
            if (size <= 0) {
                return fontVariationAxisArr;
            }
            fontVariation$Settings.getSettings().get(0).getClass();
            Status$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (fontVariation$Settings.getSettings().size() > 0) {
            fontVariation$Settings.getSettings().get(0).getClass();
            Status$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int size2 = fontVariation$Settings.getSettings().size() + 1;
        FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            if (i2 != fontVariation$Settings.getSettings().size()) {
                fontVariation$Settings.getSettings().get(i2).getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fontVariationAxisArr2[i2] = new FontVariationAxis("wght", RangesKt___RangesKt.coerceIn(i + 400.0f, 1.0f, 1000.0f));
        }
        return fontVariationAxisArr2;
    }

    public static final String toAndroidString(FontVariation$Settings fontVariation$Settings, Density density, int i) {
        if (i == 0) {
            List<FontVariation$Setting> settings = fontVariation$Settings.getSettings();
            PlatformFontVariationSettings_androidKt$$ExternalSyntheticLambda0 platformFontVariationSettings_androidKt$$ExternalSyntheticLambda0 = new PlatformFontVariationSettings_androidKt$$ExternalSyntheticLambda0();
            platformFontVariationSettings_androidKt$$ExternalSyntheticLambda0.f$0 = density;
            VarHandle.storeStoreFence();
            return ListUtilsKt.fastJoinToString$default(settings, null, platformFontVariationSettings_androidKt$$ExternalSyntheticLambda0, 31);
        }
        List<FontVariation$Setting> settings2 = fontVariation$Settings.getSettings();
        if (settings2.size() > 0) {
            settings2.get(0).getClass();
            Status$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(i + 400.0f, 1.0f, 1000.0f);
        return (fontVariation$Settings.getSettings().isEmpty() ? "" : "".concat(",")) + "'wght' " + fCoerceIn;
    }

    public static final String toAndroidString(FontVariation$Settings fontVariation$Settings, Context context) {
        return toAndroidString(fontVariation$Settings, AndroidDensity_androidKt.Density(context), getFontWeightAdjustment(context));
    }
}
