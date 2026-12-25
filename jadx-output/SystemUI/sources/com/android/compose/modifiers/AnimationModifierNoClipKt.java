package com.android.compose.modifiers;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimationModifierNoClipKt {
    public static final Modifier animateContentSizeNoClip(Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function2 function2) {
        return modifier.then(new SizeAnimationModifierElement(finiteAnimationSpec, Alignment.Companion.getTopStart(), function2));
    }

    public static final Modifier animateContentSizeNoClip(Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, Function2 function2) {
        return modifier.then(new SizeAnimationModifierElement(finiteAnimationSpec, alignment, function2));
    }
}
