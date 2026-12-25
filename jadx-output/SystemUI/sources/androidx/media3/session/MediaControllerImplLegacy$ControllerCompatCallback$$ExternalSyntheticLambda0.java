package androidx.media3.session;

import android.os.Handler;
import android.os.Message;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ MediaControllerImplLegacy.ControllerCompatCallback f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws LegacyConversions.ConversionException {
        MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = this.f$0;
        if (message.what == 1) {
            MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
            mediaControllerImplLegacy.handleNewLegacyParameters(false, mediaControllerImplLegacy.pendingLegacyPlayerInfo);
        }
        return true;
    }
}
