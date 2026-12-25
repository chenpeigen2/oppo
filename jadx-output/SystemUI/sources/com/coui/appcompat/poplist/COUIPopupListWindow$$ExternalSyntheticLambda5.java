package com.coui.appcompat.poplist;

import android.content.res.Resources;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupListWindow$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                COUIPopupListWindow cOUIPopupListWindow = (COUIPopupListWindow) this.f$0;
                View view = this.f$1;
                int i = this.f$2;
                boolean z = COUIPopupListWindow.COUI_DEBUG;
                cOUIPopupListWindow.triggerShowSubMenu(i, view);
                break;
            case 1:
                COUIPopupListWindow cOUIPopupListWindow2 = (COUIPopupListWindow) this.f$0;
                View view2 = this.f$1;
                int i2 = this.f$2;
                boolean z2 = COUIPopupListWindow.COUI_DEBUG;
                cOUIPopupListWindow2.triggerShowSubMenu(i2, view2);
                break;
            default:
                COUIPopupListWindow.AnonymousClass2 anonymousClass2 = (COUIPopupListWindow.AnonymousClass2) this.f$0;
                View view3 = this.f$1;
                int i3 = this.f$2;
                COUIPopupListWindow cOUIPopupListWindow3 = anonymousClass2.this$0;
                boolean z3 = COUIPopupListWindow.COUI_DEBUG;
                cOUIPopupListWindow3.triggerShowSubMenu(i3, view3);
                break;
        }
    }
}
