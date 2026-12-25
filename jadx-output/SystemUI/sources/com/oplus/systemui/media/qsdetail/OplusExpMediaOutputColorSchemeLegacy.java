package com.oplus.systemui.media.qsdetail;

import android.content.Context;
import com.android.systemui.monet.ColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusExpMediaOutputColorSchemeLegacy {
    public static final Factory Factory = new Factory();

    public static final OplusExpMediaOutputColorSchemeLegacy fromDynamicColors(ColorScheme colorScheme, boolean z) {
        return Factory.fromDynamicColors(colorScheme, z);
    }

    public static final OplusExpMediaOutputColorSchemeLegacy fromSystemColors(Context context) {
        return Factory.fromSystemColors(context);
    }

    public abstract int getColorButtonBackground();

    public abstract int getColorConnectedItemBackground();

    public abstract int getColorDialogBackground();

    public abstract int getColorItemBackground();

    public abstract int getColorItemContent();

    public abstract int getColorPositiveButtonText();

    public abstract int getColorSeekbarProgress();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public final OplusExpMediaOutputColorSchemeLegacy fromDynamicColors(ColorScheme colorScheme, boolean z) {
            return new MediaOutputColorSchemeLegacyDynamic(colorScheme, z, false);
        }

        public final OplusExpMediaOutputColorSchemeLegacy fromSystemColors(Context context) {
            return new MediaOutputColorSchemeLegacySystem(context);
        }

        public final OplusExpMediaOutputColorSchemeLegacy fromDynamicColors(ColorScheme colorScheme, boolean z, boolean z2) {
            return new MediaOutputColorSchemeLegacyDynamic(colorScheme, z, z2);
        }
    }

    public static final OplusExpMediaOutputColorSchemeLegacy fromDynamicColors(ColorScheme colorScheme, boolean z, boolean z2) {
        return Factory.fromDynamicColors(colorScheme, z, z2);
    }
}
