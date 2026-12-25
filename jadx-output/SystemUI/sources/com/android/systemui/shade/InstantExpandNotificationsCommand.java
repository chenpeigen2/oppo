package com.android.systemui.shade;

import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InstantExpandNotificationsCommand implements Command {
    private final ShadeInteractor shadeInteractor;

    public InstantExpandNotificationsCommand(ShadeInteractor shadeInteractor) {
        this.shadeInteractor = shadeInteractor;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        this.shadeInteractor.expandNotificationsShade("adb command", TransitionKeys.INSTANCE.getInstant());
        printWriter.println("Showing Notifications shade");
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.println("expand-notifications-instant");
        printWriter.println("expands the Notifications shade without animating");
        printWriter.println();
    }
}
