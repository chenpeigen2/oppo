package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.service.controls.Control;
import com.android.systemui.controls.ControlStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsControllerImpl$startSeeding$1$error$1 implements Runnable {
    public /* synthetic */ Consumer $callback;
    public /* synthetic */ ComponentName $componentName;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ List $remaining;
    public /* synthetic */ ControlsControllerImpl this$0;

    public /* synthetic */ ControlsControllerImpl$startSeeding$1$error$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$callback.accept(new SeedResponse(this.$componentName.getPackageName(), false));
                this.this$0.startSeeding(this.$remaining, this.$callback, true);
                break;
            default:
                List<ControlInfo> controlsForComponent = Favorites.INSTANCE.getControlsForComponent(this.$componentName);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(controlsForComponent, 10));
                Iterator<T> it = controlsForComponent.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ControlInfo) it.next()).getControlId());
                }
                Favorites favorites = Favorites.INSTANCE;
                if (favorites.updateControls(this.$componentName, this.$remaining)) {
                    this.this$0.persistenceWrapper.storeFavorites(favorites.getAllStructures());
                }
                Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
                List list = this.$remaining;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Control) it2.next()).getControlId());
                }
                Set setMinus = SetsKt___SetsKt.minus(set, (Iterable) arrayList2);
                List<Control> list2 = this.$remaining;
                ComponentName componentName = this.$componentName;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (Control control : list2) {
                    arrayList3.add(new ControlStatus(control, componentName, arrayList.contains(control.getControlId()), false));
                }
                ArrayList arrayList4 = new ArrayList();
                List<StructureInfo> structuresForComponent = Favorites.INSTANCE.getStructuresForComponent(this.$componentName);
                ControlsControllerImpl controlsControllerImpl = this.this$0;
                ComponentName componentName2 = this.$componentName;
                for (StructureInfo structureInfo : structuresForComponent) {
                    for (ControlInfo controlInfo : structureInfo.getControls()) {
                        if (setMinus.contains(controlInfo.getControlId())) {
                            arrayList4.add(controlsControllerImpl.createRemovedStatus(componentName2, controlInfo, structureInfo.getStructure(), true));
                        }
                    }
                }
                this.$callback.accept(ControlsControllerKt.createLoadDataObject(CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList3), arrayList, false));
                break;
        }
    }
}
