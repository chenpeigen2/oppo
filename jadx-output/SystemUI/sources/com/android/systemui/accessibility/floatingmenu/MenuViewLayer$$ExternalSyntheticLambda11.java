package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.MenuViewLayer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda11 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MenuViewLayer$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MenuViewLayer) obj2).removeTooltip((MenuEduTooltipView) obj);
                break;
            case 1:
                MenuViewLayer menuViewLayer = (MenuViewLayer) obj2;
                menuViewLayer.addTooltipView((MenuEduTooltipView) obj, menuViewLayer.getContext().getText(R.string.accessibility_floating_button_docking_tooltip), "dock");
                break;
            case 2:
                MenuViewLayer menuViewLayer2 = (MenuViewLayer) obj2;
                menuViewLayer2.addTooltipView((MenuEduTooltipView) obj, menuViewLayer2.getMigrationMessage(), "migration");
                break;
            default:
                ((MenuViewLayer.AnonymousClass2) obj2).this$0.removeTooltip((MenuEduTooltipView) obj);
                break;
        }
    }
}
