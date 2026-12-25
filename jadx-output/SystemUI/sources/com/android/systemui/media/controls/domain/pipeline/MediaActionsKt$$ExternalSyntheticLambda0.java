package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.systemui.media.controls.shared.model.MediaAction;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaActionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MediaController f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        String str = this.f$1;
        MediaController mediaController = this.f$2;
        PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
        Drawable drawableLoadDrawableAsUser = Icon.createWithResource(str, customAction.getIcon()).loadDrawableAsUser(context, this.f$3);
        MediaActionsKt$getCustomAction$1 mediaActionsKt$getCustomAction$1 = new MediaActionsKt$getCustomAction$1();
        mediaActionsKt$getCustomAction$1.$controller = mediaController;
        mediaActionsKt$getCustomAction$1.$customAction = customAction;
        VarHandle.storeStoreFence();
        return new MediaAction(drawableLoadDrawableAsUser, mediaActionsKt$getCustomAction$1, customAction.getName(), null, null, null, 48);
    }
}
