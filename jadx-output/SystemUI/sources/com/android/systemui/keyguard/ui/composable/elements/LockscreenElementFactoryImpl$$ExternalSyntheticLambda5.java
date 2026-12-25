package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementScope;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseLockscreenElement f$0;

    public /* synthetic */ LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        int i2 = 3;
        int i3 = 2;
        BaseLockscreenElement baseLockscreenElement = this.f$0;
        switch (i) {
            case 0:
                ElementScope elementScope = (ElementScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(elementScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1584677221, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:66)");
                    }
                    LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 lockscreenElementFactoryImpl$$ExternalSyntheticLambda5 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(i2);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda5.f$0 = baseLockscreenElement;
                    VarHandle.storeStoreFence();
                    elementScope.content(ComposableLambdaKt.rememberComposableLambda(-140062086, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda5, composer, 54), composer, ((iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                ElementScope elementScope2 = (ElementScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(elementScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1992890780, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:71)");
                    }
                    LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 lockscreenElementFactoryImpl$$ExternalSyntheticLambda52 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(i3);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda52.f$0 = baseLockscreenElement;
                    VarHandle.storeStoreFence();
                    elementScope2.content(ComposableLambdaKt.rememberComposableLambda(-1265080859, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda52, composer2, 54), composer2, ((iIntValue2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            case 2:
                LockscreenScope<? extends ElementContentScope> lockscreenScope = (LockscreenScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(lockscreenScope) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1265080859, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:71)");
                    }
                    ((LockscreenElement) baseLockscreenElement).LockscreenElement(lockscreenScope, composer3, iIntValue3 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
            default:
                LockscreenScope<? extends MovableElementContentScope> lockscreenScope2 = (LockscreenScope) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= composer4.changed(lockscreenScope2) ? 4 : 2;
                }
                if (composer4.shouldExecute((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-140062086, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:66)");
                    }
                    ((MovableLockscreenElement) baseLockscreenElement).LockscreenElement(lockscreenScope2, composer4, iIntValue4 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
