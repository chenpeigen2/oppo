package com.oplus.systemui.qs.mydevice;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.qs.TouchAnimator;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MyDevicePanel extends FrameLayout {
    private static final String ACTION_MYDEVICE_HOME_PAGE = "com.oplus.mydevices.ACTION_DEVICE_CARD_HOME_ACTIVITY";
    public static final Companion Companion = new Companion();
    private static final String TAG = "MyDevicePanel";
    private ViewController.OnConfigurationChangedListener mConfigListener;
    public int mExpandGap;
    private SpringOverScroller mSpringOverScroller;
    private TouchAnimator mTouchAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MyDevicePanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void computeScroll() {
        QSFragmentHelper.getInstance().computeScroll(this, this.mSpringOverScroller);
    }

    public final SpringOverScroller getSpringOverScroller() {
        return this.mSpringOverScroller;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        updateResources();
        ViewController.OnConfigurationChangedListener onConfigurationChangedListener = this.mConfigListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChange(configuration);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        OplusNotificationLogger.logDevicePanel(TAG, "onFinishInflate");
        super.onFinishInflate();
        this.mSpringOverScroller = new SpringOverScroller(((FrameLayout) this).mContext);
        TouchAnimator.Builder builder = new TouchAnimator.Builder();
        builder.addFloat(this, "alpha", 0.0f, 1.0f);
        this.mTouchAnimator = builder.setStartDelay(0.65f).build();
        updateResources();
    }

    public void setExpansion(float f) {
        TouchAnimator touchAnimator = this.mTouchAnimator;
        if (touchAnimator != null) {
            touchAnimator.setPosition(f);
        }
    }

    public final void setOnConfigurationChangeListener(ViewController.OnConfigurationChangedListener onConfigurationChangedListener) {
        this.mConfigListener = onConfigurationChangedListener;
    }

    public final void updateResources() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_mydevices_margin_start);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_mydevices_margin_end);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || dimensionPixelSize != layoutParams2.getMarginStart() || layoutParams2 == null || dimensionPixelSize2 != layoutParams2.getMarginEnd()) {
            if (layoutParams2 != null) {
                layoutParams2.setMarginsRelative(dimensionPixelSize, 0, dimensionPixelSize2, 0);
            }
            if (layoutParams2 != null) {
                setLayoutParams(layoutParams2);
            }
        }
        this.mExpandGap = getResources().getDimensionPixelSize(R.dimen.qs_mydevices_expand_top_gap);
    }
}
