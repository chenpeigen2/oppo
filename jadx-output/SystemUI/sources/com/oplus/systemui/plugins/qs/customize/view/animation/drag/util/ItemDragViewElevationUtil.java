package com.oplus.systemui.plugins.qs.customize.view.animation.drag.util;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ItemDragViewElevationUtil {
    public static final ItemDragViewElevationUtil INSTANCE = new ItemDragViewElevationUtil();
    private static final String TAG = "ItemDragViewElevationUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public static final void adjustRecyclerViewElevation(Set<? extends RecyclerView> set, RecyclerView recyclerView) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        if (set.isEmpty()) {
            return;
        }
        View view = null;
        if (set.isEmpty()) {
            viewGroup = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (View view2 : set) {
                ArrayList arrayList2 = new ArrayList();
                while (view2 != null) {
                    arrayList2.add(view2);
                    Object parent = view2.getParent();
                    view2 = parent instanceof View ? (View) parent : null;
                }
                arrayList.add(CollectionsKt___CollectionsKt.reversed(arrayList2));
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return;
            }
            int size = ((List) it.next()).size();
            while (it.hasNext()) {
                int size2 = ((List) it.next()).size();
                if (size > size2) {
                    size = size2;
                }
            }
            viewGroup = null;
            for (int i = 0; i < size; i++) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size3 = arrayList.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    arrayList3.add((View) ((List) obj).get(i));
                }
                if (CollectionsKt___CollectionsKt.distinct(arrayList3).size() != 1) {
                    break;
                }
                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList3);
                viewGroup = objFirst instanceof ViewGroup ? (ViewGroup) objFirst : null;
            }
        }
        if (viewGroup == null) {
            return;
        }
        while (true) {
            if (recyclerView == 0 || recyclerView.equals(viewGroup)) {
                break;
            }
            if (Intrinsics.areEqual(recyclerView.getParent(), viewGroup)) {
                view = recyclerView;
                break;
            } else {
                Object parent2 = recyclerView.getParent();
                recyclerView = parent2 instanceof View ? (View) parent2 : 0;
            }
        }
        if (view != null && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            Float fValueOf = Float.valueOf(view.getElevation());
            float elevation = view.getElevation();
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (!Intrinsics.areEqual(childAt, view)) {
                    float elevation2 = childAt.getElevation();
                    if (elevation2 > elevation) {
                        elevation = elevation2;
                    }
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "ItemDragViewElevationUtil-->".concat("ensureMaxElevation: maxElevation + 1 =: " + (elevation + 1.0f) + ", targetView: " + getIdName(view)));
            }
            view.setElevation(elevation + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
        }
    }

    public static final String getIdName(View view) throws Resources.NotFoundException {
        if (view.getId() == -1) {
            return "NO_ID";
        }
        try {
            String resourceEntryName = view.getResources().getResourceEntryName(view.getId());
            resourceEntryName.getClass();
            return resourceEntryName;
        } catch (Resources.NotFoundException unused) {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(view.getId(), "UNKNOWN_ID(", ")");
        }
    }

    public static final void resetElevation(RecyclerView.ViewHolder viewHolder) {
        View view;
        if (viewHolder == null || (view = viewHolder.itemView) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        if (recyclerView == null) {
            return;
        }
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "ItemDragViewElevationUtil-->[resetElevation] View tag is null");
                return;
            }
            return;
        }
        Float f = tag instanceof Float ? (Float) tag : null;
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.setElevation(fFloatValue);
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        Object tag2 = recyclerView.getTag(R.id.item_touch_helper_elevation_count);
        Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(getIdName(recyclerView), "ItemDragViewElevationUtil-->", "SystemUi--QuickSettings", KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(fFloatValue, iIntValue, "[resetElevation] viewEle:", ", recyclerCount:", ", parentView: "));
        }
        int i = iIntValue > 0 ? iIntValue - 1 : 0;
        recyclerView.setTag(R.id.item_touch_helper_elevation_count, Integer.valueOf(i));
        if (i == 0) {
            while (view.getParent() instanceof View) {
                view = (View) view.getParent();
                Object tag3 = view.getTag(R.id.item_touch_helper_previous_elevation);
                if (tag3 instanceof Float) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ItemDragViewElevationUtil-->".concat("[resetElevation] parentTag: " + tag3 + ", parentView: " + getIdName(view)));
                    }
                    view.setElevation(((Number) tag3).floatValue());
                    view.setTag(R.id.item_touch_helper_previous_elevation, null);
                    return;
                }
            }
        }
    }

    public static final void setElevation(Set<? extends RecyclerView> set, RecyclerView.ViewHolder viewHolder) {
        View view;
        if (viewHolder == null || (view = viewHolder.itemView) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        if (recyclerView == null) {
            return;
        }
        if (view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            Object tag = recyclerView.getTag(R.id.item_touch_helper_elevation_count);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            recyclerView.setTag(R.id.item_touch_helper_elevation_count, Integer.valueOf(iIntValue));
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            Float fValueOf = Float.valueOf(view.getElevation());
            float f = iIntValue;
            int childCount = recyclerView.getChildCount();
            float f2 = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    float elevation = childAt.getElevation();
                    if (elevation > f2) {
                        f2 = elevation;
                    }
                }
            }
            float f3 = f + f2;
            view.setElevation(f3);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "ItemDragViewElevationUtil-->".concat("setElevation: recyclerCount: " + iIntValue + ", originalElevation: " + fValueOf + ", newElevation: " + f3 + ", view: " + getIdName(view)));
            }
        }
        adjustRecyclerViewElevation(set, recyclerView);
    }
}
