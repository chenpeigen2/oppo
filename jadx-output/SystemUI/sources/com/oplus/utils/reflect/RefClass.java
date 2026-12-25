package com.oplus.utils.reflect;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RefClass {
    public static final HashMap REF_TYPES = new HashMap();

    static {
        Class[] clsArr = {RefObject.class, RefMethod.class, RefInt.class, RefLong.class, RefFloat.class, RefDouble.class, RefBoolean.class, RefByte.class, RefChar.class, RefShort.class, RefConstructor.class};
        for (int i = 0; i < 11; i++) {
            try {
                Class cls = clsArr[i];
                REF_TYPES.put(cls, cls.getConstructor(Class.class, Field.class));
            } catch (Exception e) {
                Log.e("RefClass", e.getMessage(), e);
                return;
            }
        }
    }

    public static void load(Class cls, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Class<?> cls2;
        try {
            cls2 = Class.forName(str, false, cls.getClassLoader());
        } catch (ClassNotFoundException e) {
            Log.e("RefClass", "Cannot find class : " + e.getMessage());
            cls2 = null;
        }
        for (Field field : cls.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
                try {
                    field.setAccessible(true);
                    if (field.get(null) != null) {
                        throw new UnsupportedOperationException("Already loaded : " + field.getName());
                    }
                    Constructor constructor = (Constructor) REF_TYPES.get(field.getType());
                    if (constructor != null) {
                        if (cls2 != null) {
                            newInstance(cls2, field, constructor);
                        }
                        if (cls2 != null) {
                            newInstance(null, field, constructor);
                        }
                        newInstance(null, field, constructor);
                        field.set(null, null);
                        if (field.getName().equals(null)) {
                            field.getType().equals(RefConstructor.class);
                        }
                    }
                } catch (IllegalAccessException e2) {
                    Log.e("RefClass", cls.getName().concat(".load"), e2);
                }
            }
        }
    }

    public static void newInstance(Class cls, Field field, Constructor constructor) {
        try {
            if (constructor.newInstance(cls, field) == null) {
            } else {
                throw new ClassCastException();
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            if (cls != null) {
                Log.e("RefClass", "targetClass load : ".concat(cls.getName()), e);
            } else {
                Log.e("RefClass", "targetClass load : null");
            }
        }
    }
}
