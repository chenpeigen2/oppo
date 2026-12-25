package com.android.wm.shell.compatui.api;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatUISpecKt {
    private static final Function4 measureSizeFactory;
    private static final Function4 taskBoundsSizeFactory;

    static {
        final int i = 0;
        measureSizeFactory = new Function4() { // from class: com.android.wm.shell.compatui.api.CompatUISpecKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                View view = (View) obj;
                CompatUIInfo compatUIInfo = (CompatUIInfo) obj2;
                CompatUISharedState compatUISharedState = (CompatUISharedState) obj3;
                CompatUIComponentState compatUIComponentState = (CompatUIComponentState) obj4;
                switch (i) {
                    case 0:
                        return CompatUISpecKt.measureSizeFactory$lambda$0(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                    default:
                        return CompatUISpecKt.taskBoundsSizeFactory$lambda$1(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                }
            }
        };
        final int i2 = 1;
        taskBoundsSizeFactory = new Function4() { // from class: com.android.wm.shell.compatui.api.CompatUISpecKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                View view = (View) obj;
                CompatUIInfo compatUIInfo = (CompatUIInfo) obj2;
                CompatUISharedState compatUISharedState = (CompatUISharedState) obj3;
                CompatUIComponentState compatUIComponentState = (CompatUIComponentState) obj4;
                switch (i2) {
                    case 0:
                        return CompatUISpecKt.measureSizeFactory$lambda$0(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                    default:
                        return CompatUISpecKt.taskBoundsSizeFactory$lambda$1(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                }
            }
        };
    }

    public static final Function4 getMeasureSizeFactory() {
        return measureSizeFactory;
    }

    public static final Function4 getTaskBoundsSizeFactory() {
        return taskBoundsSizeFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size measureSizeFactory$lambda$0(View view, CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        view.measure(0, 0);
        return new Size(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size taskBoundsSizeFactory$lambda$1(View view, CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        Rect rect = (Rect) compatUISharedState.getTaskBoundsFn().invoke();
        return new Size(rect.width(), rect.height());
    }
}
