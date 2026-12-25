package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSelectAppActivity$initAppBarLayout$1 extends COUIFragmentStateAdapter {
    public final /* synthetic */ FpQLSelectAppActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpQLSelectAppActivity$initAppBarLayout$1(FpQLSelectAppActivity fpQLSelectAppActivity) {
        super(fpQLSelectAppActivity);
        this.this$0 = fpQLSelectAppActivity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        String[] strArr = this.this$0.mTabNames;
        if (strArr == null) {
            strArr = null;
        }
        return strArr.length;
    }
}
