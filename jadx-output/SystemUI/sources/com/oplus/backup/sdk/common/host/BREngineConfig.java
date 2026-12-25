package com.oplus.backup.sdk.common.host;

import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.BRLog;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BREngineConfig {
    public final Bundle mBundle;

    public BREngineConfig(Bundle bundle) {
        this.mBundle = bundle;
    }

    public int getBRType() {
        return this.mBundle.getInt("br_type");
    }

    public String getBackupRootPath() {
        return this.mBundle.getString("backup_root_path");
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String getCacheAppDataFolder() {
        return this.mBundle.getString("cache_app_data_folder");
    }

    public int getLogLevel() {
        return this.mBundle.getInt("log_level", 5);
    }

    public String getOldPhoneAndroidVersion() {
        return this.mBundle.getString("paired_phone_android_version");
    }

    public int getOldPhoneOSVersion() {
        return this.mBundle.getInt("paired_phone_os_version");
    }

    public String getRestoreRootPath() {
        return this.mBundle.getString("restore_root_path");
    }

    public String getSource() {
        return this.mBundle.getString(OplusKeyBoardUtils.SOURCE);
    }

    public boolean getSupportMigration() {
        return this.mBundle.getBoolean("support_dir_migration", false);
    }

    public void setBRType(int i) {
        this.mBundle.putInt("br_type", i);
    }

    public void setBackupRootPath(String str) {
        this.mBundle.putString("backup_root_path", str);
    }

    public void setLogLevel(int i) {
        this.mBundle.putInt("log_level", i);
    }

    public void setRestoreRootPath(String str) {
        this.mBundle.putString("restore_root_path", str);
    }

    public void setSource(String str) {
        this.mBundle.putString(OplusKeyBoardUtils.SOURCE, str);
    }

    public void setSupportMigration(boolean z) {
        this.mBundle.putBoolean("support_dir_migration", z);
    }

    public final String toString() {
        return "BREngineConfig:[" + getBRType() + ", " + BRLog.getModifiedPath(getBackupRootPath()) + ", " + BRLog.getModifiedPath(getRestoreRootPath()) + ", " + getSource() + ", " + getLogLevel() + ",OSVersion " + getOldPhoneOSVersion() + ", androidVersion " + getOldPhoneAndroidVersion() + "]";
    }
}
