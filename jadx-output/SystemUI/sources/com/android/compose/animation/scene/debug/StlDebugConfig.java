package com.android.compose.animation.scene.debug;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StlDebugConfig {
    public static final StlDebugConfig INSTANCE = new StlDebugConfig();
    private static final MutableState contentLabelPosition$delegate;
    private static final MutableState elementFilterList$delegate;
    private static String elementKeyFilter;
    private static final MutableState elementLabelPosition$delegate;
    private static String excludeStls;
    private static final MutableState excludeStlsList$delegate;
    private static final MutableState logElements$delegate;
    private static final MutableState logElementsVerbose$delegate;
    private static final MutableState showContentBorders$delegate;
    private static final MutableState showContentLabels$delegate;
    private static final MutableState showElementBorders$delegate;
    private static final MutableState showElementLabels$delegate;
    private static final MutableState showStlBorders$delegate;
    private static final MutableState showStlLabels$delegate;
    private static final MutableState stlLabelPosition$delegate;

    static {
        Boolean bool = Boolean.FALSE;
        showElementBorders$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        showElementLabels$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        elementLabelPosition$delegate = SnapshotStateKt.mutableStateOf(DebugLabelPosition.CenterTop, SnapshotStateKt.structuralEqualityPolicy());
        logElements$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        logElementsVerbose$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        elementKeyFilter = "";
        elementFilterList$delegate = SnapshotStateKt.mutableStateOf(CollectionsKt__CollectionsKt.emptyList(), SnapshotStateKt.structuralEqualityPolicy());
        showContentBorders$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        showContentLabels$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        contentLabelPosition$delegate = SnapshotStateKt.mutableStateOf(DebugLabelPosition.BottomRight, SnapshotStateKt.structuralEqualityPolicy());
        showStlBorders$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        showStlLabels$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        stlLabelPosition$delegate = SnapshotStateKt.mutableStateOf(DebugLabelPosition.CenterLow, SnapshotStateKt.structuralEqualityPolicy());
        excludeStls = "";
        excludeStlsList$delegate = SnapshotStateKt.mutableStateOf(CollectionsKt__CollectionsKt.emptyList(), SnapshotStateKt.structuralEqualityPolicy());
    }

    private final boolean getLogElements() {
        return ((Boolean) logElements$delegate.getValue()).booleanValue();
    }

    private final boolean getLogElementsVerbose() {
        return ((Boolean) logElementsVerbose$delegate.getValue()).booleanValue();
    }

    private final boolean getShowContentBorders() {
        return ((Boolean) showContentBorders$delegate.getValue()).booleanValue();
    }

    private final boolean getShowContentLabels() {
        return ((Boolean) showContentLabels$delegate.getValue()).booleanValue();
    }

    private final boolean getShowElementBorders() {
        return ((Boolean) showElementBorders$delegate.getValue()).booleanValue();
    }

    private final boolean getShowElementLabels() {
        return ((Boolean) showElementLabels$delegate.getValue()).booleanValue();
    }

    private final boolean getShowStlBorders() {
        return ((Boolean) showStlBorders$delegate.getValue()).booleanValue();
    }

    private final boolean getShowStlLabels() {
        return ((Boolean) showStlLabels$delegate.getValue()).booleanValue();
    }

    private final void setElementFilterList(List<String> list) {
        elementFilterList$delegate.setValue(list);
    }

    private final void setElementKeyFilter(String str) {
        elementKeyFilter = str;
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        setElementFilterList(arrayList2);
    }

    private final void setExcludeStls(String str) {
        excludeStls = str;
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        setExcludeStlsList(arrayList2);
    }

    private final void setExcludeStlsList(List<String> list) {
        excludeStlsList$delegate.setValue(list);
    }

    private final void setLogElements(boolean z) {
        logElements$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setLogElementsVerbose(boolean z) {
        logElementsVerbose$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowContentBorders(boolean z) {
        showContentBorders$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowContentLabels(boolean z) {
        showContentLabels$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowElementBorders(boolean z) {
        showElementBorders$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowElementLabels(boolean z) {
        showElementLabels$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowStlBorders(boolean z) {
        showStlBorders$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setShowStlLabels(boolean z) {
        showStlLabels$delegate.setValue(Boolean.valueOf(z));
    }

    public final DebugLabelPosition getContentLabelPosition() {
        return (DebugLabelPosition) contentLabelPosition$delegate.getValue();
    }

    public final List<String> getElementFilterList() {
        return (List) elementFilterList$delegate.getValue();
    }

    public final DebugLabelPosition getElementLabelPosition() {
        return (DebugLabelPosition) elementLabelPosition$delegate.getValue();
    }

    public final List<String> getExcludeStlsList() {
        return (List) excludeStlsList$delegate.getValue();
    }

    public final DebugLabelPosition getStlLabelPosition() {
        return (DebugLabelPosition) stlLabelPosition$delegate.getValue();
    }

    public final void initDebug(Context context) {
    }

    public final void setContentLabelPosition(DebugLabelPosition debugLabelPosition) {
        contentLabelPosition$delegate.setValue(debugLabelPosition);
    }

    public final void setElementLabelPosition(DebugLabelPosition debugLabelPosition) {
        elementLabelPosition$delegate.setValue(debugLabelPosition);
    }

    public final void setStlLabelPosition(DebugLabelPosition debugLabelPosition) {
        stlLabelPosition$delegate.setValue(debugLabelPosition);
    }
}
