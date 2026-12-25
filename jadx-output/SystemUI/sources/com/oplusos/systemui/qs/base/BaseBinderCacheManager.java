package com.oplusos.systemui.qs.base;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BaseBinderCacheManager {
    private final Context context;
    private final Lazy packageManager$delegate;

    public BaseBinderCacheManager(Context context) {
        this.context = context;
        BaseBinderCacheManager$$ExternalSyntheticLambda0 baseBinderCacheManager$$ExternalSyntheticLambda0 = new BaseBinderCacheManager$$ExternalSyntheticLambda0();
        baseBinderCacheManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.packageManager$delegate = LazyKt__LazyJVMKt.lazy(baseBinderCacheManager$$ExternalSyntheticLambda0);
    }

    public void createServiceInfoCache(ComponentName componentName, boolean z) {
    }

    public ApplicationInfo getApplicationInfoCache(String str, boolean z) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(getPackageManager().getApplicationInfo(str, 128));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (ApplicationInfo) objM10817constructorimpl;
    }

    public final Context getContext() {
        return this.context;
    }

    public final PackageManager getPackageManager() {
        return (PackageManager) this.packageManager$delegate.getValue();
    }

    public ServiceInfo getServiceInfoWithCache(ComponentName componentName, int i) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(getPackageManager().getServiceInfo(componentName, i));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (ServiceInfo) objM10817constructorimpl;
    }

    public void releaseServiceInfoInCache(ComponentName componentName) {
    }
}
