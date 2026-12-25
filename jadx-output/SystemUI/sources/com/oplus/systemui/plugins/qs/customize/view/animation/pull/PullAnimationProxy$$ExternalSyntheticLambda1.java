package com.oplus.systemui.plugins.qs.customize.view.animation.pull;

import com.oplus.systemui.plugins.qs.customize.view.viewholder.EditablePluginViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PullAnimationProxy$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Ref$ObjectRef f$0;

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ((Integer) obj).getClass();
        ref$ObjectRef.element = ((EditablePluginViewHolder) obj2).itemView;
        return Unit.INSTANCE;
    }
}
