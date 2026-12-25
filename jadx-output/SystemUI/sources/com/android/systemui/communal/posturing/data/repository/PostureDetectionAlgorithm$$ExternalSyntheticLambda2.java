package com.android.systemui.communal.posturing.data.repository;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.communal.posturing.data.repository.PostureDetectionAlgorithm;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostureDetectionAlgorithm$$ExternalSyntheticLambda2 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        PostureDetectionAlgorithm.Companion companion = PostureDetectionAlgorithm.Companion;
        String str1 = logMessage.getStr1();
        String str2 = logMessage.getStr2();
        Object obj2 = OrientationState.getEntries().get(logMessage.getInt1());
        int int2 = logMessage.getInt2();
        String str3 = logMessage.getStr3();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("stationary=", str1, " postured=", str2, " orientation=");
        sbM.append(obj2);
        sbM.append(" numSamples=");
        sbM.append(int2);
        sbM.append(" ");
        sbM.append(str3);
        return sbM.toString();
    }
}
