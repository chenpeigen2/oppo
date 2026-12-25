package com.heytap.accessory.utils;

import com.heytap.accessory.BaseJobAgent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ClassUtils {
    public static boolean isChildClass(Class cls) {
        Class superclass = cls.getSuperclass();
        if (superclass == null) {
            return false;
        }
        if (superclass.equals(BaseJobAgent.class)) {
            return true;
        }
        return isChildClass(superclass);
    }
}
