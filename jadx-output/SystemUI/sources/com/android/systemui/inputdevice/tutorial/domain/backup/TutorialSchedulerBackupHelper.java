package com.android.systemui.inputdevice.tutorial.domain.backup;

import android.app.QueuedWork;
import android.app.backup.AbsoluteFileBackupHelper;
import android.app.backup.BackupDataOutput;
import android.content.Context;
import android.os.ParcelFileDescriptor;
import androidx.datastore.preferences.PreferenceDataStoreFile;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TutorialSchedulerBackupHelper extends AbsoluteFileBackupHelper {
    public TutorialSchedulerBackupHelper(Context context) {
        super(context, new String[]{PreferenceDataStoreFile.preferencesDataStoreFile(context, TutorialSchedulerRepository.DATASTORE_NAME).getAbsolutePath()});
    }

    public void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        QueuedWork.waitToFinish();
        super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
    }
}
