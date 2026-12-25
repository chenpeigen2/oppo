package com.android.systemui.media.taptotransfer.receiver;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import com.android.internal.logging.InstanceId;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 implements Icon.OnDrawableLoadedListener {
    public /* synthetic */ CharSequence $appName;
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ MediaRoute2Info $routeInfo;
    public /* synthetic */ MediaTttChipControllerReceiver this$0;

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) throws Throwable {
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.this$0;
        MediaRoute2Info mediaRoute2Info = this.$routeInfo;
        mediaTttChipControllerReceiver.displayView(new ChipReceiverInfo(mediaRoute2Info, drawable, this.$appName, mediaRoute2Info.getId(), this.$instanceId));
    }
}
