package com.android.wm.shell.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ReflectionUtils {
    private static final String TAG = "ReflectionUtils";
    private static final ConcurrentHashMap<String, Field> sFieldCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Method> sMethodCache = new ConcurrentHashMap<>();

    private static String buildMethodKey(String str, String str2, Class<?>[] clsArr) {
        if (clsArr == null || clsArr.length <= 0) {
            return CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(str, "#", str2, "()");
        }
        return str + "#" + str2 + Arrays.toString(clsArr);
    }

    public static Object getValue(Class cls, Object obj, String str) {
        try {
            return resolveField(cls, str).get(obj);
        } catch (IllegalAccessException unused) {
            Log.e(TAG, "getValue IllegalAccess " + cls + " field " + str);
            return null;
        } catch (NoSuchFieldException unused2) {
            Log.e(TAG, "getValue NoSuchField " + cls + " field " + str);
            return null;
        }
    }

    public static <T> T methodInvoke(Object obj, Class<?> cls, String str, Class<?>[] clsArr, Object... objArr) {
        if (obj == null || cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) resolveMethod(cls, str, clsArr).invoke(obj, objArr);
        } catch (Exception e) {
            Log.e(TAG, cls + " methodInvoke " + str + " failed", e);
            return null;
        }
    }

    public static Object newInstance(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            return Class.forName(str).getConstructor(clsArr).newInstance(objArr);
        } catch (Exception e) {
            Log.e(TAG, "new instance " + str + " failed.", e);
            return null;
        }
    }

    private static Field resolveField(Class<?> cls, String str) throws NoSuchFieldException {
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

    private static Method resolveMethod(Class<?> cls, String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        String strBuildMethodKey = buildMethodKey(cls.getName(), str, clsArr);
        ConcurrentHashMap<String, Method> concurrentHashMap = sMethodCache;
        Method method = concurrentHashMap.get(strBuildMethodKey);
        if (method != null) {
            return method;
        }
        if (clsArr == null || clsArr.length <= 0) {
            Class[] clsArr2 = new Class[0];
            declaredMethod = cls.getDeclaredMethod(str, null);
        } else {
            declaredMethod = cls.getDeclaredMethod(str, clsArr);
        }
        declaredMethod.setAccessible(true);
        concurrentHashMap.put(strBuildMethodKey, declaredMethod);
        return declaredMethod;
    }

    public static void setValue(Class cls, Object obj, String str, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        try {
            resolveField(cls, str).set(obj, obj2);
        } catch (IllegalAccessException unused) {
            Log.e(TAG, "setValue IllegalAccess " + cls + " field " + str);
        } catch (NoSuchFieldException unused2) {
            Log.e(TAG, "setValue NoSuchField " + cls + " field " + str);
        }
    }

    public static <T> T staticMethodInvoke(String str, String str2, Class<?>[] clsArr, Object... objArr) {
        try {
            return (T) resolveMethod(Class.forName(str), str2, clsArr).invoke(null, objArr);
        } catch (Exception e) {
            Log.e(TAG, "staticMethodInvoke " + str2 + " failed", e);
            return null;
        }
    }

    public static <T> T methodInvoke(Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            return (T) resolveMethod(obj.getClass(), str, clsArr).invoke(obj, objArr);
        } catch (Exception e) {
            Log.e(TAG, "methodInvoke " + str + " failed", e);
            return null;
        }
    }

    public static <T> T methodInvoke(Object obj, Class<?> cls, String str) {
        return (T) methodInvoke(obj, cls, str, null, new Object[0]);
    }

    public static <T> T methodInvoke(Object obj, String str) {
        return (T) methodInvoke(obj, str, null, new Object[0]);
    }
}
