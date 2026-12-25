package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ReflectionInflater extends SimpleInflater {
    public static final Class[] CONSTRUCTOR_SIGNATURE = {Context.class, AttributeSet.class};
    public static final HashMap constructorMap = new HashMap();
    public Context context;
    public String defaultPackage;
    public Object[] tempConstructorArgs;

    public Context getContext() {
        return this.context;
    }

    public String getDefaultPackage() {
        return this.defaultPackage;
    }

    @Override // com.google.android.setupdesign.items.SimpleInflater
    public final Object onCreateItem(String str, AttributeSet attributeSet) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str2 = this.defaultPackage;
        Object[] objArr = this.tempConstructorArgs;
        String strConcat = (str2 == null || str.indexOf(46) != -1) ? str : str2.concat(str);
        HashMap map = constructorMap;
        Constructor<?> constructor = (Constructor) map.get(strConcat);
        if (constructor == null) {
            try {
                constructor = this.context.getClassLoader().loadClass(strConcat).getConstructor(CONSTRUCTOR_SIGNATURE);
                constructor.setAccessible(true);
                map.put(str, constructor);
            } catch (Exception e) {
                throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + strConcat, e);
            }
        }
        objArr[0] = this.context;
        objArr[1] = attributeSet;
        Object objNewInstance = constructor.newInstance(objArr);
        objArr[0] = null;
        objArr[1] = null;
        return objNewInstance;
    }

    public void setDefaultPackage(String str) {
        this.defaultPackage = str;
    }
}
