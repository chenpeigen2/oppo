package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IntentCreator {
    void getImageEditIntentAsync(Uri uri, Context context, Consumer consumer);

    Intent getRemoteCopyIntent(ClipData clipData, Context context);

    Intent getShareIntent(ClipData clipData, Context context);

    Intent getTextEditorIntent(Context context);
}
