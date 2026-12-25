package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.Key;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenElements$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ LockscreenElements f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ Key f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ LockscreenElementContext f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LockscreenElements lockscreenElements = this.f$0;
        ContentScope contentScope = this.f$1;
        Key key = this.f$2;
        Modifier modifier = this.f$3;
        LockscreenElementContext lockscreenElementContext = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).getClass();
        lockscreenElements.LockscreenElement(contentScope, key, modifier, lockscreenElementContext, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
