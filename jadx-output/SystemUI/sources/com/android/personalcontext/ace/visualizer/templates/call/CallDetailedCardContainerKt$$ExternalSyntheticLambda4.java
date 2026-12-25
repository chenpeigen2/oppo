package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.ActivityOptions;
import android.app.RemoteAction;
import android.content.Context;
import com.android.personalcontext.ace.visualizer.templates.utils.RemoteActionUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallDetailedCardContainerKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ RemoteAction f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RemoteActionUtils.INSTANCE.execute(this.f$0, this.f$1, 0, null, ActivityOptions.makeBasic());
        return Unit.INSTANCE;
    }
}
