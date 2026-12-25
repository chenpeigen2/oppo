package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.content.Context;
import android.widget.Toast;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        Function1 function1 = this.f$1;
        Context context = this.f$2;
        String str = this.f$3;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        if (z) {
            function1.invoke(bool);
        } else {
            Toast.makeText(context, str, 0).show();
        }
        return Unit.INSTANCE;
    }
}
