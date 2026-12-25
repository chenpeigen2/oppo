package androidx.slice.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceViewPolicy {
    public PolicyChangeListener mListener;
    public int mMaxHeight;
    public int mMaxSmallHeight;
    public int mMode;
    public boolean mScrollable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PolicyChangeListener {
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxSmallHeight() {
        return this.mMaxSmallHeight;
    }

    public int getMode() {
        return this.mMode;
    }

    public void setListener(PolicyChangeListener policyChangeListener) {
        this.mListener = policyChangeListener;
    }

    public void setMaxHeight(int i) {
        TemplateView templateView;
        ListContent listContent;
        if (i != this.mMaxHeight) {
            this.mMaxHeight = i;
            PolicyChangeListener policyChangeListener = this.mListener;
            if (policyChangeListener == null || (listContent = (templateView = (TemplateView) policyChangeListener).mListContent) == null) {
                return;
            }
            templateView.updateDisplayedItems(listContent.getHeight(templateView.mSliceStyle, templateView.mViewPolicy));
        }
    }

    public void setMaxSmallHeight(int i) {
        SliceAdapter sliceAdapter;
        if (this.mMaxSmallHeight != i) {
            this.mMaxSmallHeight = i;
            PolicyChangeListener policyChangeListener = this.mListener;
            if (policyChangeListener == null || (sliceAdapter = ((TemplateView) policyChangeListener).mAdapter) == null) {
                return;
            }
            sliceAdapter.notifyHeaderChanged();
        }
    }

    public void setMode(int i) {
        TemplateView templateView;
        ListContent listContent;
        if (this.mMode != i) {
            this.mMode = i;
            PolicyChangeListener policyChangeListener = this.mListener;
            if (policyChangeListener == null || (listContent = (templateView = (TemplateView) policyChangeListener).mListContent) == null) {
                return;
            }
            templateView.updateDisplayedItems(listContent.getHeight(templateView.mSliceStyle, templateView.mViewPolicy));
        }
    }

    public void setScrollable(boolean z) {
        if (z != this.mScrollable) {
            this.mScrollable = z;
            PolicyChangeListener policyChangeListener = this.mListener;
            if (policyChangeListener != null) {
                TemplateView templateView = (TemplateView) policyChangeListener;
                templateView.mRecyclerView.setNestedScrollingEnabled(z);
                ListContent listContent = templateView.mListContent;
                if (listContent != null) {
                    templateView.updateDisplayedItems(listContent.getHeight(templateView.mSliceStyle, templateView.mViewPolicy));
                }
            }
        }
    }
}
