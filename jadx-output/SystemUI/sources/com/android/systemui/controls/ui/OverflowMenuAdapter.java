package com.android.systemui.controls.ui;

import android.content.Context;
import android.widget.ArrayAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OverflowMenuAdapter extends ArrayAdapter {
    private final List<Long> ids;
    private final Function2 isEnabledInternal;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MenuItem {
        public final long id;
        private final CharSequence text;

        public MenuItem(CharSequence charSequence, long j) {
            this.text = charSequence;
            this.id = j;
        }

        public final CharSequence component1() {
            return this.text;
        }

        public final MenuItem copy(CharSequence charSequence, long j) {
            return new MenuItem(charSequence, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) obj;
            return Intrinsics.areEqual(this.text, menuItem.text) && this.id == menuItem.id;
        }

        public final long getId() {
            return this.id;
        }

        public final CharSequence getText() {
            return this.text;
        }

        public final int hashCode() {
            return Long.hashCode(this.id) + (this.text.hashCode() * 31);
        }

        public String toString() {
            return "MenuItem(text=" + ((Object) this.text) + ", id=" + this.id + ")";
        }
    }

    public OverflowMenuAdapter(Context context, int i, List<MenuItem> list, Function2 function2) {
        List<MenuItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItem) it.next()).getText());
        }
        super(context, i, arrayList);
        this.isEnabledInternal = function2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((MenuItem) it2.next()).getId()));
        }
        this.ids = arrayList2;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i) {
        return this.ids.get(i).longValue();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((Boolean) this.isEnabledInternal.invoke(this, Integer.valueOf(i))).booleanValue();
    }
}
