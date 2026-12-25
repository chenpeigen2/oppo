package com.oplus.systemui.notification.lockscreen.capsule.utils;

import android.util.MathUtils;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleScrimAlphaHelper {
    public static final CapsuleScrimAlphaHelper INSTANCE = new CapsuleScrimAlphaHelper();
    private static final Lazy extStateManager$delegate;
    private static final Lazy immersiveViewManager$delegate;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScrimAlphaType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrimAlphaType[] $VALUES;
        public static final ScrimAlphaType CAPSULE_ITEM_BACKGROUND;
        public static final ScrimAlphaType CAPSULE_ITEM_FORCE_BACKGROUND;
        public static final ScrimAlphaType EAR;
        private final float baseAlpha;
        private final float immerAodAlpha;
        private final float surfaceImmerAodAlpha;

        static {
            ScrimAlphaType scrimAlphaType = new ScrimAlphaType("EAR", 0, 80.0f, 20.0f, 0.0f);
            EAR = scrimAlphaType;
            ScrimAlphaType scrimAlphaType2 = new ScrimAlphaType("CAPSULE_ITEM_BACKGROUND", 1, 60.0f, 20.0f, 0.0f);
            CAPSULE_ITEM_BACKGROUND = scrimAlphaType2;
            ScrimAlphaType scrimAlphaType3 = new ScrimAlphaType("CAPSULE_ITEM_FORCE_BACKGROUND", 2, 40.0f, 0.0f, 10.0f);
            CAPSULE_ITEM_FORCE_BACKGROUND = scrimAlphaType3;
            ScrimAlphaType[] scrimAlphaTypeArr = {scrimAlphaType, scrimAlphaType2, scrimAlphaType3};
            $VALUES = scrimAlphaTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrimAlphaTypeArr);
        }

        public ScrimAlphaType(String str, int i, float f, float f2, float f3) {
            this.baseAlpha = f;
            this.immerAodAlpha = f2;
            this.surfaceImmerAodAlpha = f3;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ScrimAlphaType valueOf(String str) {
            return (ScrimAlphaType) Enum.valueOf(ScrimAlphaType.class, str);
        }

        public static ScrimAlphaType[] values() {
            return (ScrimAlphaType[]) $VALUES.clone();
        }

        public final float getBaseAlpha() {
            return this.baseAlpha;
        }

        public final float getImmerAodAlpha() {
            return this.immerAodAlpha;
        }

        public final float getSurfaceImmerAodAlpha() {
            return this.surfaceImmerAodAlpha;
        }

        public final float immerAlpha(float f) {
            return MathUtils.lerp(this.baseAlpha, this.immerAodAlpha, f);
        }

        public final float surfaceImmerAlpha(float f) {
            return MathUtils.lerp(this.baseAlpha, this.surfaceImmerAodAlpha, f);
        }
    }

    static {
        final int i = 0;
        extStateManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleScrimAlphaHelper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class);
                    default:
                        return (OplusImmersiveViewManager) DependencyEx.sDependency.getDependency(OplusImmersiveViewManager.class);
                }
            }
        });
        final int i2 = 1;
        immersiveViewManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleScrimAlphaHelper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class);
                    default:
                        return (OplusImmersiveViewManager) DependencyEx.sDependency.getDependency(OplusImmersiveViewManager.class);
                }
            }
        });
    }

    private final ILockScreenExtStateController getExtStateManager() {
        return (ILockScreenExtStateController) extStateManager$delegate.getValue();
    }

    private final OplusImmersiveViewManager getImmersiveViewManager() {
        return (OplusImmersiveViewManager) immersiveViewManager$delegate.getValue();
    }

    public final float computeScrimAlphaBase(ScrimAlphaType scrimAlphaType, float f) {
        return (getExtStateManager().isImmersiveState() && getImmersiveViewManager().isSurfaceBg()) ? scrimAlphaType.surfaceImmerAlpha(f) : (!getExtStateManager().isImmersiveState() || getImmersiveViewManager().isSurfaceBg()) ? scrimAlphaType.getBaseAlpha() : scrimAlphaType.immerAlpha(f);
    }
}
