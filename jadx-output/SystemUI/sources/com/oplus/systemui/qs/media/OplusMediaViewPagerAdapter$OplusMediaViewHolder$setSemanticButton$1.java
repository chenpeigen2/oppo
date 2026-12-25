package com.oplus.systemui.qs.media;

import android.view.View;
import android.widget.ImageButton;
import com.android.systemui.media.controls.models.player.MediaActionPriority;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.media.controls.ui.OplusMediaActions;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ ImageButton $imageButton;
    public /* synthetic */ MediaAction $mediaAction;
    public /* synthetic */ OplusMediaActions $oplusMediaActions;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaViewPagerAdapter.OplusMediaViewHolder this$0;

    public /* synthetic */ OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$performMediaActionClick(this.this$0, this.$imageButton, this.$mediaAction, this.$data, this.$oplusMediaActions, (Intrinsics.areEqual(this.$imageButton, this.this$0.getMPlayOrPauseBtn()) || Intrinsics.areEqual(this.$imageButton, this.this$0.getMBtnAction1())) && Intrinsics.areEqual(this.$mediaAction, this.$oplusMediaActions.getPlayPauseOrCustom()) && !Intrinsics.areEqual(this.$data.getMediaDataEx().getMediaActionPriorityQs(), MediaActionPriority.PreferNotificationActions.INSTANCE));
                break;
            default:
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = this.this$0;
                ImageButton imageButton = this.$imageButton;
                OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$performMediaActionClick(oplusMediaViewHolder, imageButton, this.$mediaAction, this.$data, this.$oplusMediaActions, Intrinsics.areEqual(imageButton, oplusMediaViewHolder.getMPlayOrPauseBtn()));
                break;
        }
    }
}
