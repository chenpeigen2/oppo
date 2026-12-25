package com.android.mechanics.spec.builder;

import com.android.mechanics.spec.SegmentSemanticValues;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.builder.SemanticValueHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentSemanticValuesBuilder {
    private final SemanticKey key;
    private final List<SemanticValueHolder> values = new ArrayList();
    private final SemanticValueHolder.Unspecified unspecified = new SemanticValueHolder.Unspecified();

    public SegmentSemanticValuesBuilder(SemanticKey semanticKey) {
        this.key = semanticKey;
    }

    public final SegmentSemanticValues build(int i) {
        List<SemanticValueHolder> list;
        SemanticValueHolder.Specified specified;
        List listListOf;
        int size = i - this.values.size();
        int i2 = 0;
        while (true) {
            list = this.values;
            if (i2 >= size) {
                break;
            }
            list.add(this.unspecified);
            i2++;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                specified = null;
                break;
            }
            SemanticValueHolder semanticValueHolder = (SemanticValueHolder) it.next();
            specified = semanticValueHolder instanceof SemanticValueHolder.Specified ? (SemanticValueHolder.Specified) semanticValueHolder : null;
            if (specified != null) {
                break;
            }
        }
        if (specified == null) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("No element of the collection was transformed to a non-null value.");
            return null;
        }
        Object value = specified.getValue();
        SemanticKey semanticKey = this.key;
        List<SemanticValueHolder> listDrop = CollectionsKt___CollectionsKt.drop(this.values, 1);
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listDrop, 9);
        if (iCollectionSizeOrDefault == 0) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(value);
        } else {
            ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault + 1);
            arrayList.add(value);
            for (SemanticValueHolder semanticValueHolder2 : listDrop) {
                if (semanticValueHolder2 instanceof SemanticValueHolder.Specified) {
                    value = ((SemanticValueHolder.Specified) semanticValueHolder2).getValue();
                }
                arrayList.add(value);
            }
            listListOf = arrayList;
        }
        return new SegmentSemanticValues(semanticKey, listListOf);
    }

    public final SemanticKey getKey() {
        return this.key;
    }

    public final void set(int i, Object obj) {
        int size = this.values.size();
        List<SemanticValueHolder> list = this.values;
        if (i < size) {
            list.set(i, new SemanticValueHolder.Specified(obj));
            return;
        }
        int size2 = i - list.size();
        int i2 = 0;
        while (true) {
            List<SemanticValueHolder> list2 = this.values;
            if (i2 >= size2) {
                list2.add(new SemanticValueHolder.Specified(obj));
                return;
            } else {
                list2.add(this.unspecified);
                i2++;
            }
        }
    }

    public final void updateBefore(int i, Object obj) {
        if (i >= this.values.size()) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        SemanticValueHolder.Specified specified = new SemanticValueHolder.Specified(obj);
        while (-1 < i && !(this.values.get(i) instanceof SemanticValueHolder.Specified)) {
            this.values.set(i, specified);
            i--;
        }
    }
}
