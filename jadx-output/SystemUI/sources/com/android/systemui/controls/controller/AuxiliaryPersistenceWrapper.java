package com.android.systemui.controls.controller;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.backup.BackupHelper;
import com.android.systemui.settings.UserFileManagerImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuxiliaryPersistenceWrapper {
    public static final String AUXILIARY_FILE_NAME = "aux_controls_favorites.xml";
    public static final Companion Companion = new Companion();
    private List<StructureInfo> favorites;
    private ControlsFavoritePersistenceWrapper persistenceWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DeletionJobService extends JobService {
        public static final Companion Companion = new Companion();
        private static final String USER = "USER";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            @VisibleForTesting
            public static /* synthetic */ void getDELETE_FILE_JOB_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
            }

            @VisibleForTesting
            public static /* synthetic */ void getUSER$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
            }

            public final int getDELETE_FILE_JOB_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
                Companion companion = DeletionJobService.Companion;
                return 1000;
            }

            public final JobInfo getJobForContext(Context context, int i) {
                int userId = context.getUserId() + getDELETE_FILE_JOB_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                ComponentName componentName = new ComponentName(context, (Class<?>) DeletionJobService.class);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putInt(DeletionJobService.Companion.getUSER$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), i);
                return new JobInfo.Builder(userId, componentName).setMinimumLatency(604800000L).setPersisted(true).setExtras(persistableBundle).build();
            }

            public final String getUSER$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
                return DeletionJobService.USER;
            }
        }

        @VisibleForTesting
        public final void attachContext(Context context) {
            attachBaseContext(context);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int i = extras != null ? extras.getInt(USER, 0) : 0;
            synchronized (BackupHelper.Companion.getControlsDataLock()) {
                getBaseContext().deleteFile(UserFileManagerImpl.Companion.createFile(AuxiliaryPersistenceWrapper.AUXILIARY_FILE_NAME, i).getPath());
            }
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return true;
        }
    }

    @VisibleForTesting
    public AuxiliaryPersistenceWrapper(ControlsFavoritePersistenceWrapper controlsFavoritePersistenceWrapper) {
        this.persistenceWrapper = controlsFavoritePersistenceWrapper;
        this.favorites = CollectionsKt__CollectionsKt.emptyList();
        initialize();
    }

    public final void changeFile(File file) {
        this.persistenceWrapper.changeFileAndBackupManager(file, null);
        initialize();
    }

    public final List<StructureInfo> getCachedFavoritesAndRemoveFor(ComponentName componentName) {
        if (!this.persistenceWrapper.getFileExists()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<StructureInfo> list = this.favorites;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((StructureInfo) obj).getComponentName(), componentName)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List<StructureInfo> list2 = (List) pair.component1();
        List<StructureInfo> list3 = (List) pair.component2();
        this.favorites = list3;
        boolean zIsEmpty = list3.isEmpty();
        ControlsFavoritePersistenceWrapper controlsFavoritePersistenceWrapper = this.persistenceWrapper;
        if (zIsEmpty) {
            controlsFavoritePersistenceWrapper.deleteFile();
            return list2;
        }
        controlsFavoritePersistenceWrapper.storeFavorites(list3);
        return list2;
    }

    public final List<StructureInfo> getFavorites() {
        return this.favorites;
    }

    public final void initialize() {
        this.favorites = this.persistenceWrapper.getFileExists() ? this.persistenceWrapper.readFavorites() : CollectionsKt__CollectionsKt.emptyList();
    }

    public AuxiliaryPersistenceWrapper(File file, Executor executor) {
        this(new ControlsFavoritePersistenceWrapper(file, executor, null));
    }
}
