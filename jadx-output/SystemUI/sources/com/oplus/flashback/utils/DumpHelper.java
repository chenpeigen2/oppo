package com.oplus.flashback.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DumpHelper {
    public static Context context;
    public static final DumpHelper INSTANCE = new DumpHelper();
    private static final Lazy packageInfo$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashback.utils.DumpHelper$packageInfo$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Context context2 = DumpHelper.context;
            if (context2 == null) {
                context2 = null;
            }
            PackageManager packageManager = context2.getPackageManager();
            Context context3 = DumpHelper.context;
            return packageManager.getPackageInfo((context3 != null ? context3 : null).getPackageName(), 0);
        }
    });
    private static final ConcurrentHashMap<String, IDumper> dumpers = new ConcurrentHashMap<>();

    private final PackageInfo getPackageInfo() {
        return (PackageInfo) packageInfo$delegate.getValue();
    }

    public static final void registerDumper(String str, IDumper iDumper) {
        dumpers.put(str, iDumper);
    }

    public static String unitFormat(long j) {
        return (0 > j || j >= 10) ? String.valueOf(j) : MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.io.FileDescriptor r9, java.io.PrintWriter r10, java.lang.String[] r11) throws java.lang.NumberFormatException, android.provider.Settings.SettingNotFoundException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.utils.DumpHelper.dump(java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void initEnv(Context context2) {
        context = context2;
    }

    public final String toUnitTime(long j) {
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = j2 % 3600;
        return (j3 / 24) + "d " + unitFormat(j3 % 24) + ':' + unitFormat(j4 / 60) + ':' + unitFormat(j4 % 60);
    }

    public final void unregisterDumper(String str) {
        dumpers.remove(str);
    }

    public final void versionInfo(PrintWriter printWriter) {
        printWriter.println("app version: " + getPackageInfo().versionName);
        printWriter.println("app version code: " + getPackageInfo().getLongVersionCode());
        printWriter.println("\nFlashViewsService");
        printWriter.println("  Build Type: release");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "  Build Version: release", "  Version: 15.0.1.51", "\nFlashViewsService SDK: ", "  Build Type: release");
        printWriter.println("  Build Version: release");
        printWriter.println("  Version: 1.1.0-SNAPSHOT");
    }
}
