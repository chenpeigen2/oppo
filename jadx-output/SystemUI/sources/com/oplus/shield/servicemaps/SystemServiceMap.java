package com.oplus.shield.servicemaps;

import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemServiceMap implements ISystemServiceMap {
    public final String mServiceName;
    public final HashMap mTransactCodeMap = new HashMap();

    public SystemServiceMap(String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        this.mServiceName = str;
        try {
            Class<?> cls = Class.forName(str + "$Stub");
            for (Field field : cls.getDeclaredFields()) {
                if (field.getName().startsWith("TRANSACTION_")) {
                    field.setAccessible(true);
                    this.mTransactCodeMap.put(Integer.valueOf(field.getInt(cls)), field.getName().replaceFirst("TRANSACTION_", ""));
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    @Override // com.oplus.shield.servicemaps.ISystemServiceMap
    public String getServiceName() {
        return this.mServiceName;
    }
}
