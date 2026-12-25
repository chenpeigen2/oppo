package com.android.systemui.scene.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.lifecycle.Activatable;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Scene extends Activatable, ActionableContent {
    void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i);

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    boolean getAlwaysCompose();

    SceneKey getKey();

    @Override // com.android.systemui.scene.ui.composable.ActionableContent
    /* synthetic */ Flow getUserActions();
}
