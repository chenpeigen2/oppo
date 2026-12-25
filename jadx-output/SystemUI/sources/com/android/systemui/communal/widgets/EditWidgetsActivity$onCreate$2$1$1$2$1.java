package com.android.systemui.communal.widgets;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class EditWidgetsActivity$onCreate$2$1$1$2$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditWidgetsActivity editWidgetsActivity = (EditWidgetsActivity) this.receiver;
        CoroutineTracingKt.launchTraced$default(editWidgetsActivity.applicationScope, null, null, null, new EditWidgetsActivity$onEditDone$1(editWidgetsActivity, null), 7);
        return Unit.INSTANCE;
    }
}
