package com.android.systemui.temporarydisplay.chipbar;

import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ChipbarCoordinator$animateViewIn$onAnimationEnd$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $view;
    public /* synthetic */ ChipbarCoordinator this$0;

    public /* synthetic */ ChipbarCoordinator$animateViewIn$onAnimationEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (((ViewGroup) this.$view).isAttachedToWindow()) {
                    ChipbarInfo chipbarInfo = (ChipbarInfo) ((ViewGroup) this.$view).getTag(R.id.tag_chipbar_info);
                    ViewGroup viewGroup = (ViewGroup) this.$view;
                    ChipbarCoordinator.Companion companion = ChipbarCoordinator.Companion;
                    if (!((chipbarInfo != null ? chipbarInfo.getEndItem() : null) instanceof ChipbarEndItem.Button)) {
                        ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).clearAccessibilityFocus();
                        break;
                    } else {
                        ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).requestAccessibilityFocus();
                        break;
                    }
                }
                break;
            default:
                this.this$0.setLoadingDetails(null);
                ((Runnable) this.$view).run();
                break;
        }
    }
}
