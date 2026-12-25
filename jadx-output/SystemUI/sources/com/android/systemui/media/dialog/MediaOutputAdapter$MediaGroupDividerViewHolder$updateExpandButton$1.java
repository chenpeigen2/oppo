package com.android.systemui.media.dialog;

import android.view.View;
import com.android.systemui.media.dialog.MediaOutputAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaOutputAdapter.MediaGroupDividerViewHolder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
        mediaOutputAdapter.getMController().setGroupListCollapsed(!mediaOutputAdapter.getMController().isGroupListCollapsed());
        mediaOutputAdapter.getMMediaItemList().clear();
        mediaOutputAdapter.getMMediaItemList().addAll(mediaOutputAdapter.getMController().getMediaItemList());
        mediaOutputAdapter.notifyDataSetChanged();
    }
}
