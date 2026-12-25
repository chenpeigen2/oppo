package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextContextMenuHelperApi28$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ TextClassification f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        TextClassificationHelperApi28.INSTANCE.sendLegacyIntent(this.f$0, this.f$1);
        return Unit.INSTANCE;
    }
}
