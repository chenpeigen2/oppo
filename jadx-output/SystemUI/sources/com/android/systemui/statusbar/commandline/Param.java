package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Param extends Describable {
    @Override // com.android.systemui.statusbar.commandline.Describable
    /* bridge */ /* synthetic */ default void describe(IndentingPrintWriter indentingPrintWriter) {
        super.describe(indentingPrintWriter);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    /* synthetic */ String getDescription();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getLongName();

    int getNumArgs();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getShortName();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* bridge */ /* synthetic */ default boolean matches(String str) {
        return super.matches(str);
    }

    void parseArgsFromIter(Iterator<String> it);
}
