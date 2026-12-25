package com.android.systemui.statusbar.notification.interruption;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        str = "suppressed";
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Silent system server update during heads up: ", logMessage.getStr1());
            case 1:
                if (logMessage.getBool1()) {
                    str = DeviceBasedSatelliteInteractor.COL_ALLOWED;
                } else if (logMessage.getBool2()) {
                    str = "suppressed only by DND";
                }
                return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("FSI ", str, IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr1(), " (key="), logMessage.getStr2(), ")");
            case 2:
                return Fragment$5$$ExternalSyntheticOutline0.m(" (key=", logMessage.getStr3(), ")", FontRequest$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " ", logMessage.getBool1() ? DeviceBasedSatelliteInteractor.COL_ALLOWED : "suppressed", IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2()));
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Cooldown enabled: ", logMessage.getBool1());
            case 4:
                return "HUN feature is now ".concat(logMessage.getBool1() ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled");
            default:
                return "dismissing all HUNs since feature was disabled";
        }
    }
}
