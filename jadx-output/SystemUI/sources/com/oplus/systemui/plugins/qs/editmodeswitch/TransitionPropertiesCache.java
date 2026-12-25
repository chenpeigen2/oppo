package com.oplus.systemui.plugins.qs.editmodeswitch;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import androidx.core.util.SparseArrayKt;
import com.oplus.systemui.qs.base.springtransition.IIntTarget;
import com.oplus.systemui.qs.base.springtransition.TransitionProperty;
import com.oplus.systemui.qs.base.widget.recyclerview.ViewWithSizeChange;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TransitionPropertiesCache {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TransitionPropertiesMap";
    private SparseArray<TransitionProperty> propertyCache = new SparseArray<>();
    private final Map<Class<?>, Constructor<?>> constructorCache = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public final void destroy() {
        this.propertyCache.clear();
    }

    public final <T extends TransitionProperty> TransitionProperty fetchTransitionProperty(Object obj, Class<T> cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iHashCode = TransitionProperty.Companion.hashCode(cls, obj);
        TransitionProperty transitionProperty = this.propertyCache.get(iHashCode);
        if (transitionProperty != null) {
            return transitionProperty;
        }
        Constructor<T> constructor = (Constructor) this.constructorCache.get(cls);
        if (constructor == null) {
            constructor = cls.getConstructor(obj instanceof View ? View.class : obj instanceof Drawable ? Drawable.class : obj instanceof IIntTarget ? IIntTarget.class : obj instanceof ViewWithSizeChange ? ViewWithSizeChange.class : View.class);
            this.constructorCache.put(cls, constructor);
        }
        T tNewInstance = constructor.newInstance(obj);
        this.propertyCache.put(iHashCode, tNewInstance);
        return tNewInstance;
    }

    public final Iterator<TransitionProperty> getProperties() {
        return SparseArrayKt.valueIterator(this.propertyCache);
    }

    public final void refreshCacheWith(SparseArray<TransitionProperty> sparseArray) {
        this.propertyCache = sparseArray;
    }
}
