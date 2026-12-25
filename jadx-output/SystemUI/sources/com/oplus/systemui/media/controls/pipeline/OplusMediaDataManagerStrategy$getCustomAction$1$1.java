package com.oplus.systemui.media.controls.pipeline;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.ActivityStarter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaDataManagerStrategy$getCustomAction$1$1 implements Runnable {
    public /* synthetic */ MediaController $controller;
    public /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusMediaDataManagerStrategy$getCustomAction$1$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationLogger.logAodMediaPanel("OplusMediaDataManagerSt", "click media panel customAction: click Action-" + ((PlaybackState.CustomAction) this.$it));
                MediaController.TransportControls transportControls = this.$controller.getTransportControls();
                PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) this.$it;
                transportControls.sendCustomAction(customAction, customAction.getExtras());
                break;
            case 1:
                OplusNotificationLogger.logAodMediaPanel("OplusMediaDataManagerSt", "click media heart notLike button, intentUri: " + ((Ref$ObjectRef) this.$it).element);
                CharSequence charSequence = (CharSequence) ((Ref$ObjectRef) this.$it).element;
                if (charSequence != null && charSequence.length() != 0) {
                    try {
                        Intent uri = Intent.parseUri((String) ((Ref$ObjectRef) this.$it).element, 0);
                        uri.setFlags(268435456);
                        ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).postStartActivityDismissingKeyguard(uri, 0);
                        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        LogUtil.e$default("Media", "OplusMediaDataManagerSt", FileProvider$$ExternalSyntheticOutline0.m("startActivity failed run: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
                    }
                    break;
                } else {
                    this.$controller.getTransportControls().setRating(Rating.newHeartRating(false));
                    break;
                }
            default:
                OplusNotificationLogger.logAodMediaPanel("OplusMediaDataManagerSt", "click media heart like button, intentUri: " + ((Ref$ObjectRef) this.$it).element);
                CharSequence charSequence2 = (CharSequence) ((Ref$ObjectRef) this.$it).element;
                if (charSequence2 != null && charSequence2.length() != 0) {
                    try {
                        Intent uri2 = Intent.parseUri((String) ((Ref$ObjectRef) this.$it).element, 0);
                        uri2.setFlags(268435456);
                        ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).postStartActivityDismissingKeyguard(uri2, 0);
                        objM10817constructorimpl2 = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                    if (thM10818exceptionOrNullimpl2 != null) {
                        LogUtil.e$default("Media", "OplusMediaDataManagerSt", FileProvider$$ExternalSyntheticOutline0.m("startActivity failed run: ", thM10818exceptionOrNullimpl2.getMessage()), null, 8);
                    }
                    break;
                } else {
                    this.$controller.getTransportControls().setRating(Rating.newHeartRating(true));
                    break;
                }
                break;
        }
    }
}
