package com.android.settingslib.applications;

import android.app.usage.StorageStats;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.settingslib.applications.ApplicationsState;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ApplicationsState$BackgroundHandler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ApplicationsState.BackgroundHandler f$0;

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException, IOException {
        ApplicationsState.BackgroundHandler backgroundHandler = this.f$0;
        ApplicationsState applicationsState = ApplicationsState.this;
        try {
            try {
                StorageStats storageStatsQueryStatsForPackage = applicationsState.mStats.queryStatsForPackage(applicationsState.mCurComputingSizeUuid, applicationsState.mCurComputingSizePkg, UserHandle.of(applicationsState.mCurComputingSizeUserId));
                PackageStats packageStats = new PackageStats(applicationsState.mCurComputingSizePkg, applicationsState.mCurComputingSizeUserId);
                packageStats.codeSize = storageStatsQueryStatsForPackage.getAppBytes();
                packageStats.dataSize = storageStatsQueryStatsForPackage.getDataBytes();
                packageStats.cacheSize = storageStatsQueryStatsForPackage.getCacheBytes();
                backgroundHandler.mStatsObserver.onGetStatsCompleted(packageStats, true);
            } catch (PackageManager.NameNotFoundException | IOException e) {
                Log.w("ApplicationsState", "Failed to query stats: " + e);
                backgroundHandler.mStatsObserver.onGetStatsCompleted((PackageStats) null, false);
            }
        } catch (RemoteException unused) {
        }
    }
}
