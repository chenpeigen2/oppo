package com.android.systemui.communal.domain.interactor;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Requesting keyguard transition ", str1, " -> ", str2, IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM.append(str3);
                return sbM.toString();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Finishing current keyguard transition: ", logMessage.getStr1());
        }
    }
}
