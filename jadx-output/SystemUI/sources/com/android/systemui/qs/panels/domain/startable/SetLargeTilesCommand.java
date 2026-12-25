package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SetLargeTilesCommand implements Command {
    public static final String COMMAND = "set-large-tiles";
    public static final Companion Companion = new Companion();
    private final IconTilesInteractor iconTilesInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SetLargeTilesCommand(IconTilesInteractor iconTilesInteractor) {
        this.iconTilesInteractor = iconTilesInteractor;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        Set<? extends TileSpec> set;
        if (list.isEmpty()) {
            set = SetsKt__SetsKt.emptySet();
        } else {
            List listSplit$default = StringsKt__StringsKt.split$default(list.get(0), new String[]{","}, 0, 6);
            TileSpec.Companion companion = TileSpec.Companion;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(companion.create((String) it.next()));
            }
            set = CollectionsKt___CollectionsKt.toSet(arrayList);
        }
        printWriter.println("Setting large specs: " + set);
        this.iconTilesInteractor.setLargeTiles(set);
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.println("Usage: set-large-tiles [comma separated list of tiles]");
        printWriter.println("    Sets the list of large tiles to use in Quick Settings tiles");
    }
}
