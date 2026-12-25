package com.coui.appcompat.poplist;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupListWindow$$ExternalSyntheticLambda3 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIPopupListWindow f$0;

    public /* synthetic */ COUIPopupListWindow$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                COUIPopupListWindow.$r8$lambda$85TXUDld7zqSdxe3I2cd0h5wa2w(this.f$0, adapterView, view, i, j);
                break;
            default:
                COUIPopupListWindow.$r8$lambda$VLQ6WxfvVpn0567YI8ZGVOpACjU(this.f$0, adapterView, view, i, j);
                break;
        }
    }
}
