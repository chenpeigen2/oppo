package com.android.systemui.inputmethod.ui;

import android.content.Context;
import android.util.IndentingPrintWriter;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ImeSwitcherMenuUi {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ImeSwitcherMenuUi create(Context context, int i, Function1 function1);
    }

    void dump(IndentingPrintWriter indentingPrintWriter, String str);
}
