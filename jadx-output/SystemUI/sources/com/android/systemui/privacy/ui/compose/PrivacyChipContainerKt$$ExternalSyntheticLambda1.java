package com.android.systemui.privacy.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.ExpandableController;
import com.android.compose.animation.ExpandableControllerKt;
import com.android.compose.animation.ExpandableKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.privacy.PrivacyType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrivacyChipContainerKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Set set = this.f$0;
        Expandable expandable = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1175424650, iIntValue, -1, "com.android.systemui.privacy.ui.compose.PrivacyChipContainer.<anonymous> (PrivacyChipContainer.kt:73)");
            }
            boolean zChanged = composer.changed(set);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : set) {
                    if (((PrivacyType) obj3) != PrivacyType.TYPE_LOCATION) {
                        arrayList.add(obj3);
                    }
                }
                objRememberedValue = CollectionsKt___CollectionsKt.toSet(arrayList);
                composer.updateRememberedValue(objRememberedValue);
            }
            Set set2 = (Set) objRememberedValue;
            boolean zChanged2 = composer.changed(set);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = Boolean.valueOf(set.contains(PrivacyType.TYPE_LOCATION));
                composer.updateRememberedValue(objRememberedValue2);
            }
            boolean zBooleanValue = ((Boolean) objRememberedValue2).booleanValue();
            ExpandableController expandableControllerM4848rememberExpandableControllerARWlkTg = ExpandableControllerKt.m4848rememberExpandableControllerARWlkTg(PrivacyChipContainer$Colors.INSTANCE.getContainer(composer, 6), RoundedCornerShapeKt.getCircleShape(), 0L, null, null, composer, 0, 28);
            PrivacyChipContainerKt$$ExternalSyntheticLambda3 privacyChipContainerKt$$ExternalSyntheticLambda3 = new PrivacyChipContainerKt$$ExternalSyntheticLambda3();
            privacyChipContainerKt$$ExternalSyntheticLambda3.f$0 = z;
            privacyChipContainerKt$$ExternalSyntheticLambda3.f$1 = z2;
            privacyChipContainerKt$$ExternalSyntheticLambda3.f$2 = set2;
            privacyChipContainerKt$$ExternalSyntheticLambda3.f$3 = zBooleanValue;
            VarHandle.storeStoreFence();
            ExpandableKt.Expandable(expandable, expandableControllerM4848rememberExpandableControllerARWlkTg, modifier, null, null, null, true, false, ComposableLambdaKt.rememberComposableLambda(656870507, true, privacyChipContainerKt$$ExternalSyntheticLambda3, composer, 54), composer, 114819072, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
