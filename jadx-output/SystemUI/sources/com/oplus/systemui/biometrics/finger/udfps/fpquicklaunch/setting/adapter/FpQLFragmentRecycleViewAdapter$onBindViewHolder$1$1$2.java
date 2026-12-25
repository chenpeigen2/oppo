package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import android.view.View;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2 implements View.OnClickListener {
    public /* synthetic */ ItemInfo $it1;
    public /* synthetic */ int $position;
    public /* synthetic */ FpQLFragmentRecycleViewAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.$it1.getMayNotInstalled() && !this.this$0.mFpQLHelper.isAppInstalled(this.$it1.getPackageName(), false, 0)) {
            FpQLFragmentRecycleViewAdapter.access$gotoInstallApp(this.this$0, this.$it1, this.$position);
            return;
        }
        this.this$0.addItem(this.$position, this.$it1);
    }
}
