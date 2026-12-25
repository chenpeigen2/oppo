package com.android.systemui.wallet.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class WalletCardCarousel extends RecyclerView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public float mCardCenterToScreenCenterDistancePx;
    public float mCardEdgeToCenterDistance;
    public int mCardHeightPx;
    public int mCardMarginPx;
    public OnCardScrollListener mCardScrollListener;
    public int mCardWidthPx;
    public int mCenteredAdapterPosition;
    public float mCornerRadiusPx;
    public float mEdgeToCenterDistance;
    public int mExpectedViewWidth;
    public OnSelectionListener mSelectionListener;
    public final Rect mSystemGestureExclusionZone;
    public int mTotalCardWidth;
    public final WalletCardCarouselAdapter mWalletCardCarouselAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CardCarouselAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
        public CardCarouselAccessibilityDelegate(WalletCardCarousel walletCardCarousel) {
            super(walletCardCarousel);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32768) {
                WalletCardCarousel walletCardCarousel = WalletCardCarousel.this;
                walletCardCarousel.scrollToPosition(walletCardCarousel.getChildAdapterPosition(view));
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CardCarouselScrollListener extends RecyclerView.OnScrollListener {
        public int mOldState;
        public /* synthetic */ WalletCardCarousel this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0 && i != this.mOldState) {
                this.this$0.performHapticFeedback(1);
            }
            this.mOldState = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            WalletCardCarousel walletCardCarousel = this.this$0;
            walletCardCarousel.mCenteredAdapterPosition = -1;
            walletCardCarousel.mEdgeToCenterDistance = Float.MAX_VALUE;
            walletCardCarousel.mCardCenterToScreenCenterDistancePx = Float.MAX_VALUE;
            for (int i3 = 0; i3 < walletCardCarousel.getChildCount(); i3++) {
                walletCardCarousel.updateCardView(walletCardCarousel.getChildAt(i3));
            }
            int i4 = walletCardCarousel.mCenteredAdapterPosition;
            if (i4 == -1 || i == 0) {
                return;
            }
            int i5 = i4 + (walletCardCarousel.mEdgeToCenterDistance > 0.0f ? 1 : -1);
            if (i5 < 0 || i5 >= walletCardCarousel.mWalletCardCarouselAdapter.mData.size()) {
                return;
            }
            ((WalletView) walletCardCarousel.mCardScrollListener).onCardScroll((WalletCardViewInfo) walletCardCarousel.mWalletCardCarouselAdapter.mData.get(walletCardCarousel.mCenteredAdapterPosition), (WalletCardViewInfo) walletCardCarousel.mWalletCardCarouselAdapter.mData.get(i5), Math.abs(walletCardCarousel.mEdgeToCenterDistance) / walletCardCarousel.mCardEdgeToCenterDistance);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CarouselSnapHelper extends PagerSnapHelper {
        public CarouselSnapHelper() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final RecyclerView.SmoothScroller createScroller(final RecyclerView.LayoutManager layoutManager) {
            return new LinearSmoothScroller(WalletCardCarousel.this.getContext()) { // from class: com.android.systemui.wallet.ui.WalletCardCarousel.CarouselSnapHelper.1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 200.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateTimeForScrolling(int i) {
                    return Math.min(80, super.calculateTimeForScrolling(i));
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    int[] iArrCalculateDistanceToFinalSnap = CarouselSnapHelper.this.calculateDistanceToFinalSnap(layoutManager, view);
                    int i = iArrCalculateDistanceToFinalSnap[0];
                    int i2 = iArrCalculateDistanceToFinalSnap[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iCalculateTimeForDeceleration > 0) {
                        action.update(i, i2, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
                    }
                }
            };
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
            View viewFindSnapView = super.findSnapView(layoutManager);
            if (viewFindSnapView == null) {
                return null;
            }
            WalletCardViewInfo walletCardViewInfo = ((WalletCardViewHolder) viewFindSnapView.getTag()).mCardViewInfo;
            WalletCardCarousel walletCardCarousel = WalletCardCarousel.this;
            ((WalletScreenController) walletCardCarousel.mSelectionListener).onCardSelected(walletCardViewInfo);
            ((WalletView) walletCardCarousel.mCardScrollListener).onCardScroll(walletCardViewInfo, walletCardViewInfo, 0.0f);
            return viewFindSnapView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCardScrollListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSelectionListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WalletCardCarouselAdapter extends RecyclerView.Adapter {
        public List mData = Collections.EMPTY_LIST;

        public WalletCardCarouselAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mData.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i) {
            return ((WalletCardViewInfo) this.mData.get(i)).getCardId().hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            WalletCardViewHolder walletCardViewHolder = (WalletCardViewHolder) viewHolder;
            WalletCardViewInfo walletCardViewInfo = (WalletCardViewInfo) this.mData.get(i);
            walletCardViewHolder.mCardViewInfo = walletCardViewInfo;
            CardView cardView = walletCardViewHolder.mCardView;
            if (walletCardViewInfo.getCardId().isEmpty()) {
                walletCardViewHolder.mImageView.setScaleType(ImageView.ScaleType.CENTER);
            }
            walletCardViewHolder.mImageView.setImageDrawable(walletCardViewInfo.getCardDrawable());
            cardView.setContentDescription(walletCardViewInfo.getContentDescription());
            WalletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0 walletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0 = new WalletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0();
            walletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0.f$0 = this;
            walletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0.f$1 = i;
            walletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0.f$2 = walletCardViewInfo;
            VarHandle.storeStoreFence();
            cardView.setOnClickListener(walletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.wallet_card_view, viewGroup, false);
            WalletCardViewHolder walletCardViewHolder = new WalletCardViewHolder(viewM);
            CardView cardView = (CardView) viewM.requireViewById(R.id.card);
            walletCardViewHolder.mCardView = cardView;
            walletCardViewHolder.mImageView = (ImageView) cardView.requireViewById(R.id.card_image);
            VarHandle.storeStoreFence();
            WalletCardCarousel walletCardCarousel = WalletCardCarousel.this;
            cardView.setRadius(walletCardCarousel.mCornerRadiusPx);
            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
            layoutParams.width = walletCardCarousel.getCardWidthPx();
            layoutParams.height = walletCardCarousel.getCardHeightPx();
            viewM.setTag(walletCardViewHolder);
            return walletCardViewHolder;
        }
    }

    public WalletCardCarousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSystemGestureExclusionZone = new Rect();
        this.mCenteredAdapterPosition = -1;
        this.mEdgeToCenterDistance = Float.MAX_VALUE;
        this.mCardCenterToScreenCenterDistancePx = Float.MAX_VALUE;
        setLayoutManager(new LinearLayoutManager(0));
        CardCarouselScrollListener cardCarouselScrollListener = new CardCarouselScrollListener();
        cardCarouselScrollListener.this$0 = this;
        cardCarouselScrollListener.mOldState = -1;
        VarHandle.storeStoreFence();
        addOnScrollListener(cardCarouselScrollListener);
        new CarouselSnapHelper().attachToRecyclerView(this);
        WalletCardCarouselAdapter walletCardCarouselAdapter = new WalletCardCarouselAdapter();
        this.mWalletCardCarouselAdapter = walletCardCarouselAdapter;
        walletCardCarouselAdapter.setHasStableIds(true);
        setAdapter(walletCardCarouselAdapter);
        ViewCompat.setAccessibilityDelegate(this, new CardCarouselAccessibilityDelegate(this));
        Context context2 = getContext();
        DotIndicatorDecoration dotIndicatorDecoration = new DotIndicatorDecoration();
        dotIndicatorDecoration.mPaint = new Paint(1);
        dotIndicatorDecoration.mUnselectedRadius = context2.getResources().getDimensionPixelSize(R.dimen.card_carousel_dot_unselected_radius);
        dotIndicatorDecoration.mSelectedRadius = context2.getResources().getDimensionPixelSize(R.dimen.card_carousel_dot_selected_radius);
        dotIndicatorDecoration.mDotMargin = context2.getResources().getDimensionPixelSize(R.dimen.card_carousel_dot_margin);
        dotIndicatorDecoration.mUnselectedColor = context2.getColor(R.color.material_dynamic_neutral70);
        dotIndicatorDecoration.mSelectedColor = context2.getColor(R.color.material_dynamic_neutral100);
        VarHandle.storeStoreFence();
        addItemDecoration(dotIndicatorDecoration);
    }

    public int getCardHeightPx() {
        return this.mCardHeightPx;
    }

    public int getCardWidthPx() {
        return this.mCardWidthPx;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        if (this.mWalletCardCarouselAdapter.getItemCount() > 1 && width < this.mTotalCardWidth * 1.5d) {
            this.mSystemGestureExclusionZone.set(0, 0, width, getHeight());
            setSystemGestureExclusionRects(Collections.singletonList(this.mSystemGestureExclusionZone));
        }
        if (width != this.mExpectedViewWidth) {
            updatePadding(width);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int i = this.mCardMarginPx;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i;
        WalletCardCarousel$$ExternalSyntheticLambda0 walletCardCarousel$$ExternalSyntheticLambda0 = new WalletCardCarousel$$ExternalSyntheticLambda0();
        walletCardCarousel$$ExternalSyntheticLambda0.f$0 = this;
        walletCardCarousel$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        view.addOnLayoutChangeListener(walletCardCarousel$$ExternalSyntheticLambda0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i) {
        super.scrollToPosition(i);
        ((WalletScreenController) this.mSelectionListener).onCardSelected((WalletCardViewInfo) this.mWalletCardCarouselAdapter.mData.get(i));
    }

    public void setCardScrollListener(OnCardScrollListener onCardScrollListener) {
        this.mCardScrollListener = onCardScrollListener;
    }

    public void setExpectedViewWidth(int i) {
        if (this.mExpectedViewWidth == i) {
            return;
        }
        this.mExpectedViewWidth = i;
        Resources resources = getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int iRound = Math.round(Math.min(i, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels)) * 0.69f);
        this.mCardWidthPx = iRound;
        this.mCardHeightPx = Math.round(iRound / 1.5909091f);
        int i2 = this.mCardWidthPx;
        this.mCornerRadiusPx = i2 * 0.035714287f;
        this.mCardMarginPx = Math.round(i2 * (-0.03f));
        int dimensionPixelSize = (resources.getDimensionPixelSize(R.dimen.card_margin) * 2) + this.mCardWidthPx;
        this.mTotalCardWidth = dimensionPixelSize;
        this.mCardEdgeToCenterDistance = dimensionPixelSize / 2.0f;
        updatePadding(i);
        OnSelectionListener onSelectionListener = this.mSelectionListener;
        if (onSelectionListener != null) {
            ((WalletScreenController) onSelectionListener).queryWalletCards();
        }
    }

    public void setSelectionListener(OnSelectionListener onSelectionListener) {
        this.mSelectionListener = onSelectionListener;
    }

    public final void updateCardView(View view) {
        CardView cardView = ((WalletCardViewHolder) view.getTag()).mCardView;
        float width = getWidth() / 2.0f;
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float f = left - width;
        float fMax = Math.max(0.83f, 1.0f - Math.abs(f / view.getWidth()));
        cardView.setScaleX(fMax);
        cardView.setScaleY(fMax);
        int right = left < width ? view.getRight() + this.mCardMarginPx : view.getLeft() - this.mCardMarginPx;
        if (Math.abs(f) >= this.mCardCenterToScreenCenterDistancePx || getChildAdapterPosition(view) == -1) {
            return;
        }
        this.mCenteredAdapterPosition = getChildAdapterPosition(view);
        this.mEdgeToCenterDistance = right - width;
        this.mCardCenterToScreenCenterDistancePx = Math.abs(f);
    }

    public final void updatePadding(int i) {
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iMax = Math.max(0, ((i - this.mTotalCardWidth) / 2) - this.mCardMarginPx);
        setPadding(iMax, getPaddingTop(), iMax, getPaddingBottom());
        WalletCardCarouselAdapter walletCardCarouselAdapter = this.mWalletCardCarouselAdapter;
        if (walletCardCarouselAdapter == null || walletCardCarouselAdapter.getItemCount() <= 0 || (i2 = this.mCenteredAdapterPosition) == -1 || (viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i2)) == null) {
            return;
        }
        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
        scrollBy(((view.getRight() + view.getLeft()) / 2) - ((getRight() + getLeft()) / 2), 0);
    }

    public WalletCardCarousel(Context context) {
        this(context, null);
    }
}
