package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.ElementKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Bouncer$Elements {
    public static final Bouncer$Elements INSTANCE = new Bouncer$Elements();
    private static final ElementKey Root = new ElementKey("BouncerRoot", null, null, false, 14, null);
    private static final ElementKey Background = new ElementKey("BouncerBackground", null, null, false, 14, null);
    private static final ElementKey Content = new ElementKey("BouncerContent", null, null, false, 14, null);

    public final ElementKey getBackground() {
        return Background;
    }

    public final ElementKey getContent() {
        return Content;
    }

    public final ElementKey getRoot() {
        return Root;
    }
}
