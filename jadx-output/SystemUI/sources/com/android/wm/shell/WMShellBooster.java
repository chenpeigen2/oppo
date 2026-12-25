package com.android.wm.shell;

import android.util.Slog;
import com.android.wm.shell.common.SchedUtil;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.uifirst.OplusUIFirstManager;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class WMShellBooster {
    private static final String TAG = "WMShellBooster";
    private static final Class<?> sOplusUIFirstManagerClazz = findClass("com.oplus.uifirst.OplusUIFirstManager");
    private static volatile Method sSetTaskAnimationMethod;

    private WMShellBooster() {
    }

    public static Class<?> findClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void setTaskAnimation(String str, int i, int i2, int i3, String str2, String str3) {
        Class<?> cls = sOplusUIFirstManagerClazz;
        if (cls == null) {
            return;
        }
        try {
            Method declaredMethod = sSetTaskAnimationMethod;
            if (declaredMethod == null) {
                Class<?> cls2 = Integer.TYPE;
                declaredMethod = cls.getDeclaredMethod("setTaskAnimation", String.class, cls2, cls2, cls2, String.class, String.class);
                declaredMethod.setAccessible(true);
                sSetTaskAnimationMethod = declaredMethod;
            }
            declaredMethod.invoke(OplusUIFirstManager.getInstance(), str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str2, str3);
        } catch (Throwable th) {
            Slog.e(TAG, "setTaskAnimation error", th);
        }
    }

    public static void setUx(boolean z, int i) {
        setTaskAnimation("com.android.systemui", 6, i, i, String.valueOf(z ? AFConstants.DEVICE_BOND_STATE_NONE : 0), "0");
        SchedUtil.optimizeThreadSched(z, i);
    }
}
