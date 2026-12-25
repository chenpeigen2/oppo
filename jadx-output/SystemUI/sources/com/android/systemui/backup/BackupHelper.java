package com.android.systemui.backup;

import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.FileBackupHelper;
import android.app.backup.SharedPreferencesBackupHelper;
import android.app.people.IPeopleManager;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.R;
import com.android.systemui.ambientcue.domain.backup.AmbientCuePrefsBackupHelper;
import com.android.systemui.communal.data.backup.CommunalBackupHelper;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import com.android.systemui.communal.domain.backup.CommunalPrefsBackupHelper;
import com.android.systemui.inputdevice.tutorial.domain.backup.TutorialSchedulerBackupHelper;
import com.android.systemui.keyguard.domain.backup.KeyguardQuickAffordanceBackupHelper;
import com.android.systemui.people.widget.PeopleBackupHelper;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.panels.domain.backup.QSPreferencesBackupHelper;
import com.android.systemui.settings.UserFileManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BackupHelper extends BackupAgentHelper {
    public static final String ACTION_RESTORE_FINISHED = "com.android.systemui.backup.RESTORE_FINISHED";
    private static final String AMBIENT_CUE_BACKUP_KEY = "systemui.ambientcue.shared_preferences";
    private static final String COMMUNAL_PREFS_BACKUP_KEY = "systemui.communal.shared_preferences";
    private static final String COMMUNAL_STATE_BACKUP_KEY = "systemui.communal_state";
    public static final String CONTROLS = "controls_favorites.xml";
    private static final String INPUT_DEVICE_TUTORIAL_SCHEDULER_BACKUP_KEY = "systemui.inputdevice.tutorial_data_store";
    private static final String KEYGUARD_QUICK_AFFORDANCES_BACKUP_KEY = "systemui.keyguard.quickaffordance.shared_preferences";
    private static final String NO_OVERWRITE_FILES_BACKUP_KEY = "systemui.files_no_overwrite";
    private static final String PEOPLE_TILES_BACKUP_KEY = "systemui.people.shared_preferences";
    public static final String PERMISSION_SELF = "com.android.systemui.permission.SELF";
    private static final String QS_PREFERENCES_BACKUP_KEY = "systemui.qs.shared_preferences";
    public static final String TAG = "BackupHelper";
    public static final Companion Companion = new Companion();
    private static final Object controlsDataLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Object getControlsDataLock() {
            return BackupHelper.controlsDataLock;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoOverwriteFileBackupHelper extends FileBackupHelper {
        private final Context context;
        private final Map<String, Function0> fileNamesAndPostProcess;
        private final Object lock;

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public NoOverwriteFileBackupHelper(Object obj, Context context, Map<String, ? extends Function0> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            super(context, (String[]) Arrays.copyOf(strArr, strArr.length));
            this.lock = obj;
            this.context = context;
            this.fileNamesAndPostProcess = map;
        }

        public final Context getContext() {
            return this.context;
        }

        public final Map<String, Function0> getFileNamesAndPostProcess() {
            return this.fileNamesAndPostProcess;
        }

        public final Object getLock() {
            return this.lock;
        }

        @Override // android.app.backup.FileBackupHelper, android.app.backup.BackupHelper
        public void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
            synchronized (this.lock) {
                super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
            }
        }

        @Override // android.app.backup.FileBackupHelper, android.app.backup.BackupHelper
        public void restoreEntity(BackupDataInputStream backupDataInputStream) {
            Log.d(BackupHelper.TAG, "Starting restore for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId());
            if (Environment.buildPath(this.context.getFilesDir(), new String[]{backupDataInputStream.getKey()}).exists()) {
                ConstraintSet$$ExternalSyntheticOutline0.m("File ", backupDataInputStream.getKey(), " already exists. Skipping restore.", BackupHelper.TAG);
                return;
            }
            synchronized (this.lock) {
                String str = "File restore: " + backupDataInputStream.getKey();
                if (!Trace.isTagEnabled(4096L)) {
                    str = null;
                }
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    super.restoreEntity(backupDataInputStream);
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                    Log.d(BackupHelper.TAG, "Finishing restore for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId() + ". Starting postProcess.");
                    String str2 = Trace.isTagEnabled(4096L) ? "Postprocess: " + backupDataInputStream.getKey() : null;
                    z = str2 != null;
                    if (z) {
                        TraceUtilsKt.beginSlice(4096L, str2);
                    }
                    try {
                        Function0 function0 = this.fileNamesAndPostProcess.get(backupDataInputStream.getKey());
                        if (function0 != null) {
                            function0.invoke();
                        }
                        Log.d(BackupHelper.TAG, "Finishing postprocess for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId() + ".");
                    } finally {
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            }
        }
    }

    public void onCreate(UserHandle userHandle) {
        super.onCreate(userHandle);
        int identifier = userHandle.getIdentifier();
        UserFileManagerImpl.Companion companion = UserFileManagerImpl.Companion;
        String path = companion.createFile("controls_favorites.xml", identifier).getPath();
        BackupHelperKt$$ExternalSyntheticLambda0 backupHelperKt$$ExternalSyntheticLambda0 = new BackupHelperKt$$ExternalSyntheticLambda0();
        backupHelperKt$$ExternalSyntheticLambda0.f$0 = identifier;
        backupHelperKt$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        addHelper(NO_OVERWRITE_FILES_BACKUP_KEY, new NoOverwriteFileBackupHelper(controlsDataLock, this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(path, backupHelperKt$$ExternalSyntheticLambda0))));
        List<String> filesToBackup = PeopleBackupHelper.getFilesToBackup();
        filesToBackup.getClass();
        PeopleBackupHelper peopleBackupHelper = new PeopleBackupHelper(this, (String[]) filesToBackup.toArray(new String[0]));
        peopleBackupHelper.mContext = this;
        peopleBackupHelper.mUserHandle = userHandle;
        peopleBackupHelper.mPackageManager = getPackageManager();
        peopleBackupHelper.mIPeopleManager = IPeopleManager.Stub.asInterface(ServiceManager.getService("people"));
        peopleBackupHelper.mAppWidgetManager = AppWidgetManager.getInstance(this);
        VarHandle.storeStoreFence();
        addHelper(PEOPLE_TILES_BACKUP_KEY, peopleBackupHelper);
        addHelper(KEYGUARD_QUICK_AFFORDANCES_BACKUP_KEY, new KeyguardQuickAffordanceBackupHelper(this, userHandle.getIdentifier()));
        addHelper(QS_PREFERENCES_BACKUP_KEY, new QSPreferencesBackupHelper(this, userHandle.getIdentifier()));
        addHelper(INPUT_DEVICE_TUTORIAL_SCHEDULER_BACKUP_KEY, new TutorialSchedulerBackupHelper(getApplicationContext()));
        if (getResources().getBoolean(R.bool.config_communalServiceEnabled) || getResources().getBoolean(android.R.bool.config_nightDisplayAvailable)) {
            addHelper(COMMUNAL_PREFS_BACKUP_KEY, new CommunalPrefsBackupHelper(this, userHandle.getIdentifier()));
            addHelper(COMMUNAL_STATE_BACKUP_KEY, new CommunalBackupHelper(userHandle, new CommunalBackupUtils(this)));
        }
        addHelper("show_bundle_onboarding", new SharedPreferencesBackupHelper(this, companion.createFile(QSPreferencesRepository.FILE_NAME, getUserId()).getPath()));
        addHelper("show_summarization_onboarding", new SharedPreferencesBackupHelper(this, companion.createFile(QSPreferencesRepository.FILE_NAME, getUserId()).getPath()));
        addHelper(AMBIENT_CUE_BACKUP_KEY, new AmbientCuePrefsBackupHelper(this, userHandle.getIdentifier()));
    }

    @Override // android.app.backup.BackupAgent
    public final void onRestoreFinished() {
        super.onRestoreFinished();
        Intent intent = new Intent(ACTION_RESTORE_FINISHED);
        intent.setPackage(getPackageName());
        intent.putExtra("android.intent.extra.USER_ID", getUserId());
        intent.setFlags(1073741824);
        sendBroadcastAsUser(intent, UserHandle.SYSTEM, "com.android.systemui.permission.SELF");
    }
}
