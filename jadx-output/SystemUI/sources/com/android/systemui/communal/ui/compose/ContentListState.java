package com.android.systemui.communal.ui.compose;

import android.content.ComponentName;
import android.os.UserHandle;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.viewmodel.ResizeHandle;
import com.android.systemui.communal.ui.viewmodel.ResizeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContentListState {
    private SnapshotStateList list;
    private final Function3 onAddWidget;
    private final Function4 onDeleteWidget;
    private final Function1 onReorderWidgets;
    private final Function5 onResizeWidget;

    public ContentListState(List<? extends CommunalContentModel> list, Function3 function3, Function4 function4, Function1 function1, Function5 function5) {
        this.onAddWidget = function3;
        this.onDeleteWidget = function4;
        this.onReorderWidgets = function1;
        this.onResizeWidget = function5;
        this.list = SnapshotStateKt.toMutableStateList(list);
    }

    public final SnapshotStateList getList() {
        return this.list;
    }

    public final boolean isItemEditable(Object obj) {
        Object next;
        Iterator<E> it = this.list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((CommunalContentModel) next).getKey(), obj)) {
                break;
            }
        }
        CommunalContentModel communalContentModel = (CommunalContentModel) next;
        if (communalContentModel != null) {
            return communalContentModel instanceof CommunalContentModel.WidgetContent;
        }
        return false;
    }

    public final void onMove(int i, int i2) {
        SnapshotStateList snapshotStateList = this.list;
        snapshotStateList.add(i2, snapshotStateList.remove(i));
    }

    public final void onRemove(int i) {
        CommunalContentModel communalContentModel = (CommunalContentModel) this.list.get(i);
        communalContentModel.getClass();
        if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
            CommunalContentModel.WidgetContent widgetContent = (CommunalContentModel.WidgetContent) this.list.get(i);
            this.list.remove(i);
            this.onDeleteWidget.invoke(Integer.valueOf(widgetContent.getAppWidgetId()), widgetContent.getKey(), widgetContent.getComponentName(), Integer.valueOf(widgetContent.getRank()));
        }
    }

    public final void onSaveList(ComponentName componentName, UserHandle userHandle, Integer num) {
        if (componentName != null && userHandle != null && num != null) {
            this.onAddWidget.invoke(componentName, userHandle, num);
            return;
        }
        SnapshotStateList snapshotStateList = this.list;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : snapshotStateList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            CommunalContentModel communalContentModel = (CommunalContentModel) obj;
            Pair pair = communalContentModel instanceof CommunalContentModel.WidgetContent ? TuplesKt.to(Integer.valueOf(((CommunalContentModel.WidgetContent) communalContentModel).getAppWidgetId()), Integer.valueOf(i)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
            i = i2;
        }
        this.onReorderWidgets.invoke(MapsKt__MapsKt.toMap(arrayList));
    }

    public final void resize(int i, ResizeInfo resizeInfo) {
        Map mapEmptyMap;
        CommunalContentModel communalContentModel = (CommunalContentModel) this.list.get(i);
        int span = communalContentModel.getSize().getSpan();
        int spans = resizeInfo.getSpans() + span;
        if (span == spans || !(communalContentModel instanceof CommunalContentModel.WidgetContent.Widget)) {
            return;
        }
        CommunalContentModel.WidgetContent.Widget widget = (CommunalContentModel.WidgetContent.Widget) communalContentModel;
        this.list.set(i, widget.copy(widget.appWidgetId, widget.rank, widget.providerInfo, widget.inQuietMode, CommunalContentSize.Companion.toSize(spans)));
        int i2 = i - 1;
        CommunalContentModel communalContentModel2 = (CommunalContentModel) CollectionsKt___CollectionsKt.getOrNull(this.list, i2);
        if (resizeInfo.isExpanding && resizeInfo.getFromHandle() == ResizeHandle.TOP && (communalContentModel2 instanceof CommunalContentModel.WidgetContent.Widget)) {
            onMove(i2, i);
            mapEmptyMap = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(((CommunalContentModel.WidgetContent.Widget) communalContentModel2).getAppWidgetId()), Integer.valueOf(i)), TuplesKt.to(Integer.valueOf(widget.getAppWidgetId()), Integer.valueOf(i2)));
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.onResizeWidget.invoke(Integer.valueOf(widget.getAppWidgetId()), Integer.valueOf(spans), mapEmptyMap, widget.getComponentName(), Integer.valueOf(widget.getRank()));
    }

    public final void swapItems(int i, int i2) {
        SnapshotStateList snapshotStateList = this.list;
        CommunalContentModel communalContentModel = (CommunalContentModel) snapshotStateList.get(i);
        CommunalContentModel communalContentModel2 = (CommunalContentModel) snapshotStateList.get(i2);
        snapshotStateList.set(i2, communalContentModel);
        snapshotStateList.set(i, communalContentModel2);
    }
}
