package com.oplusos.systemui.common.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IViewHolderCreator {
    BaseViewHolder create(Context context, int i, ViewGroup viewGroup);

    ViewModel getViewModel();
}
