package com.oplus.systemui.plugins.qs.customize.component.proxy;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent;
import com.oplusos.systemui.common.viewholder.GridData;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDragHostAbility {
    RecyclerView.ViewHolder createAndBindViewHolder(GridData gridData, ViewGroup viewGroup);

    int findIndexOf(GridData gridData);

    void registerViewHolderAdd(Function2 function2);

    void sendIntent(TileEditIntent tileEditIntent);
}
