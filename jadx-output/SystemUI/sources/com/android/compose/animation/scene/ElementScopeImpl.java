package com.android.compose.animation.scene;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.content.Content;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementScopeImpl extends BaseElementScope {
    private final BoxScope boxScope;
    private final ElementScopeImpl$contentScope$1 contentScope;
    private final ContentScope delegateContentScope;

    public ElementScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ElementKey elementKey, Content content, ContentScope contentScope, BoxScope boxScope) {
        super(sceneTransitionLayoutImpl, elementKey, content);
        this.delegateContentScope = contentScope;
        this.boxScope = boxScope;
        ElementScopeImpl$contentScope$1 elementScopeImpl$contentScope$1 = new ElementScopeImpl$contentScope$1();
        elementScopeImpl$contentScope$1.$$delegate_0 = contentScope;
        elementScopeImpl$contentScope$1.$$delegate_1 = boxScope;
        VarHandle.storeStoreFence();
        this.contentScope = elementScopeImpl$contentScope$1;
    }

    @Override // com.android.compose.animation.scene.ElementScope
    public void content(Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-287752929);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-287752929, i2, -1, "com.android.compose.animation.scene.ElementScopeImpl.content (MovableElement.kt:128)");
            }
            function3.invoke(this.contentScope, composerStartRestartGroup, Integer.valueOf((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ElementScopeImpl$$ExternalSyntheticLambda0 elementScopeImpl$$ExternalSyntheticLambda0 = new ElementScopeImpl$$ExternalSyntheticLambda0();
            elementScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
            elementScopeImpl$$ExternalSyntheticLambda0.f$1 = function3;
            elementScopeImpl$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(elementScopeImpl$$ExternalSyntheticLambda0);
        }
    }
}
