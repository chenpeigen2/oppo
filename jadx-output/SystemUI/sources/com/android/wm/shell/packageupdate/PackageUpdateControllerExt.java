package com.android.wm.shell.packageupdate;

import android.content.Intent;
import android.util.Slog;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PackageUpdateControllerExt {
    private static final String TAG = "PackageUpdateController";

    private PackageUpdateControllerExt() {
    }

    public static void tryAddOplusMultiAppSkipChooserFlag(Intent intent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            int i = Class.forName("android.content.IIntentExt").getField("OPLUS_FLAG_MULTI_APP_SKIP_CHOOSER").getInt(null);
            try {
                Class[] clsArr = new Class[0];
                Object objInvoke = Intent.class.getMethod("getIntentExt", null).invoke(intent, null);
                if (objInvoke == null) {
                    Slog.w(TAG, "tryAddOplusMultiAppSkipChooserFlag: getIntentExt returned null.");
                } else {
                    objInvoke.getClass().getMethod("addOplusFlags", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
                }
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                Throwable cause2 = e;
                if (cause != null) {
                    cause2 = e.getCause();
                }
                Slog.w(TAG, "tryAddOplusMultiAppSkipChooserFlag: invoke failed.", cause2);
            } catch (ReflectiveOperationException e2) {
                Slog.w(TAG, "tryAddOplusMultiAppSkipChooserFlag: reflection failed.", e2);
            } catch (Exception e3) {
                Slog.w(TAG, "tryAddOplusMultiAppSkipChooserFlag: unexpected error.", e3);
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
    }
}
