package com.android.systemui.statusbar.notification.stack;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ExpandableView expandableView = (ExpandableView) this.f$0;
                StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1 = (StackStateAnimator$$ExternalSyntheticLambda1) this.f$1;
                expandableView.setInRemovalAnimation(false);
                if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
                    stackStateAnimator$$ExternalSyntheticLambda1.run();
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f$0;
                IndentingPrintWriter indentingPrintWriter = (IndentingPrintWriter) this.f$1;
                for (int i = 0; i < arrayList.size(); i++) {
                    indentingPrintWriter.println((String) arrayList.get(i));
                }
                break;
        }
    }
}
