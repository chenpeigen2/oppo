package com.android.systemui.selectiontoolbar.app.ui;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$openOverflow$heightAnimation$1 extends Animation {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $startHeight;
    public final /* synthetic */ float $startY;
    public final /* synthetic */ int $targetHeight;
    public final /* synthetic */ RemoteSelectionToolbar this$0;

    public /* synthetic */ RemoteSelectionToolbar$openOverflow$heightAnimation$1(int i, int i2, RemoteSelectionToolbar remoteSelectionToolbar, float f, int i3) {
        this.$r8$classId = i3;
        this.$targetHeight = i;
        this.$startHeight = i2;
        this.this$0 = remoteSelectionToolbar;
        this.$startY = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.$r8$classId) {
            case 0:
                RemoteSelectionToolbar.Companion companion = RemoteSelectionToolbar.Companion;
                ViewGroup viewGroup = this.this$0.contentContainer;
                int i = this.$startHeight + ((int) (f * (this.$targetHeight - this.$startHeight)));
                companion.getClass();
                RemoteSelectionToolbar.Companion.setSize(viewGroup, viewGroup.getLayoutParams().width, i);
                RemoteSelectionToolbar remoteSelectionToolbar = this.this$0;
                if (remoteSelectionToolbar.openOverflowUpwards) {
                    remoteSelectionToolbar.contentContainer.setY(this.$startY - (this.this$0.contentContainer.getHeight() - this.$startHeight));
                    RemoteSelectionToolbar.access$positionContentYCoordinatesIfOpeningOverflowUpwards(this.this$0);
                    break;
                }
                break;
            default:
                RemoteSelectionToolbar.Companion companion2 = RemoteSelectionToolbar.Companion;
                ViewGroup viewGroup2 = this.this$0.contentContainer;
                int i2 = this.$startHeight + ((int) (f * (this.$targetHeight - this.$startHeight)));
                companion2.getClass();
                RemoteSelectionToolbar.Companion.setSize(viewGroup2, viewGroup2.getLayoutParams().width, i2);
                RemoteSelectionToolbar remoteSelectionToolbar2 = this.this$0;
                if (remoteSelectionToolbar2.openOverflowUpwards) {
                    remoteSelectionToolbar2.contentContainer.setY(this.$startY - this.this$0.contentContainer.getHeight());
                    RemoteSelectionToolbar.access$positionContentYCoordinatesIfOpeningOverflowUpwards(this.this$0);
                    break;
                }
                break;
        }
    }
}
