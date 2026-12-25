package com.android.systemui.privacy;

import android.content.Context;
import com.android.systemui.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrivacyChipContentDescriptionGenerator {
    private final Context context;
    private final String lastSeparator;
    private final String separator;

    public PrivacyChipContentDescriptionGenerator(Context context) {
        this.context = context;
        this.separator = context.getString(R.string.ongoing_privacy_dialog_separator);
        this.lastSeparator = context.getString(R.string.ongoing_privacy_dialog_last_separator);
    }

    public final String joinTypesForContentDescription(Collection<? extends PrivacyType> collection) {
        List listSorted = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.distinct(collection));
        int size = listSorted.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            return ((PrivacyType) listSorted.get(0)).getName(this.context);
        }
        List list = listSorted;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrivacyType) it.next()).getName(this.context));
        }
        StringBuilder sb = (StringBuilder) CollectionsKt___CollectionsKt.joinTo$default(arrayList.subList(0, arrayList.size() - 1), new StringBuilder(), this.separator, null, 124);
        sb.append(this.lastSeparator);
        sb.append(CollectionsKt___CollectionsKt.last((List) arrayList));
        return sb.toString();
    }
}
