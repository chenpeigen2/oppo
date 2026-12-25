package com.google.android.setupdesign.util;

import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ThemeResolver {
    public static ThemeResolver defaultResolver;
    public int defaultTheme;
    public String oldestSupportedTheme;
    public boolean useDayNight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int defaultTheme = R.style.SudThemeGlif_DayNight;
        public String oldestSupportedTheme = null;
        public boolean useDayNight = true;

        public final ThemeResolver build() {
            int i = this.defaultTheme;
            String str = this.oldestSupportedTheme;
            boolean z = this.useDayNight;
            ThemeResolver themeResolver = new ThemeResolver();
            themeResolver.defaultTheme = i;
            themeResolver.oldestSupportedTheme = str;
            themeResolver.useDayNight = z;
            VarHandle.storeStoreFence();
            return themeResolver;
        }

        public Builder setDefaultTheme(int i) {
            this.defaultTheme = i;
            return this;
        }

        public Builder setDefaultThemeSupplier(ThemeSupplier themeSupplier) {
            return this;
        }

        public Builder setOldestSupportedTheme(String str) {
            this.oldestSupportedTheme = str;
            return this;
        }

        public Builder setUseDayNight(boolean z) {
            this.useDayNight = z;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ThemeSupplier {
    }

    public static ThemeResolver getDefault() {
        if (defaultResolver == null) {
            defaultResolver = new Builder().setDefaultTheme(R.style.SudThemeGlif_DayNight).setUseDayNight(true).build();
        }
        return defaultResolver;
    }

    public static void setDefault(ThemeResolver themeResolver) {
        defaultResolver = themeResolver;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int resolve(java.lang.String r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.setupdesign.util.ThemeResolver.resolve(java.lang.String, boolean):int");
    }
}
