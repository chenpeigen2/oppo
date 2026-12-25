package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class IntrinsicSizeFrameLayout extends FrameLayout {
    public static final Logger LOG = new Logger("IntrinsicSizeFrameLayout");
    public int intrinsicHeight;
    public int intrinsicWidth;
    public Object lastInsets;
    public final Rect windowVisibleDisplayRect;

    public IntrinsicSizeFrameLayout(Context context) throws Resources.NotFoundException {
        super(context);
        this.intrinsicHeight = 0;
        this.intrinsicWidth = 0;
        this.windowVisibleDisplayRect = new Rect();
        init(context, null, 0);
    }

    public final float convertDpToPixel(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    public final int getIntrinsicMeasureSpec(int i, int i2) {
        if (i2 > 0) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == 0) {
                return View.MeasureSpec.makeMeasureSpec(this.intrinsicHeight, 1073741824);
            }
            if (mode == Integer.MIN_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(Math.min(size, this.intrinsicHeight), 1073741824);
            }
        }
        return i;
    }

    public final void init(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int i2;
        int i3;
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIntrinsicSizeFrameLayout, i, 0);
        this.intrinsicHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.intrinsicWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        Logger logger = LOG;
        logger.atInfo("CardViewIntrinsicAttribute(" + this.intrinsicWidth + ", " + this.intrinsicHeight + ")");
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_HEIGHT;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            this.intrinsicHeight = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f);
        } else {
            logger.atInfo("PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_HEIGHT not found");
        }
        PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_WIDTH;
        if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
            this.intrinsicWidth = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, 0.0f);
        } else {
            logger.atInfo("PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_WIDTH not found");
        }
        logger.atInfo("CardViewIntrinsicPartnerConfig(" + this.intrinsicWidth + ", " + this.intrinsicHeight + ")");
        if (PartnerConfigHelper.shouldApplyModalDialog(context)) {
            this.windowVisibleDisplayRect.set(((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds());
            int iWidth = this.windowVisibleDisplayRect.width();
            int iHeight = this.windowVisibleDisplayRect.height();
            int iMax = Math.max(iWidth, iHeight);
            int iMin = Math.min(iWidth, iHeight);
            TypedValue typedValue = new TypedValue();
            getContext().getResources().getValue(R.dimen.modal_dialog_size_ratio, typedValue, true);
            float f = typedValue.getFloat();
            Point point = new Point(Math.max((int) convertDpToPixel(getContext().getResources().getInteger(R.integer.modal_dialog_min_largest_edge_dp)), Math.min((int) (iMax * f), (int) convertDpToPixel(getContext().getResources().getInteger(R.integer.modal_dialog_max_largest_edge_dp)))), Math.max((int) convertDpToPixel(getContext().getResources().getInteger(R.integer.modal_dialog_min_smallest_edge_dp)), Math.min((int) (iMin * f), (int) convertDpToPixel(getContext().getResources().getInteger(R.integer.modal_dialog_max_smallest_edge_dp)))));
            if (iWidth >= iHeight) {
                i2 = point.x;
                i3 = point.y;
            } else {
                i2 = point.y;
                i3 = point.x;
            }
            Point point2 = new Point(i2, i3);
            this.intrinsicHeight = point2.y;
            this.intrinsicWidth = point2.x;
        }
    }

    public boolean isWindowSizeSmallerThanDisplaySize() {
        this.windowVisibleDisplayRect.set(((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds());
        Display display = getDisplay();
        if (display == null) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return this.windowVisibleDisplayRect.width() > 0 && this.windowVisibleDisplayRect.width() < displayMetrics.widthPixels;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        boolean zIsGlifExpressiveEnabled = PartnerConfigHelper.isGlifExpressiveEnabled(getContext());
        boolean zShouldApplyModalDialog = PartnerConfigHelper.shouldApplyModalDialog(getContext());
        Logger logger = LOG;
        Locale locale = Locale.US;
        logger.atInfo("Apply edge to edge, glifExpressiveEnabled: " + zIsGlifExpressiveEnabled + ", isAtLeastLollipop: " + Boolean.TRUE + ", windowInsetBottom: " + systemWindowInsetBottom + ",  isModalDialog: " + zShouldApplyModalDialog);
        if (zIsGlifExpressiveEnabled && systemWindowInsetBottom >= 0 && !zShouldApplyModalDialog) {
            View viewFindViewById = findViewById(R.id.suc_intrinsic_size_layout);
            int paddingBottom = viewFindViewById != null ? viewFindViewById.getPaddingBottom() : 0;
            logger.atDebug("applyEdgeToEdge, paddingBottom: " + paddingBottom);
            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), 0, paddingBottom);
        }
        this.lastInsets = windowInsets;
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (PartnerConfigHelper.shouldApplyModalDialog(getContext())) {
            setBackgroundResource(R.drawable.corner);
            setClipToOutline(true);
        }
        if (this.lastInsets == null) {
            requestApplyInsets();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicMeasureSpec;
        if (!PartnerConfigHelper.shouldApplyModalDialog(getContext())) {
            if (isWindowSizeSmallerThanDisplaySize()) {
                getWindowVisibleDisplayFrame(this.windowVisibleDisplayRect);
                intrinsicMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.windowVisibleDisplayRect.width(), 1073741824);
            } else {
                intrinsicMeasureSpec = getIntrinsicMeasureSpec(i, this.intrinsicWidth);
            }
            super.onMeasure(intrinsicMeasureSpec, getIntrinsicMeasureSpec(i2, this.intrinsicHeight));
            return;
        }
        int i3 = this.intrinsicHeight;
        if (this.lastInsets != null) {
            WindowMetrics currentWindowMetrics = ((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics();
            WindowInsets windowInsets = (WindowInsets) this.lastInsets;
            int iHeight = (currentWindowMetrics.getBounds().height() - windowInsets.getSystemWindowInsetTop()) - windowInsets.getSystemWindowInsetBottom();
            if (this.intrinsicHeight > iHeight) {
                i3 = iHeight;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.intrinsicWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.intrinsicHeight == 0 && this.intrinsicWidth == 0) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            setElevation(0.0f);
        }
        if (PartnerConfigHelper.shouldApplyModalDialog(getContext())) {
            setElevation(0.0f);
        }
        super.setLayoutParams(layoutParams);
    }

    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.intrinsicHeight = 0;
        this.intrinsicWidth = 0;
        this.windowVisibleDisplayRect = new Rect();
        init(context, attributeSet, 0);
    }

    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.intrinsicHeight = 0;
        this.intrinsicWidth = 0;
        this.windowVisibleDisplayRect = new Rect();
        init(context, attributeSet, i);
    }
}
