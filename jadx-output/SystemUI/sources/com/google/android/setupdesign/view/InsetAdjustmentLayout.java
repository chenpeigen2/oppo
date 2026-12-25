package com.google.android.setupdesign.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class InsetAdjustmentLayout extends LinearLayout {
    public static final Logger LOG = new Logger("InsetAdjustmentLayout");

    public InsetAdjustmentLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        View viewFindViewById = findViewById(R.id.suc_layout_status);
        if (PartnerConfigHelper.shouldApplyModalDialog(getContext()) && viewFindViewById != null) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), windowInsets.getSystemWindowInsetTop(), viewFindViewById.getPaddingRight(), Math.max(windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetBottom()));
            return windowInsets;
        }
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        boolean zIsGlifExpressiveEnabled = PartnerConfigHelper.isGlifExpressiveEnabled(getContext());
        Logger logger = LOG;
        Locale locale = Locale.US;
        logger.atInfo("Apply edge to edge, glifExpressiveEnabled: " + zIsGlifExpressiveEnabled + ", isAtLeastLollipop: " + Boolean.TRUE + ", windowInsetBottom: " + systemWindowInsetBottom);
        if (zIsGlifExpressiveEnabled && systemWindowInsetBottom >= 0) {
            View viewFindViewById2 = findViewById(R.id.suc_layout_status);
            int paddingBottom = viewFindViewById2 != null ? viewFindViewById2.getPaddingBottom() : 0;
            logger.atDebug("applyEdgeToEdge, paddingBottom: " + paddingBottom);
            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), 0, paddingBottom);
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    public InsetAdjustmentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InsetAdjustmentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
