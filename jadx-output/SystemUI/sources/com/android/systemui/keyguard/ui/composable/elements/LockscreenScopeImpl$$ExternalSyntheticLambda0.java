package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.BaseContentScope;
import com.android.compose.animation.scene.ElementScope;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementScopeImpl;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenScopeImpl$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LockscreenScopeImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = this.f$0;
                LockscreenScopeImpl lockscreenScopeImpl = (LockscreenScopeImpl) this.f$1;
                ElementScope elementScope = (ElementScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int i = LockscreenScopeImpl.$r8$clinit;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(elementScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2024247474, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.MovableElement.<anonymous> (LockscreenScopeImpl.kt:71)");
                    }
                    function3.invoke(lockscreenScopeImpl.new ElementScopeImpl(elementScope), composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                Function3 function32 = this.f$0;
                LockscreenScopeImpl lockscreenScopeImpl2 = (LockscreenScopeImpl) this.f$1;
                ElementScope elementScope2 = (ElementScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int i2 = LockscreenScopeImpl.$r8$clinit;
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(elementScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(755103948, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementWithValues.<anonymous> (LockscreenScopeImpl.kt:62)");
                    }
                    function32.invoke(lockscreenScopeImpl2.new ElementScopeImpl(elementScope2), composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                Function3 function33 = this.f$0;
                LockscreenScope.LockscreenScopeFactory lockscreenScopeFactory = (LockscreenScope.LockscreenScopeFactory) this.f$1;
                BaseContentScope baseContentScope = (BaseContentScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? composer3.changed(baseContentScope) : composer3.changedInstance(baseContentScope) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1865120978, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl.ElementScopeImpl.content.<anonymous> (LockscreenScopeImpl.kt:91)");
                    }
                    function33.invoke(lockscreenScopeFactory.create(baseContentScope), composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
