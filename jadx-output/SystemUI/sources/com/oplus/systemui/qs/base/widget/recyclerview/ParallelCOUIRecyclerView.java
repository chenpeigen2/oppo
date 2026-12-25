package com.oplus.systemui.qs.base.widget.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ParallelCOUIRecyclerView extends COUIRecyclerView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ParallelCOUIRecyclerView";
    private final Lazy drawMethod$delegate;
    private StaggeredPagerLayoutManager staggeredLayoutManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void handleClipSplitParentBounds(RecyclerView recyclerView, boolean z) {
            recyclerView.setTag(R.id.tag_should_clip_split_parent_bounds, Boolean.valueOf(z));
        }

        public final void handleIgnoreParentBounds(RecyclerView recyclerView, boolean z) {
            recyclerView.setTag(R.id.tag_should_handle_ignore_parent_bounds, Boolean.valueOf(z));
        }

        public final void handleIgnoreParentBoundsForScroll(RecyclerView recyclerView, boolean z) {
            recyclerView.setTag(R.id.tag_should_handle_ignore_parent_bounds_scroll, Boolean.valueOf(z));
        }

        public final void ignoreParentBounds(View view, boolean z) {
            view.setTag(R.id.tag_view_ignore_parent_bounds, Boolean.valueOf(z));
        }

        public final boolean shouldClipSplitParentBounds$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib(RecyclerView recyclerView) {
            Object tag = recyclerView.getTag(R.id.tag_should_clip_split_parent_bounds);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final boolean shouldHandleIgnoreParentBounds$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib(RecyclerView recyclerView) {
            Object tag = recyclerView.getTag(R.id.tag_should_handle_ignore_parent_bounds);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final boolean shouldIgnoreParentBounds$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib(View view) {
            Object tag = view.getTag(R.id.tag_view_ignore_parent_bounds);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final boolean shouldIgnoreParentBoundsForScroll(RecyclerView recyclerView) {
            Object tag = recyclerView.getTag(R.id.tag_should_handle_ignore_parent_bounds_scroll);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
    }

    public ParallelCOUIRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.drawMethod$delegate = LazyKt__LazyJVMKt.lazy(new ParallelCOUIRecyclerView$$ExternalSyntheticLambda0());
    }

    private final Method getDrawMethod() {
        return (Method) this.drawMethod$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dispatchDraw(android.graphics.Canvas r11) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            androidx.recyclerview.widget.RecyclerView$OnFlingListener r0 = r4.getOnFlingListener()
            boolean r1 = r0 instanceof com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnap
            if (r1 == 0) goto Lb
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnap r0 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnap) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r1 = r5.getActionMasked()
            if (r1 != 0) goto L1f
            if (r0 == 0) goto L1f
            r1 = r0
            com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper r1 = (com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper) r1
            boolean r1 = r1.isSlowScrolling()
            r2 = 1
            if (r1 != r2) goto L1f
            goto L20
        L1f:
            r2 = 0
        L20:
            if (r2 == 0) goto L2c
            if (r0 == 0) goto L29
            com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper r0 = (com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper) r0
            r0.cancelFlingAnimation()
        L29:
            r4.stopScroll()
        L2c:
            boolean r0 = super.onInterceptTouchEvent(r5)
            if (r2 == 0) goto L6b
            java.lang.Class<androidx.recyclerview.widget.COUIRecyclerView> r1 = androidx.recyclerview.widget.COUIRecyclerView.class
            java.lang.String r2 = "mIsTouchDownWhileSlowScrolling"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            com.oplusos.systemui.common.util.ReflectionUtils.setValue(r1, r4, r2, r3)
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r4 == 0) goto L6b
            java.lang.String r4 = "QuickSettings"
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
            if (r4 == 0) goto L6b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "[onInterceptTouchEvent] slow scrolling tap intercept="
            r4.<init>(r1)
            r4.append(r0)
            java.lang.String r1 = ", "
            r4.append(r1)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "ParallelCOUIRecyclerView-->"
            java.lang.String r4 = r5.concat(r4)
            java.lang.String r5 = "SystemUi--QuickSettings"
            android.util.Log.d(r5, r4)
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.staggeredLayoutManager = layoutManager instanceof StaggeredPagerLayoutManager ? (StaggeredPagerLayoutManager) layoutManager : null;
        super.setLayoutManager(layoutManager);
    }

    public ParallelCOUIRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ ParallelCOUIRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public ParallelCOUIRecyclerView(Context context) {
        this(context, null, 0, 6, null);
    }
}
