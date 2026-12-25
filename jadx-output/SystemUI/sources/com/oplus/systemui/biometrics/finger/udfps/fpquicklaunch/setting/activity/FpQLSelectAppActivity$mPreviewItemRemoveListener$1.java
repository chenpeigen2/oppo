package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSelectAppActivity$mPreviewItemRemoveListener$1 implements FpQLPreviewRecycleViewAdapter.FpQLPreviewItemRemoveListener {
    public /* synthetic */ FpQLSelectAppActivity this$0;

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter.FpQLPreviewItemRemoveListener
    public final void onItemRemove(int i, ItemInfo itemInfo) {
        FpQLSelectAppActivity fpQLSelectAppActivity = this.this$0;
        FpQLShortcutListFragment fpQLShortcutListFragment = fpQLSelectAppActivity.mFpQLShortcutListFragment;
        if (fpQLShortcutListFragment != null) {
            fpQLShortcutListFragment.disableAdapterItemView(itemInfo, true);
        }
        FpQLAppInfoListFragment fpQLAppInfoListFragment = fpQLSelectAppActivity.mFpQLAppInfoListFragment;
        if (fpQLAppInfoListFragment != null) {
            fpQLAppInfoListFragment.disableAdapterItemView(itemInfo, true);
        }
    }
}
