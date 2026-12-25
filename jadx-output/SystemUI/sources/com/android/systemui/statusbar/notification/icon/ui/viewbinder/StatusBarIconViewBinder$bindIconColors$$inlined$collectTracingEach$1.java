package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.R;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconColors;
import com.android.systemui.util.view.ViewUtilKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ ContrastColorUtil $contrastColorUtil$inlined;
    public /* synthetic */ StatusBarIconView $view$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        int iStaticDrawableColor;
        boolean zIsGrayscaleIcon;
        StatusBarIconView statusBarIconView = this.$view$inlined;
        String str = Trace.isTagEnabled(4096L) ? "SBIV#bindIconColors" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            NotificationIconColors notificationIconColors = (NotificationIconColors) obj;
            if (Intrinsics.areEqual(Boxing.boxBoolean(true), statusBarIconView.getTag(R.id.icon_is_pre_L))) {
                ContrastColorUtil contrastColorUtil = this.$contrastColorUtil$inlined;
                Object tag = statusBarIconView.getTag(R.id.icon_is_grayscale);
                if (tag != null) {
                    zIsGrayscaleIcon = Boolean.TRUE.equals(tag);
                } else {
                    zIsGrayscaleIcon = contrastColorUtil.isGrayscaleIcon(statusBarIconView.getDrawable());
                    statusBarIconView.setTag(R.id.icon_is_grayscale, Boolean.valueOf(zIsGrayscaleIcon));
                }
                iStaticDrawableColor = zIsGrayscaleIcon ? notificationIconColors.staticDrawableColor(ViewUtilKt.viewBoundsOnScreen(statusBarIconView)) : 0;
            }
            statusBarIconView.setStaticDrawableColor(iStaticDrawableColor);
            statusBarIconView.setDecorColor(notificationIconColors.getTint());
            if (z) {
                Trace.traceEnd(4096L);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
