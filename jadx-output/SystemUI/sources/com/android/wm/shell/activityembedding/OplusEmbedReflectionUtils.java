package com.android.wm.shell.activityembedding;

import android.app.WindowConfiguration;
import android.content.ComponentName;
import android.os.Bundle;
import android.window.TransitionInfo;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusEmbedReflectionUtils {
    private static final String KEY_TASK_PKG_NAME = "task_pkg_name";
    private static final String KEY_TASK_WINDOW_CONFIG = "task_win_config";
    private static final String KEY_TASK_WINDOW_MODE = "task_win_mode";
    private static final String KEY_TF_COMPONENT_NAME = "tf_component_name";
    private static final ConcurrentHashMap<String, Field> sFieldCache = new ConcurrentHashMap<>();

    public static Bundle TransitionInfo_Change_PriBundle(TransitionInfo.Change change) {
        if (change == null) {
            return null;
        }
        try {
            return (Bundle) getCachedField(change.getClass(), "mPriBundle").get(change);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field getCachedField(Class<?> cls, String str) throws NoSuchFieldException {
        String str2 = cls.getName() + "#" + str;
        ConcurrentHashMap<String, Field> concurrentHashMap = sFieldCache;
        Field field = concurrentHashMap.get(str2);
        if (field != null) {
            return field;
        }
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        concurrentHashMap.put(str2, declaredField);
        return declaredField;
    }

    public static String getPkgNameFromChange(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle = TransitionInfo_Change_PriBundle(change);
        if (bundleTransitionInfo_Change_PriBundle != null) {
            return bundleTransitionInfo_Change_PriBundle.getString(KEY_TASK_PKG_NAME);
        }
        return null;
    }

    public static ComponentName getTfComponentNameFromChange(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle = TransitionInfo_Change_PriBundle(change);
        if (bundleTransitionInfo_Change_PriBundle != null) {
            return (ComponentName) bundleTransitionInfo_Change_PriBundle.getParcelable(KEY_TF_COMPONENT_NAME, ComponentName.class);
        }
        return null;
    }

    public static WindowConfiguration getWinConfigFromChange(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle = TransitionInfo_Change_PriBundle(change);
        if (bundleTransitionInfo_Change_PriBundle != null) {
            return (WindowConfiguration) bundleTransitionInfo_Change_PriBundle.getParcelable(KEY_TASK_WINDOW_CONFIG, WindowConfiguration.class);
        }
        return null;
    }

    public static int getWindowModeFromChange(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle = TransitionInfo_Change_PriBundle(change);
        if (bundleTransitionInfo_Change_PriBundle != null) {
            return bundleTransitionInfo_Change_PriBundle.getInt(KEY_TASK_WINDOW_MODE);
        }
        return -1;
    }
}
