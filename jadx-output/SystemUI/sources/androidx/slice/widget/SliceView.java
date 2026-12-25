package androidx.slice.widget;

import android.app.PendingIntent;
import android.app.slice.SliceMetrics;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.SliceMetadata;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import com.android.systemui.R;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda0;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SliceView extends ViewGroup implements Observer, View.OnClickListener {
    public static final AnonymousClass3 SLICE_ACTION_PRIORITY_COMPARATOR = new AnonymousClass3();
    public ActionRow mActionRow;
    public int mActionRowHeight;
    public List mActions;
    public int[] mClickInfo;
    public Slice mCurrentSlice;
    public boolean mCurrentSliceLoggedVisible;
    public SliceMetricsWrapper mCurrentSliceMetrics;
    public SliceChildView mCurrentView;
    public int mDownX;
    public int mDownY;
    public Handler mHandler;
    public boolean mInLongpress;
    public int mLargeHeight;
    public ListContent mListContent;
    public View.OnLongClickListener mLongClickListener;
    public final AnonymousClass1 mLongpressCheck;
    public int mMinTemplateHeight;
    public View.OnClickListener mOnClickListener;
    public boolean mPressing;
    public final AnonymousClass1 mRefreshLastUpdated;
    public int mShortcutSize;
    public boolean mShowActionDividers;
    public boolean mShowActions;
    public boolean mShowHeaderDivider;
    public final boolean mShowLastUpdated;
    public boolean mShowTitleItems;
    public SliceMetadata mSliceMetadata;
    public OnSliceActionListener mSliceObserver;
    public SliceStyle mSliceStyle;
    public int mThemeTintColor;
    public int mTouchSlopSquared;
    public SliceViewPolicy mViewPolicy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.SliceView$3, reason: invalid class name */
    public final class AnonymousClass3 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int priority = ((SliceAction) obj).getPriority();
            int priority2 = ((SliceAction) obj2).getPriority();
            if (priority < 0 && priority2 < 0) {
                return 0;
            }
            if (priority < 0) {
                return 1;
            }
            if (priority2 < 0) {
                return -1;
            }
            if (priority2 < priority) {
                return 1;
            }
            return priority2 > priority ? -1 : 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSliceActionListener {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.slice.widget.SliceView$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.slice.widget.SliceView$1] */
    public SliceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        final int i2 = 0;
        this.mShowActions = false;
        final int i3 = 1;
        this.mShowLastUpdated = true;
        this.mCurrentSliceLoggedVisible = false;
        this.mShowTitleItems = false;
        this.mShowHeaderDivider = false;
        this.mShowActionDividers = false;
        this.mThemeTintColor = -1;
        this.mLongpressCheck = new Runnable(this) { // from class: androidx.slice.widget.SliceView.1
            public final /* synthetic */ SliceView this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View.OnLongClickListener onLongClickListener;
                switch (i2) {
                    case 0:
                        SliceView sliceView = this.this$0;
                        if (sliceView.mPressing && (onLongClickListener = sliceView.mLongClickListener) != null) {
                            sliceView.mInLongpress = true;
                            onLongClickListener.onLongClick(sliceView);
                            this.this$0.performHapticFeedback(0);
                            break;
                        }
                        break;
                    default:
                        SliceMetadata sliceMetadata = this.this$0.mSliceMetadata;
                        if (sliceMetadata != null && sliceMetadata.isExpired()) {
                            this.this$0.mCurrentView.setShowLastUpdated(true);
                            SliceView sliceView2 = this.this$0;
                            sliceView2.mCurrentView.setSliceContent(sliceView2.mListContent);
                        }
                        this.this$0.mHandler.postDelayed(this, 60000L);
                        break;
                }
            }
        };
        this.mRefreshLastUpdated = new Runnable(this) { // from class: androidx.slice.widget.SliceView.1
            public final /* synthetic */ SliceView this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View.OnLongClickListener onLongClickListener;
                switch (i3) {
                    case 0:
                        SliceView sliceView = this.this$0;
                        if (sliceView.mPressing && (onLongClickListener = sliceView.mLongClickListener) != null) {
                            sliceView.mInLongpress = true;
                            onLongClickListener.onLongClick(sliceView);
                            this.this$0.performHapticFeedback(0);
                            break;
                        }
                        break;
                    default:
                        SliceMetadata sliceMetadata = this.this$0.mSliceMetadata;
                        if (sliceMetadata != null && sliceMetadata.isExpired()) {
                            this.this$0.mCurrentView.setShowLastUpdated(true);
                            SliceView sliceView2 = this.this$0;
                            sliceView2.mCurrentView.setSliceContent(sliceView2.mListContent);
                        }
                        this.this$0.mHandler.postDelayed(this, 60000L);
                        break;
                }
            }
        };
        init$2(context, attributeSet, i, R.style.Widget_SliceView);
    }

    private int getTintColor() {
        int i = this.mThemeTintColor;
        if (i != -1) {
            return i;
        }
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(this.mCurrentSlice, "int", LauncherMessenger.KEY_COLOR);
        return sliceItemFindSubtype != null ? sliceItemFindSubtype.getInt() : SliceViewUtil.getColorAttr(android.R.attr.colorAccent, getContext());
    }

    public final void applyConfigurations() {
        this.mCurrentView.setSliceActionListener(this.mSliceObserver);
        SliceChildView sliceChildView = this.mCurrentView;
        SliceStyle sliceStyle = this.mSliceStyle;
        sliceChildView.setStyle(sliceStyle, sliceStyle.getRowStyle());
        this.mCurrentView.setTint(getTintColor());
        ListContent listContent = this.mListContent;
        if (listContent == null || listContent.getLayoutDir() == -1) {
            this.mCurrentView.setLayoutDirection(2);
        } else {
            this.mCurrentView.setLayoutDirection(this.mListContent.getLayoutDir());
        }
    }

    public final ViewGroup.LayoutParams getChildLp(View view) {
        if (!(view instanceof ShortcutView)) {
            return new ViewGroup.LayoutParams(-1, -1);
        }
        int i = this.mShortcutSize;
        return new ViewGroup.LayoutParams(i, i);
    }

    public int getHiddenItemCount() {
        return this.mCurrentView.getHiddenItemCount();
    }

    public int getMode() {
        return this.mViewPolicy.getMode();
    }

    public Slice getSlice() {
        return this.mCurrentSlice;
    }

    public List<SliceAction> getSliceActions() {
        List list = this.mActions;
        if (list == null || !list.isEmpty()) {
            return this.mActions;
        }
        return null;
    }

    public final boolean handleTouchForLongpress(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mHandler.removeCallbacks(this.mLongpressCheck);
            this.mDownX = (int) motionEvent.getRawX();
            this.mDownY = (int) motionEvent.getRawY();
            this.mPressing = true;
            this.mInLongpress = false;
            this.mHandler.postDelayed(this.mLongpressCheck, ViewConfiguration.getLongPressTimeout());
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int rawX = ((int) motionEvent.getRawX()) - this.mDownX;
                int rawY = ((int) motionEvent.getRawY()) - this.mDownY;
                if ((rawY * rawY) + (rawX * rawX) > this.mTouchSlopSquared) {
                    this.mPressing = false;
                    this.mHandler.removeCallbacks(this.mLongpressCheck);
                }
                return this.mInLongpress;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        boolean z = this.mInLongpress;
        this.mPressing = false;
        this.mInLongpress = false;
        this.mHandler.removeCallbacks(this.mLongpressCheck);
        return z;
    }

    public final void init$2(Context context, AttributeSet attributeSet, int i, int i2) {
        SliceStyle sliceStyle = new SliceStyle(context, attributeSet, i, i2);
        this.mSliceStyle = sliceStyle;
        this.mThemeTintColor = sliceStyle.getTintColor();
        this.mShortcutSize = getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_shortcut_size);
        this.mMinTemplateHeight = getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_row_min_height);
        this.mLargeHeight = getResources().getDimensionPixelSize(R.dimen.abc_slice_large_height);
        this.mActionRowHeight = getResources().getDimensionPixelSize(R.dimen.abc_slice_action_row_height);
        SliceViewPolicy sliceViewPolicy = new SliceViewPolicy();
        sliceViewPolicy.mMaxHeight = 0;
        sliceViewPolicy.mMaxSmallHeight = 0;
        sliceViewPolicy.mScrollable = true;
        sliceViewPolicy.mMode = 2;
        this.mViewPolicy = sliceViewPolicy;
        TemplateView templateView = new TemplateView(getContext());
        this.mCurrentView = templateView;
        templateView.setPolicy(this.mViewPolicy);
        SliceChildView sliceChildView = this.mCurrentView;
        addView(sliceChildView, getChildLp(sliceChildView));
        applyConfigurations();
        Context context2 = getContext();
        ActionRow actionRow = new ActionRow(context2);
        actionRow.mColor = -16777216;
        actionRow.mSize = (int) RowView$$ExternalSyntheticOutline0.m(context2, 1, 48.0f);
        actionRow.mIconPadding = (int) RowView$$ExternalSyntheticOutline0.m(context2, 1, 12.0f);
        LinearLayout linearLayout = new LinearLayout(context2);
        actionRow.mActionsGroup = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        actionRow.addView(linearLayout);
        VarHandle.storeStoreFence();
        this.mActionRow = actionRow;
        actionRow.setBackground(new ColorDrawable(-1118482));
        ActionRow actionRow2 = this.mActionRow;
        addView(actionRow2, getChildLp(actionRow2));
        updateActions();
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mTouchSlopSquared = scaledTouchSlop * scaledTouchSlop;
        this.mHandler = new Handler();
        setClipToPadding(false);
        super.setOnClickListener(this);
    }

    public final void logSliceMetricsVisibilityChange(boolean z) {
        SliceMetricsWrapper sliceMetricsWrapper = this.mCurrentSliceMetrics;
        if (sliceMetricsWrapper != null) {
            if (z && !this.mCurrentSliceLoggedVisible) {
                sliceMetricsWrapper.mSliceMetrics.logVisible();
                this.mCurrentSliceLoggedVisible = true;
            }
            if (z || !this.mCurrentSliceLoggedVisible) {
                return;
            }
            this.mCurrentSliceMetrics.mSliceMetrics.logHidden();
            this.mCurrentSliceLoggedVisible = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            logSliceMetricsVisibilityChange(true);
            refreshLastUpdatedLabel(true);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        setSlice((Slice) obj);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int[] iArr;
        ListContent listContent = this.mListContent;
        if (listContent == null || listContent.getShortcut(getContext()) == null) {
            View.OnClickListener onClickListener = this.mOnClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        try {
            SliceActionImpl shortcut = this.mListContent.getShortcut(getContext());
            SliceItem actionItem = shortcut.getActionItem();
            if (actionItem != null) {
                actionItem.fireActionInternal(getContext(), null);
            }
            if (actionItem == null || this.mSliceObserver == null || (iArr = this.mClickInfo) == null || iArr.length <= 1) {
                return;
            }
            getMode();
            int[] iArr2 = this.mClickInfo;
            int i = iArr2[0];
            int i2 = iArr2[1];
            OnSliceActionListener onSliceActionListener = this.mSliceObserver;
            shortcut.getSliceItem();
            ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) onSliceActionListener).f$0.dismiss();
            SliceItem sliceItem = shortcut.getSliceItem();
            if (this.mCurrentSliceMetrics == null || sliceItem.getSlice() == null || sliceItem.getSlice().getUri() == null) {
                return;
            }
            this.mCurrentSliceMetrics.mSliceMetrics.logTouch(3, sliceItem.getSlice().getUri());
        } catch (PendingIntent.CanceledException e) {
            Log.e("SliceView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        logSliceMetricsVisibilityChange(false);
        refreshLastUpdatedLabel(false);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (this.mLongClickListener != null && handleTouchForLongpress(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        SliceChildView sliceChildView = this.mCurrentView;
        sliceChildView.layout(0, 0, sliceChildView.getMeasuredWidth(), sliceChildView.getMeasuredHeight());
        if (this.mActionRow.getVisibility() != 8) {
            int measuredHeight = sliceChildView.getMeasuredHeight();
            ActionRow actionRow = this.mActionRow;
            actionRow.layout(0, measuredHeight, actionRow.getMeasuredWidth(), this.mActionRow.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (3 == getMode()) {
            size = getPaddingRight() + getPaddingLeft() + this.mShortcutSize;
        }
        int i4 = this.mActionRow.getVisibility() != 8 ? this.mActionRowHeight : 0;
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i5 = ((layoutParams == null || layoutParams.height != -2) && mode != 0) ? size2 : -1;
        ListContent listContent = this.mListContent;
        if (listContent != null && listContent.isValid() && getMode() != 3) {
            if (i5 <= 0 || i5 >= this.mSliceStyle.getRowMaxHeight()) {
                this.mViewPolicy.setMaxSmallHeight(0);
            } else {
                int i6 = this.mMinTemplateHeight;
                if (i5 <= i6) {
                    i5 = i6;
                }
                this.mViewPolicy.setMaxSmallHeight(i5);
            }
            this.mViewPolicy.setMaxHeight(i5);
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        if (mode != 1073741824) {
            ListContent listContent2 = this.mListContent;
            if (listContent2 == null || !listContent2.isValid()) {
                paddingTop = i4;
            } else {
                if (getMode() == 3) {
                    i3 = this.mShortcutSize;
                } else {
                    int height = this.mListContent.getHeight(this.mSliceStyle, this.mViewPolicy) + i4;
                    if (paddingTop > height || mode == 0) {
                        paddingTop = height;
                    } else if (!this.mSliceStyle.getExpandToAvailableHeight()) {
                        if (getMode() == 2) {
                            i3 = this.mLargeHeight;
                            if (paddingTop >= i3 + i4) {
                            }
                        }
                        int i7 = this.mMinTemplateHeight;
                        if (paddingTop <= i7) {
                            paddingTop = i7;
                        }
                    }
                }
                paddingTop = i3 + i4;
            }
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        this.mActionRow.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i4 > 0 ? getPaddingBottom() + i4 : 0, 1073741824));
        this.mCurrentView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(getPaddingTop() + paddingTop + (i4 <= 0 ? getPaddingBottom() : 0), 1073741824));
        setMeasuredDimension(size, this.mActionRow.getMeasuredHeight() + this.mCurrentView.getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.mLongClickListener != null && handleTouchForLongpress(motionEvent)) || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (isAttachedToWindow()) {
            logSliceMetricsVisibilityChange(i == 0);
            refreshLastUpdatedLabel(i == 0);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        logSliceMetricsVisibilityChange(i == 0);
        refreshLastUpdatedLabel(i == 0);
    }

    public final void refreshLastUpdatedLabel(boolean z) {
        SliceMetadata sliceMetadata;
        if (!this.mShowLastUpdated || (sliceMetadata = this.mSliceMetadata) == null || sliceMetadata.mExpiry == -1) {
            return;
        }
        Handler handler = this.mHandler;
        AnonymousClass1 anonymousClass1 = this.mRefreshLastUpdated;
        if (z) {
            handler.postDelayed(anonymousClass1, sliceMetadata.isExpired() ? 60000L : 60000 + this.mSliceMetadata.getTimeToExpiry());
        } else {
            handler.removeCallbacks(anonymousClass1);
        }
    }

    public void setAccentColor(int i) {
        this.mThemeTintColor = i;
        this.mSliceStyle.setTintColor(i);
        this.mCurrentView.setTint(getTintColor());
    }

    public void setClickInfo(int[] iArr) {
        this.mClickInfo = iArr;
    }

    public void setCurrentView(SliceChildView sliceChildView) {
        removeView(this.mCurrentView);
        this.mCurrentView = sliceChildView;
        sliceChildView.setPolicy(this.mViewPolicy);
        SliceChildView sliceChildView2 = this.mCurrentView;
        addView(sliceChildView2, getChildLp(sliceChildView2));
        applyConfigurations();
    }

    public void setMode(int i) {
        if (this.mViewPolicy.getMode() == i) {
            return;
        }
        if (i != 1 && i != 2 && i != 3) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "Unknown mode: ", " please use one of MODE_SHORTCUT, MODE_SMALL, MODE_LARGE", "SliceView");
            i = 2;
        }
        this.mViewPolicy.setMode(i);
        int mode = getMode();
        SliceChildView sliceChildView = this.mCurrentView;
        boolean z = sliceChildView instanceof ShortcutView;
        Set<SliceItem> loadingActions = sliceChildView.getLoadingActions();
        if (mode != 3 || z) {
            if (mode != 3 && z) {
                removeView(this.mCurrentView);
                TemplateView templateView = new TemplateView(getContext());
                this.mCurrentView = templateView;
                addView(templateView, getChildLp(templateView));
            }
            updateActions();
        }
        removeView(this.mCurrentView);
        ShortcutView shortcutView = new ShortcutView(getContext());
        this.mCurrentView = shortcutView;
        addView(shortcutView, getChildLp(shortcutView));
        this.mCurrentView.setPolicy(this.mViewPolicy);
        applyConfigurations();
        ListContent listContent = this.mListContent;
        if (listContent != null && listContent.isValid()) {
            this.mCurrentView.setSliceContent(this.mListContent);
        }
        this.mCurrentView.setLoadingActions(loadingActions);
        updateActions();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.mLongClickListener = onLongClickListener;
    }

    public void setOnSliceActionListener(OnSliceActionListener onSliceActionListener) {
        this.mSliceObserver = onSliceActionListener;
        this.mCurrentView.setSliceActionListener(onSliceActionListener);
    }

    public void setRowStyleFactory(RowStyleFactory rowStyleFactory) {
        this.mSliceStyle.setRowStyleFactory(rowStyleFactory);
    }

    public void setScrollable(boolean z) {
        SliceViewPolicy sliceViewPolicy = this.mViewPolicy;
        if (z != sliceViewPolicy.mScrollable) {
            sliceViewPolicy.setScrollable(z);
        }
    }

    public void setShowActionDividers(boolean z) {
        this.mShowActionDividers = z;
        ListContent listContent = this.mListContent;
        if (listContent != null) {
            ArrayList arrayList = listContent.mRowItems;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                SliceContent sliceContent = (SliceContent) obj;
                if (sliceContent instanceof RowContent) {
                    ((RowContent) sliceContent).mShowActionDivider = z;
                }
            }
        }
    }

    public void setShowActionRow(boolean z) {
        this.mShowActions = z;
        updateActions();
    }

    public void setShowHeaderDivider(boolean z) {
        this.mShowHeaderDivider = z;
        ListContent listContent = this.mListContent;
        if (listContent == null || listContent.mHeaderContent == null || listContent.mRowItems.size() <= 1) {
            return;
        }
        listContent.mHeaderContent.mShowBottomDivider = z;
    }

    public void setShowTitleItems(boolean z) {
        RowContent rowContent;
        this.mShowTitleItems = z;
        ListContent listContent = this.mListContent;
        if (listContent == null || (rowContent = listContent.mHeaderContent) == null) {
            return;
        }
        rowContent.mShowTitleItems = z;
    }

    public void setSlice(Slice slice) {
        View view;
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            new LocationBasedViewTracker(this, viewFindFocus, LocationBasedViewTracker.INPUT_FOCUS);
        }
        boolean z = false;
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
            ArrayList<View> arrayList = new ArrayList<>();
            addFocusables(arrayList, 2, 0);
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    view = null;
                    break;
                }
                View view2 = arrayList.get(i);
                i++;
                view = view2;
                if (view.isAccessibilityFocused()) {
                    break;
                }
            }
            if (view != null) {
                new LocationBasedViewTracker(this, view, LocationBasedViewTracker.A11Y_FOCUS);
            }
        }
        if (slice == null || slice.getUri() == null) {
            logSliceMetricsVisibilityChange(false);
            this.mCurrentSliceMetrics = null;
        } else {
            Slice slice2 = this.mCurrentSlice;
            if (slice2 == null || !slice2.getUri().equals(slice.getUri())) {
                logSliceMetricsVisibilityChange(false);
                Context context = getContext();
                Uri uri = slice.getUri();
                SliceMetricsWrapper sliceMetricsWrapper = new SliceMetricsWrapper();
                sliceMetricsWrapper.mSliceMetrics = new SliceMetrics(context, uri);
                VarHandle.storeStoreFence();
                this.mCurrentSliceMetrics = sliceMetricsWrapper;
            }
        }
        boolean z2 = (slice == null || this.mCurrentSlice == null || !slice.getUri().equals(this.mCurrentSlice.getUri())) ? false : true;
        SliceMetadata sliceMetadata = this.mSliceMetadata;
        this.mCurrentSlice = slice;
        SliceMetadata sliceMetadataFrom = slice != null ? SliceMetadata.from(getContext(), this.mCurrentSlice) : null;
        this.mSliceMetadata = sliceMetadataFrom;
        if (!z2) {
            this.mCurrentView.resetView();
        } else if (sliceMetadata.getLoadingState() == 2 && sliceMetadataFrom.getLoadingState() == 0) {
            return;
        }
        SliceMetadata sliceMetadata2 = this.mSliceMetadata;
        this.mListContent = sliceMetadata2 != null ? sliceMetadata2.getListContent() : null;
        if (this.mShowTitleItems) {
            setShowTitleItems(true);
        }
        if (this.mShowHeaderDivider) {
            setShowHeaderDivider(true);
        }
        if (this.mShowActionDividers) {
            setShowActionDividers(true);
        }
        ListContent listContent = this.mListContent;
        if (listContent == null || !listContent.isValid()) {
            this.mActions = null;
            this.mCurrentView.resetView();
            updateActions();
            return;
        }
        this.mCurrentView.setLoadingActions(null);
        this.mActions = this.mSliceMetadata.getSliceActions();
        this.mCurrentView.setLastUpdated(this.mSliceMetadata.getLastUpdatedTime());
        SliceChildView sliceChildView = this.mCurrentView;
        if (this.mShowLastUpdated && this.mSliceMetadata.isExpired()) {
            z = true;
        }
        sliceChildView.setShowLastUpdated(z);
        this.mCurrentView.setAllowTwoLines(ArrayUtils.contains(this.mSliceMetadata.mSlice.mHints, "permission_request"));
        this.mCurrentView.setTint(getTintColor());
        int layoutDir = this.mListContent.getLayoutDir();
        SliceChildView sliceChildView2 = this.mCurrentView;
        if (layoutDir != -1) {
            sliceChildView2.setLayoutDirection(this.mListContent.getLayoutDir());
        } else {
            sliceChildView2.setLayoutDirection(2);
        }
        this.mCurrentView.setSliceContent(this.mListContent);
        updateActions();
        logSliceMetricsVisibilityChange(true);
        refreshLastUpdatedLabel(true);
    }

    public void setSliceActions(List<SliceAction> list) {
        SliceMetadata sliceMetadata;
        if (this.mCurrentSlice == null || (sliceMetadata = this.mSliceMetadata) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Trying to set actions on a view without a slice");
            return;
        }
        List<SliceAction> sliceActions = sliceMetadata.getSliceActions();
        if (sliceActions != null && list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (!sliceActions.contains(list.get(i))) {
                    Regex$$ExternalSyntheticBUOutline0.m(list.get(i), "Trying to set an action that isn't available: ");
                    return;
                }
            }
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        this.mActions = list;
        updateActions();
    }

    public void setSliceViewPolicy(SliceViewPolicy sliceViewPolicy) {
        this.mViewPolicy = sliceViewPolicy;
    }

    public final void updateActions() {
        if (this.mActions == null) {
            this.mActionRow.setVisibility(8);
            this.mCurrentView.setSliceActions(null);
            this.mCurrentView.setInsets(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            return;
        }
        ArrayList arrayList = new ArrayList(this.mActions);
        Collections.sort(arrayList, SLICE_ACTION_PRIORITY_COMPARATOR);
        if (!this.mShowActions || getMode() == 3 || this.mActions.size() < 2) {
            this.mCurrentView.setSliceActions(arrayList);
            this.mCurrentView.setInsets(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            this.mActionRow.setVisibility(8);
        } else {
            this.mActionRow.setActions(getTintColor(), arrayList);
            this.mActionRow.setVisibility(0);
            this.mCurrentView.setSliceActions(null);
            this.mCurrentView.setInsets(getPaddingStart(), getPaddingTop(), getPaddingEnd(), 0);
            this.mActionRow.setPaddingRelative(getPaddingStart(), 0, getPaddingEnd(), getPaddingBottom());
        }
    }

    public SliceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliceViewStyle);
    }

    public SliceView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.slice.widget.SliceView$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.slice.widget.SliceView$1] */
    public SliceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mShowActions = false;
        this.mShowLastUpdated = true;
        this.mCurrentSliceLoggedVisible = false;
        this.mShowTitleItems = false;
        this.mShowHeaderDivider = false;
        this.mShowActionDividers = false;
        this.mThemeTintColor = -1;
        final int i3 = 0;
        this.mLongpressCheck = new Runnable(this) { // from class: androidx.slice.widget.SliceView.1
            public final /* synthetic */ SliceView this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View.OnLongClickListener onLongClickListener;
                switch (i3) {
                    case 0:
                        SliceView sliceView = this.this$0;
                        if (sliceView.mPressing && (onLongClickListener = sliceView.mLongClickListener) != null) {
                            sliceView.mInLongpress = true;
                            onLongClickListener.onLongClick(sliceView);
                            this.this$0.performHapticFeedback(0);
                            break;
                        }
                        break;
                    default:
                        SliceMetadata sliceMetadata = this.this$0.mSliceMetadata;
                        if (sliceMetadata != null && sliceMetadata.isExpired()) {
                            this.this$0.mCurrentView.setShowLastUpdated(true);
                            SliceView sliceView2 = this.this$0;
                            sliceView2.mCurrentView.setSliceContent(sliceView2.mListContent);
                        }
                        this.this$0.mHandler.postDelayed(this, 60000L);
                        break;
                }
            }
        };
        final int i4 = 1;
        this.mRefreshLastUpdated = new Runnable(this) { // from class: androidx.slice.widget.SliceView.1
            public final /* synthetic */ SliceView this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View.OnLongClickListener onLongClickListener;
                switch (i4) {
                    case 0:
                        SliceView sliceView = this.this$0;
                        if (sliceView.mPressing && (onLongClickListener = sliceView.mLongClickListener) != null) {
                            sliceView.mInLongpress = true;
                            onLongClickListener.onLongClick(sliceView);
                            this.this$0.performHapticFeedback(0);
                            break;
                        }
                        break;
                    default:
                        SliceMetadata sliceMetadata = this.this$0.mSliceMetadata;
                        if (sliceMetadata != null && sliceMetadata.isExpired()) {
                            this.this$0.mCurrentView.setShowLastUpdated(true);
                            SliceView sliceView2 = this.this$0;
                            sliceView2.mCurrentView.setSliceContent(sliceView2.mListContent);
                        }
                        this.this$0.mHandler.postDelayed(this, 60000L);
                        break;
                }
            }
        };
        init$2(context, attributeSet, i, i2);
    }
}
