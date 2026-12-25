package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Color;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import com.android.wm.shell.dagger.WMSingleton;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DecorThemeUtil {
    private final Context context;
    private final ColorScheme darkColors;
    private final ColorScheme lightColors;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @WMSingleton
    public final class Factory {
        public final DecorThemeUtil create(Context context) {
            return new DecorThemeUtil(context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Deprecated
    public DecorThemeUtil(Context context) {
        this.context = context;
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
    }

    private final Theme getSystemTheme() {
        return (this.context.getResources().getConfiguration().uiMode & 48) == 32 ? Theme.DARK : Theme.LIGHT;
    }

    public final Theme getAppTheme(ActivityManager.TaskDescription taskDescription) {
        int backgroundColor = taskDescription.getBackgroundColor();
        return backgroundColor == 0 ? getSystemTheme() : ((double) Color.valueOf(backgroundColor).luminance()) < 0.5d ? Theme.DARK : Theme.LIGHT;
    }

    public final ColorScheme getColorScheme(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = WhenMappings.$EnumSwitchMapping$0[getAppTheme(runningTaskInfo).ordinal()];
        if (i == 1) {
            return this.lightColors;
        }
        if (i == 2) {
            return this.darkColors;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final ColorScheme getColorScheme(boolean z) {
        return z ? this.darkColors : this.lightColors;
    }

    public final Theme getAppTheme(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Theme appTheme;
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        return (taskDescription == null || (appTheme = getAppTheme(taskDescription)) == null) ? getSystemTheme() : appTheme;
    }
}
