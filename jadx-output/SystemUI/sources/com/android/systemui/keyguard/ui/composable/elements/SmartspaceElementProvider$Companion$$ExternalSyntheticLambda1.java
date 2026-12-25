package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ View.OnLayoutChangeListener f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                View.OnLayoutChangeListener onLayoutChangeListener = this.f$1;
                View view = (View) function1.invoke((Context) obj);
                view.addOnLayoutChangeListener(onLayoutChangeListener);
                return view;
            default:
                Function1 function12 = this.f$0;
                View.OnLayoutChangeListener onLayoutChangeListener2 = this.f$1;
                View view2 = (View) obj;
                function12.invoke(view2);
                view2.removeOnLayoutChangeListener(onLayoutChangeListener2);
                return Unit.INSTANCE;
        }
    }
}
