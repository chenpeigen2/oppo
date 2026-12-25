package com.oplus.splitscreen;

import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.RemoteAnimationDefinition;
import android.view.SurfaceControl;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ReflectionHelper {
    public static final Class sFlexibleWindowClazz;
    public static Object sFlexibleWindowManager;
    public static final Class sOSSMIClazz;
    public static Object sOplusSplitScreenManagerInternal;
    public static Class sOplusZoomWindowManager;
    public static final ConcurrentHashMap sMethodCache = new ConcurrentHashMap();
    public static final ConcurrentHashMap sFieldCache = new ConcurrentHashMap();

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("com.oplus.flexiblewindow.FlexibleWindowManager");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            cls = null;
        }
        sFlexibleWindowClazz = cls;
        try {
            cls2 = Class.forName("com.oplus.splitscreen.OplusSplitScreenManagerInternal");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        }
        sOSSMIClazz = cls2;
    }

    public static Rect FlexibleWindowManager_adjustEndAbsForFlexibleMinimize() {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return null;
        }
        try {
            return (Rect) getCachedMethod(cls, "adjustEndAbsForFlexibleMinimize", new Class[0]).invoke(getFlexibleWindowManager(), null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void FlexibleWindowManager_exitFlexibleEmbeddedTask(int i) {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "exitFlexibleEmbeddedTask", Integer.TYPE).invoke(getFlexibleWindowManager(), Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    public static List FlexibleWindowManager_getEmbeddedChildren(int i) {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return null;
        }
        try {
            return (List) getCachedMethod(cls, "getEmbeddedChildren", Integer.TYPE).invoke(getFlexibleWindowManager(), Integer.valueOf(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int FlexibleWindowManager_getFlexibleMinimizedTaskId() {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return -1;
        }
        try {
            return ((Integer) getCachedMethod(cls, "getFlexibleMinimizedTaskId", new Class[0]).invoke(getFlexibleWindowManager(), null)).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean FlexibleWindowManager_isInFlexibleEmbedded(TaskInfo taskInfo) {
        Class cls = sFlexibleWindowClazz;
        if (cls != null) {
            try {
                return ((Boolean) getCachedMethod(cls, "isInFlexibleEmbedded", TaskInfo.class).invoke(getFlexibleWindowManager(), taskInfo)).booleanValue();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean FlexibleWindowManager_isInPocketStudio() {
        Class cls = sFlexibleWindowClazz;
        if (cls != null) {
            try {
                return ((Boolean) getCachedMethod(cls, "isInPocketStudio", Integer.TYPE).invoke(getFlexibleWindowManager(), 0)).booleanValue();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean FlexibleWindowManager_isSupportPocketStudio(Context context) {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return false;
        }
        try {
            return ((Boolean) getCachedMethod(cls, "isSupportPocketStudio", Context.class).invoke(getFlexibleWindowManager(), context)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void FlexibleWindowManager_notifyFlexibleTaskEvent(int i, int i2) {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return;
        }
        try {
            Class cls2 = Integer.TYPE;
            getCachedMethod(cls, "notifyFlexibleTaskEvent", cls2, cls2, Bundle.class).invoke(getFlexibleWindowManager(), Integer.valueOf(i), Integer.valueOf(i2), null);
        } catch (Throwable unused) {
        }
    }

    public static int OplusSplitScreenManager_getLastLayerForTask() {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return -1;
        }
        try {
            return ((Integer) getCachedMethod(cls, "getLastLayerForTask", Integer.TYPE).invoke(getSplitScreenManagerInternal(), -1)).intValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static List OplusSplitScreenManager_getRecentUsedApp() {
        Class cls = sOSSMIClazz;
        if (cls != null) {
            try {
                return (List) getCachedMethod(cls, "getRecentUsedApp", Integer.TYPE, Long.TYPE, Boolean.TYPE, List.class).invoke(getSplitScreenManagerInternal(), 4, 172800000L, Boolean.TRUE, null);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static void OplusSplitScreenManager_hideTargetSplashScreen(int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "hideTargetSplashScreen", Integer.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OplusSplitScreenManager_maintainSplitToZoomTaskState(int i, boolean z) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "maintainSplitToZoomTaskState", Integer.TYPE, Boolean.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i), Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public static boolean OplusSplitScreenManager_moveChildrenTaskToBack(int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return false;
        }
        try {
            return ((Boolean) getCachedMethod(cls, "moveChildrenTaskToBack", Integer.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i))).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void OplusSplitScreenManager_notifyFoldUpdatingComplete() {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "notifyFoldUpdatingComplete", new Class[0]).invoke(getSplitScreenManagerInternal(), null);
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_notifySplitRootTaskId(int i, int i2, int i3) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            Class cls2 = Integer.TYPE;
            getCachedMethod(cls, "notifySplitRootTaskId", cls2, cls2, cls2).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_registerStackDivider(Context context, StackDividerService stackDividerService) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "registerStackDivider", Context.class, IOplusStackDividerConnection.class).invoke(getSplitScreenManagerInternal(), context, stackDividerService);
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_removeSelfSplitTaskIfNeed(int i, int i2) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            Class cls2 = Integer.TYPE;
            getCachedMethod(cls, "removeSelfSplitTaskIfNeed", cls2, cls2).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_requestToAppInnerSplit(int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            ((Boolean) getCachedMethod(cls, "requestToAppInnerSplit", Integer.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i))).getClass();
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_setOverrideRemoteAnimations(RemoteAnimationDefinition remoteAnimationDefinition) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "setOverrideRemoteAnimations", RemoteAnimationDefinition.class).invoke(getSplitScreenManagerInternal(), remoteAnimationDefinition);
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_setSplitControlBarRegion(Rect rect, boolean z) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "setSplitControlBarRegion", Rect.class, Boolean.TYPE).invoke(getSplitScreenManagerInternal(), rect, Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_setSplitRequestedOrientation(int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "setSplitRequestedOrientation", Integer.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_setSplitRootTaskAlwaysOnTop(boolean z) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "setSplitRootTaskAlwaysOnTop", Boolean.TYPE).invoke(getSplitScreenManagerInternal(), Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_setWallpaperVisible(boolean z) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "setWallpaperVisible", Boolean.TYPE).invoke(getSplitScreenManagerInternal(), Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_startZoomWindowFromSplit(Rect rect, float f, int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "startZoomWindowFromSplit", Integer.TYPE, Rect.class, Float.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i), rect, Float.valueOf(f));
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_transferTouchToStatusBar() {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "transferTouchToStatusBar", new Class[0]).invoke(getSplitScreenManagerInternal(), null);
        } catch (Throwable unused) {
        }
    }

    public static void OplusSplitScreenManager_updateEnterNormalType(int i) {
        Class cls = sOSSMIClazz;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "updateEnterNormalType", Integer.TYPE).invoke(getSplitScreenManagerInternal(), Integer.valueOf(i));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OplusZoomWindowManager_hideZoomWindow(int i) {
        OplusZoomWindowManager oplusZoomWindowManager = OplusZoomWindowManager.getInstance();
        if (sOplusZoomWindowManager == null) {
            sOplusZoomWindowManager = oplusZoomWindowManager.getClass();
        }
        try {
            getCachedMethod(sOplusZoomWindowManager, "hideZoomWindow", Integer.TYPE).invoke(oplusZoomWindowManager, Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    public static void composeFlexibleMatrix(Context context, Rect rect, float f, float f2, float f3, float[] fArr) {
        Class cls = sFlexibleWindowClazz;
        if (cls == null) {
            return;
        }
        try {
            Class cls2 = Float.TYPE;
            getCachedMethod(cls, "composeFlexibleMatrix", Context.class, Rect.class, cls2, cls2, cls2, float[].class).invoke(getFlexibleWindowManager(), context, rect, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), fArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Field getCachedField(Class cls) throws NoSuchFieldException {
        String strConcat = cls.getName().concat("#mExt");
        ConcurrentHashMap concurrentHashMap = sFieldCache;
        Field declaredField = (Field) concurrentHashMap.get(strConcat);
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField = cls.getDeclaredField("mExt");
            declaredField.setAccessible(true);
            concurrentHashMap.put(strConcat, declaredField);
            return declaredField;
        } catch (Exception unused) {
            return declaredField;
        }
    }

    public static Method getCachedMethod(Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        String str2 = cls.getName() + "#" + str + Arrays.toString(clsArr);
        ConcurrentHashMap concurrentHashMap = sMethodCache;
        Method declaredMethod = (Method) concurrentHashMap.get(str2);
        if (declaredMethod != null) {
            return declaredMethod;
        }
        try {
            declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str2, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            return declaredMethod;
        }
    }

    private static Object getFlexibleWindowManager() {
        if (sFlexibleWindowManager == null) {
            try {
                sFlexibleWindowManager = FlexibleWindowManager.getInstance();
            } catch (Throwable unused) {
            }
        }
        return sFlexibleWindowManager;
    }

    private static Object getSplitScreenManagerInternal() {
        if (sOplusSplitScreenManagerInternal == null) {
            try {
                sOplusSplitScreenManagerInternal = getCachedMethod(sOSSMIClazz, "getInstance", new Class[0]).invoke(null, null);
            } catch (Throwable unused) {
            }
        }
        return sOplusSplitScreenManagerInternal;
    }

    public static void setCornerRadiusExt(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f, float f2) {
        try {
            Class<?> cls = transaction.getClass();
            Class cls2 = Float.TYPE;
            getCachedMethod(cls, "setCornerRadiusExt", SurfaceControl.class, cls2, cls2).invoke(transaction, surfaceControl, Float.valueOf(f), Float.valueOf(f2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setTransformationMatrix4x4(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float[] fArr) {
        try {
            getCachedMethod(transaction.getClass(), "setTransformationMatrix4x4", SurfaceControl.class, float[].class).invoke(transaction, surfaceControl, fArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
