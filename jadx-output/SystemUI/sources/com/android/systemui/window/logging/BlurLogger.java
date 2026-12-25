package com.android.systemui.window.logging;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.window.shared.model.BlurEffect;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BlurLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WindowBackgroundBlur";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BlurLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logRequestWindowBackgroundBlur(SceneKey sceneKey, Set<OverlayKey> set, BlurEffect blurEffect, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BlurLogger$$ExternalSyntheticLambda0 blurLogger$$ExternalSyntheticLambda0 = new BlurLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, blurLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(sceneKey.toString());
        logMessageObtain.setStr2(set.toString());
        logMessageObtain.setDouble1(blurEffect.getRadius());
        logMessageObtain.setStr3(String.valueOf(blurEffect.getScale()));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSkipApplyBlur(BlurEffect blurEffect, boolean z, BlurEffect blurEffect2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BlurLogger$$ExternalSyntheticLambda0 blurLogger$$ExternalSyntheticLambda0 = new BlurLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, blurLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(blurEffect.getRadius());
        logMessageObtain.setStr3(String.valueOf(blurEffect.getScale()));
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(blurEffect2.toString());
        logBuffer.commit(logMessageObtain);
    }
}
