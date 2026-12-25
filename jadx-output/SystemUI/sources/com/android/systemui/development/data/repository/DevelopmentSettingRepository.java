package com.android.systemui.development.data.repository;

import android.content.pm.UserInfo;
import android.os.Build;
import android.os.UserManager;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DevelopmentSettingRepository {
    private static final Companion Companion = new Companion();
    public static final int DEFAULT_ENABLED = Intrinsics.areEqual(Build.TYPE, "eng") ? 1 : 0;

    @Deprecated
    public static final String SETTING = "development_settings_enabled";
    private final CoroutineDispatcher backgroundDispatcher;
    private final GlobalSettings globalSettings;
    private final Flow settingFlow;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getDEFAULT_ENABLED() {
            return DevelopmentSettingRepository.DEFAULT_ENABLED;
        }
    }

    public DevelopmentSettingRepository(GlobalSettings globalSettings, UserManager userManager, CoroutineDispatcher coroutineDispatcher) {
        this.globalSettings = globalSettings;
        this.userManager = userManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.settingFlow = SettingsProxyExt.INSTANCE.observerFlow(globalSettings, "development_settings_enabled");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$checkDevelopmentSettingEnabled(com.android.systemui.development.data.repository.DevelopmentSettingRepository r8, android.content.pm.UserInfo r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1 r0 = (com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1 r0 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            boolean r8 = r0.Z$0
            java.lang.Object r9 = r0.L$0
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L76
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3c:
            java.lang.Object r9 = r0.L$0
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.CoroutineDispatcher r10 = r8.backgroundDispatcher
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$hasUserRestriction$1 r2 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$hasUserRestriction$1
            r2.<init>(r8, r9, r3)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto L59
            goto L72
        L59:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.backgroundDispatcher
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$isSettingEnabled$1 r6 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$isSettingEnabled$1
            r6.<init>(r8, r3)
            r0.L$0 = r9
            r0.Z$0 = r10
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0)
            if (r8 != r1) goto L73
        L72:
            return r1
        L73:
            r7 = r10
            r10 = r8
            r8 = r7
        L76:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            boolean r9 = r9.isAdmin()
            if (r9 == 0) goto L87
            if (r8 != 0) goto L87
            if (r10 == 0) goto L87
            goto L88
        L87:
            r5 = 0
        L88:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.development.data.repository.DevelopmentSettingRepository.access$checkDevelopmentSettingEnabled(com.android.systemui.development.data.repository.DevelopmentSettingRepository, android.content.pm.UserInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Flow isDevelopmentSettingEnabled(UserInfo userInfo) {
        Flow flowOnStart = FlowKt.onStart(this.settingFlow, new DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$emitOnStart$1(2, null));
        DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1 developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1 = new DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1();
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.this$0 = this;
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.$userInfo$inlined = userInfo;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1, this.backgroundDispatcher);
    }
}
