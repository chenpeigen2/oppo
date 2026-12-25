package com.oplus.systemui.statusbar.notification.stack;

import android.view.View;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final /* synthetic */ class OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1$onAnimationStateChanged$3 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((OplusExpandableNotificationRowExImpl.Companion) this.receiver).isRenderExpensiveView((View) obj));
    }
}
