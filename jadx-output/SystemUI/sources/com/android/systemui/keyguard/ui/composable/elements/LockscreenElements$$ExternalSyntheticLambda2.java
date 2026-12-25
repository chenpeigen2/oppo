package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenElements$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ LockscreenElements f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ LockscreenElementContext f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LockscreenElements lockscreenElements = this.f$0;
        ContentScope contentScope = this.f$1;
        LockscreenElementContext lockscreenElementContext = this.f$2;
        Function3 function3 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).getClass();
        lockscreenElements.Elements(contentScope, lockscreenElementContext, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
