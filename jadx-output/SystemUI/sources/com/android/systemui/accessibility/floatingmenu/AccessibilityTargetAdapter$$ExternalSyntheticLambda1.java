package com.android.systemui.accessibility.floatingmenu;

import android.view.View;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter;
import com.android.systemui.accessibility.floatingmenu.MenuViewLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AccessibilityTargetAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ AccessibilityTargetAdapter f$0;
    public /* synthetic */ AccessibilityTarget f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        AccessibilityTargetAdapter accessibilityTargetAdapter = this.f$0;
        AccessibilityTarget accessibilityTarget = this.f$1;
        if (!(accessibilityTarget instanceof MoreOptionsTarget)) {
            accessibilityTarget.onSelected();
            return;
        }
        AccessibilityTargetAdapter.MoreOptionsClickListener moreOptionsClickListener = accessibilityTargetAdapter.mMoreOptionsClickListener;
        if (moreOptionsClickListener != null) {
            MenuViewLayer menuViewLayer = (MenuViewLayer) moreOptionsClickListener;
            MenuPosition menuPosition = menuViewLayer.mMenuViewModel.getMenuPosition();
            if (menuPosition == null) {
                menuPosition = MenuPosition.BOTTOM_RIGHT;
            }
            int iOrdinal = menuPosition.ordinal();
            if (iOrdinal == 0) {
                i = R.string.accessibility_floating_button_action_move_top_right;
            } else if (iOrdinal == 1) {
                i = R.string.accessibility_floating_button_action_move_bottom_right;
            } else if (iOrdinal == 2) {
                i = R.string.accessibility_floating_button_action_move_top_left;
            } else {
                if (iOrdinal != 3) {
                    throw new RuntimeException(null, null);
                }
                i = R.string.accessibility_floating_button_action_move_bottom_left;
            }
            String string = menuViewLayer.getContext().getString(i);
            MenuViewLayer.AnonymousClass4 anonymousClass4 = new MenuViewLayer.AnonymousClass4();
            anonymousClass4.this$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.createMoreOptionsPopup(string, anonymousClass4).show(view);
        }
    }
}
