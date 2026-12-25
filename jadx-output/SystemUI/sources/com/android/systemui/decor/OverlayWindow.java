package com.android.systemui.decor;

import android.annotation.NonNull;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.RegionInterceptingFrameLayout;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OverlayWindow {
    private final Context context;
    private final ViewGroup rootView;
    private final Map<Integer, Pair<View, DecorProvider>> viewProviderMap = new LinkedHashMap();

    public OverlayWindow(Context context) {
        this.context = context;
        this.rootView = new RegionInterceptingFrameLayout(context);
    }

    public final void addDecorProvider(DecorProvider decorProvider, int i, int i2) {
        this.viewProviderMap.put(Integer.valueOf(decorProvider.getViewId()), new Pair<>(decorProvider.inflateView(this.context, this.rootView, i, i2), decorProvider));
    }

    public final void dump(@NonNull PrintWriter printWriter, String str) {
        printWriter.println("  " + str + "=");
        printWriter.println("    rootView=" + this.rootView);
        int childCount = this.rootView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.rootView.getChildAt(i);
            Pair<View, DecorProvider> pair = this.viewProviderMap.get(Integer.valueOf(childAt.getId()));
            printWriter.println("    child[" + i + "]=" + childAt + " " + (pair != null ? pair.getSecond() : null));
        }
    }

    public final ViewGroup getRootView() {
        return this.rootView;
    }

    public final View getView(int i) {
        Pair<View, DecorProvider> pair = this.viewProviderMap.get(Integer.valueOf(i));
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    public final List<Integer> getViewIds() {
        return CollectionsKt___CollectionsKt.toList(this.viewProviderMap.keySet());
    }

    public final boolean hasSameProviders(List<? extends DecorProvider> list) {
        if (list.size() != this.viewProviderMap.size()) {
            return false;
        }
        List<? extends DecorProvider> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (getView(((DecorProvider) it.next()).getViewId()) == null) {
                return false;
            }
        }
        return true;
    }

    public final void onReloadResAndMeasure(Integer[] numArr, int i, int i2, int i3, String str) {
        if (numArr == null) {
            Iterator<T> it = this.viewProviderMap.values().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ((DecorProvider) pair.getSecond()).onReloadResAndMeasure((View) pair.getFirst(), i, i2, i3, str);
            }
            return;
        }
        for (Integer num : numArr) {
            Pair<View, DecorProvider> pair2 = this.viewProviderMap.get(Integer.valueOf(num.intValue()));
            if (pair2 != null) {
                pair2.getSecond().onReloadResAndMeasure(pair2.getFirst(), i, i2, i3, str);
            }
        }
    }

    public final void removeRedundantViews(int[] iArr) {
        Iterator<T> it = getViewIds().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iArr == null || !ArraysKt___ArraysKt.contains(iArr, iIntValue)) {
                removeView(iIntValue);
            }
        }
    }

    public final void removeView(int i) {
        View view = getView(i);
        if (view != null) {
            this.rootView.removeView(view);
            this.viewProviderMap.remove(Integer.valueOf(i));
        }
    }
}
