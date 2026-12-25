package com.android.systemui.mediaprojection.data.repository;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Requesting MediaProjectionManager#stopActiveProjection";
            case 1:
                int i = MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1.$r8$clinit;
                return "Callback#onStop";
            case 2:
                int i2 = MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1.$r8$clinit;
                return "Callback#onStart";
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Callback#onMediaProjectionEvent : ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Callback#onSessionSet: ", logMessage.getStr1());
            case 5:
                return "Successfully switched projected task";
            default:
                return "Failed to switch projected task";
        }
    }
}
