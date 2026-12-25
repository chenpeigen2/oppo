package com.oplus.pantanal.seedling.file;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.net.Uri;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.util.Logger;
import java.io.File;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FileShareHelper implements IFileShare {
    private static final String DEFAULT_SHARE_FILE = "share_images";
    private static final String FILE_SHARE_PROVIDER = ".FileShareProvider";
    public static final FileShareHelper INSTANCE = new FileShareHelper();
    private static final String[] MULTI_USER_RUN_IN_SINGLE_PROCESS;
    private static final String[] PACKAGES_ARRAY;

    static {
        SeedlingHostEnum seedlingHostEnum = SeedlingHostEnum.Notification;
        PACKAGES_ARRAY = new String[]{seedlingHostEnum.getPkg(), SeedlingHostEnum.Assistant.getPkg(), SeedlingHostEnum.Launcher.getPkg(), SeedlingHostEnum.AIFlow.getPkg(), SeedlingHostEnum.SecondaryLockScreen.getPkg(), SeedlingHostEnum.CarLauncher.getPkg(), SeedlingHostEnum.AOD.getPkg(), SeedlingHostEnum.Calendar.getPkg(), SeedlingHostEnum.SpeechAssistant.getPkg(), SeedlingHostEnum.SeedlingHostAPP.getPkg(), SeedlingHostEnum.FullSearch.getPkg(), SeedlingHostEnum.Watch.getPkg(), Constants.PACKAGE_NAME_LINK_DOMESTIC, Constants.PACKAGE_NAME_LINK_EXPORT, Constants.PACKAGE_NAME_HEALTH_EXPORT};
        MULTI_USER_RUN_IN_SINGLE_PROCESS = new String[]{seedlingHostEnum.getPkg()};
    }

    private FileShareHelper() {
    }

    private final File createDefaultFile(Context context) {
        File file = new File(getDefaultSharePath(context));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String getDefaultFilePath(String str, Context context) {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(createDefaultFile(context).getAbsolutePath(), File.separator, str);
    }

    private final String getDefaultSharePath(Context context) {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(context.getFilesDir().toString(), File.separator, DEFAULT_SHARE_FILE);
    }

    private final Uri permissionUri(String str, Context context, String str2, List<String> list, List<? extends SeedlingHostEnum> list2) {
        File file = new File(str);
        if (!file.exists()) {
            Logger.INSTANCE.i(Constants.TAG, "permissionUri The shared file is not exist!, shareFile:" + file.getPath());
            return Uri.EMPTY;
        }
        long length = file.length();
        Uri uriGenUri = UriPermissionUtils.genUri(context, str2, file, list, list2);
        Logger.INSTANCE.i(Constants.TAG, "fileSizeInBytes: " + length + ", permissionUri after grant permission, uri= " + uriGenUri);
        return uriGenUri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Uri permissionUri$default(FileShareHelper fileShareHelper, String str, Context context, String str2, List list, List list2, int i, Object obj) {
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            list2 = null;
        }
        return fileShareHelper.permissionUri(str, context, str2, list, list2);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public void deleteDefaultShareFile(String str, Context context) {
        File file = new File(getDefaultFilePath(str, context));
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getDefaultFileUri(String str, Context context) {
        return getShareFileUri(getDefaultFilePath(str, context), context);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public File getDefaultShareFileByName(String str, Context context) {
        return new File(getDefaultFilePath(str, context));
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public File getDefaultShareFileDir(Context context) {
        return createDefaultFile(context);
    }

    public final String[] getMULTI_USER_RUN_IN_SINGLE_PROCESS$seedling_support_manualRelease() {
        return MULTI_USER_RUN_IN_SINGLE_PROCESS;
    }

    public final String[] getPACKAGES_ARRAY$seedling_support_manualRelease() {
        return PACKAGES_ARRAY;
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUri(String str, Context context) {
        Logger.INSTANCE.i(Constants.TAG, "getShareFileUri,path:" + str);
        return permissionUri$default(this, str, context, Bundler$$ExternalSyntheticOutline0.m(context.getPackageName(), FILE_SHARE_PROVIDER), null, null, 24, null);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUriByAuthority(String str, Context context, String str2) {
        Logger.INSTANCE.i(Constants.TAG, "getShareFileUriByAuthority,path:" + str);
        return permissionUri$default(this, str, context, str2, null, null, 24, null);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getDefaultFileUri(String str, Context context, List<String> list, List<? extends SeedlingHostEnum> list2) {
        return getShareFileUri(getDefaultFilePath(str, context), context, list, list2);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUriByAuthority(String str, Context context, String str2, List<String> list, List<? extends SeedlingHostEnum> list2) {
        return permissionUri(str, context, str2, list, list2);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUri(String str, Context context, List<String> list, List<? extends SeedlingHostEnum> list2) {
        Logger.INSTANCE.i(Constants.TAG, "getShareFileUri,path:" + str);
        return permissionUri(str, context, Bundler$$ExternalSyntheticOutline0.m(context.getPackageName(), FILE_SHARE_PROVIDER), list, list2);
    }
}
