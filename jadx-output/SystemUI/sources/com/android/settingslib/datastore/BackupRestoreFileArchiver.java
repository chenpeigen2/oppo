package com.android.settingslib.datastore;

import android.app.backup.BackupDataInputStream;
import android.content.Context;
import android.util.Log;
import androidx.collection.MutableScatterMap;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackupRestoreFileArchiver extends BackupRestoreStorage {
    private final Context context;
    private final List<BackupRestoreFileStorage> fileStorages;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public BackupRestoreFileArchiver(Context context, List<? extends BackupRestoreFileStorage> list, String str) {
        this.context = context;
        this.fileStorages = list;
        this.name = str;
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public List<BackupRestoreEntity> createBackupRestoreEntities() {
        List<BackupRestoreFileStorage> list = this.fileStorages;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(BackupRestoreFileArchiverKt.toBackupRestoreEntity((BackupRestoreFileStorage) it.next()));
        }
        return arrayList;
    }

    public final List<BackupRestoreFileStorage> getFileStorages$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore() {
        return this.fileStorages;
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public String getName() {
        return this.name;
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public final void onRestoreFinished() {
        Iterator<T> it = this.fileStorages.iterator();
        while (it.hasNext()) {
            ((BackupRestoreFileStorage) it.next()).getClass();
        }
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage, android.app.backup.BackupHelper
    public void restoreEntity(BackupDataInputStream backupDataInputStream) {
        Object next;
        File file;
        String key = backupDataInputStream.getKey();
        Iterator<T> it = this.fileStorages.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((BackupRestoreFileStorage) next).getStorageFilePath(), key)) {
                    break;
                }
            }
        }
        BackupRestoreFileStorage backupRestoreFileStorage = (BackupRestoreFileStorage) next;
        if (backupRestoreFileStorage != null) {
            file = backupRestoreFileStorage.getRestoreFile();
        } else {
            Log.i("BackupRestoreStorage", "Restore unknown file " + key);
            file = new File(BackupRestoreFileStorageKt.getDataDirCompat(this.context), key);
        }
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(backupDataInputStream.size(), "[", getName(), "] Restore ", " bytes for ");
        sbM4621m.append(key);
        sbM4621m.append(" to ");
        sbM4621m.append(file);
        Log.i("BackupRestoreStorage", sbM4621m.toString());
        LimitedNoCloseInputStream limitedNoCloseInputStream = new LimitedNoCloseInputStream(backupDataInputStream);
        Checksum checksumCreateChecksum = BackupRestoreStorage.Companion.createChecksum();
        CheckedInputStream checkedInputStream = new CheckedInputStream(limitedNoCloseInputStream, checksumCreateChecksum);
        try {
            BackupCodec backupCodecFromId = BackupCodec.Companion.fromId((byte) checkedInputStream.read());
            if (backupRestoreFileStorage != null && backupRestoreFileStorage.defaultCodec().getId() != backupCodecFromId.getId()) {
                Log.i("BackupRestoreStorage", "[" + getName() + "] " + key + " different codec: " + ((int) backupCodecFromId.getId()) + ", " + ((int) backupRestoreFileStorage.defaultCodec().getId()));
            }
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            InputStream inputStreamDecode = backupCodecFromId.decode(checkedInputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                long jCopyTo = ByteStreamsKt.copyTo(inputStreamDecode, fileOutputStream, 8192);
                CloseableKt.closeFinally(fileOutputStream, null);
                Log.i("BackupRestoreStorage", "[" + getName() + "] " + key + " restore " + jCopyTo + " bytes with " + backupCodecFromId.getName());
                if (backupRestoreFileStorage != null) {
                    backupRestoreFileStorage.onRestoreFinished(file);
                }
                MutableScatterMap entityStates = getEntityStates();
                key.getClass();
                entityStates.set(key, Long.valueOf(checksumCreateChecksum.getValue()));
            } finally {
            }
        } catch (Exception e) {
            Log.e("BackupRestoreStorage", CursorUtil$$ExternalSyntheticOutline0.m("[", getName(), "] Fail to restore ", key), e);
        }
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public OutputStream wrapBackupOutputStream(BackupCodec backupCodec, OutputStream outputStream) {
        return outputStream;
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public InputStream wrapRestoreInputStream(BackupCodec backupCodec, InputStream inputStream) {
        return inputStream;
    }
}
