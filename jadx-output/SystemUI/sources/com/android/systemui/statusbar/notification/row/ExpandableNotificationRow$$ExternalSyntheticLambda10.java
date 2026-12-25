package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import android.view.View;
import com.android.systemui.statusbar.notification.SourceType;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ IndentingPrintWriter f$2;
    public /* synthetic */ String[] f$3;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        int i = this.f$1;
        PrintWriter printWriter = this.f$2;
        String[] strArr = this.f$3;
        SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
        for (int i2 = 0; i2 < i; i2++) {
            printWriter.println();
            View transientView = expandableNotificationRow.mChildrenContainer.getTransientView(i2);
            if (transientView instanceof ExpandableView) {
                ((ExpandableView) transientView).dump(printWriter, strArr);
            }
        }
    }
}
