package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.service.controls.Control;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsControllerImpl$startSeeding$1$accept$1 implements Runnable {
    public /* synthetic */ Consumer $callback;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ List $controls;
    public /* synthetic */ boolean $didAnyFail;
    public /* synthetic */ List $remaining;
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayMap arrayMap = new ArrayMap();
        for (Control control : this.$controls) {
            CharSequence structure = control.getStructure();
            if (structure == null) {
                structure = "";
            }
            List arrayList = (List) arrayMap.get(structure);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.size() < 6) {
                arrayList.add(new ControlInfo(control.getControlId(), control.getTitle(), control.getSubtitle(), control.getDeviceType()));
                arrayMap.put(structure, arrayList);
            }
        }
        ComponentName componentName = this.$componentName;
        for (Map.Entry entry : arrayMap.entrySet()) {
            CharSequence charSequence = (CharSequence) entry.getKey();
            List list = (List) entry.getValue();
            Favorites favorites = Favorites.INSTANCE;
            charSequence.getClass();
            list.getClass();
            favorites.replaceControls(new StructureInfo(componentName, charSequence, list));
        }
        this.this$0.persistenceWrapper.storeFavorites(Favorites.INSTANCE.getAllStructures());
        this.$callback.accept(new SeedResponse(this.$componentName.getPackageName(), true));
        this.this$0.startSeeding(this.$remaining, this.$callback, this.$didAnyFail);
    }
}
