package com.android.systemui.statusbar.layout;

import com.android.systemui.R;
import com.android.systemui.StatusBarInsetsCommand;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarContentInsetsProviderImpl f$0;

    public /* synthetic */ StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(statusBarContentInsetsProviderImpl.context.getResources().getBoolean(R.bool.config_enablePrivacyDot));
            default:
                int i2 = StatusBarContentInsetsProviderImpl.$r8$clinit;
                StatusBarContentInsetsProviderImpl$start$1$1 statusBarContentInsetsProviderImpl$start$1$1 = new StatusBarContentInsetsProviderImpl$start$1$1();
                statusBarContentInsetsProviderImpl$start$1$1.this$0 = statusBarContentInsetsProviderImpl;
                VarHandle.storeStoreFence();
                return new StatusBarInsetsCommand(statusBarContentInsetsProviderImpl$start$1$1);
        }
    }
}
