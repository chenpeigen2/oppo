package com.android.systemui.bouncer.ui.viewmodel;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinInputViewModel {
    public static final Companion Companion = new Companion();
    private final List<EntryToken> input;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PinInputViewModel empty() {
            return new PinInputViewModel(CollectionsKt__CollectionsJVMKt.listOf(new EntryToken.ClearAll()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PinInputViewModel(List<? extends EntryToken> list) {
        this.input = list;
        if (!(CollectionsKt___CollectionsKt.firstOrNull((List) list) instanceof EntryToken.ClearAll)) {
            Path$$ExternalSyntheticBUOutline0.m("input does not begin with a ClearAll token");
            throw null;
        }
        List<Pair> listZipWithNext = CollectionsKt___CollectionsKt.zipWithNext(list);
        if ((listZipWithNext instanceof Collection) && listZipWithNext.isEmpty()) {
            return;
        }
        for (Pair pair : listZipWithNext) {
            if (((EntryToken) pair.getFirst()).compareTo((EntryToken) pair.getSecond()) >= 0) {
                Path$$ExternalSyntheticBUOutline0.m("EntryTokens are not sorted by their sequenceNumber");
                throw null;
            }
        }
    }

    public final PinInputViewModel append(int i) {
        List<EntryToken> list = this.input;
        int i2 = EntryToken.Companion.nextSequenceNumber;
        EntryToken.Companion.nextSequenceNumber = i2 + 1;
        return new PinInputViewModel(list, new EntryToken.Digit(i, i2));
    }

    public final PinInputViewModel clearAll() {
        return isEmpty() ? this : new PinInputViewModel(this.input, new EntryToken.ClearAll());
    }

    public final List<EntryToken> component1() {
        return this.input;
    }

    public final PinInputViewModel copy(List<? extends EntryToken> list) {
        return new PinInputViewModel(list);
    }

    public final PinInputViewModel deleteLast() {
        if (isEmpty()) {
            return this;
        }
        return new PinInputViewModel(CollectionsKt___CollectionsKt.take(this.input, r2.size() - 1));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PinInputViewModel) && Intrinsics.areEqual(this.input, ((PinInputViewModel) obj).input);
    }

    public final List<EntryToken.Digit> getDigits(EntryToken.ClearAll clearAll) {
        int iIndexOf = this.input.indexOf(clearAll) + 1;
        if (iIndexOf == 0 || iIndexOf == this.input.size()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<EntryToken> list = this.input;
        List<EntryToken> listSubList = list.subList(iIndexOf, list.size());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            if (!(((EntryToken) obj) instanceof EntryToken.Digit)) {
                break;
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add((EntryToken.Digit) ((EntryToken) obj2));
        }
        return arrayList2;
    }

    public final List<EntryToken> getInput() {
        return this.input;
    }

    public final List<Integer> getPin() {
        List<EntryToken.Digit> digits = getDigits(mostRecentClearAll());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(digits, 10));
        Iterator<T> it = digits.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((EntryToken.Digit) it.next()).getInput()));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.input.hashCode();
    }

    public final boolean isEmpty() {
        return CollectionsKt___CollectionsKt.last((List) this.input) instanceof EntryToken.ClearAll;
    }

    public final EntryToken.ClearAll mostRecentClearAll() {
        List<EntryToken> list = this.input;
        ListIterator<EntryToken> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            EntryToken entryTokenPrevious = listIterator.previous();
            if (entryTokenPrevious instanceof EntryToken.ClearAll) {
                return (EntryToken.ClearAll) entryTokenPrevious;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("List contains no element matching the predicate.");
        return null;
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("PinInputViewModel(input=", this.input, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PinInputViewModel(List list, EntryToken entryToken) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (!list.isEmpty() && (CollectionsKt___CollectionsKt.first(list) instanceof EntryToken.ClearAll)) {
            int size = list.size() - 1;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (-1 < size) {
                    if ((list.get(size) instanceof EntryToken.ClearAll) && (i2 = i2 + 1) == 2) {
                        i = size;
                        break;
                    }
                    size--;
                } else {
                    break;
                }
            }
            listCreateListBuilder.addAll(list.subList(i, list.size()));
            listCreateListBuilder.add(entryToken);
            this(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        throw null;
    }
}
