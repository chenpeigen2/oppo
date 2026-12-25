package com.android.systemui.statusbar.pipeline.shared;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ConnectivityInputLogger {
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger$logConnectionsChanged$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((DefaultConnectionModel) this.receiver).messagePrinter((LogMessage) obj);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger$logDefaultConnectionsChanged$2, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C16612 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((DefaultConnectionModel) this.receiver).messagePrinter((LogMessage) obj);
        }
    }

    public ConnectivityInputLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logConnectionsChanged(DefaultConnectionModel defaultConnectionModel) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1, defaultConnectionModel, DefaultConnectionModel.class, "messagePrinter", "messagePrinter(Lcom/android/systemui/log/core/LogMessage;)Ljava/lang/String;", 0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", logLevel, anonymousClass2, null);
        defaultConnectionModel.messageInitializer(logMessageObtain);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDefaultConnectionsChanged(DefaultConnectionModel defaultConnectionModel) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        C16612 c16612 = new C16612(1, defaultConnectionModel, DefaultConnectionModel.class, "messagePrinter", "messagePrinter(Lcom/android/systemui/log/core/LogMessage;)Ljava/lang/String;", 0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", logLevel, c16612, null);
        defaultConnectionModel.messageInitializer(logMessageObtain);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        LoggerHelper.INSTANCE.logOnCapabilitiesChanged(this.buffer, "ConnectivityInputLogger", network, networkCapabilities, true);
    }

    public final void logOnDefaultCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        LoggerHelper.INSTANCE.logOnCapabilitiesChanged(this.buffer, "ConnectivityInputLogger", network, networkCapabilities, true);
    }

    public final void logOnDefaultLost(Network network) {
        LoggerHelper.INSTANCE.logOnLost(this.buffer, "ConnectivityInputLogger", network, true);
    }

    public final void logOnLost(Network network) {
        LoggerHelper.INSTANCE.logOnLost(this.buffer, "ConnectivityInputLogger", network, true);
    }

    public final void logTuningChanged(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ConnectivityInputLogger$$ExternalSyntheticLambda0 connectivityInputLogger$$ExternalSyntheticLambda0 = new ConnectivityInputLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", logLevel, connectivityInputLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logVcnSubscriptionId(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ConnectivityInputLogger$$ExternalSyntheticLambda0 connectivityInputLogger$$ExternalSyntheticLambda0 = new ConnectivityInputLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", logLevel, connectivityInputLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
