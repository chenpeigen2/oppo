package com.android.systemui.dreams;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamLogger extends Logger {
    public DreamLogger(MessageBuffer messageBuffer, String str) {
        super(messageBuffer, str);
    }

    public final void logAddComplication(String str) {
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(6);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        getBuffer().commit(logMessageObtain);
    }

    public final void logIgnoreAddComplication(String str, String str2) {
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(8);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        getBuffer().commit(logMessageObtain);
    }

    public final void logIgnoreRemoveComplication(String str, String str2) {
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(11);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        getBuffer().commit(logMessageObtain);
    }

    public final void logRemoveComplication(String str) {
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        getBuffer().commit(logMessageObtain);
    }

    public final void logShowOrHideStatusBarItem(boolean z, String str) {
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(7);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(str);
        getBuffer().commit(logMessageObtain);
    }
}
