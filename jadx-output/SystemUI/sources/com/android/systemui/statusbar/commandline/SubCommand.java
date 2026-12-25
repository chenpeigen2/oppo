package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.util.ListIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SubCommand extends Describable {
    @Override // com.android.systemui.statusbar.commandline.Describable
    /* bridge */ /* synthetic */ default void describe(IndentingPrintWriter indentingPrintWriter) {
        super.describe(indentingPrintWriter);
    }

    ParseableCommand getCmd();

    @Override // com.android.systemui.statusbar.commandline.Describable
    /* synthetic */ String getDescription();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getLongName();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getShortName();

    boolean getValidationStatus();

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    /* bridge */ /* synthetic */ default boolean matches(String str) {
        return super.matches(str);
    }

    void parseSubCommandArgs(ListIterator<String> listIterator);

    void setValidationStatus(boolean z);
}
