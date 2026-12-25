package com.android.systemui.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import android.os.Environment;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserFileManagerImpl implements UserFileManager, CoreStartable {
    public static final Companion Companion = new Companion();
    public static final String FILES = "files";
    private static final String PREFIX = "__USER_";
    public static final String ROOT_DIR = "UserFileManager";
    public static final String SHARED_PREFS = "shared_prefs";
    private static final String TAG = "UserFileManagerImpl";
    private final DelayableExecutor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final UserFileManagerImpl$broadcastReceiver$1 broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.settings.UserFileManagerImpl$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.USER_REMOVED")) {
                this.this$0.clearDeletedUserData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            }
        }
    };
    private final Context context;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final File createFile(String str, int i) {
            return new UserHandle(i).isSystem() ? new File(str) : new File(Bundler$$ExternalSyntheticOutline0.m(getFilePrefix(i), str));
        }

        public final File createLegacyFile(Context context, String str, String str2, int i) {
            if (new UserHandle(i).isSystem()) {
                return null;
            }
            return Environment.buildPath(context.getFilesDir(), new String[]{UserFileManagerImpl.ROOT_DIR, String.valueOf(i), str, str2});
        }

        public final String getFilePrefix(int i) {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(i, UserFileManagerImpl.PREFIX, "_");
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.settings.UserFileManagerImpl$broadcastReceiver$1] */
    public UserFileManagerImpl(Context context, UserManager userManager, BroadcastDispatcher broadcastDispatcher, DelayableExecutor delayableExecutor) {
        this.context = context;
        this.userManager = userManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.backgroundExecutor = delayableExecutor;
    }

    public static final void access$deleteFiles(UserFileManagerImpl userFileManagerImpl, File file) {
        List aliveUsers = userFileManagerImpl.userManager.getAliveUsers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aliveUsers, 10));
        Iterator it = aliveUsers.iterator();
        while (it.hasNext()) {
            arrayList.add(Companion.getFilePrefix(((UserInfo) it.next()).id));
        }
        UserFileManagerImpl$deleteFiles$filesToDelete$1 userFileManagerImpl$deleteFiles$filesToDelete$1 = new UserFileManagerImpl$deleteFiles$filesToDelete$1();
        userFileManagerImpl$deleteFiles$filesToDelete$1.$aliveUserFilePrefix = arrayList;
        VarHandle.storeStoreFence();
        File[] fileArrListFiles = file.listFiles(userFileManagerImpl$deleteFiles$filesToDelete$1);
        if (fileArrListFiles == null) {
            Log.i(TAG, "Empty directory: " + file.getPath());
            return;
        }
        for (File file2 : fileArrListFiles) {
            Log.i(TAG, "Deleting file: " + file2.getPath());
            try {
                file2.delete();
            } catch (Exception e) {
                Log.e(TAG, "Deletion failed.", e);
            }
        }
    }

    public static void deleteParentDirsIfEmpty(File file) {
        if (file == null || file.listFiles().length != 0) {
            return;
        }
        File parentFile = file.getParentFile();
        boolean zAreEqual = Intrinsics.areEqual(file.getName(), ROOT_DIR);
        file.delete();
        if (zAreEqual) {
            return;
        }
        deleteParentDirsIfEmpty(parentFile);
    }

    public static void migrate(File file, File file2) {
        if (file2.exists()) {
            try {
                File parentFile = file2.getParentFile();
                file2.renameTo(file);
                deleteParentDirsIfEmpty(parentFile);
            } catch (Exception e) {
                Log.e(TAG, "Failed to rename and delete " + file2.getPath(), e);
            }
        }
    }

    public final void clearDeletedUserData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        DelayableExecutor delayableExecutor = this.backgroundExecutor;
        UserFileManagerImpl$clearDeletedUserData$1 userFileManagerImpl$clearDeletedUserData$1 = new UserFileManagerImpl$clearDeletedUserData$1();
        userFileManagerImpl$clearDeletedUserData$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(userFileManagerImpl$clearDeletedUserData$1);
    }

    public final DelayableExecutor getBackgroundExecutor() {
        return this.backgroundExecutor;
    }

    public final BroadcastDispatcher getBroadcastDispatcher() {
        return this.broadcastDispatcher;
    }

    @Override // com.android.systemui.settings.UserFileManager
    public File getFile(String str, int i) {
        File filesDir = this.context.getFilesDir();
        Companion companion = Companion;
        File file = new File(filesDir, companion.createFile(str, i).getPath());
        File fileCreateLegacyFile = companion.createLegacyFile(this.context, FILES, str, i);
        if (fileCreateLegacyFile != null) {
            migrate(file, fileCreateLegacyFile);
        }
        return file;
    }

    @Override // com.android.systemui.settings.UserFileManager
    public SharedPreferences getSharedPreferences(String str, int i, int i2) {
        Companion companion = Companion;
        File fileCreateFile = companion.createFile(str, i2);
        File fileCreateLegacyFile = companion.createLegacyFile(this.context, SHARED_PREFS, Bundler$$ExternalSyntheticOutline0.m(str, ".xml"), i2);
        if (fileCreateLegacyFile != null) {
            File fileBuildPath = Environment.buildPath(this.context.getDataDir(), new String[]{SHARED_PREFS, Bundler$$ExternalSyntheticOutline0.m(fileCreateFile.getPath(), ".xml")});
            fileBuildPath.getClass();
            migrate(fileBuildPath, fileCreateLegacyFile);
        }
        return this.context.getSharedPreferences(fileCreateFile.getPath(), i);
    }

    public final UserManager getUserManager() {
        return this.userManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        clearDeletedUserData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_REMOVED");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.broadcastReceiver, intentFilter, this.backgroundExecutor, null, 0, 56);
    }
}
