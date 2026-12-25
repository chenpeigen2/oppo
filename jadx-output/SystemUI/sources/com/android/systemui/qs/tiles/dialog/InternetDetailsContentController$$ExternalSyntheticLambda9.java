package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda9 implements Consumer {
    public /* synthetic */ InternetDetailsContentController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InternetDetailsContentController internetDetailsContentController = this.f$0;
        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
        internetDetailsContentController.getClass();
        internetDetailsContentController.mHasMultipleFullUsers = ((Boolean) obj).booleanValue();
        internetDetailsContentController.scanWifiAccessPoints();
    }
}
