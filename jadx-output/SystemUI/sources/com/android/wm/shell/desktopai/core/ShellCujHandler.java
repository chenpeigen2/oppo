package com.android.wm.shell.desktopai.core;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopai.api.CujHandler;
import com.android.wm.shell.desktopai.api.IUserContextService;
import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.config.CujConfiguration;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class ShellCujHandler implements CujHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ShellCujHandler";
    private final IUserContextService contextService;

    public ShellCujHandler(IUserContextService iUserContextService) {
        this.contextService = iUserContextService;
    }

    @Override // com.android.wm.shell.desktopai.api.CujHandler
    public void handle(CujConfiguration cujConfiguration, TriggerEvent triggerEvent) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "ShellCujHandler: CujHandlerRegistry: %s", new Object[]{this.contextService.getContext(cujConfiguration.getContextQueryFactory().create(triggerEvent))});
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
