package com.android.systemui.qs.tiles.base.shared.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileLogger {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG_FORMAT_PREFIX = "QSLog_tile_";
    private final LogBufferFactory factory;
    private final Map<TileSpec, LogBuffer> logBufferCache;
    private final StatusBarStateController mStatusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QSTileLogger(Map<TileSpec, LogBuffer> map, LogBufferFactory logBufferFactory, StatusBarStateController statusBarStateController) {
        this.factory = logBufferFactory;
        this.mStatusBarStateController = statusBarStateController;
        this.logBufferCache = MapsKt__MapsKt.toMutableMap(map);
    }

    public static String getLogTag(TileSpec tileSpec) {
        return FileProvider$$ExternalSyntheticOutline0.m("QSLog_tile__", tileSpec.getSpec());
    }

    public static String toLogString(QSTileState qSTileState) {
        CharSequence label = qSTileState.getLabel();
        QSTileState.ActivationState activationState = qSTileState.getActivationState();
        CharSequence secondaryLabel = qSTileState.getSecondaryLabel();
        CharSequence contentDescription = qSTileState.getContentDescription();
        CharSequence stateDescription = qSTileState.getStateDescription();
        return "[label=" + ((Object) label) + ", state=" + activationState + ", s_label=" + ((Object) secondaryLabel) + ", cd=" + ((Object) contentDescription) + ", sd=" + ((Object) stateDescription) + ", svi=" + qSTileState.getSideViewIcon() + ", enabled=" + qSTileState.getEnabledState() + ", a11y=" + qSTileState.getExpandedAccessibilityClassName() + "]";
    }

    public final LogBuffer getLogBuffer(TileSpec tileSpec) {
        LogBuffer logBuffer;
        synchronized (this.logBufferCache) {
            try {
                Map<TileSpec, LogBuffer> map = this.logBufferCache;
                LogBuffer logBufferCreate$default = map.get(tileSpec);
                if (logBufferCreate$default == null) {
                    logBufferCreate$default = LogBufferFactory.create$default(this.factory, getLogTag(tileSpec), 25, false, null, 24);
                    map.put(tileSpec, logBufferCreate$default);
                }
                logBuffer = logBufferCreate$default;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logBuffer;
    }

    public final void logCustomTileUserActionDelivered(TileSpec tileSpec) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logError(TileSpec tileSpec, String str, Throwable th) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.ERROR;
        KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10();
        keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(logTag, logLevel, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10, th));
    }

    public final void logForceUpdate(TileSpec tileSpec) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logInfo(TileSpec tileSpec, String str) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.INFO;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInitialRequest(TileSpec tileSpec) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null));
    }

    public final <T> void logStateUpdate(TileSpec tileSpec, QSTileState qSTileState, T t) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(toLogString(qSTileState));
        logMessageObtain.setStr2(StringsKt___StringsKt.take(String.valueOf(t), 50));
        logBuffer.commit(logMessageObtain);
    }

    public final void logUserAction(QSTileUserAction qSTileUserAction, TileSpec tileSpec, boolean z, boolean z2) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(toLogString(qSTileUserAction));
        logMessageObtain.setInt1(this.mStatusBarStateController.getState());
        logMessageObtain.setBool1(z2);
        logMessageObtain.setBool2(z);
        logBuffer.commit(logMessageObtain);
    }

    public final <T> void logUserActionPipeline(TileSpec tileSpec, QSTileUserAction qSTileUserAction, QSTileState qSTileState, T t) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(toLogString(qSTileUserAction));
        logMessageObtain.setStr2(toLogString(qSTileState));
        logMessageObtain.setStr3(StringsKt___StringsKt.take(String.valueOf(t), 50));
        logBuffer.commit(logMessageObtain);
    }

    public final void logUserActionRejectedByFalsing(QSTileUserAction qSTileUserAction, TileSpec tileSpec) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(toLogString(qSTileUserAction));
        logBuffer.commit(logMessageObtain);
    }

    public final void logUserActionRejectedByPolicy(QSTileUserAction qSTileUserAction, TileSpec tileSpec, String str) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.DEBUG;
        QSTileLogger$$ExternalSyntheticLambda1 qSTileLogger$$ExternalSyntheticLambda1 = new QSTileLogger$$ExternalSyntheticLambda1();
        qSTileLogger$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(toLogString(qSTileUserAction));
        logBuffer.commit(logMessageObtain);
    }

    public final void logWarning(TileSpec tileSpec, String str) {
        LogBuffer logBuffer = getLogBuffer(tileSpec);
        String logTag = getLogTag(tileSpec);
        LogLevel logLevel = LogLevel.WARNING;
        QSTileLogger$$ExternalSyntheticLambda0 qSTileLogger$$ExternalSyntheticLambda0 = new QSTileLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(logTag, logLevel, qSTileLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public static String toLogString(QSTileUserAction qSTileUserAction) {
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            return "click";
        }
        if (qSTileUserAction instanceof QSTileUserAction.ToggleClick) {
            return "toggle click";
        }
        if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            return "long click";
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
