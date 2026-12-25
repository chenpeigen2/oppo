package androidx.slice.widget;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.core.view.ViewCompat;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.SliceActionView;
import androidx.slice.widget.SliceView;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class RowView extends SliceChildView implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    public final View mActionDivider;
    public final ProgressBar mActionSpinner;
    public final ArrayMap mActions;
    public boolean mAllowTwoLines;
    public final View mBottomDivider;
    public final LinearLayout mContent;
    public final LinearLayout mEndContainer;
    public Handler mHandler;
    public List mHeaderActions;
    public int mIconSize;
    public int mImageSize;
    public boolean mIsHeader;
    public boolean mIsRangeSliding;
    public boolean mIsStarRating;
    public long mLastSentRangeUpdate;
    public final TextView mLastUpdatedText;
    public Set mLoadingActions;
    public int mMeasuredRangeHeight;
    public final TextView mPrimaryText;
    public View mRangeBar;
    public SliceItem mRangeItem;
    public int mRangeMaxValue;
    public int mRangeMinValue;
    public final AnonymousClass2 mRangeUpdater;
    public boolean mRangeUpdaterRunning;
    public int mRangeValue;
    public final AnonymousClass4 mRatingBarChangeListener;
    public final LinearLayout mRootView;
    public SliceActionImpl mRowAction;
    public RowContent mRowContent;
    public int mRowIndex;
    public final TextView mSecondaryText;
    public View mSeeMoreView;
    public final AnonymousClass3 mSeekBarChangeListener;
    public SliceItem mSelectionItem;
    public ArrayList mSelectionOptionKeys;
    public ArrayList mSelectionOptionValues;
    public Spinner mSelectionSpinner;
    public boolean mShowActionSpinner;
    public final LinearLayout mStartContainer;
    public SliceItem mStartItem;
    public final LinearLayout mSubContent;
    public final ArrayMap mToggles;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.RowView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ RowView this$0;
        public /* synthetic */ Button val$b;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                RowView rowView = this.this$0;
                if (rowView.mObserver != null) {
                    rowView.getMode();
                    RowView rowView2 = this.this$0;
                    SliceView.OnSliceActionListener onSliceActionListener = rowView2.mObserver;
                    rowView2.mRowContent.getSliceItem();
                    ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) onSliceActionListener).f$0.dismiss();
                }
                RowView rowView3 = this.this$0;
                rowView3.mRowContent.getSliceItem().fireActionInternal(this.this$0.getContext(), null);
                rowView3.mShowActionSpinner = false;
                RowView rowView4 = this.this$0;
                if (rowView4.mShowActionSpinner) {
                    SliceActionView.SliceActionLoadingListener sliceActionLoadingListener = rowView4.mLoadingListener;
                    if (sliceActionLoadingListener != null) {
                        ((SliceAdapter) sliceActionLoadingListener).onSliceActionLoading(rowView4.mRowContent.getSliceItem(), this.this$0.mRowIndex);
                    }
                    RowView rowView5 = this.this$0;
                    rowView5.mLoadingActions.add(rowView5.mRowContent.getSliceItem());
                    this.val$b.setVisibility(8);
                }
                this.this$0.updateActionSpinner();
            } catch (PendingIntent.CanceledException e) {
                Log.e("RowView", "PendingIntent for slice cannot be sent", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.RowView$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ RowView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.sendSliderValue();
            this.this$0.mRangeUpdaterRunning = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.RowView$3, reason: invalid class name */
    public final class AnonymousClass3 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ RowView this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            RowView rowView = this.this$0;
            rowView.mRangeValue = i + rowView.mRangeMinValue;
            long jCurrentTimeMillis = System.currentTimeMillis();
            RowView rowView2 = this.this$0;
            long j = rowView2.mLastSentRangeUpdate;
            if (j != 0 && jCurrentTimeMillis - j > 200) {
                rowView2.mRangeUpdaterRunning = false;
                rowView2.mHandler.removeCallbacks(rowView2.mRangeUpdater);
                this.this$0.sendSliderValue();
            } else {
                if (rowView2.mRangeUpdaterRunning) {
                    return;
                }
                rowView2.mRangeUpdaterRunning = true;
                rowView2.mHandler.postDelayed(rowView2.mRangeUpdater, 200L);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            this.this$0.mIsRangeSliding = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            RowView rowView = this.this$0;
            rowView.mIsRangeSliding = false;
            if (rowView.mRangeUpdaterRunning) {
                rowView.mRangeUpdaterRunning = false;
                rowView.mHandler.removeCallbacks(rowView.mRangeUpdater);
                RowView rowView2 = this.this$0;
                int progress = seekBar.getProgress();
                RowView rowView3 = this.this$0;
                rowView2.mRangeValue = progress + rowView3.mRangeMinValue;
                rowView3.sendSliderValue();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.RowView$4, reason: invalid class name */
    public final class AnonymousClass4 implements RatingBar.OnRatingBarChangeListener {
        public /* synthetic */ RowView this$0;

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            this.this$0.mRangeValue = Math.round(f + r6.mRangeMinValue);
            long jCurrentTimeMillis = System.currentTimeMillis();
            RowView rowView = this.this$0;
            long j = rowView.mLastSentRangeUpdate;
            if (j != 0 && jCurrentTimeMillis - j > 200) {
                rowView.mRangeUpdaterRunning = false;
                rowView.mHandler.removeCallbacks(rowView.mRangeUpdater);
                this.this$0.sendSliderValue();
            } else {
                if (rowView.mRangeUpdaterRunning) {
                    return;
                }
                rowView.mRangeUpdaterRunning = true;
                rowView.mHandler.postDelayed(rowView.mRangeUpdater, 200L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DateSetListener implements DatePickerDialog.OnDateSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ RowView this$0;

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(i, i2, i3);
            Date time = calendar.getTime();
            SliceItem sliceItem = this.mActionItem;
            if (sliceItem != null) {
                try {
                    sliceItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                    RowView rowView = this.this$0;
                    if (rowView.mObserver != null) {
                        rowView.getMode();
                        ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.this$0.mObserver).f$0.dismiss();
                    }
                } catch (PendingIntent.CanceledException e) {
                    Log.e("RowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TimeSetListener implements TimePickerDialog.OnTimeSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ RowView this$0;

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public final void onTimeSet(TimePicker timePicker, int i, int i2) {
            Date time = Calendar.getInstance().getTime();
            time.setHours(i);
            time.setMinutes(i2);
            SliceItem sliceItem = this.mActionItem;
            if (sliceItem != null) {
                try {
                    sliceItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                    RowView rowView = this.this$0;
                    if (rowView.mObserver != null) {
                        rowView.getMode();
                        ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.this$0.mObserver).f$0.dismiss();
                    }
                } catch (PendingIntent.CanceledException e) {
                    Log.e("RowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    public RowView(Context context) {
        super(context);
        this.mToggles = new ArrayMap();
        this.mActions = new ArrayMap();
        this.mLoadingActions = new HashSet();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRangeUpdater = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSeekBarChangeListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRatingBarChangeListener = anonymousClass4;
        this.mIconSize = getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_icon_size);
        this.mImageSize = getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.abc_slice_small_template, (ViewGroup) this, false);
        this.mRootView = linearLayout;
        addView(linearLayout);
        this.mStartContainer = (LinearLayout) findViewById(R.id.icon_frame);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(android.R.id.content);
        this.mContent = linearLayout2;
        this.mSubContent = (LinearLayout) findViewById(R.id.subcontent);
        this.mPrimaryText = (TextView) findViewById(android.R.id.title);
        this.mSecondaryText = (TextView) findViewById(android.R.id.summary);
        this.mLastUpdatedText = (TextView) findViewById(R.id.last_updated);
        this.mBottomDivider = findViewById(R.id.bottom_divider);
        this.mActionDivider = findViewById(R.id.action_divider);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.action_sent_indicator);
        this.mActionSpinner = progressBar;
        int colorAttr = SliceViewUtil.getColorAttr(R.attr.colorControlHighlight, getContext());
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        if (indeterminateDrawable != null && colorAttr != 0) {
            indeterminateDrawable.setColorFilter(colorAttr, PorterDuff.Mode.MULTIPLY);
            progressBar.setProgressDrawable(indeterminateDrawable);
        }
        this.mEndContainer = (LinearLayout) findViewById(android.R.id.widget_frame);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setImportantForAccessibility(2);
        linearLayout2.setImportantForAccessibility(2);
    }

    private int getRowContentHeight() {
        int height = this.mRowContent.getHeight(this.mSliceStyle, this.mViewPolicy);
        if (this.mRangeBar != null && this.mStartItem == null) {
            height -= this.mSliceStyle.getRowRangeHeight();
        }
        return this.mSelectionSpinner != null ? height - this.mSliceStyle.getRowSelectionHeight() : height;
    }

    public static void setViewSidePaddings(View view, int i, int i2) {
        boolean z = i < 0 && i2 < 0;
        if (view == null || z) {
            return;
        }
        if (i < 0) {
            i = view.getPaddingStart();
        }
        int paddingTop = view.getPaddingTop();
        if (i2 < 0) {
            i2 = view.getPaddingEnd();
        }
        view.setPaddingRelative(i, paddingTop, i2, view.getPaddingBottom());
    }

    public final void addAction(SliceActionImpl sliceActionImpl, int i, ViewGroup viewGroup, boolean z) {
        SliceActionView sliceActionView = new SliceActionView(getContext(), this.mRowStyle);
        viewGroup.addView(sliceActionView);
        if (viewGroup.getVisibility() == 8) {
            viewGroup.setVisibility(0);
        }
        boolean zIsToggle = sliceActionImpl.isToggle();
        EventInfo eventInfo = new EventInfo(getMode(), !zIsToggle ? 1 : 0, zIsToggle ? 3 : 0, this.mRowIndex);
        if (z) {
            eventInfo.actionPosition = 0;
            eventInfo.actionIndex = 0;
            eventInfo.actionCount = 1;
        }
        sliceActionView.setAction(sliceActionImpl, eventInfo, this.mObserver, i, this.mLoadingListener);
        if (this.mLoadingActions.contains(sliceActionImpl.getSliceItem())) {
            sliceActionView.setLoading(true);
        }
        if (zIsToggle) {
            this.mToggles.put(sliceActionImpl, sliceActionView);
        } else {
            this.mActions.put(sliceActionImpl, sliceActionView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean addItem(androidx.slice.SliceItem r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.addItem(androidx.slice.SliceItem, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addSubtitle(boolean r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.addSubtitle(boolean):void");
    }

    public List<String> getEndItemKeys() {
        ArrayList arrayList = new ArrayList();
        RowContent rowContent = this.mRowContent;
        if (rowContent != null) {
            List<SliceItem> endItems = rowContent.getEndItems();
            for (int i = 0; i < endItems.size(); i++) {
                SliceActionImpl sliceActionImpl = new SliceActionImpl(endItems.get(i));
                if (sliceActionImpl.getKey() != null) {
                    arrayList.add(sliceActionImpl.getKey());
                }
            }
        }
        return arrayList;
    }

    public SliceItem getPrimaryActionItem() {
        RowContent rowContent = this.mRowContent;
        if (rowContent != null) {
            return rowContent.getPrimaryAction();
        }
        return null;
    }

    public String getPrimaryActionKey() {
        SliceItem primaryAction;
        RowContent rowContent = this.mRowContent;
        if (rowContent == null || (primaryAction = rowContent.getPrimaryAction()) == null || primaryAction == this.mStartItem) {
            return null;
        }
        SliceActionImpl sliceActionImpl = new SliceActionImpl(primaryAction);
        this.mRowAction = sliceActionImpl;
        return sliceActionImpl.getKey();
    }

    public final void measureChildWithExactHeight(View view, int i, int i2) {
        measureChild(view, i, View.MeasureSpec.makeMeasureSpec(i2 + this.mInsetTop + this.mInsetBottom, 1073741824));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SliceActionView sliceActionView;
        SliceActionView.SliceActionLoadingListener sliceActionLoadingListener;
        SliceActionImpl sliceActionImpl;
        SliceActionImpl sliceActionImpl2 = this.mRowAction;
        if (sliceActionImpl2 == null || sliceActionImpl2.getActionItem() == null) {
            return;
        }
        if (this.mRowAction.getSubtype() != null) {
            String subtype = this.mRowAction.getSubtype();
            subtype.getClass();
            switch (subtype) {
                case "toggle":
                    sliceActionView = (SliceActionView) this.mToggles.get(this.mRowAction);
                    break;
                case "time_picker":
                    onClickPicker(false);
                    return;
                case "date_picker":
                    onClickPicker(true);
                    return;
                default:
                    sliceActionView = (SliceActionView) this.mActions.get(this.mRowAction);
                    break;
            }
        } else {
            sliceActionView = (SliceActionView) this.mActions.get(this.mRowAction);
        }
        if (sliceActionView != null && !(view instanceof SliceActionView)) {
            SliceActionImpl sliceActionImpl3 = sliceActionView.mSliceAction;
            if (sliceActionImpl3 == null) {
                return;
            }
            if (!sliceActionImpl3.isToggle()) {
                sliceActionView.sendActionInternal();
                return;
            } else {
                if (sliceActionView.mActionView == null || (sliceActionImpl = sliceActionView.mSliceAction) == null || !sliceActionImpl.isToggle()) {
                    return;
                }
                ((Checkable) sliceActionView.mActionView).toggle();
                return;
            }
        }
        if (this.mRowContent.getIsHeader()) {
            performClick();
            return;
        }
        try {
            this.mRowAction.getActionItem().fireActionInternal(getContext(), null);
            this.mShowActionSpinner = false;
            if (this.mObserver != null) {
                getMode();
                SliceView.OnSliceActionListener onSliceActionListener = this.mObserver;
                this.mRowAction.getSliceItem();
                ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) onSliceActionListener).f$0.dismiss();
            }
            if (this.mShowActionSpinner && (sliceActionLoadingListener = this.mLoadingListener) != null) {
                ((SliceAdapter) sliceActionLoadingListener).onSliceActionLoading(this.mRowAction.getSliceItem(), this.mRowIndex);
                this.mLoadingActions.add(this.mRowAction.getSliceItem());
            }
            updateActionSpinner();
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    public final void onClickPicker(boolean z) {
        if (this.mRowAction == null) {
            return;
        }
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("ASDF", UserA11yQsShortcutsRepository.SETTING_SEPARATOR, z);
        sbM.append(this.mRowAction.getSliceItem());
        Log.d("ASDF", sbM.toString());
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(this.mRowAction.getSliceItem(), "long", "millis");
        if (sliceItemFindSubtype == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(sliceItemFindSubtype.getLong()));
        if (z) {
            Context context = getContext();
            SliceItem sliceItem = this.mRowAction.getSliceItem();
            DateSetListener dateSetListener = new DateSetListener();
            dateSetListener.this$0 = this;
            dateSetListener.mActionItem = sliceItem;
            VarHandle.storeStoreFence();
            new DatePickerDialog(context, R.style.DialogTheme, dateSetListener, calendar.get(1), calendar.get(2), calendar.get(5)).show();
            return;
        }
        Context context2 = getContext();
        SliceItem sliceItem2 = this.mRowAction.getSliceItem();
        TimeSetListener timeSetListener = new TimeSetListener();
        timeSetListener.this$0 = this;
        timeSetListener.mActionItem = sliceItem2;
        VarHandle.storeStoreFence();
        new TimePickerDialog(context2, R.style.DialogTheme, timeSetListener, calendar.get(11), calendar.get(12), false).show();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.mSelectionItem == null || adapterView != this.mSelectionSpinner || i < 0 || i >= this.mSelectionOptionKeys.size()) {
            return;
        }
        if (this.mObserver != null) {
            getMode();
            ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.mObserver).f$0.dismiss();
        }
        try {
            this.mSelectionItem.fireActionInternal(getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.SELECTION", (String) this.mSelectionOptionKeys.get(i)));
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        LinearLayout linearLayout = this.mRootView;
        linearLayout.layout(paddingLeft, this.mInsetTop, linearLayout.getMeasuredWidth() + paddingLeft, getRowContentHeight() + this.mInsetTop);
        if (this.mRangeBar != null && this.mStartItem == null) {
            int rowContentHeight = getRowContentHeight() + ((this.mSliceStyle.getRowRangeHeight() - this.mMeasuredRangeHeight) / 2) + this.mInsetTop;
            int i5 = this.mMeasuredRangeHeight + rowContentHeight;
            View view = this.mRangeBar;
            view.layout(paddingLeft, rowContentHeight, view.getMeasuredWidth() + paddingLeft, i5);
            return;
        }
        if (this.mSelectionSpinner != null) {
            int rowContentHeight2 = getRowContentHeight() + this.mInsetTop;
            int measuredHeight = this.mSelectionSpinner.getMeasuredHeight() + rowContentHeight2;
            Spinner spinner = this.mSelectionSpinner;
            spinner.layout(paddingLeft, rowContentHeight2, spinner.getMeasuredWidth() + paddingLeft, measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMax;
        int rowContentHeight = getRowContentHeight();
        LinearLayout linearLayout = this.mRootView;
        if (rowContentHeight != 0) {
            linearLayout.setVisibility(0);
            measureChildWithExactHeight(this.mRootView, i, rowContentHeight);
            iMax = this.mRootView.getMeasuredWidth();
        } else {
            linearLayout.setVisibility(8);
            iMax = 0;
        }
        View view = this.mRangeBar;
        if (view == null || this.mStartItem != null) {
            Spinner spinner = this.mSelectionSpinner;
            if (spinner != null) {
                measureChildWithExactHeight(spinner, i, this.mSliceStyle.getRowSelectionHeight());
                iMax = Math.max(iMax, this.mSelectionSpinner.getMeasuredWidth());
            }
        } else {
            measureChildWithExactHeight(view, i, this.mSliceStyle.getRowRangeHeight());
            this.mMeasuredRangeHeight = this.mRangeBar.getMeasuredHeight();
            iMax = Math.max(iMax, this.mRangeBar.getMeasuredWidth());
        }
        int iMax2 = Math.max(iMax + this.mInsetStart + this.mInsetEnd, getSuggestedMinimumWidth());
        RowContent rowContent = this.mRowContent;
        setMeasuredDimension(FrameLayout.resolveSizeAndState(iMax2, i, 0), (rowContent != null ? rowContent.getHeight(this.mSliceStyle, this.mViewPolicy) : 0) + this.mInsetTop + this.mInsetBottom);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void populateViews(boolean r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.populateViews(boolean):void");
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void resetView() {
        this.mRowContent = null;
        this.mLoadingActions.clear();
        resetViewState();
    }

    public final void resetViewState() {
        this.mRootView.setVisibility(0);
        setLayoutDirection(2);
        setViewClickable(this.mRootView, false);
        setViewClickable(this.mContent, false);
        this.mStartContainer.removeAllViews();
        this.mEndContainer.removeAllViews();
        this.mEndContainer.setVisibility(8);
        this.mPrimaryText.setText((CharSequence) null);
        this.mSecondaryText.setText((CharSequence) null);
        this.mLastUpdatedText.setText((CharSequence) null);
        this.mLastUpdatedText.setVisibility(8);
        this.mToggles.clear();
        this.mActions.clear();
        this.mRowAction = null;
        this.mBottomDivider.setVisibility(8);
        this.mActionDivider.setVisibility(8);
        View view = this.mSeeMoreView;
        if (view != null) {
            this.mRootView.removeView(view);
            this.mSeeMoreView = null;
        }
        this.mIsRangeSliding = false;
        this.mRangeItem = null;
        this.mRangeMinValue = 0;
        this.mRangeMaxValue = 0;
        this.mRangeValue = 0;
        this.mLastSentRangeUpdate = 0L;
        this.mHandler = null;
        View view2 = this.mRangeBar;
        if (view2 != null) {
            if (this.mStartItem == null) {
                removeView(view2);
            } else {
                this.mContent.removeView(view2);
            }
            this.mRangeBar = null;
        }
        this.mSubContent.setVisibility(0);
        this.mStartItem = null;
        this.mActionSpinner.setVisibility(8);
        Spinner spinner = this.mSelectionSpinner;
        if (spinner != null) {
            removeView(spinner);
            this.mSelectionSpinner = null;
        }
        this.mSelectionItem = null;
    }

    public final void sendSliderValue() {
        if (this.mRangeItem == null) {
            return;
        }
        try {
            this.mLastSentRangeUpdate = System.currentTimeMillis();
            this.mRangeItem.fireActionInternal(getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", this.mRangeValue));
            if (this.mObserver != null) {
                getMode();
                SystemUIDialog systemUIDialog = ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.mObserver).f$0;
            }
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setAllowTwoLines(boolean z) throws Resources.NotFoundException {
        this.mAllowTwoLines = z;
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setInsets(int i, int i2, int i3, int i4) {
        super.setInsets(i, i2, i3, i4);
        setPadding(i, i2, i3, i4);
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setLastUpdated(long j) throws Resources.NotFoundException {
        super.setLastUpdated(j);
        RowContent rowContent = this.mRowContent;
        if (rowContent != null) {
            addSubtitle(rowContent.getTitleItem() != null && TextUtils.isEmpty(this.mRowContent.getTitleItem().getSanitizedText()));
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setLoadingActions(Set<SliceItem> set) {
        if (set == null) {
            this.mLoadingActions.clear();
            this.mShowActionSpinner = false;
        } else {
            this.mLoadingActions = set;
        }
        updateEndItems();
        updateActionSpinner();
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setShowLastUpdated(boolean z) throws Resources.NotFoundException {
        super.setShowLastUpdated(z);
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setSliceActions(List<SliceAction> list) {
        this.mHeaderActions = list;
        if (this.mRowContent != null) {
            updateEndItems();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    @Override // androidx.slice.widget.SliceChildView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSliceItem(androidx.slice.widget.SliceContent r5, boolean r6, int r7, int r8, androidx.slice.widget.SliceView.OnSliceActionListener r9) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            r4.setSliceActionListener(r9)
            androidx.slice.widget.RowContent r8 = r4.mRowContent
            r9 = 0
            if (r8 == 0) goto L9e
            boolean r8 = r8.isValid()
            if (r8 == 0) goto L9e
            androidx.slice.widget.RowContent r8 = r4.mRowContent
            r0 = 0
            if (r8 == 0) goto L55
            androidx.slice.SliceStructure r1 = new androidx.slice.SliceStructure
            androidx.slice.SliceItem r8 = r8.getSliceItem()
            r1.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            androidx.slice.SliceStructure.getStructure(r8, r2)
            java.lang.String r2 = r2.toString()
            r1.mStructure = r2
            java.lang.String r2 = "action"
            java.lang.String r3 = r8.getFormat()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L49
            java.lang.String r2 = "slice"
            java.lang.String r3 = r8.getFormat()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L43
            goto L49
        L43:
            r1.mUri = r0
        L45:
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L54
        L49:
            androidx.slice.Slice r8 = r8.getSlice()
            android.net.Uri r8 = r8.getUri()
            r1.mUri = r8
            goto L45
        L54:
            r0 = r1
        L55:
            androidx.slice.SliceStructure r8 = new androidx.slice.SliceStructure
            androidx.slice.SliceItem r1 = r5.getSliceItem()
            androidx.slice.Slice r1 = r1.getSlice()
            r8.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            androidx.slice.SliceStructure.getStructure(r1, r2)
            java.lang.String r2 = r2.toString()
            r8.mStructure = r2
            android.net.Uri r1 = r1.getUri()
            r8.mUri = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r1 = 1
            if (r0 == 0) goto L84
            boolean r2 = r0.equals(r8)
            if (r2 == 0) goto L84
            r2 = r1
            goto L85
        L84:
            r2 = r9
        L85:
            if (r0 == 0) goto L9e
            android.net.Uri r3 = r0.getUri()
            if (r3 == 0) goto L9e
            android.net.Uri r0 = r0.getUri()
            android.net.Uri r8 = r8.getUri()
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto L9e
            if (r2 == 0) goto L9e
            goto L9f
        L9e:
            r1 = r9
        L9f:
            r4.mShowActionSpinner = r9
            r4.mIsHeader = r6
            androidx.slice.widget.RowContent r5 = (androidx.slice.widget.RowContent) r5
            r4.mRowContent = r5
            r4.mRowIndex = r7
            r4.populateViews(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.setSliceItem(androidx.slice.widget.SliceContent, boolean, int, int, androidx.slice.widget.SliceView$OnSliceActionListener):void");
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setStyle(SliceStyle sliceStyle, RowStyle rowStyle) throws Resources.NotFoundException {
        this.mSliceStyle = sliceStyle;
        this.mRowStyle = rowStyle;
        if (sliceStyle != null) {
            setViewSidePaddings(this.mStartContainer, rowStyle.getTitleItemStartPadding(), this.mRowStyle.getTitleItemEndPadding());
            setViewSidePaddings(this.mContent, this.mRowStyle.getContentStartPadding(), this.mRowStyle.getContentEndPadding());
            setViewSidePaddings(this.mPrimaryText, this.mRowStyle.getTitleStartPadding(), this.mRowStyle.getTitleEndPadding());
            setViewSidePaddings(this.mSubContent, this.mRowStyle.getSubContentStartPadding(), this.mRowStyle.getSubContentEndPadding());
            setViewSidePaddings(this.mEndContainer, this.mRowStyle.getEndItemStartPadding(), this.mRowStyle.getEndItemEndPadding());
            View view = this.mBottomDivider;
            int bottomDividerStartPadding = this.mRowStyle.getBottomDividerStartPadding();
            int bottomDividerEndPadding = this.mRowStyle.getBottomDividerEndPadding();
            boolean z = bottomDividerStartPadding < 0 && bottomDividerEndPadding < 0;
            if (view != null && !z) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (bottomDividerStartPadding >= 0) {
                    marginLayoutParams.setMarginStart(bottomDividerStartPadding);
                }
                if (bottomDividerEndPadding >= 0) {
                    marginLayoutParams.setMarginEnd(bottomDividerEndPadding);
                }
                view.setLayoutParams(marginLayoutParams);
            }
            View view2 = this.mActionDivider;
            int actionDividerHeight = this.mRowStyle.getActionDividerHeight();
            if (view2 != null && actionDividerHeight >= 0) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                layoutParams.height = actionDividerHeight;
                view2.setLayoutParams(layoutParams);
            }
            if (this.mRowStyle.getTintColor() != -1) {
                setTint(this.mRowStyle.getTintColor());
            }
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setTint(int i) throws Resources.NotFoundException {
        super.setTint(i);
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    public final void setViewClickable(View view, boolean z) {
        view.setOnClickListener(z ? this : null);
        view.setBackground(z ? SliceViewUtil.getDrawable(getContext(), android.R.attr.selectableItemBackground) : null);
        view.setClickable(z);
    }

    public final void updateActionSpinner() {
        this.mActionSpinner.setVisibility(this.mShowActionSpinner ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateEndItems() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.updateEndItems():void");
    }
}
