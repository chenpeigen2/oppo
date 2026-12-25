package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class ToolbarViewModel$onActivated$2$3$1$1$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((ToolbarViewModel) this.receiver).onSecurityButtonClicked((Context) obj, (Expandable) obj2);
        return Unit.INSTANCE;
    }
}
