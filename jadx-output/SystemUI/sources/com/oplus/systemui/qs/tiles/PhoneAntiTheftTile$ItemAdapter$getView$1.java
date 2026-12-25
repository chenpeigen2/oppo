package com.oplus.systemui.qs.tiles;

import android.view.View;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.tiles.PhoneAntiTheftTile;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PhoneAntiTheftTile$ItemAdapter$getView$1 implements View.OnClickListener {
    public /* synthetic */ int $position;
    public /* synthetic */ PhoneAntiTheftTile.ItemAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PhoneAntiTheftTile.OnItemClickListener onItemClickListener = this.this$0.mItemClickListener;
        if (onItemClickListener != null) {
            int i = this.$position;
            PhoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1 phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1 = (PhoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1) onItemClickListener;
            PhoneAntiTheftTile phoneAntiTheftTile = phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1.this$0;
            int i2 = !phoneAntiTheftTile.isItemChecked(i) ? 1 : 0;
            String str = phoneAntiTheftTile.TAG;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "click item,pos=", ",title=", phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1.$context.getString(PhoneAntiTheftTile.itemRes[i]), ",newValue=");
            sbM.append(i2);
            LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
            if (((QSTile.BooleanState) phoneAntiTheftTile.mState).value) {
                PhoneAntiTheftTile.access$itemClick(phoneAntiTheftTile, i, i2);
                PhoneAntiTheftTile.ItemAdapter itemAdapter = phoneAntiTheftTile.mAdapter;
                if (itemAdapter != null) {
                    itemAdapter.notifyDataSetChanged();
                }
            }
        }
    }
}
