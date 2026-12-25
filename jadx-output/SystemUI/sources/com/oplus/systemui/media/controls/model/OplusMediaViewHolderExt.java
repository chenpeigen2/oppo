package com.oplus.systemui.media.controls.model;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Barrier;
import com.android.systemui.media.controls.models.player.MediaViewHolderExt;
import com.android.systemui.media.controls.ui.view.GutsViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaViewHolderExt extends MediaViewHolderExt {
    public OplusMediaViewHolderExt(Context context) {
        super(context);
    }

    @Override // com.android.systemui.media.controls.models.player.MediaViewHolderExt
    public Barrier getActionsTopBarrier(View view) {
        return null;
    }

    @Override // com.android.systemui.media.controls.models.player.MediaViewHolderExt
    public GutsViewHolder getGutsViewHolder(View view) {
        return new OplusGutViewHolder(view);
    }
}
