package com.oplus.systemui.common.backuprestore.service;

import com.oplus.backup.sdk.component.BRPluginService;
import com.oplus.systemui.common.backuprestore.BackupRestoreProxyConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemUiBRPluginService extends BRPluginService {
    private final BackupRestoreProxyConfig backupRestoreProxyStartable;

    public SystemUiBRPluginService(BackupRestoreProxyConfig backupRestoreProxyConfig) {
        this.backupRestoreProxyStartable = backupRestoreProxyConfig;
    }

    @Override // com.oplus.backup.sdk.component.BRPluginService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.backupRestoreProxyStartable.init();
    }
}
