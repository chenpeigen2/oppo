package com.android.systemui.backup;

import android.app.job.JobScheduler;
import com.android.systemui.controls.controller.AuxiliaryPersistenceWrapper;
import com.android.systemui.settings.UserFileManagerImpl;
import java.io.File;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BackupHelperKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ BackupHelper f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        BackupHelper backupHelper = this.f$1;
        UserFileManagerImpl.Companion companion = UserFileManagerImpl.Companion;
        File fileCreateFile = companion.createFile("controls_favorites.xml", i);
        if (fileCreateFile.exists()) {
            FilesKt__UtilsKt.copyTo$default(fileCreateFile, companion.createFile(AuxiliaryPersistenceWrapper.AUXILIARY_FILE_NAME, i), false, 6);
            JobScheduler jobScheduler = (JobScheduler) backupHelper.getSystemService(JobScheduler.class);
            if (jobScheduler != null) {
                jobScheduler.schedule(AuxiliaryPersistenceWrapper.DeletionJobService.Companion.getJobForContext(backupHelper, i));
            }
        }
        return Unit.INSTANCE;
    }
}
