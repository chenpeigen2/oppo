package com.android.wm.shell.bubbles;

import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleOverflowContainerView extends LinearLayout {
    private static final String TAG = "Bubbles";
    private BubbleOverflowAdapter mAdapter;
    private final BubbleData.Listener mDataListener;
    private LinearLayout mEmptyState;
    private ImageView mEmptyStateImage;
    private TextView mEmptyStateSubtitle;
    private TextView mEmptyStateTitle;
    private BubbleExpandedViewManager mExpandedViewManager;
    private int mHorizontalMargin;
    private View.OnKeyListener mKeyListener;
    private List<Bubble> mOverflowBubbles;
    private BubblePositioner mPositioner;
    private RecyclerView mRecyclerView;
    private int mVerticalMargin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OverflowGridLayoutManager extends GridLayoutManager {
        public OverflowGridLayoutManager(BubbleOverflowContainerView bubbleOverflowContainerView, Context context, int i) {
            super(context, i);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
            int itemCount = state.getItemCount();
            int columnCountForAccessibility = super.getColumnCountForAccessibility(recycler, state);
            return itemCount < columnCountForAccessibility ? itemCount : columnCountForAccessibility;
        }
    }

    public BubbleOverflowContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mOverflowBubbles = new ArrayList();
        BubbleOverflowContainerView$$ExternalSyntheticLambda1 bubbleOverflowContainerView$$ExternalSyntheticLambda1 = new BubbleOverflowContainerView$$ExternalSyntheticLambda1();
        bubbleOverflowContainerView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyListener = bubbleOverflowContainerView$$ExternalSyntheticLambda1;
        this.mDataListener = new BubbleData.Listener() { // from class: com.android.wm.shell.bubbles.BubbleOverflowContainerView.1
            @Override // com.android.wm.shell.bubbles.BubbleData.Listener
            public void applyUpdate(BubbleData.Update update) {
                Bubble bubble = update.removedOverflowBubble;
                if (bubble != null) {
                    int iIndexOf = BubbleOverflowContainerView.this.mOverflowBubbles.indexOf(bubble);
                    BubbleOverflowContainerView.this.mOverflowBubbles.remove(bubble);
                    BubbleOverflowContainerView.this.mAdapter.notifyItemRemoved(iIndexOf);
                }
                Bubble bubble2 = update.addedOverflowBubble;
                if (bubble2 != null) {
                    int iIndexOf2 = BubbleOverflowContainerView.this.mOverflowBubbles.indexOf(bubble2);
                    BubbleOverflowContainerView bubbleOverflowContainerView = BubbleOverflowContainerView.this;
                    if (iIndexOf2 > 0) {
                        bubbleOverflowContainerView.mOverflowBubbles.remove(bubble2);
                        BubbleOverflowContainerView.this.mOverflowBubbles.add(0, bubble2);
                        BubbleOverflowContainerView.this.mAdapter.notifyItemMoved(iIndexOf2, 0);
                    } else {
                        bubbleOverflowContainerView.mOverflowBubbles.add(0, bubble2);
                        BubbleOverflowContainerView.this.mAdapter.notifyItemInserted(0);
                    }
                }
                BubbleOverflowContainerView.this.updateEmptyStateVisibility();
                BubbleLog.d("BubbleOverflowContainerView.applyUpdate() Apply overflow update, added=%s removed=%s", bubble2 != null ? bubble2.getKey() : "null", bubble != null ? bubble.getKey() : "null");
            }
        };
        setFocusableInTouchMode(true);
    }

    private int calculateOverflowColumns(int i) {
        Resources resources = getResources();
        int iRound = Math.round(i / resources.getDimension(R.dimen.bubble_name_width));
        return iRound > 0 ? iRound : resources.getInteger(R.integer.bubbles_overflow_columns);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4) {
            return false;
        }
        this.mExpandedViewManager.collapseStack();
        return true;
    }

    public void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubblePositioner bubblePositioner) {
        this.mExpandedViewManager = bubbleExpandedViewManager;
        this.mPositioner = bubblePositioner;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
        if (bubbleExpandedViewManager != null) {
            bubbleExpandedViewManager.updateWindowFlagsForBackpress(true);
        }
        setOnKeyListener(this.mKeyListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
        if (bubbleExpandedViewManager != null) {
            bubbleExpandedViewManager.updateWindowFlagsForBackpress(false);
        }
        setOnKeyListener(null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mRecyclerView = (RecyclerView) findViewById(R.id.bubble_overflow_recycler);
        this.mEmptyState = (LinearLayout) findViewById(R.id.bubble_overflow_empty_state);
        this.mEmptyStateTitle = (TextView) findViewById(R.id.bubble_overflow_empty_title);
        this.mEmptyStateSubtitle = (TextView) findViewById(R.id.bubble_overflow_empty_subtitle);
        this.mEmptyStateImage = (ImageView) findViewById(R.id.bubble_overflow_empty_state_image);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 1073741824 && this.mRecyclerView != null) {
            int size = View.MeasureSpec.getSize(i);
            RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
            if (size > 0 && (layoutManager instanceof OverflowGridLayoutManager)) {
                OverflowGridLayoutManager overflowGridLayoutManager = (OverflowGridLayoutManager) layoutManager;
                int iCalculateOverflowColumns = calculateOverflowColumns(size);
                if (overflowGridLayoutManager.getSpanCount() != iCalculateOverflowColumns) {
                    overflowGridLayoutManager.setSpanCount(iCalculateOverflowColumns);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void show() {
        requestFocus();
        updateOverflow();
    }

    public void updateEmptyStateVisibility() {
        this.mEmptyState.setVisibility(this.mOverflowBubbles.isEmpty() ? 0 : 8);
        this.mRecyclerView.setVisibility(this.mOverflowBubbles.isEmpty() ? 8 : 0);
    }

    public void updateFontSize() {
        float dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(17105820);
        this.mEmptyStateTitle.setTextSize(0, dimensionPixelSize);
        this.mEmptyStateSubtitle.setTextSize(0, dimensionPixelSize);
    }

    public void updateLocale() {
        this.mEmptyStateTitle.setText(((LinearLayout) this).mContext.getString(R.string.bubble_overflow_empty_title));
        this.mEmptyStateSubtitle.setText(((LinearLayout) this).mContext.getString(R.string.bubble_overflow_empty_subtitle));
    }

    public void updateOverflow() {
        this.mRecyclerView.setLayoutManager(new OverflowGridLayoutManager(this, getContext(), calculateOverflowColumns(getWidth())));
        if (this.mRecyclerView.getItemDecorationCount() == 0) {
            this.mRecyclerView.addItemDecoration(new OverflowItemDecoration(this, 0));
        }
        Context context = getContext();
        List<Bubble> list = this.mOverflowBubbles;
        BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
        Objects.requireNonNull(bubbleExpandedViewManager);
        BubbleOverflowContainerView$$ExternalSyntheticLambda0 bubbleOverflowContainerView$$ExternalSyntheticLambda0 = new BubbleOverflowContainerView$$ExternalSyntheticLambda0();
        bubbleOverflowContainerView$$ExternalSyntheticLambda0.f$0 = bubbleExpandedViewManager;
        VarHandle.storeStoreFence();
        BubbleOverflowAdapter bubbleOverflowAdapter = new BubbleOverflowAdapter(context, list, bubbleOverflowContainerView$$ExternalSyntheticLambda0, this.mPositioner);
        this.mAdapter = bubbleOverflowAdapter;
        this.mRecyclerView.setAdapter(bubbleOverflowAdapter);
        this.mOverflowBubbles.clear();
        this.mOverflowBubbles.addAll(this.mExpandedViewManager.getOverflowBubbles());
        this.mAdapter.notifyDataSetChanged();
        this.mExpandedViewManager.setOverflowListener(this.mDataListener);
        updateEmptyStateVisibility();
        updateTheme();
    }

    public void updateTheme() {
        Resources resources = getResources();
        boolean z = (resources.getConfiguration().uiMode & 48) == 32;
        this.mHorizontalMargin = resources.getDimensionPixelSize(R.dimen.bubble_overflow_item_padding_horizontal);
        this.mVerticalMargin = resources.getDimensionPixelSize(R.dimen.bubble_overflow_item_padding_vertical);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.invalidateItemDecorations();
        }
        this.mEmptyStateImage.setImageDrawable(z ? resources.getDrawable(R.drawable.bubble_ic_empty_overflow_dark) : resources.getDrawable(R.drawable.bubble_ic_empty_overflow_light));
        findViewById(R.id.bubble_overflow_container).setBackgroundColor(z ? resources.getColor(R.color.bubbles_dark) : resources.getColor(R.color.bubbles_light));
        int color = getContext().getColor(android.R.color.ripple_material_dark);
        int color2 = getContext().getColor(android.R.color.primary_text_holo_light);
        setBackgroundColor(color);
        this.mEmptyStateTitle.setTextColor(color2);
        this.mEmptyStateSubtitle.setTextColor(color2);
        TypefaceUtils.setTypeface(this.mEmptyStateTitle, TypefaceUtils.FontFamily.GSF_BODY_MEDIUM_EMPHASIZED);
        TypefaceUtils.setTypeface(this.mEmptyStateSubtitle, TypefaceUtils.FontFamily.GSF_BODY_MEDIUM);
        BubbleOverflowAdapter bubbleOverflowAdapter = this.mAdapter;
        if (bubbleOverflowAdapter != null) {
            bubbleOverflowAdapter.notifyDataSetChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OverflowItemDecoration extends RecyclerView.ItemDecoration {
        private OverflowItemDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            rect.left = BubbleOverflowContainerView.this.mHorizontalMargin;
            rect.top = BubbleOverflowContainerView.this.mVerticalMargin;
            rect.right = BubbleOverflowContainerView.this.mHorizontalMargin;
            rect.bottom = BubbleOverflowContainerView.this.mVerticalMargin;
        }

        public /* synthetic */ OverflowItemDecoration(BubbleOverflowContainerView bubbleOverflowContainerView, int i) {
            this();
        }
    }

    public BubbleOverflowContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleOverflowContainerView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleOverflowContainerView(Context context) {
        this(context, null);
    }
}
