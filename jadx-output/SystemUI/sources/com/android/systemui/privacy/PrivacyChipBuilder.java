package com.android.systemui.privacy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrivacyChipBuilder {
    private final List<Pair<PrivacyApplication, List<PrivacyType>>> appsAndTypes;
    private final PrivacyChipContentDescriptionGenerator contentDescriptionGenerator;
    private final Context context;
    private final List<PrivacyType> types;

    public PrivacyChipBuilder(Context context, List<PrivacyItem> list) {
        this.context = context;
        this.contentDescriptionGenerator = new PrivacyChipContentDescriptionGenerator(context);
        List<PrivacyItem> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PrivacyItem privacyItem : list2) {
            PrivacyApplication application = privacyItem.getApplication();
            Object arrayList = linkedHashMap.get(application);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(application, arrayList);
            }
            ((List) arrayList).add(privacyItem.getPrivacyType());
        }
        final int i = 0;
        final int i2 = 1;
        this.appsAndTypes = CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), ComparisonsKt__ComparisonsKt.compareBy(new Function1() { // from class: com.android.systemui.privacy.PrivacyChipBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i) {
                    case 0:
                        return Integer.valueOf(-((List) pair.getSecond()).size());
                    default:
                        return CollectionsKt___CollectionsKt.minOrNull((Iterable) pair.getSecond());
                }
            }
        }, new Function1() { // from class: com.android.systemui.privacy.PrivacyChipBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i2) {
                    case 0:
                        return Integer.valueOf(-((List) pair.getSecond()).size());
                    default:
                        return CollectionsKt___CollectionsKt.minOrNull((Iterable) pair.getSecond());
                }
            }
        }));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((PrivacyItem) it.next()).getPrivacyType());
        }
        this.types = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.distinct(arrayList2));
    }

    public final List<Drawable> generateIcons() {
        List<PrivacyType> list = this.types;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrivacyType) it.next()).getIcon(this.context));
        }
        return arrayList;
    }

    public final List<Pair<PrivacyApplication, List<PrivacyType>>> getAppsAndTypes() {
        return this.appsAndTypes;
    }

    public final List<PrivacyType> getTypes() {
        return this.types;
    }

    public final String joinTypes() {
        return this.contentDescriptionGenerator.joinTypesForContentDescription(this.types);
    }
}
