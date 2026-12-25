package com.android.wm.shell.compatui.letterbox;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.android.wm.shell.dagger.WMSingleton;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxConfiguration {
    private final Context context;
    private int letterboxActivityCornersRadius;
    private final int letterboxActivityDefaultCornersRadius;
    private Color letterboxBackgroundColorOverride;
    private Integer letterboxBackgroundColorResourceIdOverride;
    private final LetterboxBackgroundMode letterboxBackgroundType;
    private LetterboxBackgroundMode letterboxBackgroundTypeOverride = LetterboxBackgroundMode.OVERRIDE_UNSET;
    private int letterboxBackgroundWallpaperBlurRadiusPx;
    private float letterboxBackgroundWallpaperDarkScrimAlpha;

    public LetterboxConfiguration(Context context) throws Resources.NotFoundException {
        this.context = context;
        int integer = context.getResources().getInteger(R.integer.config_navBarOpacityMode);
        this.letterboxActivityDefaultCornersRadius = integer;
        this.letterboxActivityCornersRadius = integer;
        this.letterboxBackgroundType = LetterboxBackgroundMode.Companion.fromId(context.getResources().getInteger(R.integer.config_networkAvoidBadWifi));
        this.letterboxBackgroundWallpaperBlurRadiusPx = context.getResources().getDimensionPixelSize(R.dimen.date_picker_date_label_size);
        this.letterboxBackgroundWallpaperDarkScrimAlpha = context.getResources().getFloat(R.dimen.cross_profile_apps_thumbnail_size);
    }

    public final float[] getBackgroundColorRgbArray() {
        return getLetterboxBackgroundColor().getComponents();
    }

    public final int getLetterboxActivityCornersRadius() {
        return Math.max(this.letterboxActivityCornersRadius, 0);
    }

    public final Color getLetterboxBackgroundColor() {
        Color color = this.letterboxBackgroundColorOverride;
        if (color != null) {
            color.getClass();
            return color;
        }
        Integer numValueOf = this.letterboxBackgroundColorResourceIdOverride;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(R.color.datepicker_default_view_animator_color_material_light);
        }
        Resources resources = this.context.getResources();
        numValueOf.getClass();
        return Color.valueOf(resources.getColor(numValueOf.intValue(), null));
    }

    public final int getLetterboxBackgroundType() {
        LetterboxBackgroundMode letterboxBackgroundMode = this.letterboxBackgroundTypeOverride;
        return letterboxBackgroundMode != LetterboxBackgroundMode.OVERRIDE_UNSET ? letterboxBackgroundMode.getId() : this.letterboxBackgroundType.getId();
    }

    public final int getLetterboxBackgroundWallpaperBlurRadiusPx() {
        return this.letterboxBackgroundWallpaperBlurRadiusPx;
    }

    public final float getLetterboxBackgroundWallpaperDarkScrimAlpha() {
        return this.letterboxBackgroundWallpaperDarkScrimAlpha;
    }

    public final boolean isLetterboxActivityCornersRounded() {
        return getLetterboxActivityCornersRadius() > 0;
    }

    public final void resetLetterboxActivityCornersRadius() {
        this.letterboxActivityCornersRadius = this.letterboxActivityDefaultCornersRadius;
    }

    public final void resetLetterboxBackgroundColor() {
        this.letterboxBackgroundColorOverride = null;
        this.letterboxBackgroundColorResourceIdOverride = null;
    }

    public final void resetLetterboxBackgroundType() {
        this.letterboxBackgroundTypeOverride = LetterboxBackgroundMode.OVERRIDE_UNSET;
    }

    public final void resetLetterboxBackgroundWallpaperBlurRadiusPx() {
        this.letterboxBackgroundWallpaperBlurRadiusPx = this.context.getResources().getDimensionPixelSize(R.dimen.date_picker_date_label_size);
    }

    public final void resetLetterboxBackgroundWallpaperDarkScrimAlpha() {
        this.letterboxBackgroundWallpaperDarkScrimAlpha = this.context.getResources().getFloat(R.dimen.cross_profile_apps_thumbnail_size);
    }

    public final void setLetterboxActivityCornersRadius(int i) {
        this.letterboxActivityCornersRadius = i;
    }

    public final void setLetterboxBackgroundColor(Color color) {
        this.letterboxBackgroundColorOverride = color;
    }

    public final void setLetterboxBackgroundColorResourceId(int i) {
        this.letterboxBackgroundColorResourceIdOverride = Integer.valueOf(i);
    }

    public final void setLetterboxBackgroundType(int i) {
        this.letterboxBackgroundTypeOverride = LetterboxBackgroundMode.Companion.fromId(i);
    }

    public final void setLetterboxBackgroundWallpaperBlurRadiusPx(int i) {
        this.letterboxBackgroundWallpaperBlurRadiusPx = i;
    }

    public final void setLetterboxBackgroundWallpaperDarkScrimAlpha(float f) {
        this.letterboxBackgroundWallpaperDarkScrimAlpha = f;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LetterboxBackgroundMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LetterboxBackgroundMode[] $VALUES;
        public static final Companion Companion;
        private final String asString;
        private final int id;
        public static final LetterboxBackgroundMode OVERRIDE_UNSET = new LetterboxBackgroundMode("OVERRIDE_UNSET", 0, -1, "LETTERBOX_BACKGROUND_UNSET");
        public static final LetterboxBackgroundMode SOLID_COLOR = new LetterboxBackgroundMode("SOLID_COLOR", 1, 0, "LETTERBOX_BACKGROUND_SOLID_COLOR");
        public static final LetterboxBackgroundMode APP_COLOR_BACKGROUND = new LetterboxBackgroundMode("APP_COLOR_BACKGROUND", 2, 1, "LETTERBOX_BACKGROUND_APP_COLOR_BACKGROUND");
        public static final LetterboxBackgroundMode APP_COLOR_BACKGROUND_FLOATING = new LetterboxBackgroundMode("APP_COLOR_BACKGROUND_FLOATING", 3, 2, "LETTERBOX_BACKGROUND_APP_COLOR_BACKGROUND_FLOATING");
        public static final LetterboxBackgroundMode WALLPAPER = new LetterboxBackgroundMode("WALLPAPER", 4, 3, "LETTERBOX_BACKGROUND_WALLPAPER");

        private static final /* synthetic */ LetterboxBackgroundMode[] $values() {
            return new LetterboxBackgroundMode[]{OVERRIDE_UNSET, SOLID_COLOR, APP_COLOR_BACKGROUND, APP_COLOR_BACKGROUND_FLOATING, WALLPAPER};
        }

        static {
            LetterboxBackgroundMode[] letterboxBackgroundModeArr$values = $values();
            $VALUES = letterboxBackgroundModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(letterboxBackgroundModeArr$values);
            Companion = new Companion(null);
        }

        private LetterboxBackgroundMode(String str, int i, int i2, String str2) {
            this.id = i2;
            this.asString = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LetterboxBackgroundMode valueOf(String str) {
            return (LetterboxBackgroundMode) Enum.valueOf(LetterboxBackgroundMode.class, str);
        }

        public static LetterboxBackgroundMode[] values() {
            return (LetterboxBackgroundMode[]) $VALUES.clone();
        }

        public final String getAsString() {
            return this.asString;
        }

        public final int getId() {
            return this.id;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.asString;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LetterboxBackgroundMode fromId(int i) {
                Object next;
                Iterator<E> it = LetterboxBackgroundMode.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((LetterboxBackgroundMode) next).getId() == i) {
                        break;
                    }
                }
                LetterboxBackgroundMode letterboxBackgroundMode = (LetterboxBackgroundMode) next;
                return letterboxBackgroundMode == null ? LetterboxBackgroundMode.SOLID_COLOR : letterboxBackgroundMode;
            }

            public final boolean validForInput(int i) {
                return i >= LetterboxBackgroundMode.SOLID_COLOR.getId() && i <= LetterboxBackgroundMode.WALLPAPER.getId();
            }

            private Companion() {
            }
        }
    }
}
