package androidx.slice.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.SliceActionView;
import androidx.slice.widget.SliceView;
import com.android.systemui.R;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SliceAdapter extends RecyclerView.Adapter implements SliceActionView.SliceActionLoadingListener {
    public boolean mAllowTwoLines;
    public final Context mContext;
    public final IdGenerator mIdGen;
    public int mInsetBottom;
    public int mInsetEnd;
    public int mInsetStart;
    public int mInsetTop;
    public long mLastUpdated;
    public Set mLoadingActions;
    public SliceView mParent;
    public SliceViewPolicy mPolicy;
    public boolean mShowLastUpdated;
    public List mSliceActions;
    public SliceView.OnSliceActionListener mSliceObserver;
    public SliceStyle mSliceStyle;
    public List mSlices;
    public TemplateView mTemplateView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IdGenerator {
        public ArrayMap mCurrentIds;
        public long mNextLong;
        public ArrayMap mUsedIds;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SliceViewHolder extends RecyclerView.ViewHolder implements View.OnTouchListener, View.OnClickListener {
        public final SliceChildView mSliceChildView;

        public SliceViewHolder(View view) {
            super(view);
            this.mSliceChildView = view instanceof SliceChildView ? (SliceChildView) view : null;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SliceView sliceView = SliceAdapter.this.mParent;
            if (sliceView != null) {
                sliceView.setClickInfo((int[]) view.getTag());
                SliceAdapter.this.mParent.performClick();
            }
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ListContent listContent;
            TemplateView templateView = SliceAdapter.this.mTemplateView;
            if (templateView != null) {
                SliceView sliceView = templateView.mParent;
                if (sliceView != null && sliceView.mOnClickListener == null && ((listContent = sliceView.mListContent) == null || listContent.getShortcut(sliceView.getContext()) == null)) {
                    templateView.mForeground.setPressed(false);
                    return false;
                }
                templateView.mForeground.getLocationOnScreen(templateView.mLoc);
                templateView.mForeground.getBackground().setHotspot((int) (motionEvent.getRawX() - templateView.mLoc[0]), (int) (motionEvent.getRawY() - templateView.mLoc[1]));
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    templateView.mForeground.setPressed(true);
                    return false;
                }
                if (actionMasked == 3 || actionMasked == 1 || actionMasked == 2) {
                    templateView.mForeground.setPressed(false);
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SliceWrapper {
        public long mId;
        public SliceContent mItem;
        public int mType;
    }

    public SliceAdapter(Context context) {
        IdGenerator idGenerator = new IdGenerator();
        idGenerator.mNextLong = 0L;
        idGenerator.mCurrentIds = new ArrayMap(0);
        idGenerator.mUsedIds = new ArrayMap(0);
        VarHandle.storeStoreFence();
        this.mIdGen = idGenerator;
        this.mSlices = new ArrayList();
        this.mLoadingActions = new HashSet();
        this.mContext = context;
        setHasStableIds(true);
    }

    public GridRowView getGridRowView() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_grid, (ViewGroup) null);
        return viewInflate instanceof GridRowView ? (GridRowView) viewInflate : new GridRowView(this.mContext, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mSlices.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return ((SliceWrapper) this.mSlices.get(i)).mId;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((SliceWrapper) this.mSlices.get(i)).mType;
    }

    public Set<SliceItem> getLoadingActions() {
        return this.mLoadingActions;
    }

    public RowView getRowView() {
        return new RowView(this.mContext);
    }

    public final void notifyHeaderChanged() {
        if (getItemCount() > 0) {
            notifyItemChanged(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        SliceViewHolder sliceViewHolder = (SliceViewHolder) viewHolder;
        SliceContent sliceContent = ((SliceWrapper) ((ArrayList) this.mSlices).get(i)).mItem;
        if (sliceViewHolder.mSliceChildView == null || sliceContent == null) {
            return;
        }
        SliceStyle sliceStyle = SliceAdapter.this.mSliceStyle;
        sliceContent.getSliceItem();
        RowStyle rowStyle = sliceStyle.getRowStyle();
        sliceViewHolder.mSliceChildView.setOnClickListener(sliceViewHolder);
        sliceViewHolder.mSliceChildView.setOnTouchListener(sliceViewHolder);
        sliceViewHolder.mSliceChildView.setSliceActionLoadingListener(SliceAdapter.this);
        boolean isHeader = sliceContent instanceof RowContent ? ((RowContent) sliceContent).getIsHeader() : i == 0;
        sliceViewHolder.mSliceChildView.setLoadingActions(SliceAdapter.this.mLoadingActions);
        sliceViewHolder.mSliceChildView.setPolicy(SliceAdapter.this.mPolicy);
        sliceViewHolder.mSliceChildView.setTint(rowStyle.getTintColor());
        sliceViewHolder.mSliceChildView.setStyle(SliceAdapter.this.mSliceStyle, rowStyle);
        sliceViewHolder.mSliceChildView.setShowLastUpdated(isHeader && SliceAdapter.this.mShowLastUpdated);
        sliceViewHolder.mSliceChildView.setLastUpdated(isHeader ? SliceAdapter.this.mLastUpdated : -1L);
        int i2 = i == 0 ? SliceAdapter.this.mInsetTop : 0;
        int i3 = i == SliceAdapter.this.getItemCount() - 1 ? SliceAdapter.this.mInsetBottom : 0;
        SliceChildView sliceChildView = sliceViewHolder.mSliceChildView;
        SliceAdapter sliceAdapter = SliceAdapter.this;
        sliceChildView.setInsets(sliceAdapter.mInsetStart, i2, sliceAdapter.mInsetEnd, i3);
        sliceViewHolder.mSliceChildView.setAllowTwoLines(SliceAdapter.this.mAllowTwoLines);
        sliceViewHolder.mSliceChildView.setSliceActions(isHeader ? SliceAdapter.this.mSliceActions : null);
        boolean z = isHeader;
        sliceViewHolder.mSliceChildView.setSliceItem(sliceContent, z, i, SliceAdapter.this.getItemCount(), SliceAdapter.this.mSliceObserver);
        sliceViewHolder.mSliceChildView.setTag(new int[]{ListContent.getRowType(sliceContent, z, SliceAdapter.this.mSliceActions), i});
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View rowView = i != 3 ? i != 4 ? i != 5 ? getRowView() : LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_message_local, (ViewGroup) null) : LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_message, (ViewGroup) null) : getGridRowView();
        rowView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new SliceViewHolder(rowView);
    }

    public final void onSliceActionLoading(SliceItem sliceItem, int i) {
        this.mLoadingActions.add(sliceItem);
        if (getItemCount() > i) {
            notifyItemChanged(i);
        } else {
            notifyDataSetChanged();
        }
    }

    public void setAllowTwoLines(boolean z) {
        this.mAllowTwoLines = z;
        notifyHeaderChanged();
    }

    public void setLastUpdated(long j) {
        if (this.mLastUpdated != j) {
            this.mLastUpdated = j;
            notifyHeaderChanged();
        }
    }

    public void setLoadingActions(Set<SliceItem> set) {
        if (set == null) {
            this.mLoadingActions.clear();
        } else {
            this.mLoadingActions = set;
        }
        notifyDataSetChanged();
    }

    public void setPolicy(SliceViewPolicy sliceViewPolicy) {
        this.mPolicy = sliceViewPolicy;
    }

    public void setShowLastUpdated(boolean z) {
        if (this.mShowLastUpdated != z) {
            this.mShowLastUpdated = z;
            notifyHeaderChanged();
        }
    }

    public void setSliceActions(List<SliceAction> list) {
        this.mSliceActions = list;
        notifyHeaderChanged();
    }

    public final void setSliceItems(List list) {
        if (list == null) {
            this.mLoadingActions.clear();
            this.mSlices.clear();
        } else {
            IdGenerator idGenerator = this.mIdGen;
            idGenerator.mUsedIds.clear();
            this.mSlices = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SliceContent sliceContent = (SliceContent) it.next();
                List list2 = this.mSlices;
                SliceWrapper sliceWrapper = new SliceWrapper();
                sliceWrapper.mItem = sliceContent;
                SliceItem sliceItem = sliceContent.getSliceItem();
                sliceWrapper.mType = Constants.KEY_MESSAGE.equals(sliceItem.getSubType()) ? SliceQuery.findSubtype(sliceItem, (String) null, OplusKeyBoardUtils.SOURCE) != null ? 4 : 5 : ArrayUtils.contains(sliceItem.mHints, "horizontal") ? 3 : !ArrayUtils.contains(sliceItem.mHints, "list_item") ? 2 : 1;
                SliceItem sliceItem2 = sliceContent.getSliceItem();
                ArrayMap arrayMap = idGenerator.mUsedIds;
                ArrayMap arrayMap2 = idGenerator.mCurrentIds;
                String strValueOf = ("slice".equals(sliceItem2.getFormat()) || "action".equals(sliceItem2.getFormat())) ? String.valueOf(sliceItem2.getSlice().getItems().size()) : sliceItem2.toString("");
                if (!arrayMap2.containsKey(strValueOf)) {
                    long j = idGenerator.mNextLong;
                    idGenerator.mNextLong = 1 + j;
                    arrayMap2.put(strValueOf, Long.valueOf(j));
                }
                long jLongValue = ((Long) arrayMap2.get(strValueOf)).longValue();
                Integer num = (Integer) arrayMap.get(strValueOf);
                arrayMap.put(strValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                sliceWrapper.mId = jLongValue + (r7 * StageCoordinatorExt.MIRAGE_ID_BASE);
                VarHandle.storeStoreFence();
                list2.add(sliceWrapper);
            }
        }
        notifyDataSetChanged();
    }

    public void setSliceObserver(SliceView.OnSliceActionListener onSliceActionListener) {
        this.mSliceObserver = onSliceActionListener;
    }

    public void setStyle(SliceStyle sliceStyle) {
        this.mSliceStyle = sliceStyle;
        notifyDataSetChanged();
    }
}
