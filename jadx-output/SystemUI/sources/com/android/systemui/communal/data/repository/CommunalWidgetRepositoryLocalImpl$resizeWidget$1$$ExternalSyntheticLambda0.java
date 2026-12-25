package com.android.systemui.communal.data.repository;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Updated spanY of widget ", logMessage.getInt1(), logMessage.getInt2(), " to ", ".");
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Failed reading restore data from disk: ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Restored users map: ", logMessage.getStr1());
            case 3:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Skipped restoring widget (old:", logMessage.getInt1(), logMessage.getInt2(), " new:", ") because it is not registered with host");
            case 4:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Skipped restoring widget ", logMessage.getInt1(), logMessage.getInt2(), " because its user ", " is not registered");
            case 5:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Skipped restoring widget ", logMessage.getInt1(), logMessage.getInt2(), " for now because its new user ", " is secondary. This widget will be bound later.");
            case 6:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Binding secondary user (", int1, int2, ") widget ", IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM.append(str1);
                return sbM.toString();
            case 7:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Deleting widget ", " from host since it has not been restored");
            default:
                return Bundler$$ExternalSyntheticOutline0.m("Updated the order of widget list with ids: ", logMessage.getStr1(), ".");
        }
    }
}
