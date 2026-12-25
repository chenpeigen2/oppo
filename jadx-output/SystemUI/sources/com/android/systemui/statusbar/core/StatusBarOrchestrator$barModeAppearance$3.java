package com.android.systemui.statusbar.core;

import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class StatusBarOrchestrator$barModeAppearance$3 extends AdaptedFunctionReference implements Function5 {
    public static final StatusBarOrchestrator$barModeAppearance$3 INSTANCE = new StatusBarOrchestrator$barModeAppearance$3();

    public StatusBarOrchestrator$barModeAppearance$3() {
        super(5, StatusBarOrchestrator.BarModeAppearance.class, "<init>", "<init>(ZLcom/android/systemui/statusbar/phone/PhoneStatusBarTransitions;Lcom/android/systemui/statusbar/data/model/StatusBarMode;Z)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return new StatusBarOrchestrator.BarModeAppearance(((Boolean) obj).booleanValue(), (PhoneStatusBarTransitions) obj2, (StatusBarMode) obj3, ((Boolean) obj4).booleanValue());
    }
}
