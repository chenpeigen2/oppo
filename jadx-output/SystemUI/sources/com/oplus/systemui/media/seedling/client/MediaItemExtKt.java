package com.oplus.systemui.media.seedling.client;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Bundle;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class MediaItemExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.MediaItemExtKt$log$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public /* synthetic */ String $sb;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return "mediaItem-->".concat(this.$sb);
        }
    }

    public static final void log(MediaBrowser.MediaItem mediaItem, String str) {
        MediaDescription description = mediaItem.getDescription();
        String mediaId = mediaItem.getMediaId();
        boolean zIsPlayable = mediaItem.isPlayable();
        boolean zIsBrowsable = mediaItem.isBrowsable();
        CharSequence title = description.getTitle();
        CharSequence subtitle = description.getSubtitle();
        CharSequence description2 = description.getDescription();
        String mediaId2 = description.getMediaId();
        Bundle extras = description.getExtras();
        Bitmap iconBitmap = description.getIconBitmap();
        Uri iconUri = description.getIconUri();
        Uri mediaUri = description.getMediaUri();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("mediaId = ", mediaId, ", playable = ", zIsPlayable, ", browsable = ");
        sbM.append(zIsBrowsable);
        sbM.append(", title = ");
        sbM.append((Object) title);
        sbM.append(", subtitle = ");
        sbM.append((Object) subtitle);
        sbM.append(", description = ");
        sbM.append((Object) description2);
        sbM.append(", itemMediaId = ");
        sbM.append(mediaId2);
        sbM.append(", extras = ");
        sbM.append(extras);
        sbM.append(" , iconBitmap = ");
        sbM.append(iconBitmap);
        sbM.append(", iconUri = ");
        sbM.append(iconUri);
        sbM.append(", mediaUri = ");
        sbM.append(mediaUri);
        String string = sbM.toString();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$sb = string;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaSeedlingDebug(str, anonymousClass1);
    }
}
