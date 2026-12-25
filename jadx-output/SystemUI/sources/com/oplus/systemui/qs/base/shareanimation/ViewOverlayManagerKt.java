package com.oplus.systemui.qs.base.shareanimation;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ViewOverlayManagerKt {
    public static final Rect applyBoundsDiff(View view, Rect rect) {
        Object tag = view.getTag(R.id.oplus_qs_shared_element_bounds_to_host);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr == null) {
            return rect;
        }
        int i = rect.left;
        int i2 = iArr[0];
        rect.left = i + i2;
        rect.right += i2;
        int i3 = rect.top;
        int i4 = iArr[1];
        rect.top = i3 + i4;
        rect.bottom += i4;
        return rect;
    }

    public static final ViewGroup getSrcParent(View view) {
        Object tag = view.getTag(R.id.oplus_qs_shared_element_real_parent);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (ViewGroup) weakReference.get();
        }
        return null;
    }

    public static final Rect minusBoundsDiff(View view, Rect rect) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "minusBoundsDiff-->".concat("[minusBoundsDiff] " + view));
        }
        Object tag = view.getTag(R.id.oplus_qs_shared_element_bounds_to_host);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr == null) {
            return rect;
        }
        int i = rect.left;
        int i2 = iArr[0];
        rect.left = i - i2;
        rect.right -= i2;
        int i3 = rect.top;
        int i4 = iArr[1];
        rect.top = i3 - i4;
        rect.bottom -= i4;
        return rect;
    }
}
