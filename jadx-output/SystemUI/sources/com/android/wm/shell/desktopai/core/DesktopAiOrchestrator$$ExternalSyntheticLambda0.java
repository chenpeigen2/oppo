package com.android.wm.shell.desktopai.core;

import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.config.CujConfiguration;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopAiOrchestrator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DesktopAiOrchestrator f$0;
    public /* synthetic */ CujConfiguration f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DesktopAiOrchestrator.registerCuj$lambda$0(this.f$0, this.f$1, (TriggerEvent) obj);
    }
}
