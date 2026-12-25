package com.android.systemui.selectiontoolbar.app.ui;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$openOverflow$widthAnimation$1 extends Animation {
    public final /* synthetic */ float $left;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ float $right;
    public final /* synthetic */ int $startWidth;
    public final /* synthetic */ int $targetWidth;
    public final /* synthetic */ RemoteSelectionToolbar this$0;

    public /* synthetic */ RemoteSelectionToolbar$openOverflow$widthAnimation$1(int i, int i2, RemoteSelectionToolbar remoteSelectionToolbar, float f, float f2, int i3) {
        this.$r8$classId = i3;
        this.$targetWidth = i;
        this.$startWidth = i2;
        this.this$0 = remoteSelectionToolbar;
        this.$left = f;
        this.$right = f2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.$r8$classId) {
            case 0:
                RemoteSelectionToolbar.Companion companion = RemoteSelectionToolbar.Companion;
                ViewGroup viewGroup = this.this$0.contentContainer;
                int i = this.$startWidth + ((int) (f * (this.$targetWidth - this.$startWidth)));
                companion.getClass();
                RemoteSelectionToolbar.Companion.setSize(viewGroup, i, viewGroup.getLayoutParams().height);
                boolean zIsInRtlMode = this.this$0.isInRtlMode();
                RemoteSelectionToolbar remoteSelectionToolbar = this.this$0;
                if (!zIsInRtlMode) {
                    remoteSelectionToolbar.contentContainer.setX(this.$right - this.this$0.contentContainer.getWidth());
                    this.this$0.mainPanel.setX(this.this$0.contentContainer.getWidth() - this.$startWidth);
                    this.this$0.overflowPanel.setX(this.this$0.contentContainer.getWidth() - this.$targetWidth);
                    break;
                } else {
                    remoteSelectionToolbar.contentContainer.setX(this.$left);
                    this.this$0.mainPanel.setX(0.0f);
                    this.this$0.overflowPanel.setX(0.0f);
                    break;
                }
            default:
                RemoteSelectionToolbar.Companion companion2 = RemoteSelectionToolbar.Companion;
                ViewGroup viewGroup2 = this.this$0.contentContainer;
                int i2 = this.$startWidth + ((int) (f * (this.$targetWidth - this.$startWidth)));
                companion2.getClass();
                RemoteSelectionToolbar.Companion.setSize(viewGroup2, i2, viewGroup2.getLayoutParams().height);
                boolean zIsInRtlMode2 = this.this$0.isInRtlMode();
                RemoteSelectionToolbar remoteSelectionToolbar2 = this.this$0;
                if (!zIsInRtlMode2) {
                    remoteSelectionToolbar2.contentContainer.setX(this.$right - this.this$0.contentContainer.getWidth());
                    this.this$0.mainPanel.setX(this.this$0.contentContainer.getWidth() - this.$targetWidth);
                    this.this$0.overflowPanel.setX(this.this$0.contentContainer.getWidth() - this.$startWidth);
                    break;
                } else {
                    remoteSelectionToolbar2.contentContainer.setX(this.$left);
                    this.this$0.mainPanel.setX(0.0f);
                    this.this$0.overflowPanel.setX(0.0f);
                    break;
                }
        }
    }
}
