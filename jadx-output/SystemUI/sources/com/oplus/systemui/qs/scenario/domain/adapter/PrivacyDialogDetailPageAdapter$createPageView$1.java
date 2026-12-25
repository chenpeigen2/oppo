package com.oplus.systemui.qs.scenario.domain.adapter;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogDetailPageAdapter$createPageView$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyDialogDetailPageAdapter this$0;

    public /* synthetic */ PrivacyDialogDetailPageAdapter$createPageView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.navigation.closeApp(this.this$0.element.getPackageName(), this.this$0.element.getUserId(), this.this$0.element.getApplicationName());
                break;
            default:
                this.this$0.navigation.startActivity(this.this$0.element.getPackageName(), this.this$0.element.getNavigationIntent(), this.this$0.element.getUserId(), view);
                break;
        }
    }
}
