package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarIconView $view$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        String str;
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                StatusBarIconView statusBarIconView = this.$view$inlined;
                str = Trace.isTagEnabled(4096L) ? "SBIV#bindColor" : null;
                z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    int iIntValue = ((Number) obj).intValue();
                    statusBarIconView.setStaticDrawableColor(iIntValue);
                    statusBarIconView.setDecorColor(iIntValue);
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                    return Unit.INSTANCE;
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            case 1:
                str = Trace.isTagEnabled(4096L) ? "SBIV#bindAnimationsEnabled" : null;
                z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    this.$view$inlined.setAllowAnimation(((Boolean) obj).booleanValue());
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                    return Unit.INSTANCE;
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                str = Trace.isTagEnabled(4096L) ? "SBIV#bindTintAlpha" : null;
                z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    this.$view$inlined.setTintAlpha(((Number) obj).floatValue());
                    return Unit.INSTANCE;
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
        }
    }
}
