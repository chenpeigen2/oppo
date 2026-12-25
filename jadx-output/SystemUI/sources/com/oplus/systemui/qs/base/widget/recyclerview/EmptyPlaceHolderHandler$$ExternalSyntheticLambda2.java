package com.oplus.systemui.qs.base.widget.recyclerview;

import com.oplus.systemui.qs.base.widget.recyclerview.EmptyPlaceHolderHandler;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EmptyPlaceHolderHandler$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EmptyPlaceHolderHandler f$0;

    public /* synthetic */ EmptyPlaceHolderHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        EmptyPlaceHolderHandler emptyPlaceHolderHandler = this.f$0;
        switch (i) {
            case 0:
                EmptyPlaceHolderHandler.Companion companion = EmptyPlaceHolderHandler.Companion;
                EmptyPlaceHolderHandler.PlaceHolderDecoration placeHolderDecoration = new EmptyPlaceHolderHandler.PlaceHolderDecoration();
                placeHolderDecoration.this$0 = emptyPlaceHolderHandler;
                VarHandle.storeStoreFence();
                return placeHolderDecoration;
            default:
                return EmptyPlaceHolderHandler.$r8$lambda$ZWFmqMKrLK430ph9jzkMqruYdBA(emptyPlaceHolderHandler);
        }
    }
}
