package com.android.systemui.decor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DecorProvider {
    public abstract List<Integer> getAlignedBounds();

    public final int getNumOfAlignedBound() {
        return getAlignedBounds().size();
    }

    public abstract int getViewId();

    public abstract View inflateView(Context context, ViewGroup viewGroup, int i, int i2);

    public abstract void onReloadResAndMeasure(View view, int i, int i2, int i3, String str);

    public String toString() {
        return getClass().getSimpleName() + "{alignedBounds=" + getAlignedBounds() + "}";
    }
}
