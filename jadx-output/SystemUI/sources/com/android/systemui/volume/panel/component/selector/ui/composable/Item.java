package com.android.systemui.volume.panel.component.selector.ui.composable;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Item {
    private final String contentDescription;
    private final Function3 icon;
    private final Function3 label;
    private final Function0 onItemSelected;

    public Item(Function0 function0, Function3 function3, Function3 function32, String str) {
        this.onItemSelected = function0;
        this.icon = function3;
        this.label = function32;
        this.contentDescription = str;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final Function3 getIcon() {
        return this.icon;
    }

    public final Function3 getLabel() {
        return this.label;
    }

    public final Function0 getOnItemSelected() {
        return this.onItemSelected;
    }
}
