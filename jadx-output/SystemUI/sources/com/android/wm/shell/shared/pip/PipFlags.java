package com.android.wm.shell.shared.pip;

import android.app.AppGlobals;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PipFlags {
    public static final Companion Companion = new Companion(null);
    private static final Lazy isPip2ExperimentEnabled$delegate;
    private static final Lazy isPipUmoExperienceEnabled$delegate;

    static {
        final int i = 0;
        isPip2ExperimentEnabled$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.wm.shell.shared.pip.PipFlags$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zIsPip2ExperimentEnabled_delegate$lambda$0;
                switch (i) {
                    case 0:
                        zIsPip2ExperimentEnabled_delegate$lambda$0 = PipFlags.isPip2ExperimentEnabled_delegate$lambda$0();
                        break;
                    default:
                        zIsPip2ExperimentEnabled_delegate$lambda$0 = PipFlags.isPipUmoExperienceEnabled_delegate$lambda$1();
                        break;
                }
                return Boolean.valueOf(zIsPip2ExperimentEnabled_delegate$lambda$0);
            }
        });
        final int i2 = 1;
        isPipUmoExperienceEnabled$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.wm.shell.shared.pip.PipFlags$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zIsPip2ExperimentEnabled_delegate$lambda$0;
                switch (i2) {
                    case 0:
                        zIsPip2ExperimentEnabled_delegate$lambda$0 = PipFlags.isPip2ExperimentEnabled_delegate$lambda$0();
                        break;
                    default:
                        zIsPip2ExperimentEnabled_delegate$lambda$0 = PipFlags.isPipUmoExperienceEnabled_delegate$lambda$1();
                        break;
                }
                return Boolean.valueOf(zIsPip2ExperimentEnabled_delegate$lambda$0);
            }
        });
    }

    public static final boolean isPip2ExperimentEnabled() {
        return Companion.isPip2ExperimentEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPip2ExperimentEnabled_delegate$lambda$0() {
        return !AppGlobals.getPackageManager().hasSystemFeature("android.software.leanback", 0);
    }

    public static final boolean isPipUmoExperienceEnabled() {
        return Companion.isPipUmoExperienceEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPipUmoExperienceEnabled_delegate$lambda$1() {
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isPip2ExperimentEnabled$annotations() {
        }

        public static /* synthetic */ void isPipUmoExperienceEnabled$annotations() {
        }

        public final boolean isPip2ExperimentEnabled() {
            return ((Boolean) PipFlags.isPip2ExperimentEnabled$delegate.getValue()).booleanValue();
        }

        public final boolean isPipUmoExperienceEnabled() {
            return ((Boolean) PipFlags.isPipUmoExperienceEnabled$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }
}
