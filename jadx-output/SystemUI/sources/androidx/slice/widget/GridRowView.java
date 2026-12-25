package androidx.slice.widget;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.slice.CornerDrawable;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.GridContent;
import androidx.slice.widget.SliceView;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class GridRowView extends SliceChildView implements View.OnClickListener, View.OnTouchListener {
    public final View mForeground;
    public GridContent mGridContent;
    public final int mGutter;
    public int mHiddenItemCount;
    public final int mIconSize;
    public final int mLargeImageHeight;
    public final int[] mLoc;
    public boolean mMaxCellUpdateScheduled;
    public int mMaxCells;
    public final AnonymousClass2 mMaxCellsUpdater;
    public int mRowCount;
    public int mRowIndex;
    public final int mSmallImageMinWidth;
    public final int mSmallImageSize;
    public final int mTextPadding;
    public final LinearLayout mViewContainer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.GridRowView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ GridRowView this$0;
        public /* synthetic */ Date val$date;
        public /* synthetic */ boolean val$isDatePicker;
        public /* synthetic */ SliceItem val$pickerItem;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.val$date);
            if (this.val$isDatePicker) {
                Context context = this.this$0.getContext();
                GridRowView gridRowView = this.this$0;
                SliceItem sliceItem = this.val$pickerItem;
                DateSetListener dateSetListener = new DateSetListener();
                dateSetListener.this$0 = gridRowView;
                dateSetListener.mActionItem = sliceItem;
                VarHandle.storeStoreFence();
                new DatePickerDialog(context, R.style.DialogTheme, dateSetListener, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                return;
            }
            Context context2 = this.this$0.getContext();
            GridRowView gridRowView2 = this.this$0;
            SliceItem sliceItem2 = this.val$pickerItem;
            TimeSetListener timeSetListener = new TimeSetListener();
            timeSetListener.this$0 = gridRowView2;
            timeSetListener.mActionItem = sliceItem2;
            VarHandle.storeStoreFence();
            new TimePickerDialog(context2, R.style.DialogTheme, timeSetListener, calendar.get(11), calendar.get(12), false).show();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.GridRowView$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ GridRowView this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            GridRowView gridRowView = this.this$0;
            gridRowView.mMaxCells = gridRowView.getMaxCells();
            this.this$0.populateViews();
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
            this.this$0.mMaxCellUpdateScheduled = false;
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DateSetListener implements DatePickerDialog.OnDateSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ GridRowView this$0;

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(i, i2, i3);
            Date time = calendar.getTime();
            try {
                this.mActionItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                GridRowView gridRowView = this.this$0;
                if (gridRowView.mObserver != null) {
                    gridRowView.getMode();
                    ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.this$0.mObserver).f$0.dismiss();
                }
            } catch (PendingIntent.CanceledException e) {
                Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TimeSetListener implements TimePickerDialog.OnTimeSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ GridRowView this$0;

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public final void onTimeSet(TimePicker timePicker, int i, int i2) {
            Date time = Calendar.getInstance().getTime();
            time.setHours(i);
            time.setMinutes(i2);
            try {
                this.mActionItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                GridRowView gridRowView = this.this$0;
                if (gridRowView.mObserver != null) {
                    gridRowView.getMode();
                    ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.this$0.mObserver).f$0.dismiss();
                }
            } catch (PendingIntent.CanceledException e) {
                Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
            }
        }
    }

    public GridRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLoc = new int[2];
        this.mMaxCells = -1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMaxCellsUpdater = anonymousClass2;
        Resources resources = getContext().getResources();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.mViewContainer = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(16);
        this.mIconSize = resources.getDimensionPixelSize(R.dimen.abc_slice_icon_size);
        this.mSmallImageSize = resources.getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
        this.mLargeImageHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_only_height);
        this.mSmallImageMinWidth = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_min_width);
        this.mGutter = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_gutter);
        this.mTextPadding = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_text_padding);
        View view = new View(getContext());
        this.mForeground = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0301  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addCell(androidx.slice.widget.GridContent.CellContent r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.GridRowView.addCell(androidx.slice.widget.GridContent$CellContent, int, int):void");
    }

    public final boolean addPickerItem(SliceItem sliceItem, ViewGroup viewGroup, int i, boolean z) {
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(sliceItem, "long", "millis");
        if (sliceItemFindSubtype == null) {
            return false;
        }
        long j = sliceItemFindSubtype.getLong();
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(getTitleTextLayout(), (ViewGroup) null);
        if (this.mSliceStyle != null) {
            textView.setTextSize(0, r4.getGridTitleSize());
            textView.setTextColor(this.mSliceStyle.getTitleColor());
        }
        Date date = new Date(j);
        SliceItem sliceItemFind = SliceQuery.find(sliceItem, "text", ItemInfo.KEY_TITLE);
        if (sliceItemFind != null) {
            textView.setText(sliceItemFind.getText());
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$date = date;
        anonymousClass1.val$isDatePicker = z;
        anonymousClass1.val$pickerItem = sliceItem;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(anonymousClass1);
        viewGroup.setClickable(true);
        viewGroup.setBackground(SliceViewUtil.getDrawable(getContext(), android.R.attr.selectableItemBackgroundBorderless));
        viewGroup.addView(textView);
        textView.setPadding(0, i, 0, 0);
        return true;
    }

    public final int determinePadding(SliceItem sliceItem) {
        SliceStyle sliceStyle;
        if (sliceItem == null) {
            return 0;
        }
        if ("image".equals(sliceItem.getFormat())) {
            return this.mTextPadding;
        }
        if (("text".equals(sliceItem.getFormat()) || "long".equals(sliceItem.getFormat())) && (sliceStyle = this.mSliceStyle) != null) {
            return sliceStyle.getVerticalGridTextPadding();
        }
        return 0;
    }

    public int getExtraBottomPadding() {
        SliceStyle sliceStyle;
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.mAllImages) {
            return 0;
        }
        if ((this.mRowIndex == this.mRowCount - 1 || getMode() == 1) && (sliceStyle = this.mSliceStyle) != null) {
            return sliceStyle.getGridBottomPadding();
        }
        return 0;
    }

    public int getExtraTopPadding() {
        SliceStyle sliceStyle;
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.mAllImages || this.mRowIndex != 0 || (sliceStyle = this.mSliceStyle) == null) {
            return 0;
        }
        return sliceStyle.getGridTopPadding();
    }

    @Override // androidx.slice.widget.SliceChildView
    public int getHiddenItemCount() {
        return this.mHiddenItemCount;
    }

    public int getMaxCells() {
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid() || getWidth() == 0) {
            return -1;
        }
        if (this.mGridContent.getGridContent().size() <= 1) {
            return 1;
        }
        int largestImageMode = this.mGridContent.getLargestImageMode();
        return getWidth() / ((largestImageMode != 2 ? largestImageMode != 4 ? this.mSmallImageMinWidth : this.mGridContent.getFirstImageSize(getContext()).x : this.mLargeImageHeight) + this.mGutter);
    }

    public int getTitleTextLayout() {
        return R.layout.abc_slice_title;
    }

    public final void makeEntireGridClickable(boolean z) {
        this.mViewContainer.setOnTouchListener(z ? this : null);
        this.mViewContainer.setOnClickListener(z ? this : null);
        this.mForeground.setBackground(z ? SliceViewUtil.getDrawable(getContext(), android.R.attr.selectableItemBackground) : null);
        this.mViewContainer.setClickable(z);
        setClickable(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SliceItem sliceItemFind;
        Pair pair = (Pair) view.getTag();
        SliceItem sliceItem = (SliceItem) pair.first;
        EventInfo eventInfo = (EventInfo) pair.second;
        if (sliceItem == null || (sliceItemFind = SliceQuery.find(sliceItem, "action", (String) null)) == null) {
            return;
        }
        try {
            sliceItemFind.fireActionInternal(null, null);
            SliceView.OnSliceActionListener onSliceActionListener = this.mObserver;
            if (onSliceActionListener != null) {
                SystemUIDialog systemUIDialog = ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) onSliceActionListener).f$0;
                if (eventInfo.actionType == 2) {
                    return;
                }
                systemUIDialog.dismiss();
            }
        } catch (PendingIntent.CanceledException e) {
            Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int height = this.mGridContent.getHeight(this.mSliceStyle, this.mViewPolicy) + this.mInsetTop + this.mInsetBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
        this.mViewContainer.getLayoutParams().height = height;
        super.onMeasure(i, iMakeMeasureSpec);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.mForeground.getLocationOnScreen(this.mLoc);
        this.mForeground.getBackground().setHotspot((int) (motionEvent.getRawX() - this.mLoc[0]), (int) (motionEvent.getRawY() - this.mLoc[1]));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mForeground.setPressed(true);
        } else if (actionMasked == 3 || actionMasked == 1 || actionMasked == 2) {
            this.mForeground.setPressed(false);
        }
        return false;
    }

    public final void populateViews() {
        ViewGroup viewGroup;
        TextView textView;
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid()) {
            resetView();
            return;
        }
        if (scheduleMaxCellsUpdate()) {
            return;
        }
        if (this.mGridContent.getLayoutDir() != -1) {
            setLayoutDirection(this.mGridContent.getLayoutDir());
        }
        if (this.mGridContent.getContentIntent() != null) {
            this.mViewContainer.setTag(new Pair(this.mGridContent.getContentIntent(), new EventInfo(getMode(), 3, 1, this.mRowIndex)));
            makeEntireGridClickable(true);
        }
        CharSequence contentDescription = this.mGridContent.getContentDescription();
        if (contentDescription != null) {
            this.mViewContainer.setContentDescription(contentDescription);
        }
        ArrayList<GridContent.CellContent> gridContent2 = this.mGridContent.getGridContent();
        if (this.mGridContent.getLargestImageMode() == 2 || this.mGridContent.getLargestImageMode() == 4) {
            this.mViewContainer.setGravity(48);
        } else {
            this.mViewContainer.setGravity(16);
        }
        int i = this.mMaxCells;
        boolean z = this.mGridContent.getSeeMoreItem() != null;
        this.mHiddenItemCount = 0;
        for (int i2 = 0; i2 < gridContent2.size(); i2++) {
            if (this.mViewContainer.getChildCount() >= i) {
                int size = gridContent2.size() - i;
                this.mHiddenItemCount = size;
                if (z) {
                    LinearLayout linearLayout = this.mViewContainer;
                    View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                    this.mViewContainer.removeView(childAt);
                    SliceItem seeMoreItem = this.mGridContent.getSeeMoreItem();
                    int childCount = this.mViewContainer.getChildCount();
                    int i3 = this.mMaxCells;
                    if (("slice".equals(seeMoreItem.getFormat()) || "action".equals(seeMoreItem.getFormat())) && seeMoreItem.getSlice().getItems().size() > 0) {
                        addCell(new GridContent.CellContent(seeMoreItem), childCount, i3);
                        return;
                    }
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                    boolean z2 = this.mGridContent.mAllImages;
                    LinearLayout linearLayout2 = this.mViewContainer;
                    if (z2) {
                        viewGroup = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_slice_grid_see_more_overlay, (ViewGroup) linearLayout2, false);
                        viewGroup.addView(childAt, 0, new FrameLayout.LayoutParams(-1, -1));
                        textView = (TextView) viewGroup.findViewById(R.id.text_see_more_count);
                        viewGroup.findViewById(R.id.overlay_see_more).setBackground(new CornerDrawable(SliceViewUtil.getDrawable(getContext(), android.R.attr.colorForeground), this.mSliceStyle.getImageCornerRadius()));
                    } else {
                        viewGroup = (LinearLayout) layoutInflaterFrom.inflate(R.layout.abc_slice_grid_see_more, (ViewGroup) linearLayout2, false);
                        textView = (TextView) viewGroup.findViewById(R.id.text_see_more_count);
                        TextView textView2 = (TextView) viewGroup.findViewById(R.id.text_see_more);
                        if (this.mSliceStyle != null && this.mRowStyle != null) {
                            textView2.setTextSize(0, r12.getGridTitleSize());
                            textView2.setTextColor(this.mRowStyle.getTitleColor());
                        }
                    }
                    this.mViewContainer.addView(viewGroup, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    textView.setText(getResources().getString(R.string.abc_slice_more_content, Integer.valueOf(size)));
                    EventInfo eventInfo = new EventInfo(getMode(), 4, 1, this.mRowIndex);
                    eventInfo.actionPosition = 2;
                    eventInfo.actionIndex = childCount;
                    eventInfo.actionCount = i3;
                    viewGroup.setTag(new Pair(seeMoreItem, eventInfo));
                    viewGroup.setOnClickListener(this);
                    viewGroup.setBackground(SliceViewUtil.getDrawable(getContext(), android.R.attr.selectableItemBackgroundBorderless));
                    viewGroup.setClickable(true);
                    return;
                }
                return;
            }
            addCell(gridContent2.get(i2), i2, Math.min(gridContent2.size(), i));
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void resetView() {
        if (this.mMaxCellUpdateScheduled) {
            this.mMaxCellUpdateScheduled = false;
            getViewTreeObserver().removeOnPreDrawListener(this.mMaxCellsUpdater);
        }
        this.mViewContainer.removeAllViews();
        setLayoutDirection(2);
        makeEntireGridClickable(false);
    }

    public final boolean scheduleMaxCellsUpdate() {
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid()) {
            return true;
        }
        if (getWidth() != 0) {
            this.mMaxCells = getMaxCells();
            return false;
        }
        this.mMaxCellUpdateScheduled = true;
        getViewTreeObserver().addOnPreDrawListener(this.mMaxCellsUpdater);
        return true;
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setInsets(int i, int i2, int i3, int i4) {
        super.setInsets(i, i2, i3, i4);
        this.mViewContainer.setPadding(i, getExtraTopPadding() + i2, i3, getExtraBottomPadding() + i4);
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setSliceItem(SliceContent sliceContent, boolean z, int i, int i2, SliceView.OnSliceActionListener onSliceActionListener) {
        resetView();
        setSliceActionListener(onSliceActionListener);
        this.mRowIndex = i;
        this.mRowCount = i2;
        this.mGridContent = (GridContent) sliceContent;
        if (!scheduleMaxCellsUpdate()) {
            populateViews();
        }
        this.mViewContainer.setPadding(this.mInsetStart, getExtraTopPadding() + this.mInsetTop, this.mInsetEnd, getExtraBottomPadding() + this.mInsetBottom);
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setTint(int i) {
        super.setTint(i);
        if (this.mGridContent != null) {
            resetView();
            populateViews();
        }
    }

    public GridRowView(Context context) {
        this(context, null);
    }
}
