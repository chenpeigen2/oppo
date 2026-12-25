package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.util.kotlin.Quad;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class BiometricAuthIconViewModel$shouldAnimateIconView$1$11 extends AdaptedFunctionReference implements Function5 {
    public static final BiometricAuthIconViewModel$shouldAnimateIconView$1$11 INSTANCE = new BiometricAuthIconViewModel$shouldAnimateIconView$1$11();

    public BiometricAuthIconViewModel$shouldAnimateIconView$1$11() {
        super(5, Quad.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        BiometricAuthIconViewModel.Companion companion = BiometricAuthIconViewModel.Companion;
        return new Quad((PromptAuthState) obj, Boxing.boxBoolean(zBooleanValue), Boxing.boxBoolean(zBooleanValue2), Boxing.boxBoolean(zBooleanValue3));
    }
}
