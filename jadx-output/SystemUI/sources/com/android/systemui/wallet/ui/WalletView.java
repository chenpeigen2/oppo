package com.android.systemui.wallet.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.wallet.ui.WalletCardCarousel;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class WalletView extends FrameLayout implements WalletCardCarousel.OnCardScrollListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Button mActionButton;
    public final float mAnimationTranslationX;
    public final Button mAppButton;
    public final WalletCardCarousel mCardCarousel;
    public final ViewGroup mCardCarouselContainer;
    public final TextView mCardLabel;
    public View.OnClickListener mDeviceLockedActionOnClickListener;
    public final ViewGroup mEmptyStateView;
    public final TextView mErrorView;
    public FalsingCollector mFalsingCollector;
    public final ImageView mIcon;
    public boolean mIsDeviceLocked;
    public boolean mIsUdfpsEnabled;
    public final Interpolator mOutInterpolator;
    public View.OnClickListener mShowWalletAppOnClickListener;
    public final Button mToolbarAppButton;

    public WalletView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsDeviceLocked = false;
        this.mIsUdfpsEnabled = false;
        FrameLayout.inflate(context, R.layout.wallet_fullscreen, this);
        this.mCardCarouselContainer = (ViewGroup) requireViewById(R.id.card_carousel_container);
        WalletCardCarousel walletCardCarousel = (WalletCardCarousel) requireViewById(R.id.card_carousel);
        this.mCardCarousel = walletCardCarousel;
        walletCardCarousel.setCardScrollListener(this);
        this.mIcon = (ImageView) requireViewById(R.id.icon);
        this.mCardLabel = (TextView) requireViewById(R.id.label);
        this.mAppButton = (Button) requireViewById(R.id.wallet_app_button);
        this.mToolbarAppButton = (Button) requireViewById(R.id.wallet_toolbar_app_button);
        this.mActionButton = (Button) requireViewById(R.id.wallet_action_button);
        this.mErrorView = (TextView) requireViewById(R.id.error_view);
        this.mEmptyStateView = (ViewGroup) requireViewById(R.id.wallet_empty_state);
        this.mOutInterpolator = AnimationUtils.loadInterpolator(context, android.R.interpolator.accelerate_cubic);
        this.mAnimationTranslationX = walletCardCarousel.getCardWidthPx() / 4.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FalsingCollector falsingCollector = this.mFalsingCollector;
        if (falsingCollector != null) {
            falsingCollector.onTouchEvent(motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        FalsingCollector falsingCollector2 = this.mFalsingCollector;
        if (falsingCollector2 != null) {
            falsingCollector2.onMotionEventComplete();
        }
        return zDispatchTouchEvent;
    }

    public Button getActionButton() {
        return this.mActionButton;
    }

    @VisibleForTesting
    public Button getAppButton() {
        return this.mAppButton;
    }

    public WalletCardCarousel getCardCarousel() {
        return this.mCardCarousel;
    }

    @VisibleForTesting
    public ViewGroup getCardCarouselContainer() {
        return this.mCardCarouselContainer;
    }

    @VisibleForTesting
    public TextView getCardLabel() {
        return this.mCardLabel;
    }

    @VisibleForTesting
    public ViewGroup getEmptyStateView() {
        return this.mEmptyStateView;
    }

    @VisibleForTesting
    public TextView getErrorView() {
        return this.mErrorView;
    }

    @VisibleForTesting
    public ImageView getIcon() {
        return this.mIcon;
    }

    public final void onCardScroll(WalletCardViewInfo walletCardViewInfo, WalletCardViewInfo walletCardViewInfo2, float f) {
        CharSequence[] charSequenceArrSplit = walletCardViewInfo.getLabel().toString().split("\\n");
        CharSequence label = charSequenceArrSplit.length == 2 ? charSequenceArrSplit[0] : walletCardViewInfo.getLabel();
        Context context = ((FrameLayout) this).mContext;
        Drawable icon = walletCardViewInfo.getIcon();
        if (icon != null) {
            icon.setTint(Utils.getColorAttrDefaultColor(android.R.^attr-private.clickColor, 0, context));
        }
        renderActionButton(walletCardViewInfo, this.mIsDeviceLocked, this.mIsUdfpsEnabled);
        boolean zEquals = walletCardViewInfo2 != null ? walletCardViewInfo.getCardId().equals(walletCardViewInfo2.getCardId()) : false;
        TextView textView = this.mCardLabel;
        if (zEquals) {
            textView.setAlpha(1.0f);
            this.mIcon.setAlpha(1.0f);
            this.mActionButton.setAlpha(1.0f);
        } else {
            textView.setText(label);
            this.mIcon.setImageDrawable(icon);
            this.mCardLabel.setAlpha(f);
            this.mIcon.setAlpha(f);
            this.mActionButton.setAlpha(f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mCardCarousel.setExpectedViewWidth(getWidth());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mCardCarousel.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public final void renderActionButton(WalletCardViewInfo walletCardViewInfo, boolean z, boolean z2) {
        View.OnClickListener onClickListener;
        String[] strArrSplit = walletCardViewInfo.getLabel().toString().split("\\n");
        String str = strArrSplit.length == 2 ? strArrSplit[1] : null;
        if (z2 || str == null) {
            this.mActionButton.setVisibility(8);
            return;
        }
        this.mActionButton.setVisibility(0);
        this.mActionButton.setText(str);
        Button button = this.mActionButton;
        if (z) {
            onClickListener = this.mDeviceLockedActionOnClickListener;
        } else {
            WalletView$$ExternalSyntheticLambda0 walletView$$ExternalSyntheticLambda0 = new WalletView$$ExternalSyntheticLambda0();
            walletView$$ExternalSyntheticLambda0.f$0 = walletCardViewInfo;
            VarHandle.storeStoreFence();
            onClickListener = walletView$$ExternalSyntheticLambda0;
        }
        button.setOnClickListener(onClickListener);
    }

    public void setDeviceLockedActionOnClickListener(View.OnClickListener onClickListener) {
        this.mDeviceLockedActionOnClickListener = onClickListener;
    }

    public void setFalsingCollector(FalsingCollector falsingCollector) {
        this.mFalsingCollector = falsingCollector;
    }

    public void setShowWalletAppOnClickListener(View.OnClickListener onClickListener) {
        this.mShowWalletAppOnClickListener = onClickListener;
    }

    public final void showCardCarousel(List list, int i, boolean z, boolean z2) {
        boolean z3;
        boolean zEquals;
        WalletCardCarousel walletCardCarousel = this.mCardCarousel;
        boolean z4 = this.mIsDeviceLocked != z;
        WalletCardCarousel.WalletCardCarouselAdapter walletCardCarouselAdapter = walletCardCarousel.mWalletCardCarouselAdapter;
        List list2 = walletCardCarouselAdapter.mData;
        walletCardCarouselAdapter.mData = list;
        if (z4 || list2.size() != list.size()) {
            walletCardCarouselAdapter.notifyDataSetChanged();
            z3 = true;
            break;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            WalletCardViewInfo walletCardViewInfo = (WalletCardViewInfo) list2.get(i2);
            WalletCardViewInfo walletCardViewInfo2 = (WalletCardViewInfo) list.get(i2);
            if (walletCardViewInfo2 == null) {
                walletCardViewInfo.getClass();
                zEquals = false;
            } else {
                zEquals = walletCardViewInfo.getCardId().equals(walletCardViewInfo2.getCardId());
            }
            if (!zEquals) {
                walletCardCarouselAdapter.notifyDataSetChanged();
                z3 = true;
                break;
            }
        }
        z3 = false;
        walletCardCarousel.scrollToPosition(i);
        WalletCardViewInfo walletCardViewInfo3 = (WalletCardViewInfo) list.get(i);
        ((WalletView) walletCardCarousel.mCardScrollListener).onCardScroll(walletCardViewInfo3, walletCardViewInfo3, 0.0f);
        this.mIsDeviceLocked = z;
        this.mIsUdfpsEnabled = z2;
        this.mCardCarouselContainer.setVisibility(0);
        this.mCardCarousel.setVisibility(0);
        this.mErrorView.setVisibility(8);
        this.mEmptyStateView.setVisibility(8);
        ImageView imageView = this.mIcon;
        Context context = ((FrameLayout) this).mContext;
        Drawable icon = ((WalletCardViewInfo) list.get(i)).getIcon();
        if (icon != null) {
            icon.setTint(Utils.getColorAttrDefaultColor(android.R.^attr-private.clickColor, 0, context));
        }
        imageView.setImageDrawable(icon);
        TextView textView = this.mCardLabel;
        WalletCardViewInfo walletCardViewInfo4 = (WalletCardViewInfo) list.get(i);
        CharSequence[] charSequenceArrSplit = walletCardViewInfo4.getLabel().toString().split("\\n");
        textView.setText(charSequenceArrSplit.length == 2 ? charSequenceArrSplit[0] : walletCardViewInfo4.getLabel());
        int i3 = getResources().getConfiguration().orientation;
        if (i3 == 1) {
            this.mAppButton.setVisibility(0);
            this.mToolbarAppButton.setVisibility(8);
            this.mCardLabel.setVisibility(0);
            requireViewById(R.id.dynamic_placeholder).setVisibility(0);
            this.mAppButton.setOnClickListener(this.mShowWalletAppOnClickListener);
        } else if (i3 == 2) {
            this.mToolbarAppButton.setVisibility(0);
            this.mAppButton.setVisibility(8);
            this.mCardLabel.setVisibility(8);
            requireViewById(R.id.dynamic_placeholder).setVisibility(8);
            this.mToolbarAppButton.setOnClickListener(this.mShowWalletAppOnClickListener);
        }
        WalletCardCarousel walletCardCarousel2 = this.mCardCarousel;
        walletCardCarousel2.setAdapter(walletCardCarousel2.mWalletCardCarouselAdapter);
        ViewGroup.LayoutParams layoutParams = this.mCardCarouselContainer.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(R.dimen.wallet_card_carousel_container_top_margin);
        }
        renderActionButton((WalletCardViewInfo) list.get(i), z, this.mIsUdfpsEnabled);
        if (z3) {
            View[] viewArr = {this.mIcon, this.mCardLabel, this.mActionButton};
            for (int i4 = 0; i4 < 3; i4++) {
                View view = viewArr[i4];
                if (view.getVisibility() == 0) {
                    view.setAlpha(0.0f);
                    view.animate().alpha(1.0f).setDuration(100L).start();
                }
            }
        }
    }

    public final void showEmptyStateView(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, WalletScreenController$$ExternalSyntheticLambda4 walletScreenController$$ExternalSyntheticLambda4) {
        this.mEmptyStateView.setVisibility(0);
        this.mErrorView.setVisibility(8);
        this.mCardCarousel.setVisibility(8);
        this.mIcon.setImageDrawable(drawable);
        this.mIcon.setContentDescription(charSequence);
        this.mCardLabel.setText(R.string.wallet_empty_state_label);
        ((ImageView) this.mEmptyStateView.requireViewById(R.id.empty_state_icon)).setImageDrawable(((FrameLayout) this).mContext.getDrawable(R.drawable.ic_qs_plus));
        ((TextView) this.mEmptyStateView.requireViewById(R.id.empty_state_title)).setText(charSequence2);
        this.mEmptyStateView.setOnClickListener(walletScreenController$$ExternalSyntheticLambda4);
        this.mAppButton.setOnClickListener(walletScreenController$$ExternalSyntheticLambda4);
    }

    public WalletView(Context context) {
        this(context, null);
    }
}
