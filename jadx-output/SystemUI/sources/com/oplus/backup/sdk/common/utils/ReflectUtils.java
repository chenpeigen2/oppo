package com.oplus.backup.sdk.common.utils;

import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ReflectUtils {
    public static Object invoke(Object obj, Class cls, String str, Class[] clsArr, Object[] objArr) {
        try {
            return cls.getMethod(str, clsArr).invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            BRLog.e("ReflectUtils", "invoke, e =" + e.getMessage());
            return null;
        } catch (IllegalArgumentException e2) {
            BRLog.e("ReflectUtils", "invoke, e =" + e2.getMessage());
            return null;
        } catch (NoSuchMethodException e3) {
            BRLog.e("ReflectUtils", "invoke, e =" + e3.getMessage());
            return null;
        } catch (InvocationTargetException e4) {
            BRLog.e("ReflectUtils", "invoke, e =" + e4.getMessage());
            return null;
        } catch (Exception e5) {
            BRLog.e("ReflectUtils", "invoke, e =" + e5.getMessage());
            return null;
        }
    }
}
