package com.coui.animatekit.progressive;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewGroupProgressiveChildren {
    public static final ViewGroupProgressiveChildren INSTANCE = new ViewGroupProgressiveChildren();

    public static final List<ViewGroup> collectViewsFromContainersTo(Collection<View> collection, Iterable<? extends ViewGroup> iterable) {
        ArrayList arrayList = new ArrayList();
        for (ViewGroup viewGroup : iterable) {
            int size = collection.size();
            int i = 0;
            if (viewGroup instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) viewGroup;
                INSTANCE.getClass();
                int childCount = recyclerView.getChildCount();
                while (i < childCount) {
                    View childAt = recyclerView.getChildAt(i);
                    if (childAt != null && childAt.getHeight() > 60 && recyclerView.getChildAdapterPosition(childAt) != -1) {
                        collection.add(childAt);
                    }
                    i++;
                }
            } else {
                int childCount2 = viewGroup.getChildCount();
                while (i < childCount2) {
                    View childAt2 = viewGroup.getChildAt(i);
                    if (childAt2 != null && childAt2.getHeight() > 60) {
                        collection.add(childAt2);
                    }
                    i++;
                }
            }
            if (collection.size() == size) {
                arrayList.add(viewGroup);
            }
        }
        return arrayList;
    }
}
