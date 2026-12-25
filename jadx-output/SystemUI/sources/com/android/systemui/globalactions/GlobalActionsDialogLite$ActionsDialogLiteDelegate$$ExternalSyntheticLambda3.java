package com.android.systemui.globalactions;

import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(systemUIDialog.getContext(), R.style.Control_ListPopupWindow);
        GlobalActionsPopupMenu globalActionsPopupMenu = new GlobalActionsPopupMenu(contextThemeWrapper);
        globalActionsPopupMenu.mMenuVerticalPadding = 0;
        globalActionsPopupMenu.mGlobalActionsSidePadding = 0;
        globalActionsPopupMenu.mMaximumWidthThresholdDp = 800;
        globalActionsPopupMenu.mContext = contextThemeWrapper;
        Resources resources = contextThemeWrapper.getResources();
        globalActionsPopupMenu.setBackgroundDrawable(resources.getDrawable(R.drawable.global_actions_popup_bg, contextThemeWrapper.getTheme()));
        globalActionsPopupMenu.setInputMethodMode(2);
        globalActionsPopupMenu.setModal(true);
        globalActionsPopupMenu.mGlobalActionsSidePadding = resources.getDimensionPixelSize(R.dimen.global_actions_side_margin);
        globalActionsPopupMenu.mMenuVerticalPadding = resources.getDimensionPixelSize(R.dimen.control_menu_vertical_padding);
        GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda8 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda8 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda8();
        globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda8.f$0 = actionsDialogLiteDelegate;
        VarHandle.storeStoreFence();
        globalActionsPopupMenu.setOnItemClickListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda8);
        GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9();
        globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9.f$0 = actionsDialogLiteDelegate;
        VarHandle.storeStoreFence();
        globalActionsPopupMenu.setOnItemLongClickListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9);
        globalActionsPopupMenu.setAnchorView(systemUIDialog.findViewById(R.id.global_actions_overflow_button));
        globalActionsPopupMenu.setAdapter(actionsDialogLiteDelegate.mOverflowAdapter);
        actionsDialogLiteDelegate.mOverflowPopup = globalActionsPopupMenu;
        globalActionsPopupMenu.show();
    }
}
