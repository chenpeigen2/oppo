package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.SourceType;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow.$r8$lambda$kivRijGPfHGmv489BLT9GWjexto((ExpandableNotificationRow) this.f$0, this.f$1, this.f$2);
                break;
            default:
                List<ExpandableNotificationRow> list = (List) this.f$0;
                PrintWriter printWriter = this.f$1;
                String[] strArr = this.f$2;
                SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
                for (ExpandableNotificationRow expandableNotificationRow : list) {
                    printWriter.println();
                    expandableNotificationRow.dump(printWriter, strArr);
                }
                break;
        }
    }
}
