package com.android.settingslib.datastore;

import android.app.Application;
import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupManager;
import android.content.Context;
import android.util.Log;
import androidx.window.embedding.EmbeddingBounds$$ExternalSyntheticBUOutline0;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackupRestoreStorageManager {
    public static final Companion Companion = new Companion();
    private static volatile BackupRestoreStorageManager instance;
    private final Application application;
    private final ConcurrentHashMap<String, StorageWrapper> storageWrappers = new ConcurrentHashMap<>();
    public final Executor executor = MoreExecutors.directExecutor();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BackupRestoreStorageManager getInstance(Context context) {
            BackupRestoreStorageManager backupRestoreStorageManager = BackupRestoreStorageManager.instance;
            if (backupRestoreStorageManager != null) {
                return backupRestoreStorageManager;
            }
            synchronized (this) {
                if (BackupRestoreStorageManager.instance == null) {
                    BackupRestoreStorageManager.instance = new BackupRestoreStorageManager((Application) context.getApplicationContext());
                }
            }
            BackupRestoreStorageManager backupRestoreStorageManager2 = BackupRestoreStorageManager.instance;
            backupRestoreStorageManager2.getClass();
            return backupRestoreStorageManager2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StorageWrapper implements Observer {
        private final BackupRestoreStorage storage;

        public StorageWrapper(BackupRestoreStorage backupRestoreStorage) {
            this.storage = backupRestoreStorage;
            throw new IllegalArgumentException(this + " does not implement either KeyedObservable or Observable");
        }

        public final BackupRestoreStorage getStorage() {
            return this.storage;
        }

        @Override // com.android.settingslib.datastore.Observer
        public void onChanged(Observable observable, int i) {
            onKeyChanged(null, i);
        }

        public void onKeyChanged(Object obj, int i) {
            String name = this.storage.getName();
            if (i == 3) {
                Log.d("BackupRestoreStorage", "Notify BackupManager dataChanged ignored for restore: storage=" + name + " key=" + obj);
                return;
            }
            Log.d("BackupRestoreStorage", "Notify BackupManager dataChanged: storage=" + name + " key=" + obj + " reason=" + i);
            new BackupManager(BackupRestoreStorageManager.this.application).dataChanged();
        }
    }

    public BackupRestoreStorageManager(Application application) {
        this.application = application;
    }

    public static final BackupRestoreStorageManager getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public static /* synthetic */ void getStorageWrappers$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore$annotations() {
    }

    public final void add(BackupRestoreStorage backupRestoreStorage) {
        if (backupRestoreStorage instanceof BackupRestoreFileStorage) {
            ((BackupRestoreFileStorage) backupRestoreStorage).checkFilePaths();
        }
        String name = backupRestoreStorage.getName();
        StorageWrapper storageWrapperPut = this.storageWrappers.put(name, new StorageWrapper(backupRestoreStorage));
        BackupRestoreStorage storage = storageWrapperPut != null ? storageWrapperPut.getStorage() : null;
        if (storage == null) {
            return;
        }
        EmbeddingBounds$$ExternalSyntheticBUOutline0.m("Storage name '", name, "' conflicts:\n\told: ", storage, "\n\tnew: ", backupRestoreStorage);
    }

    public final void addBackupAgentHelpers(BackupAgentHelper backupAgentHelper, String str) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, StorageWrapper> entry : this.storageWrappers.entrySet()) {
            String key = entry.getKey();
            BackupRestoreStorage storage = entry.getValue().getStorage();
            if (storage instanceof BackupRestoreFileStorage) {
                arrayList.add(storage);
            } else {
                backupAgentHelper.addHelper(key, storage);
            }
        }
        BackupRestoreFileArchiver backupRestoreFileArchiver = new BackupRestoreFileArchiver(this.application, arrayList, str);
        backupAgentHelper.addHelper(backupRestoreFileArchiver.getName(), backupRestoreFileArchiver);
    }

    public final BackupRestoreStorage get(String str) {
        StorageWrapper storageWrapper = this.storageWrappers.get(str);
        if (storageWrapper != null) {
            return storageWrapper.getStorage();
        }
        return null;
    }

    public final BackupRestoreStorage getOrThrow(String str) {
        StorageWrapper storageWrapper = this.storageWrappers.get(str);
        storageWrapper.getClass();
        return storageWrapper.getStorage();
    }

    public final ConcurrentHashMap<String, StorageWrapper> getStorageWrappers$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore() {
        return this.storageWrappers;
    }

    public final BackupRestoreStorage remove(String str) {
        StorageWrapper storageWrapperRemove = this.storageWrappers.remove(str);
        if (storageWrapperRemove != null) {
            return storageWrapperRemove.getStorage();
        }
        return null;
    }

    public final void add(BackupRestoreStorage... backupRestoreStorageArr) {
        for (BackupRestoreStorage backupRestoreStorage : backupRestoreStorageArr) {
            add(backupRestoreStorage);
        }
    }

    public final void addBackupAgentHelpers(BackupAgentHelper backupAgentHelper) {
        addBackupAgentHelpers(backupAgentHelper, "file_archiver");
    }
}
