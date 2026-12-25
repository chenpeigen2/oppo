package com.oplus.systemui.keyguard.view;

import android.graphics.Bitmap;
import com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SyncLoadingDrawableDecorator$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SyncLoadingDrawableDecorator f$0;
    public /* synthetic */ Bitmap f$1;
    public /* synthetic */ SyncLoadingDrawableDecorator.SyncLoadingDrawableItem f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.decodeBitmap(this.f$1, this.f$2);
    }
}
