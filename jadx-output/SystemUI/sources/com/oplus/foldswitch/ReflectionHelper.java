package com.oplus.foldswitch;

import android.os.IBinder;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ReflectionHelper {
    private static final String TAG = "FSS_ReflectionHelper";
    private static Object sOplusWindowManager;
    private static final ConcurrentHashMap<String, Method> sMethodCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Field> sFieldCache = new ConcurrentHashMap<>();
    private static final Class<?> OPLUS_WINDOW_MANAGER_CLAZZ = findClass("android.view.OplusWindowManager");

    public static SurfaceControl OplusWindowManager_getSurfaceControlByToken(IBinder iBinder, SurfaceControl surfaceControl) {
        if (iBinder != null && surfaceControl != null) {
            try {
                return (SurfaceControl) getCachedMethod(OPLUS_WINDOW_MANAGER_CLAZZ, "getSurfaceControlByToken", IBinder.class, SurfaceControl.class).invoke(getOplusWindowManager(), iBinder, surfaceControl);
            } catch (Exception e) {
                Log.d(TAG, "failed to register fold switch observer, error = " + e);
            }
        }
        return null;
    }

    private static Class<?> findClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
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
        Field fieldPutIfAbsent = concurrentHashMap.putIfAbsent(str2, declaredField);
        return fieldPutIfAbsent != null ? fieldPutIfAbsent : declaredField;
    }

    private static Method getCachedMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        String str2 = cls.getName() + "#" + str + Arrays.toString(clsArr);
        ConcurrentHashMap<String, Method> concurrentHashMap = sMethodCache;
        Method method = concurrentHashMap.get(str2);
        if (method != null) {
            return method;
        }
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        Method methodPutIfAbsent = concurrentHashMap.putIfAbsent(str2, declaredMethod);
        return methodPutIfAbsent != null ? methodPutIfAbsent : declaredMethod;
    }

    private static Object getOplusWindowManager() {
        if (sOplusWindowManager == null) {
            try {
                sOplusWindowManager = getCachedMethod(OPLUS_WINDOW_MANAGER_CLAZZ, "getInstance", new Class[0]).invoke(null, null);
            } catch (Exception e) {
                Log.d(TAG, "getOplusWindowManager error: " + e.getMessage());
            }
        }
        return sOplusWindowManager;
    }

    public static int oplusTransitionExtendedInfoGetFoldChangeType(TransitionInfo transitionInfo) throws IllegalAccessException, IllegalArgumentException {
        Object objInvoke;
        if (transitionInfo != null) {
            try {
                Object obj = getCachedField(transitionInfo.getClass(), "mExt").get(transitionInfo);
                if (obj != null && (objInvoke = getCachedMethod(obj.getClass(), "getExtendedInfo", new Class[0]).invoke(obj, null)) != null) {
                    return ((Integer) getCachedMethod(objInvoke.getClass(), "getFoldChangeType", new Class[0]).invoke(objInvoke, null)).intValue();
                }
            } catch (Exception e) {
                Log.d(TAG, "OplusTransitionExtendedInfo_getFoldChangeType: error = " + e);
                return -1;
            }
        }
        return -1;
    }

    public static void registerOplusFoldSwitchStateObserver(OplusFoldSwitchStateObserver oplusFoldSwitchStateObserver) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = OPLUS_WINDOW_MANAGER_CLAZZ;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "registerFoldSwitchStateObserver", OplusFoldSwitchStateObserver.class).invoke(getOplusWindowManager(), oplusFoldSwitchStateObserver);
        } catch (Exception e) {
            Log.d(TAG, "failed to register fold switch observer, error = " + e);
        }
    }

    public static void unregisterOplusFoldSwitchStateObserver(OplusFoldSwitchStateObserver oplusFoldSwitchStateObserver) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = OPLUS_WINDOW_MANAGER_CLAZZ;
        if (cls == null) {
            return;
        }
        try {
            getCachedMethod(cls, "unregisterFoldSwitchStateObserver", OplusFoldSwitchStateObserver.class).invoke(getOplusWindowManager(), oplusFoldSwitchStateObserver);
        } catch (Exception e) {
            Log.d(TAG, "failed to unregister fold switch observer, error = " + e);
        }
    }
}
