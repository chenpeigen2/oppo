package com.oplusos.systemui.common.view;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ViewExtKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ View f$2;

    public /* synthetic */ ViewExtKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.oplusos.systemui.common.view.FrameInfo] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.oplusos.systemui.common.view.FrameInfo] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = this.f$0;
                Ref$ObjectRef ref$ObjectRef2 = this.f$1;
                View view = this.f$2;
                ref$ObjectRef.element = (FrameInfo) obj;
                ViewExtKt.startAlongWithPosition$tryUpdatePosition(ref$ObjectRef, ref$ObjectRef2, view);
                break;
            default:
                Ref$ObjectRef ref$ObjectRef3 = this.f$0;
                Ref$ObjectRef ref$ObjectRef4 = this.f$1;
                View view2 = this.f$2;
                ref$ObjectRef3.element = (FrameInfo) obj;
                ViewExtKt.startAlongWithPosition$tryUpdatePosition(ref$ObjectRef4, ref$ObjectRef3, view2);
                break;
        }
        return Unit.INSTANCE;
    }
}
