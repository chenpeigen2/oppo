package com.android.wm.shell.desktopai.extensions.ace;

import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.hint.ContextHint;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopai.api.CujHandler;
import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.config.CujConfiguration;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ContextEngineCujHandler implements CujHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ContextEngineCujHandler";
    private final HintMapperRegistry hintMapperRegistry;
    private final PersonalContextManager personalContextManager;

    public ContextEngineCujHandler(PersonalContextManager personalContextManager, HintMapperRegistry hintMapperRegistry) {
        this.personalContextManager = personalContextManager;
        this.hintMapperRegistry = hintMapperRegistry;
    }

    @Override // com.android.wm.shell.desktopai.api.CujHandler
    public void handle(CujConfiguration cujConfiguration, TriggerEvent triggerEvent) {
        ContextHint map = this.hintMapperRegistry.map(triggerEvent);
        if (map != null) {
            this.personalContextManager.publishTriggeringHint(CollectionsKt__CollectionsJVMKt.listOf(map), (List) null);
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "ContextEngineCujHandler: Failed to map TriggerEvent to a ContextHint: %s", new Object[]{triggerEvent});
        }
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
