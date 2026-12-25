package com.android.systemui.statusbar.notification.row;

import android.graphics.Path;
import android.util.IndentingPrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ExpandableOutlineView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ExpandableOutlineView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableOutlineView expandableOutlineView = this.f$0;
        IndentingPrintWriter indentingPrintWriter = this.f$1;
        Path path = ExpandableOutlineView.EMPTY_PATH;
        indentingPrintWriter.println(expandableOutlineView.getRoundableState().debugString());
    }
}
