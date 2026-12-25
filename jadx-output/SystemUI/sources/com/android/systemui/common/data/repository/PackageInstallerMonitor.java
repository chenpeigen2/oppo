package com.android.systemui.common.data.repository;

import android.content.pm.PackageInstaller;
import android.os.Handler;
import android.text.TextUtils;
import com.android.internal.annotations.GuardedBy;
import com.android.systemui.common.shared.model.PackageInstallSession;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageInstallerMonitor extends PackageInstaller.SessionCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PackageInstallerMonitor";
    private final MutableStateFlow _installSessions;
    private final Handler bgHandler;
    private final CoroutineScope bgScope;
    private final Flow installSessionsForPrimaryUser;
    private final Logger logger;
    private final PackageInstaller packageInstaller;

    @GuardedBy({"sessions"})
    private final Map<Integer, PackageInstallSession> sessions = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PackageInstallerMonitor(Handler handler, CoroutineScope coroutineScope, LogBuffer logBuffer, PackageInstaller packageInstaller) {
        this.bgHandler = handler;
        this.bgScope = coroutineScope;
        this.packageInstaller = packageInstaller;
        this.logger = new Logger(logBuffer, TAG);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        StateFlow subscriptionCount = MutableStateFlow.getSubscriptionCount();
        PackageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1 packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1 = new PackageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1();
        packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.dropWhile(FlowKt.distinctUntilChanged(packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1), new PackageInstallerMonitor$_installSessions$1$2(2, null)), new PackageInstallerMonitor$_installSessions$1$3(this, null)), coroutineScope);
        this._installSessions = MutableStateFlow;
        this.installSessionsForPrimaryUser = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Flow getInstallSessionsForPrimaryUser() {
        return this.installSessionsForPrimaryUser;
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i, boolean z) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        updateSession(i);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        updateSession(i);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i, boolean z) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        synchronized (this.sessions) {
            this.sessions.remove(Integer.valueOf(i));
            updateInstallerSessionsFlow();
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i, float f) {
    }

    public final void updateInstallerSessionsFlow() {
        this._installSessions.setValue(CollectionsKt___CollectionsKt.toList(this.sessions.values()));
    }

    public final void updateSession(int i) {
        PackageInstaller.SessionInfo sessionInfo = this.packageInstaller.getSessionInfo(i);
        synchronized (this.sessions) {
            try {
                if (sessionInfo == null) {
                    this.sessions.remove(Integer.valueOf(i));
                } else {
                    Companion.getClass();
                    PackageInstallSession packageInstallSession = TextUtils.isEmpty(sessionInfo.appPackageName) ? null : new PackageInstallSession(sessionInfo.sessionId, sessionInfo.appPackageName, sessionInfo.getAppIcon(), sessionInfo.getUser());
                    if (packageInstallSession != null) {
                        this.sessions.put(Integer.valueOf(i), packageInstallSession);
                    }
                }
                updateInstallerSessionsFlow();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
