package com.android.systemui.shade;

import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InstantExpandQsCommand implements Command {
    private final ShadeInteractor shadeInteractor;

    public InstantExpandQsCommand(ShadeInteractor shadeInteractor) {
        this.shadeInteractor = shadeInteractor;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        this.shadeInteractor.expandQuickSettingsShade("adb command", TransitionKeys.INSTANCE.getInstant());
        printWriter.println("Showing Quick Settings shade");
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.println("expand-settings-instant");
        printWriter.println("expands the Quick Settings shade without animating");
        printWriter.println();
    }
}
