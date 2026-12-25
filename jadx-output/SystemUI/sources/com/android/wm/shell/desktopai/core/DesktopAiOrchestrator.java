package com.android.wm.shell.desktopai.core;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopai.api.CujHandler;
import com.android.wm.shell.desktopai.api.CujHandlerId;
import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.config.CujConfiguration;
import com.android.wm.shell.desktopai.api.config.TriggerStrategy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAiOrchestrator {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopAIOrchestrator";
    private final CujHandlerRegistry cujHandlerRegistry;
    private final ITriggerManager triggerManager;

    public DesktopAiOrchestrator(ITriggerManager iTriggerManager, CujHandlerRegistry cujHandlerRegistry) {
        this.triggerManager = iTriggerManager;
        this.cujHandlerRegistry = cujHandlerRegistry;
    }

    private final void onTriggerReceived(CujConfiguration cujConfiguration, TriggerEvent triggerEvent) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "DesktopAIOrchestrator: Processing triggerEvent: %s", new Object[]{triggerEvent});
        for (CujHandlerId cujHandlerId : cujConfiguration.getHandlerIds()) {
            CujHandler cujHandler = this.cujHandlerRegistry.get(cujHandlerId);
            if (cujHandler != null) {
                cujHandler.handle(cujConfiguration, triggerEvent);
            } else {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "No CujHandler registered for ID: %s", new Object[]{cujHandlerId.getId()});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerCuj$lambda$0(DesktopAiOrchestrator desktopAiOrchestrator, CujConfiguration cujConfiguration, TriggerEvent triggerEvent) {
        desktopAiOrchestrator.onTriggerReceived(cujConfiguration, triggerEvent);
        return Unit.INSTANCE;
    }

    public final void registerCuj(CujConfiguration cujConfiguration) {
        ITriggerManager iTriggerManager = this.triggerManager;
        TriggerStrategy triggerStrategy = cujConfiguration.getTriggerStrategy();
        DesktopAiOrchestrator$$ExternalSyntheticLambda0 desktopAiOrchestrator$$ExternalSyntheticLambda0 = new DesktopAiOrchestrator$$ExternalSyntheticLambda0();
        desktopAiOrchestrator$$ExternalSyntheticLambda0.f$0 = this;
        desktopAiOrchestrator$$ExternalSyntheticLambda0.f$1 = cujConfiguration;
        VarHandle.storeStoreFence();
        iTriggerManager.registerTrigger(triggerStrategy, desktopAiOrchestrator$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
