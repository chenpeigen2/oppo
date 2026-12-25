package com.oplus.utrace.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UtilsKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = "UTrace.Lib.Utils";
    private static volatile String processName = "";
    private static final AtomicLong previousTransformLogWindow = new AtomicLong(0);
    private static final String dexFileName = getDexFileName();
    private static volatile String logSuffix = generateLogSuffix();

    public static final boolean checkIntent(Intent intent) {
        Object objM10817constructorimpl;
        try {
            intent.getBooleanExtra("check_intent", false);
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            intent.replaceExtras((Bundle) null);
            Logs.INSTANCE.w(TAG, "checkIntent() exception=" + thM10818exceptionOrNullimpl + " intent=" + intent);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public static final String generateLogSuffix() {
        String[] strArr = {dexFileName, processName, "1.4.18-f23f716"};
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 3) {
            String str = strArr[i];
            i++;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                arrayList.add(str);
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, null, 62);
        if (StringsKt__StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = null;
        }
        if (strJoinToString$default == null) {
            return null;
        }
        return "[" + strJoinToString$default + ']';
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    private static final String getCurrentDexFileName() {
        try {
            Logs logs = Logs.INSTANCE;
            ClassLoader classLoader = logs.getClass().getClassLoader();
            if (logs.getDebuggable()) {
                logs.d(TAG, Intrinsics.stringPlus(classLoader, "getCurrentDexFileName() classLoader="));
            }
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            String firstDexFileNameFromPathList = getFirstDexFileNameFromPathList(declaredField.get(classLoader));
            if (logs.getDebuggable()) {
                logs.d(TAG, Intrinsics.stringPlus(firstDexFileNameFromPathList, "getCurrentDexFileName() result="));
            }
            return firstDexFileNameFromPathList;
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return null;
            }
            Logs logs2 = Logs.INSTANCE;
            if (!logs2.getDebuggable()) {
                return null;
            }
            logs2.d(TAG, Intrinsics.stringPlus(thM.getMessage(), "getCurrentDexFileName() exception="), thM);
            return null;
        }
    }

    private static final String getDexFileName() {
        String name;
        String currentDexFileName = getCurrentDexFileName();
        if (currentDexFileName == null || (name = new File(currentDexFileName).getName()) == null) {
            return null;
        }
        return StringsKt__StringsJVMKt.endsWith(name, ".apk", false) ? LayoutNode$$ExternalSyntheticOutline0.m(4, 0, name) : name;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getFirstDexFileNameFromPathList(java.lang.Object r5) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.Class r1 = r5.getClass()
            java.lang.String r2 = "dexElements"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)
            r2 = 1
            r1.setAccessible(r2)
            java.lang.Object r5 = r1.get(r5)
            boolean r1 = r5 instanceof java.lang.Object[]
            if (r1 == 0) goto L1d
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            goto L1e
        L1d:
            r5 = r0
        L1e:
            com.oplus.utrace.utils.Logs r1 = com.oplus.utrace.utils.Logs.INSTANCE
            boolean r3 = r1.getDebuggable()
            if (r3 == 0) goto L35
            java.lang.String r3 = "getFirstDexFileNameFromPathList() dexElements="
            java.lang.String r4 = kotlin.collections.ArraysKt__ArraysKt.contentDeepToString(r5)
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.stringPlus(r4, r3)
            java.lang.String r4 = "UTrace.Lib.Utils"
            r1.d(r4, r3)
        L35:
            if (r5 != 0) goto L38
            return r0
        L38:
            java.util.List r5 = kotlin.collections.ArraysKt___ArraysKt.filterNotNull(r5)
            if (r5 != 0) goto L3f
            return r0
        L3f:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L45:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L8e
            java.lang.Object r1 = r5.next()
            java.lang.Class r3 = r1.getClass()
            java.lang.String r4 = "dexFile"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)
            r3.setAccessible(r2)
            java.lang.Object r1 = r3.get(r1)
            if (r1 != 0) goto L64
        L62:
            r1 = r0
            goto L8b
        L64:
            java.lang.Class r3 = r1.getClass()
            java.lang.String r4 = "mFileName"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)
            r3.setAccessible(r2)
            java.lang.Object r1 = r3.get(r1)
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L7c
            java.lang.String r1 = (java.lang.String) r1
            goto L7d
        L7c:
            r1 = r0
        L7d:
            if (r1 != 0) goto L80
            goto L62
        L80:
            java.io.File r3 = new java.io.File
            r3.<init>(r1)
            boolean r3 = r3.isFile()
            if (r3 == 0) goto L62
        L8b:
            if (r1 == 0) goto L45
            return r1
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.utils.UtilsKt.getFirstDexFileNameFromPathList(java.lang.Object):java.lang.String");
    }

    public static final String getProcessName(Context context) {
        if (processName.length() == 0) {
            processName = Application.getProcessName();
            logSuffix = generateLogSuffix();
        }
        return processName;
    }

    public static final void submitSafe(ExecutorService executorService, Runnable runnable) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(executorService.submit(runnable));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.w(TAG, Intrinsics.stringPlus(thM10818exceptionOrNullimpl, "submitSafe() exception="));
    }

    public static final String transformLogMessage(String str) {
        String str2 = logSuffix;
        if (str2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 500;
            if (previousTransformLogWindow.getAndSet(jCurrentTimeMillis) == jCurrentTimeMillis) {
                str2 = null;
            }
            if (str2 != null) {
                return str + ' ' + str2;
            }
        }
        return str;
    }
}
