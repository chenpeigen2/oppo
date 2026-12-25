package com.oplus.systemui.qs.scenario.domain.adapter;

import android.view.View;
import com.oplus.systemui.privacy.dialog.PrivacyGroupElement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogDetailPageAdapter$onBindViewHolder$1$1 implements View.OnClickListener {
    public /* synthetic */ PrivacyGroupElement $groupElement;
    public /* synthetic */ PrivacyDialogDetailPageAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.navigation.startActivity(this.this$0.element.getPackageName(), this.$groupElement.getNavigationIntent(), this.$groupElement.getUserId(), view);
    }
}
