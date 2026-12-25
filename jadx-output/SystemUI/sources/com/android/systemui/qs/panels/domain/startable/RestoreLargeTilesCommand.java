package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RestoreLargeTilesCommand implements Command {
    public static final String COMMAND = "restore-large-tiles";
    public static final Companion Companion = new Companion();
    private final IconTilesInteractor iconTilesInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RestoreLargeTilesCommand(IconTilesInteractor iconTilesInteractor) {
        this.iconTilesInteractor = iconTilesInteractor;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        printWriter.println("Setting large specs to default");
        this.iconTilesInteractor.resetToDefault();
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.println("Usage: restore-large-tiles");
        printWriter.println("    Restore the default list of large tiles to use in Quick Settings tiles");
    }
}
