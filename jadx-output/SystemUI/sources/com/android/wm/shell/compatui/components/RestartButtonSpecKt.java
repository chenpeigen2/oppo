package com.android.wm.shell.compatui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import com.android.wm.shell.compatui.api.CompatUIComponentState;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUILayout;
import com.android.wm.shell.compatui.api.CompatUILifecyclePredicates;
import com.android.wm.shell.compatui.api.CompatUISharedState;
import com.android.wm.shell.compatui.api.CompatUISpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RestartButtonSpecKt {

    @SuppressLint({"InflateParams"})
    private static final CompatUISpec RestartButtonSpec;
    private static final Function4 restartButtonPositionFn;

    static {
        final int i = 0;
        Function4 function4 = new Function4() { // from class: com.android.wm.shell.compatui.components.RestartButtonSpecKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                View view = (View) obj;
                CompatUIInfo compatUIInfo = (CompatUIInfo) obj2;
                CompatUISharedState compatUISharedState = (CompatUISharedState) obj3;
                CompatUIComponentState compatUIComponentState = (CompatUIComponentState) obj4;
                switch (i) {
                    case 0:
                        return RestartButtonSpecKt.restartButtonPositionFn$lambda$0(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                    default:
                        return RestartButtonSpecKt.RestartButtonSpec$lambda$4(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                }
            }
        };
        restartButtonPositionFn = function4;
        final int i2 = 1;
        RestartButtonSpec = new CompatUISpec(null, "restartButton", new CompatUILifecyclePredicates(new RestartButtonSpecKt$$ExternalSyntheticLambda1(), new Function3() { // from class: com.android.wm.shell.compatui.components.RestartButtonSpecKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(RestartButtonSpecKt.RestartButtonSpec$lambda$2((CompatUIInfo) obj, (CompatUISharedState) obj2, (CompatUIComponentState) obj3));
                    default:
                        return RestartButtonSpecKt.RestartButtonSpec$lambda$3((Context) obj, (CompatUIInfo) obj2, (CompatUIComponentState) obj3);
                }
            }
        }, null, null, 12, null), new CompatUILayout(10010, 0, new Function3() { // from class: com.android.wm.shell.compatui.components.RestartButtonSpecKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(RestartButtonSpecKt.RestartButtonSpec$lambda$2((CompatUIInfo) obj, (CompatUISharedState) obj2, (CompatUIComponentState) obj3));
                    default:
                        return RestartButtonSpecKt.RestartButtonSpec$lambda$3((Context) obj, (CompatUIInfo) obj2, (CompatUIComponentState) obj3);
                }
            }
        }, new Function4() { // from class: com.android.wm.shell.compatui.components.RestartButtonSpecKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                View view = (View) obj;
                CompatUIInfo compatUIInfo = (CompatUIInfo) obj2;
                CompatUISharedState compatUISharedState = (CompatUISharedState) obj3;
                CompatUIComponentState compatUIComponentState = (CompatUIComponentState) obj4;
                switch (i2) {
                    case 0:
                        return RestartButtonSpecKt.restartButtonPositionFn$lambda$0(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                    default:
                        return RestartButtonSpecKt.RestartButtonSpec$lambda$4(view, compatUIInfo, compatUISharedState, compatUIComponentState);
                }
            }
        }, function4, null, null, 98, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RestartButtonSpec$lambda$1(CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState) {
        return compatUIInfo.getTaskInfo().appCompatTaskInfo.isTopActivityInSizeCompat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RestartButtonSpec$lambda$2(CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        return !compatUIInfo.getTaskInfo().appCompatTaskInfo.isTopActivityInSizeCompat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View RestartButtonSpec$lambda$3(Context context, CompatUIInfo compatUIInfo, CompatUIComponentState compatUIComponentState) {
        return LayoutInflater.from(context).inflate(R.layout.compat_ui_restart_button_layout, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestartButtonSpec$lambda$4(View view, CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        view.setVisibility(0);
        View viewFindViewById = view.findViewById(R.id.size_compat_restart_button);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static final CompatUISpec getRestartButtonSpec() {
        return RestartButtonSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Point restartButtonPositionFn$lambda$0(View view, CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        int i;
        Rect rect = (Rect) compatUISharedState.getTaskBoundsFn().invoke();
        Rect stableBounds = compatUISharedState.getStableBounds();
        if (stableBounds == null) {
            stableBounds = new Rect();
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (((Number) compatUISharedState.getLayoutDirectionFn().invoke()).intValue() == 1) {
            i = stableBounds.left;
            measuredWidth = rect.left;
        } else {
            i = stableBounds.right - rect.left;
        }
        return new Point(i - measuredWidth, (stableBounds.bottom - rect.top) - measuredHeight);
    }
}
