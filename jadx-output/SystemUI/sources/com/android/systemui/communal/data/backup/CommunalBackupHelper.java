package com.android.systemui.communal.data.backup;

import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupHelper;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.communal.nano.CommunalHubState;
import com.android.systemui.communal.proto.CommunalHubStateExtKt;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalBackupHelper implements BackupHelper {
    public static final Companion Companion = new Companion();
    public static final String ENTITY_KEY = "communal_hub_state";
    private static final String TAG = "CommunalBackupHelper";
    private final CommunalBackupUtils communalBackupUtils;
    private final UserHandle userHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CommunalBackupHelper(UserHandle userHandle, CommunalBackupUtils communalBackupUtils) {
        this.userHandle = userHandle;
        this.communalBackupUtils = communalBackupUtils;
    }

    @Override // android.app.backup.BackupHelper
    public void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) throws IOException {
        if (backupDataOutput == null) {
            Log.e(TAG, "Backup failed. Data is null");
            return;
        }
        if (!this.userHandle.isSystem()) {
            Log.d(TAG, "Backup skipped for non-system user");
            return;
        }
        CommunalHubState communalHubState = this.communalBackupUtils.getCommunalHubState();
        Log.i(TAG, "Backing up communal state: " + communalHubState);
        byte[] byteArray = CommunalHubStateExtKt.toByteArray(communalHubState);
        try {
            backupDataOutput.writeEntityHeader(ENTITY_KEY, byteArray.length);
            backupDataOutput.writeEntityData(byteArray, byteArray.length);
            Log.i(TAG, "Backup complete");
        } catch (IOException e) {
            Log.e(TAG, "Backup failed while writing data: " + e.getLocalizedMessage());
        }
    }

    @Override // android.app.backup.BackupHelper
    public void restoreEntity(BackupDataInputStream backupDataInputStream) throws IOException {
        if (backupDataInputStream == null) {
            Log.e(TAG, "Restore failed. Data is null");
            return;
        }
        if (!this.userHandle.isSystem()) {
            Log.d(TAG, "Restore skipped for non-system user");
            return;
        }
        if (!Intrinsics.areEqual(backupDataInputStream.getKey(), ENTITY_KEY)) {
            Log.d(TAG, "Restore skipped due to mismatching entity key");
            return;
        }
        int size = backupDataInputStream.size();
        byte[] bArr = new byte[size];
        try {
            backupDataInputStream.read(bArr, 0, size);
            try {
                this.communalBackupUtils.writeBytesToDisk(bArr);
                Log.i(TAG, "Restore complete");
            } catch (Exception e) {
                Log.e(TAG, "Restore failed while writing to disk: " + e.getLocalizedMessage());
            }
        } catch (IOException e2) {
            Log.e(TAG, "Restore failed while reading data: " + e2.getLocalizedMessage());
        }
    }

    @Override // android.app.backup.BackupHelper
    public void writeNewStateDescription(ParcelFileDescriptor parcelFileDescriptor) {
    }
}
