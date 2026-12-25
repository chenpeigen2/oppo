package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import android.widget.FrameLayout;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ Lazy $lazyTag;
    public /* synthetic */ StatusBarIconView $sbiv$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        StatusBarIconView statusBarIconView = this.$sbiv$inlined;
        String str = Trace.isTagEnabled(4096L) ? (String) this.$lazyTag.getValue() : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
            if (!Intrinsics.areEqual(layoutParams, statusBarIconView.getLayoutParams())) {
                statusBarIconView.setLayoutParams(layoutParams);
            }
            return Unit.INSTANCE;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
