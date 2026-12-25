package com.oplus.systemui.media.controls.pipeline;

import android.content.Intent;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaDataManagerStrategy$getCustomActionOplus$1$1 implements Runnable {
    public /* synthetic */ Object $controller;
    public /* synthetic */ Object $customAction;
    public /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusMediaDataManagerStrategy$getCustomActionOplus$1$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationLogger.logAodMediaPanel("OplusMediaDataManagerSt", "click media panel oplus customAction: click Action-" + ((PlaybackState.CustomAction) this.$customAction));
                MediaController.TransportControls transportControls = ((MediaController) this.$controller).getTransportControls();
                PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) this.$it;
                transportControls.sendCustomAction(customAction, customAction.getExtras());
                break;
            default:
                OplusMediaDataManagerStrategy oplusMediaDataManagerStrategy = (OplusMediaDataManagerStrategy) this.$customAction;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.$it;
                MediaAction mediaAction = (MediaAction) this.$controller;
                try {
                    Intent uri = Intent.parseUri((String) ref$ObjectRef.element, 0);
                    uri.setFlags(268435456);
                    oplusMediaDataManagerStrategy.context.startActivity(uri);
                    LogUtil.i$default("Media", "OplusMediaDataManagerSt", "click customaction " + ((Object) mediaAction.getContentDescription()) + ", startActivity success", null, 8);
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                MediaAction mediaAction2 = (MediaAction) this.$controller;
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    CharSequence contentDescription = mediaAction2.getContentDescription();
                    LogUtil.e$default("Media", "OplusMediaDataManagerSt", "action:" + ((Object) contentDescription) + ", startActivity failed run: " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
                    break;
                }
                break;
        }
    }
}
