package com.android.settingslib.internal.resource;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.util.Pair;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class InternalResourceLoadImpl {
    public static final ConcurrentHashMap sResourceCacheMap = new ConcurrentHashMap();
    public static final HashMap sResFieldMap = new HashMap();

    public static int getIdentifier(Context context, String str, String str2) {
        return getInternalId(context.getResources(), str2, str);
    }

    public static Object getIdentifierByReflect(String str, String str2) throws IllegalAccessException, IllegalArgumentException {
        Pair pairCreate = Pair.create(str2, str);
        HashMap map = sResFieldMap;
        if (map.containsKey(pairCreate)) {
            return map.get(pairCreate);
        }
        Object obj = null;
        try {
            obj = Class.forName("com.android.internal.R$" + str2).getDeclaredField(str).get(null);
        } catch (ClassNotFoundException e) {
            Log.e("InternalResourceLoad", "getIdentifierByReflect: class not found: com.android.internal.R$" + str2);
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            Log.e("InternalResourceLoad", "getIdentifierByReflect: field get failed: com.android.internal, type: " + str2 + ", name: " + str);
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            Log.e("InternalResourceLoad", "getIdentifierByReflect: no such field: package: com.android.internal, type: " + str2 + ", name: " + str);
            e3.printStackTrace();
        }
        sResFieldMap.put(pairCreate, obj);
        return obj;
    }

    public static int getInternalId(Resources resources, String str, String str2) {
        Pair pairCreate = Pair.create(str, str2);
        ConcurrentHashMap concurrentHashMap = sResourceCacheMap;
        InternalResourceLoadImpl$$ExternalSyntheticLambda0 internalResourceLoadImpl$$ExternalSyntheticLambda0 = new InternalResourceLoadImpl$$ExternalSyntheticLambda0();
        internalResourceLoadImpl$$ExternalSyntheticLambda0.f$0 = resources;
        internalResourceLoadImpl$$ExternalSyntheticLambda0.f$1 = str;
        internalResourceLoadImpl$$ExternalSyntheticLambda0.f$2 = str2;
        VarHandle.storeStoreFence();
        return ((Integer) concurrentHashMap.computeIfAbsent(pairCreate, internalResourceLoadImpl$$ExternalSyntheticLambda0)).intValue();
    }
}
