package com.android.systemui.selectiontoolbar.app.ui;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1 extends Animation {
    public final /* synthetic */ float $overflowButtonStartX;
    public final /* synthetic */ float $overflowButtonTargetX;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $startWidth;
    public final /* synthetic */ RemoteSelectionToolbar this$0;

    public /* synthetic */ RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1(float f, float f2, RemoteSelectionToolbar remoteSelectionToolbar, int i, int i2) {
        this.$r8$classId = i2;
        this.$overflowButtonStartX = f;
        this.$overflowButtonTargetX = f2;
        this.this$0 = remoteSelectionToolbar;
        this.$startWidth = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.$r8$classId) {
            case 0:
                float f2 = this.$overflowButtonStartX;
                this.this$0.overflowButton.setX(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.$overflowButtonTargetX, f2, f, f2) + (this.this$0.isInRtlMode() ? 0 : this.this$0.contentContainer.getWidth() - this.$startWidth));
                RemoteSelectionToolbar.access$updateFloatingToolbarRootContentRect(this.this$0);
                break;
            default:
                float f3 = this.$overflowButtonStartX;
                this.this$0.overflowButton.setX(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.$overflowButtonTargetX, f3, f, f3) + (this.this$0.isInRtlMode() ? 0 : this.this$0.contentContainer.getWidth() - this.$startWidth));
                RemoteSelectionToolbar.access$updateFloatingToolbarRootContentRect(this.this$0);
                break;
        }
    }
}
