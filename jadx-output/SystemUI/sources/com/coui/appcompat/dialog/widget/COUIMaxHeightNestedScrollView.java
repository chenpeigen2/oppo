package com.coui.appcompat.dialog.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.support.scrollview.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIMaxHeightNestedScrollView extends COUINestedScrollView {
    public ConfigChangeListener mConfigChangeListener;
    public final int mInitialMaxHeightFromAttrs;
    public final int mInitialMinHeightFromAttrs;
    public boolean mInterceptWhenCannotScroll;
    public int mMinHeight;
    public final int mScrollViewMaxHeightAttrResId;
    public final int mScrollViewMinHeightAttrResId;
    public int maxHeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ COUIMaxHeightNestedScrollView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.requestLayout();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ConfigChangeListener {
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mInterceptWhenCannotScroll = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mScrollViewMaxHeightAttrResId = resourceId;
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.mScrollViewMinHeightAttrResId = resourceId2;
        if (resourceId != 0) {
            this.maxHeight = context.getResources().getDimensionPixelSize(resourceId);
        } else {
            this.maxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        if (resourceId2 != 0) {
            this.mMinHeight = context.getResources().getDimensionPixelSize(resourceId2);
        } else {
            this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        }
        this.mInterceptWhenCannotScroll = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mInitialMaxHeightFromAttrs = this.maxHeight;
        this.mInitialMinHeightFromAttrs = this.mMinHeight;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mScrollViewMaxHeightAttrResId != 0) {
            this.maxHeight = getContext().getResources().getDimensionPixelSize(this.mScrollViewMaxHeightAttrResId);
        } else {
            this.maxHeight = this.mInitialMaxHeightFromAttrs;
        }
        if (this.mScrollViewMinHeightAttrResId != 0) {
            this.mMinHeight = getContext().getResources().getDimensionPixelSize(this.mScrollViewMinHeightAttrResId);
        } else {
            this.mMinHeight = this.mInitialMinHeightFromAttrs;
        }
        ConfigChangeListener configChangeListener = this.mConfigChangeListener;
        if (configChangeListener != null) {
            COUIAlertDialogBuilder.AnonymousClass3 anonymousClass3 = (COUIAlertDialogBuilder.AnonymousClass3) configChangeListener;
            ViewGroup viewGroup = anonymousClass3.val$scrollView;
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = anonymousClass3.this$0;
            viewGroup.setPadding(0, cOUIAlertDialogBuilder.getContext().getResources().getDimensionPixelOffset(R.dimen.bottom_dialog_scroll_padding_top), 0, cOUIAlertDialogBuilder.getContext().getResources().getDimensionPixelOffset(R.dimen.bottom_dialog_scroll_padding_bottom));
        }
    }

    @Override // com.coui.appcompat.scrollview.COUINestedScrollView, androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.mInterceptWhenCannotScroll || canScrollVertically(-1) || canScrollVertically(1)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int i3 = this.mMinHeight;
        if (i3 > 0) {
            measuredHeight = Math.max(measuredHeight, i3);
        }
        int i4 = this.maxHeight;
        if (i4 > 0) {
            measuredHeight = Math.min(i4, measuredHeight);
        }
        if (measuredHeight != getMeasuredHeight()) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(this.maxHeight, measuredHeight), 1073741824));
        }
    }

    public void setConfigChangeListener(ConfigChangeListener configChangeListener) {
        this.mConfigChangeListener = configChangeListener;
    }

    public void setInterceptWhenCannotScroll(boolean z) {
        this.mInterceptWhenCannotScroll = z;
    }

    public void setMaxHeight(int i) {
        this.maxHeight = i;
        if (!isInLayout()) {
            requestLayout();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        post(anonymousClass1);
    }

    public void setMinHeight(int i) {
        this.mMinHeight = i;
        requestLayout();
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMaxHeightNestedScrollView(Context context) {
        this(context, null);
    }
}
