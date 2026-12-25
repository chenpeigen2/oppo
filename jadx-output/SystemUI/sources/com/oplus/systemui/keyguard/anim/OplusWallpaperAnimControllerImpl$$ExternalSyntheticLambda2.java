package com.oplus.systemui.keyguard.anim;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWallpaperAnimControllerImpl f$0;

    public /* synthetic */ OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r1 = this;
            int r0 = r1.$r8$classId
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl r1 = r1.f$0
            switch(r0) {
                case 0: goto L7c;
                case 1: goto L77;
                case 2: goto L6f;
                case 3: goto L62;
                case 4: goto L52;
                case 5: goto L45;
                case 6: goto L38;
                case 7: goto L2b;
                case 8: goto L22;
                default: goto L7;
            }
        L7:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            boolean r1 = r1.isWallpaperAnimFeatureEnable()
            if (r1 == 0) goto L1c
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r1 == 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L22:
            boolean r1 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.$r8$lambda$Vo7dRVejFsoXBhsKBVoqJP3sHsg(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L2b:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$configChangeListener$2$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$configChangeListener$2$1
            r0.<init>()
            r0.this$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        L38:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$wallpaperSystemChangeListener$2$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$wallpaperSystemChangeListener$2$1
            r0.<init>()
            r0.this$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        L45:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$keyguardUpdateMonitorListener$2$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$keyguardUpdateMonitorListener$2$1
            r0.<init>()
            r0.this$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        L52:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$foldStateListener$2$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$foldStateListener$2$1
            r0.<init>()
            r0.this$0 = r1
            r1 = -1
            r0.lastFoldState = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        L62:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$DesktopWallpaperAnimController r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$DesktopWallpaperAnimController
            r0.<init>()
            r0.this$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        L6f:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController
            r0.<init>()
            return r0
        L77:
            android.app.WallpaperManager r1 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.m10238$r8$lambda$T69rce4KT6G7zpoIS_D3DqbZ2s(r1)
            return r1
        L7c:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$smoothTransitionCallback$2$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$smoothTransitionCallback$2$1
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2.invoke():java.lang.Object");
    }
}
