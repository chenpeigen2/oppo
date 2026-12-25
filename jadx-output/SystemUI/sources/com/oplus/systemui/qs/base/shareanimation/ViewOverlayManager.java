package com.oplus.systemui.qs.base.shareanimation;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ViewOverlayManager {
    public static final ViewOverlayManager INSTANCE = new ViewOverlayManager();
    private static final String TAG = "ViewOverlayManager";

    public final int[] captureBoundsInHost(View view, ViewGroup viewGroup) {
        Object parent = view.getParent();
        int left = 0;
        int top = 0;
        while ((parent instanceof View) && !Intrinsics.areEqual(parent, viewGroup)) {
            View view2 = (View) parent;
            int scrollX = left - view2.getScrollX();
            int scrollY = top - view2.getScrollY();
            left = scrollX + view2.getLeft();
            top = scrollY + view2.getTop();
            parent = view2.getParent();
        }
        Object tag = view.getTag(R.id.oplus_qs_shared_element_bounds_to_host);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr == null) {
            iArr = new int[2];
            if (Intrinsics.areEqual(parent, viewGroup)) {
                iArr[0] = left;
                iArr[1] = top;
                view.setTag(R.id.oplus_qs_shared_element_bounds_to_host, iArr);
            }
        }
        return iArr;
    }

    public final boolean moveChildToOverlay(View view, ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!viewGroup2.isAttachedToWindow()) {
            LogUtil.e$default(LogUtil.TAG_QS, TAG, "[moveChildToOverlay] toHost " + viewGroup2 + " is not attached, cannot move!", null, 8);
            return false;
        }
        if (Intrinsics.areEqual(viewGroup, viewGroup2)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "ViewOverlayManager-->".concat("[moveChildToOverlay] fromHost==toHost, " + viewGroup));
            }
            return false;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!view.isAttachedToWindow()) {
            int[] iArrCaptureBoundsInHost = captureBoundsInHost(view, viewGroup);
            view.offsetLeftAndRight(iArrCaptureBoundsInHost[0]);
            view.offsetTopAndBottom(iArrCaptureBoundsInHost[1]);
        }
        viewGroup2.getOverlay().add(view);
        if (viewGroup3 != null) {
            Object tag = view.getTag(R.id.oplus_qs_shared_element_real_parent);
            WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
            if (weakReference == null || ((ViewGroup) weakReference.get()) == null) {
                view.setTag(R.id.oplus_qs_shared_element_real_parent, new WeakReference(viewGroup3));
            }
        }
        return true;
    }
}
