package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil$1;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.uiutil.FollowHandManager;
import com.coui.appcompat.uiutil.ShadowUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIBottomAlertDialogAdjustUtil$2 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ COUIBottomAlertDialogAdjustUtil$1 val$onFirstLayoutListener;
    public /* synthetic */ Window val$window;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Resources.NotFoundException {
        this.val$window.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        COUIBottomAlertDialogAdjustUtil$1 cOUIBottomAlertDialogAdjustUtil$1 = this.val$onFirstLayoutListener;
        View viewFindViewById = cOUIBottomAlertDialogAdjustUtil$1.val$window.findViewById(R.id.parentPanel);
        if (viewFindViewById == null) {
            return;
        }
        Point point = cOUIBottomAlertDialogAdjustUtil$1.val$touchPositionPoint;
        View view = cOUIBottomAlertDialogAdjustUtil$1.val$anchorView;
        if (point == null) {
            FollowHandManager.init(view, 0, 0);
        } else {
            FollowHandManager.init(view, point.x, point.y);
        }
        Window window = cOUIBottomAlertDialogAdjustUtil$1.val$window;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
            Resources resources = window.getDecorView().getResources();
            int dimensionPixelOffset = resources != null ? resources.getDimensionPixelOffset(R.dimen.support_shadow_size_level_four) : 0;
            LinearLayout linearLayout = new LinearLayout(window.getContext());
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(Math.round(window.getContext().getResources().getConfiguration().screenWidthDp * window.getContext().getResources().getDisplayMetrics().density), FollowHandManager.getDecorViewRectInWindow().height()));
            if (FollowHandManager.ifWidthDpIsFullScreen(window.getContext()) && FollowHandManager.getWindowLocationOnScreen()[0] > 0) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(window.getAttributes());
                layoutParams.gravity = 8388659;
                layoutParams.x = FollowHandManager.getWindowLocationOnScreen()[0];
                layoutParams.y = FollowHandManager.getWindowLocationOnScreen()[1];
                window.setAttributes(layoutParams);
            }
            linearLayout.forceHasOverlappingRendering(false);
            linearLayout.setClipToOutline(false);
            linearLayout.setClipChildren(false);
            viewFindViewById2.setClipToOutline(false);
            COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById2;
            cOUIAlertDialogMaxLinearLayout.setClipChildren(false);
            ViewGroup viewGroup = (ViewGroup) viewFindViewById2.getParent();
            viewGroup.removeView(viewFindViewById2);
            viewGroup.addView(linearLayout);
            linearLayout.addView(viewFindViewById2);
            int color = window.getContext().getColor(R.color.coui_dialog_follow_hand_spot_shadow_color);
            viewFindViewById2.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_for_lowerP);
            ShadowUtils.setElevationToView(viewFindViewById2, 3, dimensionPixelOffset, color);
            Context context = window.getDecorView().getContext();
            viewFindViewById2.setBackground(context != null ? context.getDrawable(R.drawable.coui_alert_dialog_builder_background) : null);
            cOUIAlertDialogMaxLinearLayout.updatePadding(true);
            cOUIAlertDialogMaxLinearLayout.requestLayout();
            viewFindViewById2.requestLayout();
        }
        COUIBottomAlertDialogAdjustUtil$1.AnonymousClass1 anonymousClass1 = new COUIBottomAlertDialogAdjustUtil$1.AnonymousClass1();
        anonymousClass1.this$0 = cOUIBottomAlertDialogAdjustUtil$1;
        anonymousClass1.val$parentPanel = viewFindViewById;
        VarHandle.storeStoreFence();
        viewFindViewById.addOnLayoutChangeListener(anonymousClass1);
    }
}
