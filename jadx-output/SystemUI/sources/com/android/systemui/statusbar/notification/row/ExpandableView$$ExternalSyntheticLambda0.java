package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ExpandableView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ExpandableView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableView expandableView = this.f$0;
        IndentingPrintWriter indentingPrintWriter = this.f$1;
        String[] strArr = this.f$2;
        PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
        ExpandableViewState viewState = expandableView.getViewState();
        if (viewState == null) {
            indentingPrintWriter.println("no viewState!!!");
        } else {
            viewState.dump(indentingPrintWriter, strArr);
            indentingPrintWriter.println();
        }
        expandableView.mExpandableViewEx.dump(indentingPrintWriter, strArr);
    }
}
