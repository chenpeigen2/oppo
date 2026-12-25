package com.android.systemui.qs.deprecated;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.deprecated.PagedTileLayout;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.tuner.TunerService;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSPanel extends LinearLayout implements TunerService.Tunable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mCanCollapse;
    public final ArrayMap mChildrenLayoutTop;
    public Runnable mCollapseExpandAction;
    public final Context mContext;
    public boolean mExpanded;
    public PageIndicator mFooterPageIndicator;
    public boolean mHadConfigurationChangeWhileDetached;
    public boolean mListening;
    public final int mMovableContentStartIndex;
    public final List mOnConfigurationChangedListeners;
    public QSLogger mQsLogger;
    public float mSquishinessFraction;
    public QSTileLayout mTileLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.QSPanel$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements QSTile.Callback {
        public /* synthetic */ QSPanel this$0;
        public /* synthetic */ QSPanelControllerBase.TileRecord val$tileRecord;

        @Override // com.android.systemui.plugins.qs.QSTile.Callback
        public final void onStateChanged(QSTile.State state) {
            QSPanel qSPanel = this.this$0;
            QSPanelControllerBase.TileRecord tileRecord = this.val$tileRecord;
            qSPanel.getClass();
            if (tileRecord.tile.isTileReady()) {
                tileRecord.tileView.onStateChanged(state);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnConfigurationChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface QSTileLayout {
        void addTile(QSPanelControllerBase.TileRecord tileRecord);

        int getHeight();

        int getMaxColumns();

        int getMinRows();

        int getNumVisibleTiles();

        int getTilesHeight();

        boolean needUpdateResources();

        void removeTile(QSPanelControllerBase.TileRecord tileRecord);

        default void restoreInstanceState(Bundle bundle) {
        }

        default void saveInstanceState(Bundle bundle) {
        }

        default void setExpansion(float f) {
        }

        void setListening(boolean z, UiEventLogger uiEventLogger);

        default void setLogger(QSLogger qSLogger) {
        }

        default boolean setMaxColumns(int i) {
            return false;
        }

        default boolean setMinRows(int i) {
            return false;
        }

        void setSquishinessFraction(float f);

        void updateColor();

        boolean updateResources();
    }

    public QSPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnConfigurationChangedListeners = new ArrayList();
        this.mSquishinessFraction = 1.0f;
        this.mChildrenLayoutTop = new ArrayMap();
        this.mCanCollapse = true;
        this.mContext = context;
        setClipToPadding(false);
        setOrientation(1);
        this.mMovableContentStartIndex = getChildCount();
    }

    public static void switchToParent(View view, ViewGroup viewGroup, int i, String str) {
        if (viewGroup == null) {
            Log.w(str, "Trying to move view to null parent", new IllegalStateException());
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 != viewGroup) {
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
            viewGroup.addView(view, i);
        } else {
            if (viewGroup.indexOfChild(view) == i) {
                return;
            }
            viewGroup.removeView(view);
            viewGroup.addView(view, i);
        }
    }

    public QSEvent closePanelEvent() {
        return QSEvent.QS_PANEL_COLLAPSED;
    }

    public String getDumpableTag() {
        return "QSPanel";
    }

    public int getGridHeight() {
        return getMeasuredHeight();
    }

    public QSTileLayout getOrCreateTileLayout() {
        if (this.mTileLayout == null) {
            QSTileLayout qSTileLayout = (QSTileLayout) LayoutInflater.from(this.mContext).inflate(R.layout.qs_paged_tile_layout, (ViewGroup) this, false);
            this.mTileLayout = qSTileLayout;
            qSTileLayout.setLogger(this.mQsLogger);
            this.mTileLayout.setSquishinessFraction(this.mSquishinessFraction);
        }
        return this.mTileLayout;
    }

    public int getSquishedHeight() {
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout == null) {
            return getHeight();
        }
        return getPaddingTop() + getPaddingBottom() + qSTileLayout.getTilesHeight();
    }

    @Nullable
    public QSTileLayout getTileLayout() {
        return this.mTileLayout;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!isAttachedToWindow()) {
            this.mHadConfigurationChangeWhileDetached = true;
        }
        List list = this.mOnConfigurationChangedListeners;
        QSPanel$$ExternalSyntheticLambda0 qSPanel$$ExternalSyntheticLambda0 = new QSPanel$$ExternalSyntheticLambda0();
        qSPanel$$ExternalSyntheticLambda0.f$0 = configuration;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(qSPanel$$ExternalSyntheticLambda0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHadConfigurationChangeWhileDetached = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mCanCollapse) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            this.mChildrenLayoutTop.put(childAt, Integer.valueOf(childAt.getTop()));
        }
        updateViewPositions();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        PageIndicator pageIndicator;
        QSTileLayout qSTileLayout = this.mTileLayout;
        if ((qSTileLayout instanceof PagedTileLayout) && (pageIndicator = this.mFooterPageIndicator) != null) {
            pageIndicator.setNumPages(((PagedTileLayout) qSTileLayout).getNumPages());
        }
        super.onMeasure(i, i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                paddingTop = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
            }
        }
        setMeasuredDimension(getMeasuredWidth(), paddingTop);
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public void onTuningChanged(String str, String str2) {
        "qs_show_brightness".equals(str);
    }

    public QSEvent openPanelEvent() {
        return QSEvent.QS_PANEL_EXPANDED;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        Runnable runnable;
        if ((i != 262144 && i != 524288) || (runnable = this.mCollapseExpandAction) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        runnable.run();
        return true;
    }

    public void setCanCollapse(boolean z) {
        this.mCanCollapse = z;
    }

    public void setCollapseExpandAction(Runnable runnable) {
        this.mCollapseExpandAction = runnable;
    }

    public void setExpanded(boolean z) {
        if (this.mExpanded == z) {
            return;
        }
        this.mExpanded = z;
        if (z) {
            return;
        }
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout instanceof PagedTileLayout) {
            PagedTileLayout pagedTileLayout = (PagedTileLayout) qSTileLayout;
            QSPanel$$ExternalSyntheticLambda1 qSPanel$$ExternalSyntheticLambda1 = new QSPanel$$ExternalSyntheticLambda1();
            qSPanel$$ExternalSyntheticLambda1.f$0 = pagedTileLayout;
            VarHandle.storeStoreFence();
            pagedTileLayout.post(qSPanel$$ExternalSyntheticLambda1);
            pagedTileLayout.mLastPageToRestore = 0;
        }
    }

    public void setFooterPageIndicator(PageIndicator pageIndicator) {
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout instanceof PagedTileLayout) {
            this.mFooterPageIndicator = pageIndicator;
            if (!(qSTileLayout instanceof PagedTileLayout) || pageIndicator == null) {
                return;
            }
            pageIndicator.setVisibility(8);
        }
    }

    public void setListening(boolean z) {
        this.mListening = z;
    }

    public void setPageListener(PagedTileLayout.PageListener pageListener) {
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout instanceof PagedTileLayout) {
            ((PagedTileLayout) qSTileLayout).setPageListener(pageListener);
        }
    }

    public void setSceneContainerEnabled(boolean z) {
        if (z) {
            updatePadding();
        }
    }

    public void setSquishinessFraction(float f) {
        if (Float.compare(f, this.mSquishinessFraction) == 0) {
            return;
        }
        this.mSquishinessFraction = f;
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout == null) {
            return;
        }
        qSTileLayout.setSquishinessFraction(f);
        if (getMeasuredWidth() == 0) {
            return;
        }
        updateViewPositions();
    }

    public void updatePadding() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateViewPositions() {
        /*
            r8 = this;
            com.android.systemui.qs.deprecated.QSPanel$QSTileLayout r0 = r8.mTileLayout
            if (r0 != 0) goto L5
            goto L46
        L5:
            int r0 = r0.getTilesHeight()
            com.android.systemui.qs.deprecated.QSPanel$QSTileLayout r1 = r8.mTileLayout
            int r1 = r1.getHeight()
            int r0 = r0 - r1
            r1 = 0
            r2 = r1
        L12:
            int r3 = r8.getChildCount()
            if (r1 >= r3) goto L46
            android.view.View r3 = r8.getChildAt(r1)
            if (r2 == 0) goto L3e
            android.util.ArrayMap r4 = r8.mChildrenLayoutTop
            java.lang.Object r4 = r4.get(r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L29
            goto L43
        L29:
            int r4 = r4.intValue()
            int r5 = r3.getLeft()
            int r4 = r4 + r0
            int r6 = r3.getRight()
            int r7 = r3.getHeight()
            int r7 = r7 + r4
            r3.setLeftTopRightBottom(r5, r4, r6, r7)
        L3e:
            com.android.systemui.qs.deprecated.QSPanel$QSTileLayout r4 = r8.mTileLayout
            if (r3 != r4) goto L43
            r2 = 1
        L43:
            int r1 = r1 + 1
            goto L12
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.deprecated.QSPanel.updateViewPositions():void");
    }
}
