package com.coui.appcompat.preference;

import android.content.Context;
import android.view.View;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIPreferenceItemDecoration extends COUIRecyclerView.COUIDividerItemDecoration {
    public final int[] mChildLocation;
    public final int[] mItemLocation;
    public PreferenceScreen mPreferenceScreen;

    public COUIPreferenceItemDecoration(Context context, PreferenceScreen preferenceScreen) {
        super(context);
        this.mItemLocation = new int[2];
        this.mChildLocation = new int[2];
        this.mPreferenceScreen = preferenceScreen;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public final int getDividerInsetEnd(int i, RecyclerView recyclerView) {
        if (this.mPreferenceScreen != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter instanceof PreferenceGroupAdapter) {
                View childAt = recyclerView.getChildAt(i);
                Object item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
                if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                    boolean z = childAt.getLayoutDirection() == 1;
                    COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                    View dividerEndAlignView = iCOUIDividerDecorationInterface.getDividerEndAlignView();
                    if (dividerEndAlignView == null) {
                        return iCOUIDividerDecorationInterface.getDividerEndInset();
                    }
                    int[] iArr = this.mItemLocation;
                    childAt.getLocationInWindow(iArr);
                    int[] iArr2 = this.mChildLocation;
                    dividerEndAlignView.getLocationInWindow(iArr2);
                    if (z) {
                        return (dividerEndAlignView.getPaddingEnd() + iArr2[0]) - iArr[0];
                    }
                    return (childAt.getWidth() + iArr[0]) - ((dividerEndAlignView.getWidth() + iArr2[0]) - dividerEndAlignView.getPaddingEnd());
                }
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public final int getDividerInsetStart(int i, RecyclerView recyclerView) {
        if (this.mPreferenceScreen != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter instanceof PreferenceGroupAdapter) {
                View childAt = recyclerView.getChildAt(i);
                Object item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
                if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                    boolean z = childAt.getLayoutDirection() == 1;
                    COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                    View dividerStartAlignView = iCOUIDividerDecorationInterface.getDividerStartAlignView();
                    if (dividerStartAlignView == null) {
                        return iCOUIDividerDecorationInterface.getDividerStartInset();
                    }
                    int[] iArr = this.mItemLocation;
                    childAt.getLocationInWindow(iArr);
                    int[] iArr2 = this.mChildLocation;
                    dividerStartAlignView.getLocationInWindow(iArr2);
                    if (z) {
                        return (childAt.getWidth() + iArr[0]) - ((dividerStartAlignView.getWidth() + iArr2[0]) - dividerStartAlignView.getPaddingStart());
                    }
                    return (dividerStartAlignView.getPaddingStart() + iArr2[0]) - iArr[0];
                }
            }
        }
        return 0;
    }

    public PreferenceScreen getPreferenceScreen() {
        return this.mPreferenceScreen;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public final boolean shouldDrawDivider(int i, RecyclerView recyclerView) {
        Object item;
        if (this.mPreferenceScreen == null) {
            return false;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof PreferenceGroupAdapter) && (item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i)))) != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
            return ((COUIRecyclerView.ICOUIDividerDecorationInterface) item).drawDivider();
        }
        return false;
    }
}
