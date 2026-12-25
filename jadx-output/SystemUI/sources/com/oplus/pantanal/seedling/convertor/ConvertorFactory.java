package com.oplus.pantanal.seedling.convertor;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConvertorFactory {
    public static final ConvertorFactory INSTANCE = new ConvertorFactory();
    private static final ConcurrentHashMap<Class<? extends IConvertor<?, ?>>, IConvertor<?, ?>> factoryCache = new ConcurrentHashMap<>();

    private ConvertorFactory() {
    }

    public final <T, R> IConvertor<T, R> get(Class<? extends IConvertor<T, R>> cls) throws IllegalAccessException, InstantiationException {
        ConcurrentHashMap<Class<? extends IConvertor<?, ?>>, IConvertor<?, ?>> concurrentHashMap = factoryCache;
        IConvertor<T, R> iConvertor = (IConvertor) concurrentHashMap.get(cls);
        if (iConvertor != null) {
            return iConvertor;
        }
        IConvertor<T, R> iConvertorNewInstance = cls.newInstance();
        iConvertorNewInstance.getClass();
        concurrentHashMap.put(cls, iConvertorNewInstance);
        return iConvertorNewInstance;
    }
}
