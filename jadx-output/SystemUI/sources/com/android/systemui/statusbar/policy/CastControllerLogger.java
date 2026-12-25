package com.android.systemui.statusbar.policy;

import android.media.MediaRouter;
import android.media.projection.MediaProjectionInfo;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CastControllerLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CastController";
    private final LogBuffer logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String toLogString(MediaRouter.RouteInfo routeInfo) {
            if (routeInfo == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(routeInfo.getName());
            sb.append('/');
            sb.append(routeInfo.getDescription());
            sb.append('@');
            sb.append(routeInfo.getDeviceAddress());
            sb.append(",status=");
            sb.append(routeInfo.getStatus());
            if (routeInfo.isDefault()) {
                sb.append(",default");
            }
            if (routeInfo.isEnabled()) {
                sb.append(",enabled");
            }
            if (routeInfo.isConnecting()) {
                sb.append(",connecting");
            }
            if (routeInfo.isSelected()) {
                sb.append(",selected");
            }
            sb.append(",id=");
            sb.append(routeInfo.getTag());
            return sb.toString();
        }
    }

    public CastControllerLogger(LogBuffer logBuffer) {
        this.logger = logBuffer;
    }

    public static final String toLogString(MediaRouter.RouteInfo routeInfo) {
        return Companion.toLogString(routeInfo);
    }

    public final LogBuffer getLogger() {
        return this.logger;
    }

    public final void log(String str, LogLevel logLevel, Function1 function1, Function1 function12, Throwable th) {
        LogBuffer logger = getLogger();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logger.obtain(str, logLevel, function12, th);
        function1.invoke(logMessageObtain);
        logger.commit(logMessageObtain);
    }

    public final void logDiscovering(boolean z) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRouteAdded(MediaRouter.RouteInfo routeInfo) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logBuffer.commit(logMessageObtain);
    }

    public final void logRouteChanged(MediaRouter.RouteInfo routeInfo) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logBuffer.commit(logMessageObtain);
    }

    public final void logRouteRemoved(MediaRouter.RouteInfo routeInfo) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logBuffer.commit(logMessageObtain);
    }

    public final void logRouteSelected(MediaRouter.RouteInfo routeInfo, int i) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRouteUnselected(MediaRouter.RouteInfo routeInfo, int i) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetProjection(MediaProjectionInfo mediaProjectionInfo, MediaProjectionInfo mediaProjectionInfo2) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(mediaProjectionInfo));
        logMessageObtain.setStr2(String.valueOf(mediaProjectionInfo2));
        logBuffer.commit(logMessageObtain);
    }

    public final void logStartCasting(MediaRouter.RouteInfo routeInfo) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Companion.toLogString(routeInfo));
        logBuffer.commit(logMessageObtain);
    }

    public final void logStopCasting(boolean z) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStopCastingMediaRouter() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logStopCastingNoProjection(MediaProjectionInfo mediaProjectionInfo) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.WARNING;
        CastControllerLogger$$ExternalSyntheticLambda0 castControllerLogger$$ExternalSyntheticLambda0 = new CastControllerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, castControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(mediaProjectionInfo.toString());
        logBuffer.commit(logMessageObtain);
    }
}
