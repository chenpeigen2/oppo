package com.android.systemui.log;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.Message;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerLogger {
    private final LogBuffer buffer;

    public BouncerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void bindingBouncerMessageView() {
        this.buffer.log("BouncerLog", LogLevel.DEBUG, "Binding BouncerMessageView", (Throwable) null);
    }

    public final void bouncerMessageUpdated(BouncerMessageModel bouncerMessageModel) {
        Message secondaryMessage;
        Message secondaryMessage2;
        Integer messageResId;
        Message message;
        Message message2;
        Integer messageResId2;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BouncerLogger$$ExternalSyntheticLambda0 bouncerLogger$$ExternalSyntheticLambda0 = new BouncerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        String message3 = null;
        LogMessage logMessageObtain = logBuffer.obtain("BouncerLog", logLevel, bouncerLogger$$ExternalSyntheticLambda0, null);
        int iIntValue = -1;
        logMessageObtain.setInt1((bouncerMessageModel == null || (message2 = bouncerMessageModel.getMessage()) == null || (messageResId2 = message2.getMessageResId()) == null) ? -1 : messageResId2.intValue());
        logMessageObtain.setStr1((bouncerMessageModel == null || (message = bouncerMessageModel.getMessage()) == null) ? null : message.getMessage());
        if (bouncerMessageModel != null && (secondaryMessage2 = bouncerMessageModel.getSecondaryMessage()) != null && (messageResId = secondaryMessage2.getMessageResId()) != null) {
            iIntValue = messageResId.intValue();
        }
        logMessageObtain.setInt2(iIntValue);
        if (bouncerMessageModel != null && (secondaryMessage = bouncerMessageModel.getSecondaryMessage()) != null) {
            message3 = secondaryMessage.getMessage();
        }
        logMessageObtain.setStr2(message3);
        logBuffer.commit(logMessageObtain);
    }

    public final void interestedStateChanged(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BouncerLogger$$ExternalSyntheticLambda0 bouncerLogger$$ExternalSyntheticLambda0 = new BouncerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BouncerLog", logLevel, bouncerLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void startBouncerMessageInteractor() {
        this.buffer.log("BouncerLog", LogLevel.DEBUG, "Starting BouncerMessageInteractor.bouncerMessage collector", (Throwable) null);
    }
}
