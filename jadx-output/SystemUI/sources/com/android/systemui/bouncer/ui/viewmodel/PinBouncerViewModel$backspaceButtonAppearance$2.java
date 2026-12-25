package com.android.systemui.bouncer.ui.viewmodel;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class PinBouncerViewModel$backspaceButtonAppearance$2 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        PinBouncerViewModel pinBouncerViewModel = (PinBouncerViewModel) this.receiver;
        KProperty[] kPropertyArr = PinBouncerViewModel.$$delegatedProperties;
        pinBouncerViewModel.getClass();
        return (zBooleanValue && ((PinInputViewModel) obj).isEmpty()) ? ActionButtonAppearance.Hidden : zBooleanValue ? ActionButtonAppearance.Subtle : ActionButtonAppearance.Shown;
    }
}
