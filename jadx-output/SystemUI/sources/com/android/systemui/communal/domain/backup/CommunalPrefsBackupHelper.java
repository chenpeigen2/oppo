package com.android.systemui.communal.domain.backup;

import android.app.backup.SharedPreferencesBackupHelper;
import android.content.Context;
import com.android.systemui.communal.data.repository.CommunalPrefsRepositoryImpl;
import com.android.systemui.settings.UserFileManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalPrefsBackupHelper extends SharedPreferencesBackupHelper {
    public CommunalPrefsBackupHelper(Context context, int i) {
        super(context, UserFileManagerImpl.Companion.createFile(CommunalPrefsRepositoryImpl.FILE_NAME, i).getPath());
    }
}
