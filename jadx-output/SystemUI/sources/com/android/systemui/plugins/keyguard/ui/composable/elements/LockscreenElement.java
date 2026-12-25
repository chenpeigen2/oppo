package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.annotation.SuppressLint;
import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.SimpleProperty;
import com.android.systemui.plugins.annotations.ThrowsOnFailure;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface LockscreenElement extends BaseLockscreenElement {
    @SuppressLint({"NotConstructor"})
    @ThrowsOnFailure
    void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i);

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    @SimpleProperty
    ElementKey getKey();
}
