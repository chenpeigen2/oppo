package androidx.lifecycle;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.lifecycle.ClassesInfoCache;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Lifecycling {
    public static final Lifecycling INSTANCE = new Lifecycling();
    private static final Map<Class<?>, Integer> callbackCache = new HashMap();
    private static final Map<Class<?>, List<Constructor<? extends GeneratedAdapter>>> classToAdapters = new HashMap();

    public static void createGeneratedAdapter(Constructor constructor, Object obj) {
        try {
            constructor.newInstance(obj).getClass();
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static final String getAdapterName(String str) {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), StringsKt__StringsJVMKt.replace(str, ".", "_", false), "_LifecycleAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getObserverConstructorType(java.lang.Class r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.Lifecycling.getObserverConstructorType(java.lang.Class):int");
    }

    public static final LifecycleEventObserver lifecycleEventObserver(Object obj) throws SecurityException {
        boolean z = obj instanceof LifecycleEventObserver;
        boolean z2 = obj instanceof DefaultLifecycleObserver;
        if (z && z2) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) obj, (LifecycleEventObserver) obj);
        }
        if (z2) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) obj, null);
        }
        if (z) {
            return (LifecycleEventObserver) obj;
        }
        Class<?> cls = obj.getClass();
        Lifecycling lifecycling = INSTANCE;
        lifecycling.getClass();
        if (getObserverConstructorType(cls) != 2) {
            ReflectiveGenericLifecycleObserver reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver();
            reflectiveGenericLifecycleObserver.mWrapped = obj;
            ClassesInfoCache classesInfoCache = ClassesInfoCache.sInstance;
            Class<?> cls2 = obj.getClass();
            ClassesInfoCache.CallbackInfo callbackInfoCreateInfo = (ClassesInfoCache.CallbackInfo) classesInfoCache.mCallbackMap.get(cls2);
            if (callbackInfoCreateInfo == null) {
                callbackInfoCreateInfo = classesInfoCache.createInfo(cls2, null);
            }
            reflectiveGenericLifecycleObserver.mInfo = callbackInfoCreateInfo;
            VarHandle.storeStoreFence();
            return reflectiveGenericLifecycleObserver;
        }
        List<Constructor<? extends GeneratedAdapter>> list = classToAdapters.get(cls);
        list.getClass();
        List<Constructor<? extends GeneratedAdapter>> list2 = list;
        if (list2.size() == 1) {
            createGeneratedAdapter(list2.get(0), obj);
            throw null;
        }
        int size = list2.size();
        GeneratedAdapter[] generatedAdapterArr = new GeneratedAdapter[size];
        if (size <= 0) {
            return new CompositeGeneratedAdaptersObserver(generatedAdapterArr);
        }
        Constructor<? extends GeneratedAdapter> constructor = list2.get(0);
        lifecycling.getClass();
        createGeneratedAdapter(constructor, obj);
        throw null;
    }
}
