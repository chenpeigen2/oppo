package com.oplus.systemui.keyboardshortcuts;

import com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx;
import com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.OplusKeyboardShortcutsExImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyboardShortcutsDependencyExImpl extends OplusKeyboardShortcutsDependencyEx {
    private final Lazy keyboardShortcutsEx$delegate;
    private final Lazy keyboardShortcutsGuideEx$delegate;
    private dagger.Lazy oplusKeyboardShortcutsEx;
    private dagger.Lazy phoneKeyboardShortcutsGuideEx;
    private dagger.Lazy tabletKeyboardShortcutsGuideEx;

    public static KeyboardShortcutsEx $r8$lambda$AXa44E4anFwGAbV7wu4z4tLyUvc(OplusKeyboardShortcutsDependencyExImpl oplusKeyboardShortcutsDependencyExImpl) {
        OplusKeyboardShortcutsExImpl oplusKeyboardShortcutsExImpl;
        dagger.Lazy lazy = oplusKeyboardShortcutsDependencyExImpl.oplusKeyboardShortcutsEx;
        return (lazy == null || (oplusKeyboardShortcutsExImpl = (OplusKeyboardShortcutsExImpl) lazy.get()) == null) ? super.getKeyboardShortcutsEx() : oplusKeyboardShortcutsExImpl;
    }

    public static KeyboardShortcutsGuideEx $r8$lambda$kR6v_GZZ1St7ENraoNnRJSmumx8(OplusKeyboardShortcutsDependencyExImpl oplusKeyboardShortcutsDependencyExImpl) {
        KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl;
        OplusTabletKeyboardShortcutsGuideExImpl oplusTabletKeyboardShortcutsGuideExImpl;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            dagger.Lazy lazy = oplusKeyboardShortcutsDependencyExImpl.tabletKeyboardShortcutsGuideEx;
            return (lazy == null || (oplusTabletKeyboardShortcutsGuideExImpl = (OplusTabletKeyboardShortcutsGuideExImpl) lazy.get()) == null) ? super.getKeyboardShortcutsGuideEx() : oplusTabletKeyboardShortcutsGuideExImpl;
        }
        dagger.Lazy lazy2 = oplusKeyboardShortcutsDependencyExImpl.phoneKeyboardShortcutsGuideEx;
        return (lazy2 == null || (keyboardShortcutsGuideExImpl = (KeyboardShortcutsGuideExImpl) lazy2.get()) == null) ? super.getKeyboardShortcutsGuideEx() : keyboardShortcutsGuideExImpl;
    }

    public OplusKeyboardShortcutsDependencyExImpl() {
        OplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0 = new OplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0(0);
        oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardShortcutsEx$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0);
        OplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda02 = new OplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda0(1);
        oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardShortcutsGuideEx$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyboardShortcutsDependencyExImpl$$ExternalSyntheticLambda02);
    }

    @Override // com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx
    public KeyboardShortcutsEx getKeyboardShortcutsEx() {
        return (KeyboardShortcutsEx) this.keyboardShortcutsEx$delegate.getValue();
    }

    @Override // com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx
    public KeyboardShortcutsGuideEx getKeyboardShortcutsGuideEx() {
        return (KeyboardShortcutsGuideEx) this.keyboardShortcutsGuideEx$delegate.getValue();
    }

    public final dagger.Lazy getOplusKeyboardShortcutsEx() {
        return this.oplusKeyboardShortcutsEx;
    }

    public final dagger.Lazy getPhoneKeyboardShortcutsGuideEx() {
        return this.phoneKeyboardShortcutsGuideEx;
    }

    public final dagger.Lazy getTabletKeyboardShortcutsGuideEx() {
        return this.tabletKeyboardShortcutsGuideEx;
    }

    public final void setOplusKeyboardShortcutsEx(dagger.Lazy lazy) {
        this.oplusKeyboardShortcutsEx = lazy;
    }

    public final void setPhoneKeyboardShortcutsGuideEx(dagger.Lazy lazy) {
        this.phoneKeyboardShortcutsGuideEx = lazy;
    }

    public final void setTabletKeyboardShortcutsGuideEx(dagger.Lazy lazy) {
        this.tabletKeyboardShortcutsGuideEx = lazy;
    }
}
