package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        String str = (String) obj;
        this.f$1.setValue(str);
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
