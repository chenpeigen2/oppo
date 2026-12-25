package com.coui.appcompat.slideview;

import android.util.Log;
import android.widget.AbsListView;
import com.coui.appcompat.version.COUICompatUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AbsListViewUtil {
    private static final String TAG = "AbsListViewNative";
    public static final int TOUCH_MODE_DONE_WAITING = 2;
    public static final int TOUCH_MODE_DOWN = 0;
    public static final int TOUCH_MODE_FLING = 4;
    public static final int TOUCH_MODE_OVERFLING = 6;
    public static final int TOUCH_MODE_OVERSCROLL = 5;
    public static final int TOUCH_MODE_REST = -1;
    public static final int TOUCH_MODE_SCROLL = 3;
    public static final int TOUCH_MODE_TAP = 1;
    private static final boolean USE_WRAPPER = true;
    private static final String VIEW_WRAPPER_PATH_NEW = "com.oplus.inner.widget.AbsListViewWrapper";
    private static String sAbsListViewWrapperName;

    private static boolean canReachFrameworkWrapper() throws ClassNotFoundException {
        try {
            Class.forName(VIEW_WRAPPER_PATH_NEW);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int getTouchMode(AbsListView absListView) throws NoSuchFieldException {
        String absListViewName = canReachFrameworkWrapper() ? VIEW_WRAPPER_PATH_NEW : COUICompatUtil.getInstance().getAbsListViewName();
        sAbsListViewWrapperName = absListViewName;
        try {
            if (USE_WRAPPER) {
                return ((Integer) Class.forName(absListViewName).getDeclaredMethod("getTouchMode", AbsListView.class).invoke(null, absListView)).intValue();
            }
            Field declaredField = AbsListView.class.getDeclaredField("mTouchMode");
            declaredField.setAccessible(true);
            return declaredField.getInt(absListView);
        } catch (Exception e) {
            Log.d(TAG, e.toString());
            return -1;
        }
    }

    public static void setTouchMode(AbsListView absListView, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException, InvocationTargetException {
        String absListViewName = canReachFrameworkWrapper() ? VIEW_WRAPPER_PATH_NEW : COUICompatUtil.getInstance().getAbsListViewName();
        sAbsListViewWrapperName = absListViewName;
        try {
            if (USE_WRAPPER) {
                Class.forName(absListViewName).getDeclaredMethod("setTouchMode", AbsListView.class, Integer.TYPE).invoke(null, absListView, Integer.valueOf(i));
                return;
            }
            Field declaredField = AbsListView.class.getDeclaredField("mTouchMode");
            declaredField.setAccessible(true);
            declaredField.setInt(absListView, i);
        } catch (Exception e) {
            Log.d(TAG, e.toString());
        }
    }
}
