package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.ui.text.TextRange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProcessText_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ ResolveInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ CharSequence f$3;
    public /* synthetic */ long f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        ResolveInfo resolveInfo = this.f$1;
        boolean z = this.f$2;
        ProcessTextApi23Impl.INSTANCE.getOnClickProcessTextItem().invoke(context, resolveInfo, Boolean.valueOf(z), this.f$3, TextRange.m4211boximpl(this.f$4));
        ((TextContextMenuSession) obj).close();
        return Unit.INSTANCE;
    }
}
