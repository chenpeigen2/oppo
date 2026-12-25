package com.android.systemui.keyguard.shared.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardBlueprint {
    default void applyConstraints(ConstraintSet constraintSet) {
        Iterator<T> it = getSections().iterator();
        while (it.hasNext()) {
            ((KeyguardSection) it.next()).applyConstraints(constraintSet);
        }
    }

    String getId();

    List<KeyguardSection> getSections();

    default void rebuildViews(ConstraintLayout constraintLayout, List<? extends KeyguardSection> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        List<? extends KeyguardSection> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ((KeyguardSection) it.next()).onRebuildBegin();
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            ((KeyguardSection) it2.next()).removeViews(constraintLayout);
        }
        for (KeyguardSection keyguardSection : list2) {
            keyguardSection.addViews(constraintLayout);
            if (z) {
                keyguardSection.bindData(constraintLayout);
            }
        }
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            ((KeyguardSection) it3.next()).onRebuildEnd();
        }
    }

    default void replaceViews(ConstraintLayout constraintLayout, KeyguardBlueprint keyguardBlueprint, List<? extends KeyguardSection> list, boolean z) {
        List<KeyguardSection> listEmptyList;
        List<? extends KeyguardSection> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ((KeyguardSection) it.next()).onRebuildBegin();
        }
        if (keyguardBlueprint == null || (listEmptyList = keyguardBlueprint.getSections()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<KeyguardSection> list3 = listEmptyList;
        Set setSubtract = CollectionsKt___CollectionsKt.subtract(CollectionsKt___CollectionsKt.intersect(getSections(), list3), list2);
        Iterator it2 = CollectionsKt___CollectionsKt.subtract(list3, setSubtract).iterator();
        while (it2.hasNext()) {
            ((KeyguardSection) it2.next()).removeViews(constraintLayout);
        }
        for (KeyguardSection keyguardSection : CollectionsKt___CollectionsKt.subtract(getSections(), setSubtract)) {
            keyguardSection.addViews(constraintLayout);
            if (z) {
                keyguardSection.bindData(constraintLayout);
            }
        }
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            ((KeyguardSection) it3.next()).onRebuildEnd();
        }
    }
}
