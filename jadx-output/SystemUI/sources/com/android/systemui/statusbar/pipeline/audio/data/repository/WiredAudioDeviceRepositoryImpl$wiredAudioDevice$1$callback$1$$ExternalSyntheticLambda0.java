package com.android.systemui.statusbar.pipeline.audio.data.repository;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                str1 = logMessage.getStr1();
                str = "onAudioDevicesChanged: ";
                break;
            default:
                str1 = logMessage.getStr1();
                str = "onAudioDevicesRemoved: ";
                break;
        }
        return FileProvider$$ExternalSyntheticOutline0.m(str, str1);
    }
}
