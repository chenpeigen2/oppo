package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.view.View;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AodDataMigration$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AodDataMigration f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ File f$3;
    public /* synthetic */ ExecutorService f$4;

    @Override // java.lang.Runnable
    public final void run() {
        AodDataMigration aodDataMigration = this.f$0;
        Context context = this.f$1;
        View view = this.f$2;
        File file = this.f$3;
        ExecutorService executorService = this.f$4;
        aodDataMigration.getClass();
        try {
            try {
                aodDataMigration.saveAodThemeFile(context, view);
                AbsSettingsValueProxy.setSecureIntValue(context, "Setting_AodIsCreateGlobalThemeFile", 1);
                AodDataMigration.setLastThemeModify(file.lastModified());
                executorService.shutdownNow();
                aodDataMigration.bindAodService(1, context);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "setThemePreview shutdownNow ");
                }
            } catch (Exception e) {
                LogUtil.w(LogUtil.TAG_AOD, "AodDataMigration", "setThemePreview e: " + e);
                AodDataMigration.setLastThemeModify(file.lastModified());
                executorService.shutdownNow();
                aodDataMigration.bindAodService(1, context);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "setThemePreview shutdownNow ");
                }
            }
        } catch (Throwable th) {
            AodDataMigration.setLastThemeModify(file.lastModified());
            executorService.shutdownNow();
            aodDataMigration.bindAodService(1, context);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "setThemePreview shutdownNow ");
            }
            throw th;
        }
    }
}
