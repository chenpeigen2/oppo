package com.android.systemui.volume.panel.component.selector.ui.composable;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelRadioButtonBarScopeImpl implements VolumePanelRadioButtonBarScope {
    private static final Companion Companion = new Companion();
    private final List<Item> items;
    private final List<Item> mutableItems;
    public int selectedIndex = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public VolumePanelRadioButtonBarScopeImpl() {
        ArrayList arrayList = new ArrayList();
        this.mutableItems = arrayList;
        this.items = arrayList;
    }

    public final boolean getHasSelectedItem() {
        return this.selectedIndex != -1;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScope
    public void item(boolean z, Function0 function0, Function3 function3, Function3 function32, String str) {
        if (z && getHasSelectedItem()) {
            Path$$ExternalSyntheticBUOutline0.m("Only one item should be selected at a time");
            return;
        }
        if (z) {
            this.selectedIndex = this.mutableItems.size();
        }
        this.mutableItems.add(new Item(function0, function3, function32, str));
    }
}
