package com.android.systemui.statusbar.chips.ui.compose;

import android.content.res.ColorStateList;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((OngoingActivityChipModel.ClickBehavior.ExpandAction) obj2).getOnClick().invoke((Expandable) obj);
                break;
            case 1:
                ColorStateList colorStateList = (ColorStateList) obj2;
                StatusBarIconView statusBarIconView = (StatusBarIconView) ((FrameLayout) obj).findViewById(R.id.ongoing_activity_chip_custom_icon);
                if (statusBarIconView != null) {
                    statusBarIconView.setImageTintList(colorStateList);
                }
                break;
            case 2:
                ((OngoingActivityChipModel.ClickBehavior.ShowHeadsUpNotification) obj2).getOnClick().invoke();
                break;
            default:
                ((OngoingActivityChipModel.ClickBehavior.HideHeadsUpNotification) obj2).getOnClick().invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
