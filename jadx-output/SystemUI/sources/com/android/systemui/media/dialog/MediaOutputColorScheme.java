package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.systemui.monet.ColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaOutputColorScheme {
    public static final Factory Factory = new Factory();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public final MediaOutputColorScheme fromDynamicColors(ColorScheme colorScheme) {
            return new MediaOutputColorSchemeDynamic(colorScheme);
        }

        public final MediaOutputColorScheme fromSystemColors(Context context) {
            return new MediaOutputColorSchemeSystem(context);
        }
    }

    public static final MediaOutputColorScheme fromDynamicColors(ColorScheme colorScheme) {
        return Factory.fromDynamicColors(colorScheme);
    }

    public static final MediaOutputColorScheme fromSystemColors(Context context) {
        return Factory.fromSystemColors(context);
    }

    public abstract int getOnPrimary();

    public abstract int getOnSurface();

    public abstract int getOnSurfaceVariant();

    public abstract int getOutline();

    public abstract int getOutlineVariant();

    public abstract int getPrimary();

    public abstract int getSecondary();

    public abstract int getSecondaryContainer();

    public abstract int getSurfaceContainer();

    public abstract int getSurfaceContainerHigh();
}
