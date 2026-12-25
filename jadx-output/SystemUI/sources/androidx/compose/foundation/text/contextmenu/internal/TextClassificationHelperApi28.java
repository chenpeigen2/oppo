package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.view.textclassifier.TextClassification;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextClassificationHelperApi28 {
    public static final TextClassificationHelperApi28 INSTANCE = new TextClassificationHelperApi28();

    public final void sendLegacyIntent(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        String text = textClassification.getText();
        sendPendingIntent(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
    }

    public final void sendPendingIntent(PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        TextClassificationHelper34.INSTANCE.sendIntentAllowBackgroundActivityStart(pendingIntent);
    }
}
