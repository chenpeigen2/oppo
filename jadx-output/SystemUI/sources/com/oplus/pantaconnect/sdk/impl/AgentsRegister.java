package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.Role;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface AgentsRegister {
    InternalAgentClient registerAgents(String str, String str2, Role role, Function1 function1);

    InternalAgentClient unregisterAgents(String str);
}
