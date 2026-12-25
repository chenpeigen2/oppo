package com.oplus.pantanal.seedling.file;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.util.Logger;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UriPermissionUtils {
    public static final UriPermissionUtils INSTANCE = new UriPermissionUtils();

    public static final Uri genUri(Context context, String str, File file, List<String> list, List<? extends SeedlingHostEnum> list2) {
        Uri uriForFile = FileProvider.getUriForFile(context, str, file);
        List<String> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            List<? extends SeedlingHostEnum> list4 = list2;
            if (list4 == null || list4.isEmpty()) {
                uriForFile.getClass();
                for (String str2 : FileShareHelper.INSTANCE.getPACKAGES_ARRAY$seedling_support_manualRelease()) {
                    grantUriPermission(context, uriForFile, str2);
                }
                for (String str3 : FileShareHelper.INSTANCE.getMULTI_USER_RUN_IN_SINGLE_PROCESS$seedling_support_manualRelease()) {
                    grantUriPermissionToUser(context, uriForFile, str3);
                }
            } else {
                uriForFile.getClass();
                for (SeedlingHostEnum seedlingHostEnum : list2) {
                    if (seedlingHostEnum.isSupportHost()) {
                        String pkg = seedlingHostEnum.getPkg();
                        grantUriPermission(context, uriForFile, pkg);
                        if (ArraysKt___ArraysKt.contains(FileShareHelper.INSTANCE.getMULTI_USER_RUN_IN_SINGLE_PROCESS$seedling_support_manualRelease(), pkg)) {
                            grantUriPermissionToUser(context, uriForFile, pkg);
                        }
                    } else {
                        Logger.INSTANCE.i(Constants.TAG, "genUri: 不支持的入口 " + seedlingHostEnum.getDesc());
                    }
                }
            }
        } else {
            uriForFile.getClass();
            if (list != null) {
                for (String str4 : list) {
                    grantUriPermission(context, uriForFile, str4);
                    if (ArraysKt___ArraysKt.contains(FileShareHelper.INSTANCE.getMULTI_USER_RUN_IN_SINGLE_PROCESS$seedling_support_manualRelease(), str4)) {
                        grantUriPermissionToUser(context, uriForFile, str4);
                    }
                }
            }
        }
        Logger.INSTANCE.i(Constants.TAG, "genUri, uri=" + uriForFile + ", authority=" + str + ", file=" + file);
        return uriForFile;
    }

    public static final void grantUriPermission(Context context, Uri uri, String str) {
        Object objM10817constructorimpl;
        if (str.length() <= 0) {
            Logger.INSTANCE.e(Constants.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("grantUriPermission: targetPackage: ", str, ", isEmpty:", str.length() == 0));
            return;
        }
        try {
            context.grantUriPermission(str, uri, 193);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, CursorUtil$$ExternalSyntheticOutline0.m("grantUriPermission: targetPackage: ", str, ", error:", thM10818exceptionOrNullimpl.getMessage()));
        }
    }

    public static final void grantUriPermissionToUser(Context context, Uri uri, String str) {
        Object objM10817constructorimpl;
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, "grantUriPermissionToUser userId:0, targetPackage:" + str + ", uri:" + uri);
        try {
            Class<?> cls = Class.forName("android.app.OplusActivityManager");
            Object objNewInstance = cls.newInstance();
            Class<?> cls2 = Integer.TYPE;
            cls.getDeclaredMethod("grantUriPermissionToUser", Context.class, String.class, Uri.class, cls2, cls2).invoke(objNewInstance, context, str, uri, 193, 0);
            logger.i(Constants.TAG, "grantUriPermissionToUser success......");
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, "grantUriPermissionToUser error, errorMsg:" + thM10818exceptionOrNullimpl.getMessage() + " cause:" + thM10818exceptionOrNullimpl.getCause());
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        ((Boolean) objM10817constructorimpl).getClass();
    }
}
