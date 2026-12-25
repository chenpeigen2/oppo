package com.oplus.systemui.common.backuprestore;

import androidx.collection.ArraySet;
import com.android.systemui.settings.UserFileManagerImpl;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy.QuickLaunchBackupRestoreProxy;
import com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy;
import com.oplus.systemui.common.backuprestore.proxy.BackupRestoreProxyManager;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarBackupRestoreProxy;
import com.oplus.systemui.notification.envelope.proxy.EnvelopeBackupRestoreProxy;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackupRestoreProxyConfig {
    private final Set<AbsBackupRestoreProxy> backupRestoreProxys;
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final UserFileManagerImpl userFileManager;

    public BackupRestoreProxyConfig(Set<AbsBackupRestoreProxy> set, UserFileManagerImpl userFileManagerImpl) {
        this.backupRestoreProxys = set;
        this.userFileManager = userFileManagerImpl;
    }

    public final void init() {
        if (this.initialized.compareAndSet(false, true)) {
            BackupRestoreProxyManager companion = BackupRestoreProxyManager.Companion.getInstance();
            ArraySet arraySet = new ArraySet(0);
            arraySet.add(new QuickLaunchBackupRestoreProxy());
            arraySet.add(new EnvelopeBackupRestoreProxy());
            arraySet.add(new KeyguardSettingBackupRestoreProxy(this.userFileManager));
            arraySet.add(new NavBarBackupRestoreProxy());
            arraySet.addAll(this.backupRestoreProxys);
            companion.init(arraySet);
        }
    }
}
