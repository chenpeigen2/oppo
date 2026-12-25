package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.android.systemui.R;
import com.android.systemui.util.LargeScreenUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuAnchorHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OverlayMenuAnchorHelper";
    public final boolean applyRtlOnVertical;
    private final Context context;
    public float menuBottomMargin;
    public int menuContentWidth;
    public int menuHorizontalMargin;
    public float menuTopMargin;
    public boolean shouldShowHorizontal;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OverlayMenuAnchorHelper(Context context, boolean z) {
        this.context = context;
        this.applyRtlOnVertical = z;
        updateResources();
    }

    public final boolean showAtAbove(Rect rect, int i) {
        return !this.shouldShowHorizontal && rect.top >= i / 2;
    }

    public final void updateAnchorPosition(ViewGroup viewGroup, View view, Rect rect) {
        Resources resources;
        Configuration configuration;
        Configuration configuration2;
        boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(view.getResources());
        this.shouldShowHorizontal = zShouldUseSplitNotificationShade;
        if (!zShouldUseSplitNotificationShade) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(1, rect.height()));
            view.setTranslationX((!this.applyRtlOnVertical || (resources = view.getContext().getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) ? rect.right : -rect.right);
            view.setTranslationY(rect.top);
            return;
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(1, 1));
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        boolean z = (((float) rect.top) + this.menuBottomMargin) + this.menuTopMargin > ((float) (windowManager.getCurrentWindowMetrics().getBounds().height() - windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuAnchorHelper-->".concat("prepare, shouldAbove=" + z + ", notificationLocation=" + rect));
        }
        view.setTranslationY(z ? rect.bottom + this.menuBottomMargin : rect.top - this.menuTopMargin);
        Resources resources2 = view.getContext().getResources();
        view.setTranslationX(((resources2 == null || (configuration2 = resources2.getConfiguration()) == null || configuration2.getLayoutDirection() != 1) ? (rect.left - (this.menuContentWidth / 2)) - this.menuHorizontalMargin : (((-r0.width()) + rect.right) + (this.menuContentWidth / 2)) + this.menuHorizontalMargin) - r6.left);
    }

    public final void updateResources() {
        this.menuContentWidth = this.context.getResources().getDimensionPixelOffset(R.dimen.notification_popup_menu_width);
        this.menuTopMargin = this.context.getResources().getDimension(R.dimen.coui_popup_list_window_margin_top);
        this.menuBottomMargin = this.context.getResources().getDimension(R.dimen.coui_popup_list_window_margin_bottom_new);
        this.menuHorizontalMargin = this.context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_margin_horizontal);
    }
}
