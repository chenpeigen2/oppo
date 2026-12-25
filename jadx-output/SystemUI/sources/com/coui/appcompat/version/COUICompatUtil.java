package com.coui.appcompat.version;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUICompatUtil {
    public static volatile COUICompatUtil sINSTANCE;
    public static final char[] CHARS = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '.'};
    public static final int[] VIEW_NATIVE_INDEX = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 8, 13, 13, 4, 17, 52, 21, 8, 4, 22, 52, 47, 8, 4, 22, 48, 17, 0, 15, 15, 4, 17};
    public static final int[] BUILD_INDEX = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 14, 18, 52, 28, 14, 11, 14, 17, 27, 20, 8, 11, 3};
    public static final int[] OSVERSION_INDEX = {6, 4, 19, 28, 14, 11, 14, 17, 40, 44, 47, 30, 43, 44, 34, 40, 39};
    public static final int[] CONFIGURATION_INDEX = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 8, 13, 13, 4, 17, 52, 2, 14, 13, 19, 4, 13, 19, 52, 17, 4, 18, 52, 28, 14, 13, 5, 8, 6, 20, 17, 0, 19, 8, 14, 13, 48, 17, 0, 15, 15, 4, 17};
    public static final int[] BASE_VIEW_INDEX = {0, 13, 3, 17, 14, 8, 3, 52, 21, 8, 4, 22, 52, 40, 15, 15, 14, 27, 0, 18, 4, 47, 8, 4, 22};
    public static final int[] CLICK_TOP_INDEX = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 2, 11, 8, 2, 10, 19, 14, 15};
    public static final int[] LIST_VIEW_INDEX = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 8, 13, 13, 4, 17, 52, 22, 8, 3, 6, 4, 19, 52, 26, 1, 18, 37, 8, 18, 19, 47, 8, 4, 22, 48, 17, 0, 15, 15, 4, 17};
    public static final int[] THEME_VERSION_INDEX = {17, 14, 52, 14, 15, 15, 14, 52, 19, 7, 4, 12, 4, 52, 21, 4, 17, 18, 8, 14, 13};

    public static COUICompatUtil getInstance() {
        if (sINSTANCE == null) {
            synchronized (COUICompatUtil.class) {
                try {
                    if (sINSTANCE == null) {
                        sINSTANCE = new COUICompatUtil();
                    }
                } finally {
                }
            }
        }
        return sINSTANCE;
    }

    public String getAbsListViewName() {
        char[] cArr = new char[41];
        for (int i = 0; i < 41; i++) {
            cArr[i] = CHARS[LIST_VIEW_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getBaseViewName() {
        char[] cArr = new char[25];
        for (int i = 0; i < 25; i++) {
            cArr[i] = CHARS[BASE_VIEW_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getClickTopName() {
        char[] cArr = new char[18];
        for (int i = 0; i < 18; i++) {
            cArr[i] = CHARS[CLICK_TOP_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getConfigurationName() {
        char[] cArr = new char[48];
        for (int i = 0; i < 48; i++) {
            cArr[i] = CHARS[CONFIGURATION_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getOsBuildName() {
        char[] cArr = new char[23];
        for (int i = 0; i < 23; i++) {
            cArr[i] = CHARS[BUILD_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getOsVersionMethodName() {
        char[] cArr = new char[17];
        for (int i = 0; i < 17; i++) {
            cArr[i] = CHARS[OSVERSION_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getThemeVerisonName() {
        char[] cArr = new char[21];
        for (int i = 0; i < 21; i++) {
            cArr[i] = CHARS[THEME_VERSION_INDEX[i]];
        }
        return String.valueOf(cArr);
    }

    public String getViewNativeName() {
        char[] cArr = new char[32];
        for (int i = 0; i < 32; i++) {
            cArr[i] = CHARS[VIEW_NATIVE_INDEX[i]];
        }
        return String.valueOf(cArr);
    }
}
