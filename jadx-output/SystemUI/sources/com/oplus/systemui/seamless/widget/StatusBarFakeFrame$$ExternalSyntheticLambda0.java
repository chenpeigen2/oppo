package com.oplus.systemui.seamless.widget;

import android.view.View;
import com.oplus.systemui.seamless.widget.StatusBarFakeFrame;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarFakeFrame$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int top;
        View view = (View) obj;
        switch (this.$r8$classId) {
            case 0:
                StatusBarFakeFrame.Companion companion = StatusBarFakeFrame.Companion;
                top = view.getTop();
                break;
            case 1:
                StatusBarFakeFrame.Companion companion2 = StatusBarFakeFrame.Companion;
                top = (int) view.getTranslationX();
                break;
            default:
                StatusBarFakeFrame.Companion companion3 = StatusBarFakeFrame.Companion;
                top = view.getLeft();
                break;
        }
        return Integer.valueOf(top);
    }
}
