package com.android.systemui.common.data.repository;

import com.android.systemui.common.shared.model.PackageChangeModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.oplus.compatui.FantasyWindowDBConstants;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageUpdateLogger {
    private final LogBuffer buffer;

    public PackageUpdateLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logChange(PackageChangeModel packageChangeModel) {
        String str;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PackageUpdateLogger$$ExternalSyntheticLambda0 packageUpdateLogger$$ExternalSyntheticLambda0 = new PackageUpdateLogger$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PackageChangeRepoLog", logLevel, packageUpdateLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(packageChangeModel.getPackageName());
        if (packageChangeModel instanceof PackageChangeModel.Installed) {
            str = FantasyWindowDBConstants.ClientField.PKG_INSTALLED;
        } else if (packageChangeModel instanceof PackageChangeModel.Uninstalled) {
            str = "uninstalled";
        } else if (packageChangeModel instanceof PackageChangeModel.UpdateStarted) {
            str = "started updating";
        } else if (packageChangeModel instanceof PackageChangeModel.UpdateFinished) {
            str = "finished updating";
        } else {
            if (!(packageChangeModel instanceof PackageChangeModel.Changed)) {
                if (packageChangeModel instanceof PackageChangeModel.Empty) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(packageChangeModel, "Unexpected empty value: ");
                    return;
                } else {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
            }
            str = "changed";
        }
        logMessageObtain.setStr2(str);
        logMessageObtain.setInt1(packageChangeModel.getPackageUid());
        logBuffer.commit(logMessageObtain);
    }
}
