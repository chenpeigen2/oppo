package com.oplus.pantaconnect.sdk.impl;

import android.os.Process;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryCallback;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AgentsRegisterImplKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgentEvent.EventType.values().length];
            try {
                iArr[AgentEvent.EventType.AGENT_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AgentEvent.EventType.EXTENSION_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AgentEvent.EventType.AGENT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AgentEvent.EventType.AGENT_LOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Agent buildAgent(InternalAgentClient internalAgentClient, AgentEvent agentEvent) {
        AgentImpl agentImpl = new AgentImpl(internalAgentClient.getAgentId(), internalAgentClient.getChannelName(), agentEvent.getDisplayName(), null, agentEvent.getExtension(), null, 40, null);
        agentImpl.addRemoteConnection$core_release(new RemoteConnectionImpl(agentImpl, false, false, agentEvent.getClient().getConnectionId(), null, 16, null));
        return agentImpl;
    }

    public static final InternalAgentClient buildAgentClient(String str) {
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(str);
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setPkg(PlatformInitialization.INSTANCE.getContext().getPackageName());
        return builderNewBuilder.build();
    }

    public static final AgentsRegister getAgentRegister() {
        return new AgentsRegisterImpl();
    }

    public static final void handleEvents(ConnectionCallback connectionCallback, AgentEvent agentEvent) {
        Agent agentBuildAgent = buildAgent(agentEvent.getClient(), agentEvent);
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "ConnectionCallback", null, 2, null);
        StringBuilder sbCarambola = carambola.carambola("receive agent event: ");
        sbCarambola.append(agentEvent.getType());
        default$default.info(sbCarambola.toString());
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            connectionCallback.onAgentConnected(agentBuildAgent);
            return;
        }
        if (i == 2) {
            connectionCallback.onConnectionEvent(agentBuildAgent, agentEvent.getExtension().getType(), agentEvent.getExtension().getArgs().toByteArray());
            return;
        }
        StringBuilder sbCarambola2 = carambola.carambola("ignore the event(");
        sbCarambola2.append(agentEvent.getType());
        sbCarambola2.append(')');
        default$default.warning(sbCarambola2.toString());
    }

    public static final void handleEvents(DiscoveryCallback discoveryCallback, AgentEvent agentEvent) {
        Agent agentBuildAgent = buildAgent(agentEvent.getClient(), agentEvent);
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "DiscoveryCallback", null, 2, null);
        StringBuilder sbCarambola = carambola.carambola("receive agent event: ");
        sbCarambola.append(agentEvent.getType());
        sbCarambola.append(", agent: ");
        sbCarambola.append(agentBuildAgent);
        default$default.debug(sbCarambola.toString());
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 3) {
            discoveryCallback.onAgentFound(agentBuildAgent);
            return;
        }
        if (i != 4) {
            StringBuilder sbCarambola2 = carambola.carambola("ignore the event(");
            sbCarambola2.append(agentEvent.getType());
            sbCarambola2.append(')');
            default$default.warning(sbCarambola2.toString());
            return;
        }
        discoveryCallback.onAgentLost(agentBuildAgent);
    }
}
