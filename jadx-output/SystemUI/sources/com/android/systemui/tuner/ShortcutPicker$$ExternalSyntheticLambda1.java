package com.android.systemui.tuner;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShortcutPicker$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = this.f$0;
        SelectablePreference selectablePreference = (SelectablePreference) obj;
        int i = ShortcutPicker.$r8$clinit;
        selectablePreference.setChecked(str.equals(selectablePreference.toString()));
    }
}
