package com.coui.appcompat.grid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.list.COUIListView;
import com.support.grid.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPercentWidthListView extends COUIListView {
    private static final int CARD_LIST_FLAG = 2;
    private static final int DEFAULT_FLAG = 0;
    private static final int LARGE_PADDING = 0;
    private static final int LIST_FLAG = 1;
    private static final int PADDING_MODE = 0;
    private static final int REMEASURE_MODE = 1;
    private static final int SMALL_PADDING = 1;
    private static final String TAG = "COUIPercentWidthListView";
    private int mGridNumber;
    private int mGridNumberResourceId;
    private int mInitPaddingEnd;
    private int mInitPaddingStart;
    private boolean mIsActivityEmbedded;
    private boolean mIsParentChildHierarchy;
    private boolean mMeasureEnabled;
    public int mMode;
    private int mPaddingSize;
    private int mPaddingType;
    private boolean mPercentEnabled;
    private int mScreenPhysicalWidth;

    public COUIPercentWidthListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPercentEnabled = true;
        this.mMode = 0;
        this.mIsActivityEmbedded = false;
        this.mScreenPhysicalWidth = 0;
        this.mMeasureEnabled = true;
        initAttr(attributeSet);
        this.mInitPaddingStart = getPaddingStart();
        this.mInitPaddingEnd = getPaddingEnd();
        setScrollBarStyle(33554432);
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIPercentWidthListView);
            this.mGridNumberResourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            this.mGridNumber = typedArrayObtainStyledAttributes.getInteger(0, getContext().getResources().getInteger(R.integer.grid_guide_column_preference));
            this.mMode = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.mPaddingType = typedArrayObtainStyledAttributes.getInteger(3, 1);
            this.mPaddingSize = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.mIsParentChildHierarchy = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.mPercentEnabled = typedArrayObtainStyledAttributes.getBoolean(4, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void prepareForMeasure() {
        Context context = getContext();
        if (context != null) {
            this.mIsActivityEmbedded = COUIResponsiveUtils.isActivityEmbedded(getContext());
            if (context instanceof Activity) {
                this.mScreenPhysicalWidth = COUIResponsiveUtils.getScreenPhysicalWidth((Activity) context);
            } else {
                this.mScreenPhysicalWidth = -1;
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getContext() != null && this.mGridNumberResourceId != 0) {
            this.mGridNumber = getContext().getResources().getInteger(this.mGridNumberResourceId);
        }
        prepareForMeasure();
        requestLayout();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        COUIPercentWidthListView cOUIPercentWidthListView;
        int i3;
        int iMeasureLayout;
        if (!this.mMeasureEnabled) {
            cOUIPercentWidthListView = this;
            i3 = i;
        } else if (this.mPercentEnabled) {
            cOUIPercentWidthListView = this;
            iMeasureLayout = COUIResponsiveUtils.measureLayout(cOUIPercentWidthListView, i, this.mGridNumber, this.mPaddingType, this.mPaddingSize, this.mMode, this.mInitPaddingStart, this.mInitPaddingEnd, this.mScreenPhysicalWidth, this.mIsParentChildHierarchy, this.mIsActivityEmbedded);
            super.onMeasure(iMeasureLayout, i2);
        } else {
            cOUIPercentWidthListView = this;
            i3 = i;
            if (cOUIPercentWidthListView.getPaddingStart() != cOUIPercentWidthListView.mInitPaddingStart || cOUIPercentWidthListView.getPaddingEnd() != cOUIPercentWidthListView.mInitPaddingEnd) {
                cOUIPercentWidthListView.setPaddingRelative(cOUIPercentWidthListView.mInitPaddingStart, cOUIPercentWidthListView.getPaddingTop(), cOUIPercentWidthListView.mInitPaddingEnd, cOUIPercentWidthListView.getPaddingBottom());
            }
        }
        iMeasureLayout = i3;
        super.onMeasure(iMeasureLayout, i2);
    }

    public void setIsParentChildHierarchy(boolean z) {
        this.mIsParentChildHierarchy = z;
        requestLayout();
    }

    @SuppressLint({"LongLogTag"})
    public void setMeasureEnable(boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setMeasureEnable = ", " ", z);
        sbM.append(Log.getStackTraceString(new Throwable()));
        Log.d(TAG, sbM.toString());
        this.mMeasureEnabled = z;
    }

    public void setPercentIndentEnabled(boolean z) {
        this.mPercentEnabled = z;
        requestLayout();
    }

    public COUIPercentWidthListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPercentEnabled = true;
        this.mMode = 0;
        this.mIsActivityEmbedded = false;
        this.mScreenPhysicalWidth = 0;
        this.mMeasureEnabled = true;
        initAttr(attributeSet);
        prepareForMeasure();
    }

    public COUIPercentWidthListView(Context context) {
        this(context, null);
    }
}
