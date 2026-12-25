package com.android.systemui.keyguard.domain.backup;

import android.app.backup.BackupDataInputStream;
import android.app.backup.SharedPreferencesBackupHelper;
import android.content.Context;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.settings.UserFileManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceBackupHelper extends SharedPreferencesBackupHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardQuickAffordanceBackupHelper";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardQuickAffordanceBackupHelper(Context context, int i) {
        super(context, UserFileManagerImpl.Companion.createFile("quick_affordance_selections", i).getPath());
        this.context = context;
    }

    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    public void restoreEntity(BackupDataInputStream backupDataInputStream) {
        String key = backupDataInputStream != null ? backupDataInputStream.getKey() : null;
        Log.d(TAG, "Starting restore for " + key + " for user " + this.context.getUserId());
        String strM = FileProvider$$ExternalSyntheticOutline0.m("KeyguardQuickAffordanceBackupHelper File restore: ", backupDataInputStream != null ? backupDataInputStream.getKey() : null);
        if (!Trace.isTagEnabled(4096L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            super.restoreEntity(backupDataInputStream);
            String key2 = backupDataInputStream != null ? backupDataInputStream.getKey() : null;
            Log.d(TAG, "Finished restore for " + key2 + " for user " + this.context.getUserId());
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
