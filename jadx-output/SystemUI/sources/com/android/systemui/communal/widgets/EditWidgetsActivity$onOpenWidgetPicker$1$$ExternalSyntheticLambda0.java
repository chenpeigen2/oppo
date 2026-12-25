package com.android.systemui.communal.widgets;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EditWidgetsActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditWidgetsActivity editWidgetsActivity = this.f$0;
        editWidgetsActivity.startActivityForResultAsUser((Intent) obj, 200, editWidgetsActivity.userTracker.getUserHandle());
        return Unit.INSTANCE;
    }
}
