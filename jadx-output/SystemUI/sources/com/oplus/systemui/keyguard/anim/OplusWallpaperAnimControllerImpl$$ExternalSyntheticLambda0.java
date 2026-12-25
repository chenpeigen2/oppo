package com.oplus.systemui.keyguard.anim;

import android.os.SystemProperties;
import android.view.IWindowSession;
import android.view.OplusWindowManager;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.lang.reflect.Field;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchFieldException {
        switch (this.$r8$classId) {
            case 0:
                OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Field declaredField = IWindowSession.Stub.class.getDeclaredField("TRANSACTION_sendWallpaperCommand");
                declaredField.setAccessible(true);
                Integer num = (Integer) declaredField.get(null);
                num.intValue();
                return num;
            case 1:
                OplusWallpaperAnimControllerImpl.Companion companion2 = OplusWallpaperAnimControllerImpl.Companion;
                return new OplusWindowManager();
            case 2:
                OplusWallpaperAnimControllerImpl.Companion companion3 = OplusWallpaperAnimControllerImpl.Companion;
                KeyguardFeatureOption.INSTANCE.getClass();
                return Boolean.valueOf(KeyguardFeatureOption.isMotionOptimizationEnable && SystemProperties.getBoolean("debug.lockscreen.wallpaper.anim", true) && !KeyguardFeatureOption.isKeyguardDisableWallpaperZoom);
            case 3:
                OplusWallpaperAnimControllerImpl.Companion companion4 = OplusWallpaperAnimControllerImpl.Companion;
                return CoroutineScopeKt.CoroutineScope(KeyguardThreadUtil.Companion.getAnimCoroutineDispatcher());
            default:
                OplusWallpaperAnimControllerImpl.Companion companion5 = OplusWallpaperAnimControllerImpl.Companion;
                return CoroutineScopeKt.CoroutineScope(KeyguardThreadUtil.Companion.getIOCoroutineDispatcher());
        }
    }
}
