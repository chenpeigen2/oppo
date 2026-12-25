package com.android.systemui.communal.shared.log;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSceneLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CommunalSceneLogger";
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CommunalSceneLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logSceneChangeCommitted(SceneKey sceneKey, SceneKey sceneKey2) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        CommunalSceneLogger$$ExternalSyntheticLambda0 communalSceneLogger$$ExternalSyntheticLambda0 = new CommunalSceneLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, communalSceneLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(sceneKey.toString());
        logMessageObtain.setStr2(sceneKey2.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneChangeRejection(ContentKey contentKey, ContentKey contentKey2, String str, String str2) {
        String debugName;
        String debugName2;
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        CommunalSceneLogger$$ExternalSyntheticLambda0 communalSceneLogger$$ExternalSyntheticLambda0 = new CommunalSceneLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, communalSceneLogger$$ExternalSyntheticLambda0, null);
        String str3 = "<none>";
        if (contentKey == null || (debugName = contentKey.getDebugName()) == null) {
            debugName = "<none>";
        }
        if (contentKey2 != null && (debugName2 = contentKey2.getDebugName()) != null) {
            str3 = debugName2;
        }
        logMessageObtain.setStr1(debugName + " → " + str3);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setStr3(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneChangeRequested(SceneKey sceneKey, SceneKey sceneKey2, String str, boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        CommunalSceneLogger$$ExternalSyntheticLambda3 communalSceneLogger$$ExternalSyntheticLambda3 = new CommunalSceneLogger$$ExternalSyntheticLambda3();
        communalSceneLogger$$ExternalSyntheticLambda3.f$0 = z;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, communalSceneLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(sceneKey.toString());
        logMessageObtain.setStr2(sceneKey2.toString());
        logMessageObtain.setStr3(str);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneTransition(ObservableTransitionState observableTransitionState) {
        if (observableTransitionState instanceof ObservableTransitionState.Transition) {
            LogBuffer logBuffer = this.logBuffer;
            LogLevel logLevel = LogLevel.INFO;
            CommunalSceneLogger$$ExternalSyntheticLambda0 communalSceneLogger$$ExternalSyntheticLambda0 = new CommunalSceneLogger$$ExternalSyntheticLambda0(1);
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, communalSceneLogger$$ExternalSyntheticLambda0, null);
            ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
            logMessageObtain.setStr1(transition.getFromContent().toString());
            logMessageObtain.setStr2(transition.getToContent().toString());
            logBuffer.commit(logMessageObtain);
            return;
        }
        if (!(observableTransitionState instanceof ObservableTransitionState.Idle)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        LogBuffer logBuffer2 = this.logBuffer;
        LogLevel logLevel2 = LogLevel.INFO;
        CommunalSceneLogger$$ExternalSyntheticLambda0 communalSceneLogger$$ExternalSyntheticLambda02 = new CommunalSceneLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain2 = logBuffer2.obtain(TAG, logLevel2, communalSceneLogger$$ExternalSyntheticLambda02, null);
        logMessageObtain2.setStr1(((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene().toString());
        logBuffer2.commit(logMessageObtain2);
    }
}
