package com.android.systemui.communal;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.communal.CommunalBackupRestoreStartable;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalBackupRestoreStartable$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                CommunalBackupRestoreStartable.Companion companion = CommunalBackupRestoreStartable.Companion;
                return FileProvider$$ExternalSyntheticOutline0.m("On old to new widget ids mapping updated: ", logMessage.getStr1());
            default:
                CommunalBackupRestoreStartable.Companion companion2 = CommunalBackupRestoreStartable.Companion;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("User setup complete: ", logMessage.getBool1());
        }
    }
}
