package com.oplus.pantaconnect.sdk.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AgentsRegisterImpl implements AgentsRegister {
    private final SdkLogger logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "AgentsRegisterImpl", null, 2, null);
    private final Context context = PlatformInitialization.INSTANCE.getContext();

    private final String getPackageName() {
        return this.context.getPackageName();
    }

    public final String getLocalAppName$core_release() {
        try {
            PackageManager packageManager = this.context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(getPackageName(), PackageManager.ApplicationInfoFlags.of(128L))).toString();
        } catch (PackageManager.NameNotFoundException e) {
            SdkLogger sdkLogger = this.logger;
            StringBuilder sbCarambola = carambola.carambola("get app name error, ");
            sbCarambola.append(e.getMessage());
            sdkLogger.error(sbCarambola.toString());
            return "";
        }
    }

    @Override // com.oplus.pantaconnect.sdk.impl.AgentsRegister
    public InternalAgentClient registerAgents(String str, String str2, Role role, Function1 function1) {
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(str);
        builderNewBuilder.setPkg(getPackageName());
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setChannelName(str2);
        builderNewBuilder.setAppName(getLocalAppName$core_release());
        builderNewBuilder.setRole(role);
        InternalAgentClient internalAgentClientBuild = builderNewBuilder.build();
        this.logger.info("register agents: " + internalAgentClientBuild);
        AppIpc.remoteRequest$default(null, "registerAgents", null, internalAgentClientBuild.toByteArray(), function1, 5, null);
        return internalAgentClientBuild;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.AgentsRegister
    public InternalAgentClient unregisterAgents(String str) {
        this.logger.info("unregister agents: " + str);
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(str);
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setPkg(getPackageName());
        InternalAgentClient internalAgentClientBuild = builderNewBuilder.build();
        AppIpc.remoteRequest$default(null, "unregisterAgents", null, internalAgentClientBuild.toByteArray(), 5, null);
        return internalAgentClientBuild;
    }
}
