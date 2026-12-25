package com.oplus.backup.sdk.component.plugin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.text.TextUtils;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.common.utils.BRLog;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.LockManager;
import java.io.File;
import java.io.FileDescriptor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AbstractPlugin {
    private static final String DATA_PATH = "/data/data/";
    private static final String TAG = "AbstractPlugin";
    private BREngineConfig mBREngineConfig;
    private BRPluginHandler mBRPluginHandler;
    private String mCacheAppDataFolder;
    private Context mContext;
    private LockManager mLockManager;

    public int backupAppData(String str, String str2) {
        Intent intent = new Intent("backup_app_data");
        intent.putExtra("backup_src_folder", str);
        intent.putExtra("backup_dst_folder", str2);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("backup_app_data", str, str2);
        getPluginHandler().sendMsg(intent, true);
        return ((Integer) this.mLockManager.waitResult(booleanLockApplyLock)).intValue();
    }

    public BREngineConfig getBREngineConfig() {
        return this.mBREngineConfig;
    }

    public final String getCacheAppDataFolder(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mCacheAppDataFolder);
        return FontRequest$$ExternalSyntheticOutline0.m(sb, File.separator, str, DATA_PATH, str);
    }

    public Context getContext() {
        return this.mContext;
    }

    public FileDescriptor getFileDescriptor(String str, int i) {
        Intent intent = new Intent("get_file_descriptor");
        intent.putExtra("file_path", str);
        intent.putExtra("file_flag", i);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("get_file_descriptor", str);
        getPluginHandler().sendMsg(intent, true);
        FileDescriptor fileDescriptor = (FileDescriptor) this.mLockManager.waitResult(booleanLockApplyLock);
        try {
            return Os.dup(fileDescriptor);
        } catch (Exception e) {
            BRLog.e(TAG, "getFileDescriptor, e =" + e.getMessage());
            return fileDescriptor;
        } catch (NoClassDefFoundError unused) {
            BRLog.e(TAG, "getFileDescriptor, can't find the Class");
            return fileDescriptor;
        }
    }

    public BRPluginHandler getPluginHandler() {
        return this.mBRPluginHandler;
    }

    public int installPackage(String str, int i, String str2) {
        BRLog.d(TAG, "installPackage, " + BRLog.getModifiedPath(str) + ", " + BRLog.getModifiedPkg(str2) + ", flag:" + i);
        Intent intent = new Intent("install_app");
        intent.putExtra("install_app_file", str);
        intent.putExtra("install_app_flag", i);
        intent.putExtra("install_app_package_name", str2);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("install_app", str, str2);
        getPluginHandler().sendMsg(intent, true);
        BRLog.d(TAG, "installPackage waitResult " + BRLog.getModifiedPkg(str2) + ", " + BRLog.getModifiedPath(str));
        return ((Integer) this.mLockManager.waitResult(booleanLockApplyLock)).intValue();
    }

    public Bundle invokeOtherPluginMethod(String str, String str2, Bundle bundle) {
        BRLog.d(TAG, "invokePluginMethod, " + str + ", " + str2);
        Intent intent = new Intent("invoke_plugin_method");
        intent.putExtra("invoke_plugin_method", str2);
        intent.putExtra("invoke_plugin_method_plugin_id", str);
        intent.putExtra("invoke_plugin_method_name", str2);
        intent.putExtra("invoke_plugin_method_args", bundle);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("invoke_plugin_method", str, str2);
        getPluginHandler().sendMsg(intent, true);
        BRLog.d(TAG, "invokePluginMethod waitResult " + str + ", " + str2);
        return (Bundle) this.mLockManager.waitResult(booleanLockApplyLock);
    }

    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        this.mContext = context;
        this.mBRPluginHandler = bRPluginHandler;
        this.mLockManager = LockManager.getInstance();
        this.mCacheAppDataFolder = bREngineConfig.getCacheAppDataFolder();
        this.mBREngineConfig = bREngineConfig;
    }

    public void onReveiveMsg(Intent intent, boolean z) {
        if (intent == null) {
            BRLog.e(TAG, "onReceiveMsg intent == null");
            return;
        }
        String action = intent.getAction();
        LockManager.BooleanLock lock = null;
        if ("get_file_descriptor".equals(action)) {
            String stringExtra = intent.getStringExtra("file_path");
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) intent.getParcelableExtra("file_descriptor");
            LockManager.BooleanLock lock2 = this.mLockManager.getLock("get_file_descriptor", stringExtra);
            BRLog.d(TAG, "onReceiveMsg INTENT_GET_FD, path:" + BRLog.getModifiedPath(stringExtra) + ", getLock: " + lock2);
            if (lock2 == null) {
                BRLog.e(TAG, "getFileDescriptor failed: lock is null, it's a bug!");
            } else if (parcelFileDescriptor != null) {
                lock2.setResult(parcelFileDescriptor.getFileDescriptor());
            } else {
                lock2.setResult(null);
                BRLog.e(TAG, "getFileDescriptor failed:" + BRLog.getModifiedPath(stringExtra));
            }
            lock = lock2;
        } else if ("backup_app_data".equals(action)) {
            String stringExtra2 = intent.getStringExtra("backup_src_folder");
            lock = this.mLockManager.getLock("backup_app_data", stringExtra2, intent.getStringExtra("backup_dst_folder"));
            BRLog.d(TAG, "onReceiveMsg INTENT_BACKUP_APP_DATA, srcFolder:" + BRLog.getModifiedPath(stringExtra2) + ", getLock: " + lock);
            if (lock != null) {
                int intExtra = intent.getIntExtra("backup_restore_app_data_result", -1);
                BRLog.d(TAG, "onReceiveMsg INTENT_BACKUP_APP_DATA, result:" + intExtra);
                lock.setResult(Integer.valueOf(intExtra));
            } else {
                BRLog.e(TAG, "backup app data failed: lock is null, it's a bug!");
            }
        } else if ("restore_app_data".equals(action)) {
            String stringExtra3 = intent.getStringExtra("restore_src_folder");
            lock = this.mLockManager.getLock("restore_app_data", stringExtra3, intent.getStringExtra("restore_dst_folder"));
            BRLog.d(TAG, "onReceiveMsg INTENT_RESTORE_APP_DATA, srcFolder:" + BRLog.getModifiedPath(stringExtra3) + ", getLock: " + lock);
            if (lock != null) {
                int intExtra2 = intent.getIntExtra("backup_restore_app_data_result", -1);
                BRLog.d(TAG, "onReceiveMsg INTENT_BACKUP_APP_DATA, result:" + intExtra2);
                lock.setResult(Integer.valueOf(intExtra2));
            } else {
                BRLog.e(TAG, "restore app data failed: lock is null, it's a bug!");
            }
        } else if ("tar".equals(action)) {
            String stringExtra4 = intent.getStringExtra("tar_file");
            lock = this.mLockManager.getLock("tar", stringExtra4, intent.getStringExtra("tar_source_folder"));
            BRLog.d(TAG, "onReceiveMsg INTENT_TAR, tarFile:" + BRLog.getModifiedPath(stringExtra4) + ", getLock: " + lock);
            if (lock != null) {
                int intExtra3 = intent.getIntExtra("tar_result", -1);
                BRLog.d(TAG, "onReceiveMsg INTENT_TAR, result:" + intExtra3);
                lock.setResult(Integer.valueOf(intExtra3));
            } else {
                BRLog.e(TAG, "tar failed: lock is null, it's a bug!");
            }
        } else if ("restore_tar".equals(action)) {
            String stringExtra5 = intent.getStringExtra("restore_tar_file");
            lock = this.mLockManager.getLock("tar", stringExtra5, intent.getStringExtra("restore_tar_package"), intent.getStringExtra("restore_tar_app_data_dst_folder"));
            BRLog.d(TAG, "onReceiveMsg INTENT_RESTORE_TAR, tarFile:" + BRLog.getModifiedPath(stringExtra5) + ", getLock: " + lock);
            if (lock != null) {
                int intExtra4 = intent.getIntExtra("restore_tar_result", -1);
                BRLog.d(TAG, "onReceiveMsg INTENT_RESTORE_TAR, result:" + intExtra4);
                lock.setResult(Integer.valueOf(intExtra4));
            } else {
                BRLog.e(TAG, "restore tar failed: lock is null, it's a bug!");
            }
        } else if ("invoke_plugin_method".equals(action)) {
            String stringExtra6 = intent.getStringExtra("invoke_plugin_method_plugin_id");
            String stringExtra7 = intent.getStringExtra("invoke_plugin_method_name");
            lock = this.mLockManager.getLock("invoke_plugin_method", stringExtra6, stringExtra7);
            BRLog.d(TAG, "onReceiveMsg INTENT_INVOKE_PLUGIN_METHOD, methodName:" + stringExtra7);
            if (lock != null) {
                Bundle bundleExtra = intent.getBundleExtra("invoke_plugin_method_result");
                BRLog.d(TAG, "onReceiveMsg INTENT_INVOKE_PLUGIN_METHOD, result:" + bundleExtra);
                lock.setResult(bundleExtra);
            } else {
                BRLog.e(TAG, "invoke method failed: lock is null, it's a bug!");
            }
        } else if ("install_app".equals(action)) {
            String stringExtra8 = intent.getStringExtra("install_app_package_name");
            String stringExtra9 = intent.getStringExtra("install_app_file");
            lock = this.mLockManager.getLock("install_app", stringExtra9, stringExtra8);
            BRLog.d(TAG, "onReceiveMsg INTENT_INSTALL_APP, apkFilePath:" + BRLog.getModifiedPath(stringExtra9) + ", packageName:" + BRLog.getModifiedPkg(stringExtra8));
            if (lock != null) {
                Integer numValueOf = Integer.valueOf(intent.getIntExtra("install_app_result", 1));
                BRLog.d(TAG, "onReceiveMsg INTENT_INSTALL_APP, result:" + numValueOf);
                lock.setResult(numValueOf);
            } else {
                BRLog.e(TAG, "install app: lock is null, it's a bug!");
            }
        } else {
            BRLog.d(TAG, "onReceiveMsg" + intent + ", " + z);
        }
        this.mLockManager.getClass();
        if (lock != null) {
            synchronized (lock) {
                lock.setOK(true);
                lock.notify();
            }
        }
    }

    public int restoreAppData(String str, String str2) {
        Intent intent = new Intent("restore_app_data");
        intent.putExtra("restore_src_folder", str);
        intent.putExtra("restore_dst_folder", str2);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("restore_app_data", str, str2);
        getPluginHandler().sendMsg(intent, true);
        return ((Integer) this.mLockManager.waitResult(booleanLockApplyLock)).intValue();
    }

    public int restoreTar(String str, String str2, String str3) {
        Intent intent = new Intent("restore_tar");
        intent.putExtra("restore_tar_file", str);
        intent.putExtra("restore_tar_package", str2);
        intent.putExtra("restore_tar_app_data_dst_folder", str3);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("tar", str, str2, str3);
        getPluginHandler().sendMsg(intent, true);
        return ((Integer) this.mLockManager.waitResult(booleanLockApplyLock)).intValue();
    }

    public int tar(String str, String str2, String str3) {
        Intent intent = new Intent("tar");
        intent.putExtra("tar_file", str);
        intent.putExtra("tar_source_folder", str2);
        intent.putExtra("tar_exclude_agrs", str3);
        LockManager.BooleanLock booleanLockApplyLock = this.mLockManager.applyLock("tar", str, str2);
        getPluginHandler().sendMsg(intent, true);
        return ((Integer) this.mLockManager.waitResult(booleanLockApplyLock)).intValue();
    }

    public FileDescriptor getFileDescriptor(String str) {
        if (TextUtils.isEmpty(str)) {
            BRLog.w(TAG, "getFileDescriptor, path is null");
            return null;
        }
        return getFileDescriptor(str, 939524096);
    }
}
