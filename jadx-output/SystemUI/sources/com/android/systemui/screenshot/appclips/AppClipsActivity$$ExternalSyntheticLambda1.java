package com.android.systemui.screenshot.appclips;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListPopupWindow;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ AppClipsActivity f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ ListPopupWindow f$2;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        AppClipsActivity appClipsActivity = this.f$0;
        List list = this.f$1;
        ListPopupWindow listPopupWindow = this.f$2;
        appClipsActivity.mViewModel.mSelectedBacklinksLiveData.setValue((InternalBacklinksData) list.get(i));
        listPopupWindow.dismiss();
    }
}
