package com.oplus.shield.servicemaps;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServiceMap {
    public static final List mSystemMap = new CopyOnWriteArrayList();
    public static final Map mSpecialVerifyMap = new ConcurrentHashMap();
    public static final List mSkipService = new CopyOnWriteArrayList();
    public static final List initList = Arrays.asList("android.view.IWindowManager");

    public static String convertTransactCode(int i, String str) {
        Map map = mSpecialVerifyMap;
        if (map.containsKey(str)) {
            return (String) map.get(str);
        }
        Iterator it = ((CopyOnWriteArrayList) mSystemMap).iterator();
        while (it.hasNext()) {
            SystemServiceMap systemServiceMap = (SystemServiceMap) ((ISystemServiceMap) it.next());
            if (TextUtils.equals(systemServiceMap.getServiceName(), str)) {
                if (systemServiceMap.mTransactCodeMap.containsKey(Integer.valueOf(i))) {
                    return (String) systemServiceMap.mTransactCodeMap.get(Integer.valueOf(i));
                }
                return null;
            }
        }
        SystemServiceMap systemServiceMap2 = new SystemServiceMap(str);
        ((CopyOnWriteArrayList) mSystemMap).add(systemServiceMap2);
        if (systemServiceMap2.mTransactCodeMap.containsKey(Integer.valueOf(i))) {
            return (String) systemServiceMap2.mTransactCodeMap.get(Integer.valueOf(i));
        }
        return null;
    }

    public static void initServiceMap() {
        for (String str : initList) {
            ((CopyOnWriteArrayList) mSystemMap).add(new SystemServiceMap(str));
        }
        Map map = mSpecialVerifyMap;
        map.put("android.view.IWindowSession", "IWindowSession");
        map.put("android.view.IWindowManager", "IWindowSession");
        ((CopyOnWriteArrayList) mSkipService).add("android.view.IWindowSession");
        map.put("android.content.pm.IPackageInstaller", "PackageInstaller.Session");
        map.put("android.content.pm.IPackageInstallerSession", "PackageInstaller.Session");
    }
}
