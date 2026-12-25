package com.oplusos.systemui.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ReflectionUtils {
    public static Method getMethodWithParams(Class cls, Class... clsArr) {
        try {
            return cls.getDeclaredMethod("getDisplaysBrightnessByNit", clsArr);
        } catch (NoSuchMethodException e) {
            Log.e("ReflectionUtils", "getMethodWithParams NoSuchMethod getDisplaysBrightnessByNit failed", e);
            return null;
        }
    }

    public static Object getValue(Class cls, Object obj, String str) throws NoSuchFieldException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            try {
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (IllegalAccessException unused) {
                Log.e("ReflectionUtils", "getValue IllegalAccess " + cls + " field " + str);
                return null;
            }
        } catch (NoSuchFieldException unused2) {
            Log.e("ReflectionUtils", "getValue NoSuchField " + cls + " field " + str);
            return null;
        }
    }

    public static Object methodInvoke(Object obj, Class cls, String str, Class[] clsArr, Object... objArr) throws NoSuchMethodException, SecurityException {
        if (obj != null && !TextUtils.isEmpty(str)) {
            if (clsArr != null) {
                try {
                    if (clsArr.length > 0) {
                        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                        declaredMethod.setAccessible(true);
                        return declaredMethod.invoke(obj, objArr);
                    }
                } catch (Exception e) {
                    Log.e("ReflectionUtils", cls + " methodInvoke " + str + " failed", e);
                }
            }
            Class[] clsArr2 = new Class[0];
            Method declaredMethod2 = cls.getDeclaredMethod(str, null);
            declaredMethod2.setAccessible(true);
            return declaredMethod2.invoke(obj, null);
        }
        return null;
    }

    public static Object methodInvokeWithArgs(Object obj, Method method, Object... objArr) {
        try {
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            Log.e("ReflectionUtils", "methodInvokeWithArgs IllegalAccess " + method + " failed", e);
            return null;
        } catch (InvocationTargetException e2) {
            Log.e("ReflectionUtils", "methodInvokeWithArgs InvocationTarget " + method + " failed", e2);
            return null;
        }
    }

    public static void setValue(Class cls, Object obj, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            try {
                declaredField.setAccessible(true);
                declaredField.set(obj, obj2);
            } catch (IllegalAccessException unused) {
                Log.e("ReflectionUtils", "getValue IllegalAccess " + cls + " field " + str);
            }
        } catch (NoSuchFieldException unused2) {
            Log.e("ReflectionUtils", "getValue NoSuchField " + cls + " field " + str);
        }
    }

    public static Object staticMethodInvoke(String str, String str2, Class[] clsArr, Object... objArr) {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName(str);
            if (clsArr == null || clsArr.length <= 0) {
                Class[] clsArr2 = new Class[0];
                declaredMethod = cls.getDeclaredMethod(str2, null);
            } else {
                declaredMethod = cls.getDeclaredMethod(str2, clsArr);
            }
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            Log.e("ReflectionUtils", "staticMethodInvoke " + str2 + " failed", e);
            return null;
        }
    }

    public static Object methodInvoke(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (obj == null) {
            return null;
        }
        if (clsArr != null) {
            try {
                if (clsArr.length > 0) {
                    Method declaredMethod = obj.getClass().getDeclaredMethod(str, clsArr);
                    declaredMethod.setAccessible(true);
                    return declaredMethod.invoke(obj, objArr);
                }
            } catch (Exception e) {
                Log.e("ReflectionUtils", "methodInvoke " + str + " failed", e);
                return null;
            }
        }
        Class[] clsArr2 = new Class[0];
        Method declaredMethod2 = obj.getClass().getDeclaredMethod(str, null);
        declaredMethod2.setAccessible(true);
        return declaredMethod2.invoke(obj, null);
    }

    public static Object methodInvoke(Object obj, String str) {
        return methodInvoke(obj, str, null, new Object[0]);
    }
}
