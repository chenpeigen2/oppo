package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Describable extends CliNamed {
    default void describe(IndentingPrintWriter indentingPrintWriter) {
        if (getShortName() != null) {
            indentingPrintWriter.print(getShortName() + ", ");
        }
        indentingPrintWriter.print(getLongName());
        indentingPrintWriter.println();
        if (getDescription() != null) {
            Describable$$ExternalSyntheticLambda0 describable$$ExternalSyntheticLambda0 = new Describable$$ExternalSyntheticLambda0();
            describable$$ExternalSyntheticLambda0.f$0 = indentingPrintWriter;
            describable$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            ParseableCommandKt.indented(indentingPrintWriter, describable$$ExternalSyntheticLambda0);
        }
    }

    String getDescription();

    @Override // com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getLongName();

    @Override // com.android.systemui.statusbar.commandline.CliNamed
    /* synthetic */ String getShortName();

    @Override // com.android.systemui.statusbar.commandline.CliNamed
    /* bridge */ /* synthetic */ default boolean matches(String str) {
        return super.matches(str);
    }
}
