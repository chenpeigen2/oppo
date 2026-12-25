package com.android.systemui.media.remedia.data.repository;

import android.media.session.MediaController;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$toDataModel$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Icon $background;
    final /* synthetic */ MediaController $controller;
    final /* synthetic */ Icon $icon;
    final /* synthetic */ MediaData $this_toDataModel;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$toDataModel$2(MediaController mediaController, MediaData mediaData, Icon icon, Icon icon2, MediaRepositoryImpl mediaRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$controller = mediaController;
        this.$this_toDataModel = mediaData;
        this.$icon = icon;
        this.$background = icon2;
        this.this$0 = mediaRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$toDataModel$2(this.$controller, this.$this_toDataModel, this.$icon, this.$background, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$toDataModel$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01d3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r48) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$toDataModel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
