package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ConfigurationControllerExtKt$onFontChanged$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConfigurationController f$0;
    public /* synthetic */ ConfigurationController.ConfigurationListener f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.removeCallback((ConfigurationControllerExtKt$onFontChanged$1$listener$1) this.f$1);
                break;
            case 1:
                this.f$0.removeCallback((ConfigurationControllerExtKt$onConfigChanged$1$listener$1) this.f$1);
                break;
            case 2:
                this.f$0.removeCallback((ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1$listener$1) this.f$1);
                break;
            default:
                this.f$0.removeCallback((ConfigurationControllerExtKt$onThemeChanged$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
