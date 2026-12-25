package com.android.systemui.media.controls.models.player;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Barrier;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.view.GutsViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaViewHolderExt {
    public MediaViewHolderExt(Context context) {
    }

    public Barrier getActionsTopBarrier(View view) {
        return (Barrier) view.requireViewById(R.id.media_action_barrier_top);
    }

    public GutsViewHolder getGutsViewHolder(View view) {
        return new GutsViewHolder(view);
    }
}
