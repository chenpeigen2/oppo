package com.oplus.drs.statistics.comm.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.oplus.drs.common.store.KvStore;
import com.oplus.drs.common.store.KvStoreImpl;
import com.oplus.drs.statistics.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class UserTokenHelper {
    public static String sUserToken = "";
    public static KvStore sUserTokenCache;

    public static String getUserToken(Context context) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(sUserToken) && context != null) {
            if (sUserTokenCache == null) {
                ConcurrentHashMap concurrentHashMap = KvStore.STORES;
                KvStore kvStore = (KvStore) concurrentHashMap.get("drs_sdk_storage");
                if (kvStore == null) {
                    synchronized (concurrentHashMap) {
                        try {
                            kvStore = (KvStore) concurrentHashMap.get("drs_sdk_storage");
                            if (kvStore == null) {
                                kvStore = new KvStore();
                                KvStoreImpl kvStoreImpl = new KvStoreImpl();
                                try {
                                    sharedPreferences = context.getApplicationContext().getSharedPreferences("drs_sdk_storage", 0);
                                } catch (Throwable unused) {
                                    sharedPreferences = null;
                                }
                                kvStoreImpl.sp = sharedPreferences;
                                VarHandle.storeStoreFence();
                                kvStore.impl = kvStoreImpl;
                                VarHandle.storeStoreFence();
                                KvStore.STORES.put("drs_sdk_storage", kvStore);
                            }
                        } finally {
                        }
                    }
                }
                sUserTokenCache = kvStore;
            }
            loadFromCacheIfPossible();
        }
        if (TextUtils.isEmpty(sUserToken) && sUserTokenCache != null) {
            loadFromCacheIfPossible();
        }
        String str = sUserToken;
        return str != null ? str : "";
    }

    public static void loadFromCacheIfPossible() {
        try {
            KvStore kvStore = sUserTokenCache;
            if (kvStore != null) {
                SharedPreferences sharedPreferences = kvStore.impl.sp;
                boolean zContains = false;
                if (sharedPreferences != null) {
                    try {
                        zContains = sharedPreferences.contains("USERTOKEN");
                    } catch (Throwable unused) {
                    }
                }
                if (zContains) {
                    String string = "";
                    SharedPreferences sharedPreferences2 = sUserTokenCache.impl.sp;
                    if (sharedPreferences2 != null) {
                        try {
                            string = sharedPreferences2.getString("USERTOKEN", "");
                        } catch (Throwable unused2) {
                        }
                    }
                    sUserToken = string;
                }
            }
        } catch (Exception e) {
            LogUtil.e("DRS_SDK_COMMON_UserTokenHelper", "loadFromCacheIfPossible error: " + e.getMessage());
        }
    }

    public static void setUserToken(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sUserToken = str;
        KvStore kvStore = sUserTokenCache;
        if (kvStore != null) {
            try {
                SharedPreferences sharedPreferences = kvStore.impl.sp;
                if (sharedPreferences == null) {
                    return;
                }
                try {
                    sharedPreferences.edit().putString("USERTOKEN", str).apply();
                } catch (Throwable unused) {
                }
            } catch (Exception e) {
                LogUtil.e("DRS_SDK_COMMON_UserTokenHelper", "setUserToken error: " + e.getMessage());
            }
        }
    }
}
