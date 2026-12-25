package com.android.wm.shell.startingsurface;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DummyClassHelper {
    private static final Map<Class<?>, Object> PRIMITIVE_DEFAULT_VALUES;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        PRIMITIVE_DEFAULT_VALUES = concurrentHashMap;
        concurrentHashMap.put(Boolean.TYPE, Boolean.FALSE);
        concurrentHashMap.put(Integer.TYPE, 0);
        concurrentHashMap.put(Short.TYPE, (short) 0);
        concurrentHashMap.put(Long.TYPE, 0L);
        concurrentHashMap.put(Byte.TYPE, (byte) 0);
        concurrentHashMap.put(Character.TYPE, (char) 0);
        concurrentHashMap.put(Float.TYPE, Float.valueOf(0.0f));
        concurrentHashMap.put(Double.TYPE, Double.valueOf(0.0d));
    }

    public static <T> T createSafeCallProxy(T t, Class<T> cls) {
        if (t == null) {
            return null;
        }
        ClassLoader classLoader = t.getClass().getClassLoader();
        if (classLoader == null || !isCreateProxyNeeded(t, cls)) {
            return t;
        }
        Class[] clsArr = {cls};
        DummyClassHelper$$ExternalSyntheticLambda0 dummyClassHelper$$ExternalSyntheticLambda0 = new DummyClassHelper$$ExternalSyntheticLambda0();
        dummyClassHelper$$ExternalSyntheticLambda0.f$0 = t;
        dummyClassHelper$$ExternalSyntheticLambda0.f$1 = cls;
        VarHandle.storeStoreFence();
        return (T) Proxy.newProxyInstance(classLoader, clsArr, dummyClassHelper$$ExternalSyntheticLambda0);
    }

    private static <T> Object invokeDefaultMethod(Object obj, Method method, Object[] objArr, Class<T> cls) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (!method.isDefault()) {
            if (returnType.isPrimitive()) {
                return PRIMITIVE_DEFAULT_VALUES.get(returnType);
            }
            return null;
        }
        MethodHandle methodHandleBindTo = MethodHandles.lookup().findSpecial(cls, name, MethodType.methodType(method.getReturnType(), method.getParameterTypes()), cls).bindTo(obj);
        if (objArr == null) {
            objArr = new Object[0];
        }
        return methodHandleBindTo.invokeWithArguments(objArr);
    }

    private static <T> boolean isCreateProxyNeeded(T t, Class<T> cls) throws SecurityException {
        for (Method method : cls.getMethods()) {
            if (method.isAnnotationPresent(DummyClassSafeCall.class)) {
                return true;
            }
        }
        for (Method method2 : t.getClass().getMethods()) {
            if (method2.isAnnotationPresent(DummyClassSafeCall.class)) {
                return true;
            }
        }
        return false;
    }

    private static <T> boolean isSafeCallMethod(T t, Method method) {
        if (method.isAnnotationPresent(DummyClassSafeCall.class)) {
            return true;
        }
        try {
            return t.getClass().getMethod(method.getName(), method.getParameterTypes()).isAnnotationPresent(DummyClassSafeCall.class);
        } catch (NoSuchMethodException e) {
            OplusShellStartingWindowUtils.logD(e.getMessage(), e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$createSafeCallProxy$0(Object obj, Class cls, Object obj2, Method method, Object[] objArr) {
        return isSafeCallMethod(obj, method) ? safeInvoke(obj2, method, objArr, obj, cls) : method.invoke(obj, objArr);
    }

    private static <T> Object safeInvoke(Object obj, Method method, Object[] objArr, T t, Class<T> cls) {
        try {
            return method.invoke(t, objArr);
        } catch (Exception e) {
            if (e.getCause() != null) {
                OplusShellStartingWindowUtils.logD(e.getCause().getMessage(), e);
            } else {
                OplusShellStartingWindowUtils.logD(e.getMessage(), e);
            }
            return invokeDefaultMethod(obj, method, objArr, cls);
        }
    }
}
