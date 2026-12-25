package com.oplus.systemui.qs.cache;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.util.LruCache;
import com.oplusos.systemui.qs.base.BaseBinderCacheManager;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BinderCacheManager extends BaseBinderCacheManager {
    public static final Companion Companion = new Companion();
    private final LruCache<String, ApplicationInfo> applicationInfoCache;
    private final LruCache<ComponentName, ServiceInfo> flag1ServiceInfoCache;
    private final LruCache<ComponentName, ServiceInfo> flag2ServiceInfoCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public BinderCacheManager(Context context) {
        super(context);
        this.applicationInfoCache = new LruCache<>(50);
        this.flag1ServiceInfoCache = new LruCache<>(50);
        this.flag2ServiceInfoCache = new LruCache<>(50);
    }

    public final void cacheServiceInfo(LruCache lruCache, ComponentName componentName, int i) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(getPackageManager().getServiceInfo(componentName, i));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        boolean z = objM10817constructorimpl instanceof Result.Failure;
        if (!z) {
            lruCache.put(componentName, (ServiceInfo) objM10817constructorimpl);
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            releaseServiceInfoInCache(componentName);
        }
        if (z) {
            objM10817constructorimpl = null;
        }
    }

    @Override // com.oplusos.systemui.qs.base.BaseBinderCacheManager
    public void createServiceInfoCache(ComponentName componentName, boolean z) {
        if (z || this.flag1ServiceInfoCache.get(componentName) == null) {
            cacheServiceInfo(this.flag1ServiceInfoCache, componentName, 786432);
        }
        if (z || this.flag2ServiceInfoCache.get(componentName) == null) {
            cacheServiceInfo(this.flag2ServiceInfoCache, componentName, 794752);
        }
    }

    @Override // com.oplusos.systemui.qs.base.BaseBinderCacheManager
    public ApplicationInfo getApplicationInfoCache(String str, boolean z) {
        Object objM10817constructorimpl;
        if (!z && this.applicationInfoCache.get(str) != null) {
            return this.applicationInfoCache.get(str);
        }
        LruCache<String, ApplicationInfo> lruCache = this.applicationInfoCache;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(getPackageManager().getApplicationInfo(str, 128));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        boolean z2 = objM10817constructorimpl instanceof Result.Failure;
        if (!z2) {
            lruCache.put(str, (ApplicationInfo) objM10817constructorimpl);
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            lruCache.remove(str);
        }
        if (z2) {
            objM10817constructorimpl = null;
        }
        return (ApplicationInfo) objM10817constructorimpl;
    }

    @Override // com.oplusos.systemui.qs.base.BaseBinderCacheManager
    public ServiceInfo getServiceInfoWithCache(ComponentName componentName, int i) {
        if (i == 786432) {
            return this.flag1ServiceInfoCache.get(componentName);
        }
        if (i != 794752) {
            return null;
        }
        return this.flag2ServiceInfoCache.get(componentName);
    }

    @Override // com.oplusos.systemui.qs.base.BaseBinderCacheManager
    public void releaseServiceInfoInCache(ComponentName componentName) {
        this.flag1ServiceInfoCache.remove(componentName);
        this.flag2ServiceInfoCache.remove(componentName);
    }
}
