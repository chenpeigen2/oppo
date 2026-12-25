package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import kotlin.Triple;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class BiometricAuthIconViewModel$shouldAnimateIconView$1$3 extends AdaptedFunctionReference implements Function4 {
    public static final BiometricAuthIconViewModel$shouldAnimateIconView$1$3 INSTANCE = new BiometricAuthIconViewModel$shouldAnimateIconView$1$3();

    public BiometricAuthIconViewModel$shouldAnimateIconView$1$3() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        BiometricAuthIconViewModel.Companion companion = BiometricAuthIconViewModel.Companion;
        return new Triple((PromptAuthState) obj, Boxing.boxBoolean(zBooleanValue), Boxing.boxBoolean(zBooleanValue2));
    }
}
