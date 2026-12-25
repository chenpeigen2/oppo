package com.coui.appcompat.theme;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUICompatUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class COUIThemeOverlay {
    public static final int mCompatVersion;
    public static final boolean mThemeO;
    public static final String mThemeOverlayName;
    public static final boolean mThemeP;
    public static final boolean mThemeR;
    public SparseIntArray themeOverlays;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SingleTone {
        public static final COUIThemeOverlay INSTANCE;

        static {
            COUIThemeOverlay cOUIThemeOverlay = new COUIThemeOverlay();
            cOUIThemeOverlay.themeOverlays = new SparseIntArray();
            new HashMap();
            INSTANCE = cOUIThemeOverlay;
        }
    }

    static {
        String configurationName = "com.oplus.inner.content.res.ConfigurationWrapper";
        try {
            Class.forName("com.oplus.inner.content.res.ConfigurationWrapper");
        } catch (Exception unused) {
            configurationName = COUICompatUtil.getInstance().getConfigurationName();
        }
        mThemeOverlayName = configurationName;
        String str = Build.MANUFACTURER;
        mThemeO = str.equals(String.valueOf(new char[]{'O', 'P', 'P', 'O'})) || str.equals(String.valueOf(new char[]{'O', 'p', 'p', 'o'}));
        mThemeR = str.equals(String.valueOf(new char[]{'R', 'E', 'A', 'L', 'M', 'E'})) || str.equals(String.valueOf(new char[]{'R', 'e', 'a', 'l', 'm', 'e'})) || str.equals(String.valueOf(new char[]{'r', 'e', 'a', 'l', 'm', 'e'}));
        mThemeP = (str.equals(String.valueOf(new char[]{'O', 'n', 'e', 'P', 'l', 'u', 's'})) || str.equals(String.valueOf(new char[]{'O', 'N', 'E', 'P', 'L', 'U', 'S'})) || str.equals(String.valueOf(new char[]{'G', 'A', 'L', 'I', 'L', 'E', 'I'})) || str.equals(String.valueOf(new char[]{'g', 'a', 'l', 'i', 'l', 'e', 'i'})) || str.equals(String.valueOf(new char[]{'F', 'A', 'R', 'A', 'D', 'A', 'Y'})) || str.equals(String.valueOf(new char[]{'f', 'a', 'r', 'a', 'd', 'a', 'y'}))) && COUIVersionUtil.getOSVersionCode() > 0;
        mCompatVersion = getCompatVersion();
    }

    public static long getCOUITheme(Configuration configuration) throws ClassNotFoundException {
        try {
            Class.forName("android.content.res.OplusBaseConfiguration");
            OplusExtraConfiguration extraConfig = getExtraConfig(configuration);
            if (extraConfig != null) {
                return extraConfig.mMaterialColor;
            }
            try {
                Class<?> cls = Class.forName(mThemeOverlayName);
                Class[] clsArr = new Class[0];
                if (cls.getDeclaredConstructor(null).newInstance(null) != null) {
                    return ((Long) cls.getMethod("getMaterialColor", Configuration.class).invoke(null, configuration)).longValue();
                }
                return 0L;
            } catch (Exception e) {
                COUILog.e("COUIThemeOverlay", "getCOUITheme e: " + e);
                return 0L;
            }
        } catch (Exception unused) {
        }
    }

    private static int getCompatVersion() throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            String str = (String) method.invoke(null, "ro.oplus.theme.version");
            int i = TextUtils.isEmpty(str) ? 0 : Integer.parseInt(str.trim());
            if (i != 0) {
                return i;
            }
            String str2 = (String) method.invoke(null, COUICompatUtil.getInstance().getThemeVerisonName());
            return !TextUtils.isEmpty(str2) ? Integer.parseInt(str2.trim()) : i;
        } catch (Exception e) {
            COUILog.e("COUIThemeOverlay", "getCompatVersion e: " + e);
            return 0;
        }
    }

    public static OplusExtraConfiguration getExtraConfig(Configuration configuration) {
        if (configuration == null || !OplusBaseConfiguration.class.isInstance(configuration)) {
            configuration = null;
        }
        if (configuration == null) {
            return null;
        }
        return ((OplusBaseConfiguration) configuration).mOplusExtraConfiguration;
    }

    public static COUIThemeOverlay getInstance() {
        return SingleTone.INSTANCE;
    }

    public static int getResId(Context context, String str) {
        if (context.getResources() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty("array") || TextUtils.isEmpty(context.getPackageName())) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "array", context.getPackageName());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isRejectTheme(android.content.Context r13) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.theme.COUIThemeOverlay.isRejectTheme(android.content.Context):boolean");
    }

    public final void applyThemeOverlays(Context context) {
        synchronized (this.themeOverlays) {
            try {
                synchronized (this.themeOverlays) {
                    this.themeOverlays.clear();
                }
                resolveThemeStyle(context);
                for (int i = 0; i < this.themeOverlays.size(); i++) {
                    context.setTheme(this.themeOverlays.valueAt(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resolveThemeStyle(android.content.Context r15) throws android.content.res.Resources.NotFoundException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.theme.COUIThemeOverlay.resolveThemeStyle(android.content.Context):void");
    }
}
