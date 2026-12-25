package com.android.systemui.common.data.repository;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.common.data.repository.PackageInstallerMonitor;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PackageInstallerMonitor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                PackageInstallerMonitor.Companion companion = PackageInstallerMonitor.Companion;
                int1 = logMessage.getInt1();
                str = "session badging changed ";
                break;
            case 1:
                PackageInstallerMonitor.Companion companion2 = PackageInstallerMonitor.Companion;
                int1 = logMessage.getInt1();
                str = "session finished ";
                break;
            default:
                PackageInstallerMonitor.Companion companion3 = PackageInstallerMonitor.Companion;
                int1 = logMessage.getInt1();
                str = "session created ";
                break;
        }
        return ListPopupWindow$$ExternalSyntheticOutline0.m(int1, str);
    }
}
