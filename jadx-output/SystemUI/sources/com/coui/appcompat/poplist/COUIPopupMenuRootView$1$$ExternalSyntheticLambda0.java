package com.coui.appcompat.poplist;

import android.view.View;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIPopupMenuRootView.AnonymousClass1 f$0;

    public /* synthetic */ COUIPopupMenuRootView$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        COUIPopupMenuRootView.AnonymousClass1 anonymousClass1 = this.f$0;
        switch (i) {
            case 0:
                COUIPopupMenuRootView cOUIPopupMenuRootView = anonymousClass1.this$0;
                cOUIPopupMenuRootView.hideSubMenu(true);
                cOUIPopupMenuRootView.mMainMenuRootView.setOnClickListener(null);
                break;
            default:
                anonymousClass1.this$0.mController.startSubMenuEnter$1();
                break;
        }
    }
}
