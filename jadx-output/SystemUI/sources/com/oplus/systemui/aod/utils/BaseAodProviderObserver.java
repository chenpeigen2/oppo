package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.util.Iterator;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseAodProviderObserver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodProviderObserver";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BaseAodProviderObserver(Context context) {
        this.context = context;
    }

    public static final void access$updateAodStyleEdited(BaseAodProviderObserver baseAodProviderObserver, boolean z) {
        String str = z ? "Setting_AodExternalScreenStyleEdited" : "Setting_AodStyleEdited";
        if (Settings.Secure.getInt(baseAodProviderObserver.context.getContentResolver(), str) == 0) {
            return;
        }
        try {
            try {
                String absolutePath = baseAodProviderObserver.context.getFilesDir().getAbsolutePath();
                absolutePath.getClass();
                baseAodProviderObserver.deleteCurrentFolder(absolutePath, z);
                boolean zCopyAodFile = baseAodProviderObserver.copyAodFile(absolutePath, z);
                Settings.Secure.putInt(baseAodProviderObserver.context.getContentResolver(), str, 0);
                String str2 = z ? "flag_copy_external_screen_file_result" : "flag_copy_file_result";
                Context context = baseAodProviderObserver.context;
                if (zCopyAodFile) {
                    Settings.Secure.putInt(context.getContentResolver(), str2, 1);
                } else {
                    Settings.Secure.putInt(context.getContentResolver(), str2, 0);
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_AOD, TAG, "observe error: " + e.getMessage(), e);
                Settings.Secure.putInt(baseAodProviderObserver.context.getContentResolver(), str, 0);
                Settings.Secure.putInt(baseAodProviderObserver.context.getContentResolver(), z ? "flag_copy_external_screen_file_result" : "flag_copy_file_result", 0);
            }
        } catch (Throwable th) {
            Settings.Secure.putInt(baseAodProviderObserver.context.getContentResolver(), str, 0);
            Settings.Secure.putInt(baseAodProviderObserver.context.getContentResolver(), z ? "flag_copy_external_screen_file_result" : "flag_copy_file_result", 0);
            throw th;
        }
    }

    public static void deleteAodRootFile(String str, boolean z) {
        String path;
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "/aod/0/");
        if (z) {
            strM = Bundler$$ExternalSyntheticOutline0.m(str, "/aod/0/external-screen/");
        }
        File file = new File(strM);
        if (file.exists()) {
            Iterator it = ArrayIteratorKt.iterator(file.listFiles());
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (z || file2 == null || (path = file2.getPath()) == null || !StringsKt__StringsKt.contains((CharSequence) path, (CharSequence) "external-screen", false)) {
                    file2.getClass();
                    if (!FilesKt__UtilsKt.deleteRecursively(file2) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "AodProviderObserver-->".concat(file2.getAbsolutePath() + " delete failed"));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01be A[Catch: Exception -> 0x01ba, TRY_LEAVE, TryCatch #14 {Exception -> 0x01ba, blocks: (B:99:0x01b6, B:103:0x01be), top: B:166:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0201 A[Catch: Exception -> 0x01fd, TRY_LEAVE, TryCatch #13 {Exception -> 0x01fd, blocks: (B:118:0x01f9, B:122:0x0201), top: B:164:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0157 A[EDGE_INSN: B:160:0x0157->B:76:0x0157 BREAK  A[LOOP:2: B:66:0x0144->B:190:?], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean copyAodFile(java.lang.String r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.BaseAodProviderObserver.copyAodFile(java.lang.String, boolean):boolean");
    }

    public final void deleteCurrentFolder(String str, boolean z) {
        String string;
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            string = Settings.Secure.getString(this.context.getContentResolver(), "Setting_AodClockModeFolderRamless");
        } else {
            string = Settings.Secure.getString(this.context.getContentResolver(), z ? "Setting_AodExternalScreenClockModeFolder" : "Setting_AodClockModeFolder");
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("currentFolder=", string, " rootPath=", str, "AodProviderObserver-->"));
        }
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            File file = new File(string);
            if (file.exists()) {
                file.delete();
            } else {
                deleteAodRootFile(str, z);
                deleteHandPaintFile(str);
            }
            if (file.mkdirs()) {
                return;
            }
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, string.concat(" mkdirs failed"), null, 8);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("Exception:", e.getMessage()), null, 8);
        }
    }

    public final void deleteHandPaintFile(String str) {
        File parentFile;
        File file = new File(PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(Settings.Secure.getInt(this.context.getContentResolver(), "Setting_AodHandPaintIndex"), str, "/aod/handpaint/"));
        if (file.exists() || (parentFile = file.getParentFile()) == null) {
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(parentFile.listFiles());
        while (it.hasNext()) {
            File file2 = (File) it.next();
            file2.getClass();
            if (!FilesKt__UtilsKt.deleteRecursively(file2) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "AodProviderObserver-->".concat(file2.getAbsolutePath() + " delete failed"));
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public void observe() {
        final int i = 0;
        this.context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("Setting_AodStyleEdited"), true, new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.utils.BaseAodProviderObserver.observe.1
            public final /* synthetic */ BaseAodProviderObserver this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        super.onChange(z);
                        BaseAodProviderObserver.access$updateAodStyleEdited(this.this$0, false);
                        break;
                    default:
                        super.onChange(z);
                        BaseAodProviderObserver.access$updateAodStyleEdited(this.this$0, true);
                        break;
                }
            }
        });
        if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSupportSubDisplay()) {
            final int i2 = 1;
            this.context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("Setting_AodExternalScreenStyleEdited"), true, new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.utils.BaseAodProviderObserver.observe.1
                public final /* synthetic */ BaseAodProviderObserver this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    switch (i2) {
                        case 0:
                            super.onChange(z);
                            BaseAodProviderObserver.access$updateAodStyleEdited(this.this$0, false);
                            break;
                        default:
                            super.onChange(z);
                            BaseAodProviderObserver.access$updateAodStyleEdited(this.this$0, true);
                            break;
                    }
                }
            });
        }
    }
}
