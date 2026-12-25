package com.oplus.systemui.util;

import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.provider.Settings;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.settings.UserFileManager;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.config.ConfigKt;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsSecondaryDislayObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.CRC32;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsStyleDataUtil {
    private static final String FILE_DATA_ESCAPE = "keyguard_style_personality_data_escape.json";
    private static final String FILE_SECONDARY_DATA_ESCAPE = "keyguard_style_personality_data_secondary_display_escape.json";
    private static final String TAG = "SettingsStyleDataUtil";
    public static volatile boolean debugLog;
    public static final SettingsStyleDataUtil INSTANCE = new SettingsStyleDataUtil();
    private static final ReentrantReadWriteLock fileLock = new ReentrantReadWriteLock();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.util.SettingsStyleDataUtil$getCurrentThemeName$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserFileManager $userFileManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserFileManager userFileManager, Continuation continuation) {
            super(2, continuation);
            this.$userFileManager = userFileManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$userFileManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PersonalityData personalityData;
            KeyguardStyleConfig keyguardStyleConfig;
            String pkg;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            String strLoadStyleDataFile = SettingsStyleDataUtil.loadStyleDataFile(this.$userFileManager, false);
            if (strLoadStyleDataFile == null) {
                return "com.oplus.keyguard.clock.base";
            }
            String str = strLoadStyleDataFile.length() > 0 ? strLoadStyleDataFile : null;
            return (str == null || (personalityData = (PersonalityData) ConfigKt.fromJsonString(PersonalityData.class, str, new SettingsStyleDataUtil$$ExternalSyntheticLambda0(3))) == null || (keyguardStyleConfig = (KeyguardStyleConfig) ConfigKt.fromJsonString(KeyguardStyleConfig.class, personalityData.getStyleData(), new SettingsStyleDataUtil$$ExternalSyntheticLambda0(4))) == null || (pkg = keyguardStyleConfig.getPkg()) == null) ? "com.oplus.keyguard.clock.base" : pkg;
        }
    }

    public static final String changeStyleDataToUnescapeOrEscape(Context context, String str, boolean z) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (z) {
            int i = 0;
            PersonalityData personalityData = (PersonalityData) ConfigKt.fromJsonString(PersonalityData.class, str, new SettingsStyleDataUtil$$ExternalSyntheticLambda0(i));
            if (personalityData == null) {
                personalityData = new PersonalityData(null, 0, 0L, false, false, false, 0, null, null, null, 65535);
            }
            SettingsStyleDataUtil$$ExternalSyntheticLambda1 settingsStyleDataUtil$$ExternalSyntheticLambda1 = new SettingsStyleDataUtil$$ExternalSyntheticLambda1(i);
            settingsStyleDataUtil$$ExternalSyntheticLambda1.f$0 = context;
            VarHandle.storeStoreFence();
            String jsonString = ConfigKt.toJsonString(personalityData, settingsStyleDataUtil$$ExternalSyntheticLambda1);
            return jsonString == null ? str : jsonString;
        }
        int i2 = 1;
        SettingsStyleDataUtil$$ExternalSyntheticLambda1 settingsStyleDataUtil$$ExternalSyntheticLambda12 = new SettingsStyleDataUtil$$ExternalSyntheticLambda1(i2);
        settingsStyleDataUtil$$ExternalSyntheticLambda12.f$0 = context;
        VarHandle.storeStoreFence();
        PersonalityData personalityData2 = (PersonalityData) ConfigKt.fromJsonString(PersonalityData.class, str, settingsStyleDataUtil$$ExternalSyntheticLambda12);
        if (personalityData2 == null) {
            personalityData2 = new PersonalityData(null, 0, 0L, false, false, false, 0, null, null, null, 65535);
        }
        String jsonString2 = ConfigKt.toJsonString(personalityData2, new SettingsStyleDataUtil$$ExternalSyntheticLambda0(i2));
        if (jsonString2 == null) {
            jsonString2 = str;
        }
        PersonalityData personalityData3 = (PersonalityData) ConfigKt.fromJsonString(PersonalityData.class, jsonString2, new SettingsStyleDataUtil$$ExternalSyntheticLambda0(2));
        if (personalityData3 == null) {
            personalityData3 = new PersonalityData(null, 0, 0L, false, false, false, 0, null, null, null, 65535);
        }
        return ConfigKt.toJsonString$default(personalityData3, null, 1, null);
    }

    public static final void dump(PrintWriter printWriter, boolean z, UserFileManager userFileManager) {
        String strLoadStyleDataFile = loadStyleDataFile(userFileManager, z);
        printWriter.println("escapedData isUnescape:" + isUnescape(strLoadStyleDataFile));
        printWriter.println("escapedData:" + strLoadStyleDataFile);
    }

    public static final Object getCurrentThemeName(UserFileManager userFileManager, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(userFileManager, null), continuation);
    }

    public static final boolean getDebugLog() {
        return debugLog;
    }

    public static /* synthetic */ void getDebugLog$annotations() {
    }

    public static final int getUserId() {
        return Process.myUserHandle().isSystem() ? KeyguardUpdateMonitor.getCurrentUser() : UserHandle.myUserId();
    }

    public static final boolean isUnescape(String str) {
        Object objM10817constructorimpl;
        boolean z = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            String strOptString = new JSONObject(str).optString(CommonConstants.STYLE_DATA, "");
            strOptString.getClass();
            if (strOptString.length() != 0) {
                JSONObject jSONObject = new JSONObject(strOptString);
                if (jSONObject.has("widgetStyleConfig") && jSONObject.optJSONObject("widgetStyleConfig") != null) {
                    z = true;
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public static final String loadStyleDataFile(UserFileManager userFileManager, boolean z) {
        Object objM10817constructorimpl;
        String text;
        Object obj = null;
        if (userFileManager == null) {
            KgdLogUtil.i(TAG, "loadStyleDataFile: userFileManager is null");
            return null;
        }
        ReentrantReadWriteLock.ReadLock lock = fileLock.readLock();
        lock.lock();
        try {
            int currentUser = KeyguardUpdateMonitor.getCurrentUser();
            String str = z ? FILE_SECONDARY_DATA_ESCAPE : FILE_DATA_ESCAPE;
            try {
                File file = userFileManager.getFile(str, currentUser);
                if (file.exists()) {
                    text = FilesKt__FileReadWriteKt.readText(file, Charsets.UTF_8);
                    log("loadStyleDataFile: Successfully loaded " + file.getAbsolutePath() + " for user " + currentUser + ", isSecondary:" + z + " \n data:" + text + "}");
                } else {
                    KgdLogUtil.i(TAG, "loadStyleDataFile: File not exists " + file.getAbsolutePath() + " for user " + currentUser);
                    text = null;
                }
                objM10817constructorimpl = Result.m10817constructorimpl(text);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.i(TAG, "loadStyleDataFile failed: fileName=" + str + ", userId=" + currentUser + ", exception: " + thM10818exceptionOrNullimpl.getMessage());
            }
            if (!(objM10817constructorimpl instanceof Result.Failure)) {
                obj = objM10817constructorimpl;
            }
            String str2 = (String) obj;
            lock.unlock();
            return str2;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public static final void log(String str) {
        if (debugLog) {
            KgdLogUtil.i(TAG, str);
        }
    }

    public static final void migrateSettingsDataToFile(Context context, UserFileManager userFileManager) {
        log("migrateSettingsDataToFile");
        if (userFileManager == null) {
            KgdLogUtil.i(TAG, "migrateSettingsDataToFile: userFileManager is null");
            return;
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boolean.TRUE, PersonalityDataSettingsSecondaryDislayObserver.KEYGUARD_STYLE_PERSONALITY_DATA_SECONDARY_DISPLAY_KEY), TuplesKt.to(Boolean.FALSE, PersonalityDataSettingsObserver.KEYGUARD_STYLE_PERSONALITY_DATA_KEY)})) {
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            String str = (String) pair.component2();
            MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
            String systemStringValue = companion.getSystemStringValue(context, str, currentUser);
            String str2 = zBooleanValue ? "secondary" : "primary";
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(currentUser, "migrateSettingsDataToFile, ", str2, " display, userId:", ", data:\n ");
            sbM4621m.append(systemStringValue);
            log(sbM4621m.toString());
            if (systemStringValue != null && systemStringValue.length() != 0) {
                try {
                    if (saveStyleDataFile(context, systemStringValue, userFileManager, null, zBooleanValue)) {
                        companion.setSystemStringValue(context, str, "", currentUser);
                        log("migrateSettingsDataToFile: Successfully migrated and deleted " + str2 + " display data");
                    } else {
                        KgdLogUtil.i(TAG, "migrateSettingsDataToFile: Failed to save " + str2 + " display data to file");
                    }
                } catch (IOException e) {
                    KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("migrateSettingsDataToFile: IOException while migrating ", str2, " display data, exception: ", e.getMessage(), TAG);
                } catch (IllegalArgumentException e2) {
                    KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("migrateSettingsDataToFile: IllegalArgumentException while migrating ", str2, " display data, exception: ", e2.getMessage(), TAG);
                } catch (SecurityException e3) {
                    KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("migrateSettingsDataToFile: SecurityException while migrating ", str2, " display data, exception: ", e3.getMessage(), TAG);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081 A[Catch: all -> 0x007f, TryCatch #1 {all -> 0x007f, blocks: (B:21:0x006c, B:23:0x0072, B:25:0x0078, B:32:0x008c, B:34:0x0091, B:35:0x0099, B:28:0x0081, B:31:0x0089), top: B:43:0x006c }] */
    /* renamed from: saveSingleFile-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10603saveSingleFile0E7RQCE(java.lang.String r7, java.lang.String r8, java.io.File r9) {
        /*
            java.lang.String r0 = "Failed to rename temp file to "
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r9.getParent()
            java.lang.String r3 = r9.getName()
            java.lang.String r4 = ".tmp"
            java.lang.String r3 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r3, r4)
            r1.<init>(r2, r3)
            boolean r2 = r9.exists()
            r3 = 0
            if (r2 == 0) goto L35
            java.io.File r2 = new java.io.File
            java.lang.String r4 = r9.getParent()
            java.lang.String r5 = r9.getName()
            java.lang.String r6 = ".bak"
            java.lang.String r5 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r5, r6)
            r2.<init>(r4, r5)
            r4 = 1
            r5 = 4
            kotlin.io.FilesKt__UtilsKt.copyTo$default(r9, r2, r4, r5)
            goto L36
        L35:
            r2 = r3
        L36:
            if (r7 != 0) goto L3d
            java.lang.String r7 = ""
            goto L3d
        L3b:
            r7 = move-exception
            goto L5c
        L3d:
            java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L3b
            kotlin.io.FilesKt__FileReadWriteKt.writeText(r1, r7, r4)     // Catch: java.lang.Throwable -> L3b
            boolean r7 = r1.renameTo(r9)     // Catch: java.lang.Throwable -> L3b
            if (r7 == 0) goto L52
            if (r2 == 0) goto L4d
            r2.delete()     // Catch: java.lang.Throwable -> L3b
        L4d:
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r9)     // Catch: java.lang.Throwable -> L3b
            goto L64
        L52:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r0.concat(r8)     // Catch: java.lang.Throwable -> L3b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            throw r7     // Catch: java.lang.Throwable -> L3b
        L5c:
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)
        L64:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r7)
            if (r0 == 0) goto Lb9
            if (r2 == 0) goto L81
            boolean r0 = r2.exists()     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L81
            boolean r0 = r9.exists()     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L81
            r9.delete()     // Catch: java.lang.Throwable -> L7f
            r2.renameTo(r9)     // Catch: java.lang.Throwable -> L7f
            goto L8c
        L7f:
            r9 = move-exception
            goto L9e
        L81:
            boolean r0 = r9.exists()     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L8c
            if (r2 != 0) goto L8c
            r9.delete()     // Catch: java.lang.Throwable -> L7f
        L8c:
            r1.delete()     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L99
            boolean r9 = r2.delete()     // Catch: java.lang.Throwable -> L7f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L7f
        L99:
            java.lang.Object r9 = kotlin.Result.m10817constructorimpl(r3)     // Catch: java.lang.Throwable -> L7f
            goto La6
        L9e:
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m10817constructorimpl(r9)
        La6:
            java.lang.Throwable r9 = kotlin.Result.m10818exceptionOrNullimpl(r9)
            if (r9 == 0) goto Lb9
            java.lang.String r9 = r9.getMessage()
            java.lang.String r0 = ", exception: "
            java.lang.String r1 = "SettingsStyleDataUtil"
            java.lang.String r2 = "Rollback failed for "
            com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m(r2, r8, r0, r9, r1)
        Lb9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.util.SettingsStyleDataUtil.m10603saveSingleFile0E7RQCE(java.lang.String, java.lang.String, java.io.File):java.lang.Object");
    }

    public static final boolean saveStyleDataFile(Context context, String str, UserFileManager userFileManager, Integer num, boolean z) {
        String strValueOf;
        boolean z2;
        int i = 0;
        if (userFileManager == null) {
            KgdLogUtil.i(TAG, "saveStyleDataFile: userFileManager is null");
            return false;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = fileLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        if (str != null) {
            try {
                if (isUnescape(str)) {
                    log("saveStyleDataFile: escapeStyleData is not escaped format, converting to escaped format");
                    String strChangeStyleDataToUnescapeOrEscape = changeStyleDataToUnescapeOrEscape(context, str, false);
                    if (strChangeStyleDataToUnescapeOrEscape != null) {
                        str = strChangeStyleDataToUnescapeOrEscape;
                    }
                }
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
        log("saveStyleDataFile escapeStyleData:" + str + ",userIdPara=" + num);
        int iIntValue = num != null ? num.intValue() : KeyguardUpdateMonitor.getCurrentUser();
        String str2 = z ? FILE_SECONDARY_DATA_ESCAPE : FILE_DATA_ESCAPE;
        File file = userFileManager.getFile(str2, iIntValue);
        Object objM10603saveSingleFile0E7RQCE = m10603saveSingleFile0E7RQCE(str, str2, file);
        if (objM10603saveSingleFile0E7RQCE instanceof Result.Failure) {
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10603saveSingleFile0E7RQCE);
            KgdLogUtil.i(TAG, "saveStyleDataFile failed: userId=" + iIntValue + ", escape file save failed, exception: " + (thM10818exceptionOrNullimpl != null ? thM10818exceptionOrNullimpl.getMessage() : null));
            z2 = false;
        } else {
            if (str == null || str.length() == 0) {
                strValueOf = "0";
            } else {
                CRC32 crc32 = new CRC32();
                crc32.update(str.getBytes(Charsets.UTF_8));
                strValueOf = String.valueOf(crc32.getValue());
            }
            Settings.System.putStringForUser(context.getContentResolver(), z ? PersonalityDataSettingsSecondaryDislayObserver.KEY_SECONDARY_PERSONALITY_DATA_STATE : PersonalityDataSettingsObserver.KEY_PERSONALITY_DATA_STATE, strValueOf, iIntValue);
            log("saveStyleDataFile: Successfully saved escape file for user " + iIntValue + ", escapeFile path = " + file.getAbsolutePath());
            z2 = true;
        }
        return z2;
    }

    public static final void setDebugLog(boolean z) {
        debugLog = z;
    }
}
