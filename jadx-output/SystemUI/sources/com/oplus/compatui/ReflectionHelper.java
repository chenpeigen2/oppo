package com.oplus.compatui;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.Bundle;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import java.lang.reflect.Field;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ReflectionHelper {
    private static final String KEY_EXTERNAL_DISPLAY_CONNECT = "key_external_display_connect";
    private static volatile Field sOplusExtraBundleField;
    private static final Class<?> sRunningTaskInfo = findClass("android.app.ActivityManager$RunningTaskInfo");

    public static boolean RunningTaskInfo_inOplusCompatMode(ActivityManager.RunningTaskInfo runningTaskInfo) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Class<?> cls = sRunningTaskInfo;
        if (cls == null) {
            return false;
        }
        try {
            Field field = cls.getField("appCompatTaskInfo");
            field.setAccessible(true);
            Object obj = field.get(runningTaskInfo);
            return ((Boolean) obj.getClass().getField("topActivityInOplusCompatMode").get(obj)).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Rect RunningTaskInfo_topActivityLetterboxInsets(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Class<?> cls = sRunningTaskInfo;
        if (cls == null) {
            return null;
        }
        try {
            Field field = cls.getField("topActivityLetterboxInsets");
            field.setAccessible(true);
            return (Rect) field.get(runningTaskInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Class<?> findClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isExternalDisplayConnect(TaskInfo taskInfo) throws NoSuchFieldException {
        if (taskInfo == null) {
            return false;
        }
        try {
            Field declaredField = sOplusExtraBundleField;
            if (declaredField == null) {
                declaredField = TaskInfo.class.getDeclaredField("mOplusExtraBundle");
                declaredField.setAccessible(true);
                sOplusExtraBundleField = declaredField;
            }
            Bundle bundle = (Bundle) declaredField.get(taskInfo);
            if (bundle == null) {
                return false;
            }
            return bundle.getBoolean(KEY_EXTERNAL_DISPLAY_CONNECT, false);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("isExternalDisplayConnect oplusExtraBundle: "), "ReflectionHelper");
            return false;
        }
    }
}
