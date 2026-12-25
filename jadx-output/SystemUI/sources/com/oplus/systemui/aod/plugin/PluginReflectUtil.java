package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.text.TextUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PluginReflectUtil {
    public static Class getValueClass(Object obj) {
        return obj instanceof Integer ? Integer.TYPE : obj instanceof Long ? Long.TYPE : obj instanceof Float ? Float.TYPE : obj instanceof Boolean ? Boolean.TYPE : obj instanceof Double ? Double.TYPE : obj instanceof String[] ? String[].class : obj instanceof int[] ? int[].class : obj instanceof long[] ? long[].class : obj instanceof float[] ? float[].class : obj instanceof double[] ? double[].class : obj instanceof boolean[] ? boolean[].class : obj instanceof Context ? Context.class : String.class;
    }

    public static Object processFun(Object obj, String str, Object... objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Class<?> superclass = obj.getClass();
            if (objArr != null) {
                int length = objArr.length;
                Class<?>[] clsArr = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr[i] = getValueClass(objArr[i]);
                }
                Method declaredMethod = null;
                while (superclass != null) {
                    try {
                        declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                        if (declaredMethod == null) {
                            break;
                        }
                        declaredMethod.setAccessible(true);
                        break;
                    } catch (NoSuchMethodException e) {
                        superclass = superclass.getSuperclass();
                        LogUtil.w(LogUtil.TAG_AOD, "PluginReflectUtil", "processFun find method error : " + e.toString());
                    }
                }
                if (declaredMethod != null) {
                    objInvoke = declaredMethod.invoke(obj, objArr);
                }
            } else {
                Class[] clsArr2 = new Class[0];
                Method declaredMethod2 = superclass.getDeclaredMethod(str, null);
                if (declaredMethod2 != null) {
                    declaredMethod2.setAccessible(true);
                }
                objInvoke = declaredMethod2.invoke(obj, null);
            }
        } catch (Exception e2) {
            LogUtil.w(LogUtil.TAG_AOD, "PluginReflectUtil", "processFun error : " + e2.getMessage());
        }
        LogUtil.w(LogUtil.TAG_AOD, "PluginReflectUtil", "processFun method : " + obj.getClass().getSimpleName() + "." + str + ", result: " + objInvoke);
        return objInvoke;
    }

    public static Object processStaticFun(Class cls, String str, Object... objArr) throws NoSuchMethodException, SecurityException {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (objArr == null) {
                    Class[] clsArr = new Class[0];
                    Method declaredMethod = cls.getDeclaredMethod(str, null);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                    return declaredMethod.invoke(null, null);
                }
                int length = objArr.length;
                Class<?>[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = getValueClass(objArr[i]);
                }
                Method declaredMethod2 = cls.getDeclaredMethod(str, clsArr2);
                if (declaredMethod2 != null) {
                    declaredMethod2.setAccessible(true);
                }
                if (declaredMethod2 != null) {
                    return declaredMethod2.invoke(null, objArr);
                }
            } catch (Exception e) {
                LogUtil.w(LogUtil.TAG_AOD, "PluginReflectUtil", "processStaticFun : " + e.getMessage());
            }
        }
        return null;
    }
}
