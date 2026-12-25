package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.ShortcutElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShortcutElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        LockscreenElementKeys.Shortcuts shortcuts = LockscreenElementKeys.Shortcuts.INSTANCE;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ShortcutElementProvider.ShortcutElement[]{shortcutElementProvider.new ShortcutElement(shortcuts.getStart(), true), shortcutElementProvider.new ShortcutElement(shortcuts.getEnd(), false)});
    }
}
