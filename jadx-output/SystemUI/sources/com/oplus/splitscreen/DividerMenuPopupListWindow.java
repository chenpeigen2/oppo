package com.oplus.splitscreen;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.android.systemui.R;
import com.coui.appcompat.poplist.DefaultAdapter;
import com.coui.appcompat.poplist.PopupListItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DividerMenuPopupListWindow extends PopupWindow implements View.OnLayoutChangeListener {
    public BaseAdapter mAdapter;
    public View mAnchor;
    public Rect mAnchorRect;
    public Rect mBackgroundPaddingRect;
    public ViewGroup mContentView;
    public final Context mContext;
    public final Point mCoordinate;
    public BaseAdapter mCustomAdapter;
    public Rect mDecorViewRect;
    public DefaultAdapter mDefaultAdapter;
    public boolean mHasHorizontalSpace;
    public boolean mHasVerticalSpace;
    public List mItemList;
    public ListView mListView;
    public final ListView mListViewUsedToMeasure;
    public AdapterView.OnItemClickListener mOnItemClickListener;
    public Rect mParentRectOnScreen;
    public final int mPopupListWindowMinWidth;
    public final int[] mPopupWindowOffset;
    public final int[] mTempLocation;
    public final int[] mWindowLocationOnScreen;
    public static final PathInterpolator INTERPOLATOR_SCALE = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator INTERPOLATOR_ALPHA = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);

    public DividerMenuPopupListWindow(Context context) throws Resources.NotFoundException {
        super(context);
        this.mCoordinate = new Point();
        this.mTempLocation = new int[2];
        this.mWindowLocationOnScreen = new int[2];
        this.mPopupWindowOffset = new int[4];
        this.mContext = context;
        this.mItemList = new ArrayList();
        context.getResources().getInteger(R.integer.coui_animation_time_move_fast);
        context.getResources().getInteger(R.integer.coui_animation_time_move_fast);
        AnimationUtils.loadInterpolator(context, R.anim.coui_curve_opacity_inout);
        AnimationUtils.loadInterpolator(context, R.anim.coui_curve_opacity_inout);
        this.mPopupListWindowMinWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_popup_list_window_min_width);
        ListView listView = new ListView(context);
        this.mListViewUsedToMeasure = listView;
        listView.setDivider(null);
        listView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundDrawable(new ColorDrawable(0));
        setClippingEnabled(false);
        setExitTransition(null);
        setEnterTransition(null);
    }

    private int getPopupWindowMaxWidth() {
        Rect rect = this.mDecorViewRect;
        int i = rect.right - rect.left;
        Rect rect2 = this.mBackgroundPaddingRect;
        return (i - rect2.left) - rect2.right;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        dismissPopupWindow();
    }

    public final void dismissPopupWindow() {
        super.dismiss();
        this.mAnchor.getRootView().removeOnLayoutChangeListener(this);
        setContentView(null);
    }

    public List<PopupListItem> getItemList() {
        return this.mItemList;
    }

    public ListView getListView() {
        return this.mListView;
    }

    public final void measurePopupWindow(int i) {
        BaseAdapter baseAdapter = this.mAdapter;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = baseAdapter.getCount();
        int i2 = 0;
        int iMakeMeasureSpec3 = iMakeMeasureSpec2;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            View view = baseAdapter.getView(i4, null, this.mListViewUsedToMeasure);
            int i5 = ((AbsListView.LayoutParams) view.getLayoutParams()).height;
            if (i5 != -2) {
                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (measuredWidth > i3) {
                i3 = measuredWidth;
            }
            i2 += measuredHeight;
        }
        int iMax = Math.max(i3, this.mPopupListWindowMinWidth);
        Rect rect = this.mBackgroundPaddingRect;
        setWidth(iMax + rect.left + rect.right);
        Rect rect2 = this.mBackgroundPaddingRect;
        setHeight(i2 + rect2.top + rect2.bottom);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = new Rect(i, i2, i3, i4);
        Rect rect2 = new Rect(i5, i6, i7, i8);
        if (!isShowing() || rect.equals(rect2)) {
            return;
        }
        dismissPopupWindow();
    }

    public void setAdapter(BaseAdapter baseAdapter) {
        this.mCustomAdapter = baseAdapter;
    }

    public void setDismissTouchOutside(boolean z) {
        if (z) {
            setTouchable(true);
            setFocusable(true);
            setOutsideTouchable(true);
        } else {
            setFocusable(false);
            setOutsideTouchable(false);
        }
        update();
    }

    public void setItemList(List<PopupListItem> list) {
        if (list != null) {
            this.mItemList = list;
            this.mDefaultAdapter = new DefaultAdapter(this.mContext, list);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.splitscreen.DividerMenuPopupListWindow.show(android.view.View):void");
    }
}
