package com.android.wm.shell.desktopai.core;

import com.android.wm.shell.desktopai.api.ITriggerSource;
import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.TriggerEventType;
import com.android.wm.shell.sysui.OverviewVisibilityChangeListener;
import com.android.wm.shell.sysui.ShellController;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OverviewTriggerSource implements ITriggerSource {
    private final ShellController shellController;

    public OverviewTriggerSource(ShellController shellController) {
        this.shellController = shellController;
    }

    @Override // com.android.wm.shell.desktopai.api.ITriggerSource
    public void start(final Function1 function1) {
        this.shellController.addOverviewVisibilityChangeListener(new OverviewVisibilityChangeListener() { // from class: com.android.wm.shell.desktopai.core.OverviewTriggerSource.start.1
            @Override // com.android.wm.shell.sysui.OverviewVisibilityChangeListener
            public void onOverviewHidden(int i) {
                function1.invoke(new TriggerEvent(TriggerEventType.SYSTEM, "OVERVIEW_HIDDEN", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("displayId", Integer.valueOf(i)))));
            }

            @Override // com.android.wm.shell.sysui.OverviewVisibilityChangeListener
            public void onOverviewShown(int i) {
                function1.invoke(new TriggerEvent(TriggerEventType.SYSTEM, "OVERVIEW_SHOWN", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("displayId", Integer.valueOf(i)))));
            }
        });
    }
}
