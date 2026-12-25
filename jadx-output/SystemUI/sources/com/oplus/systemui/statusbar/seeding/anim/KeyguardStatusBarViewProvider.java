package com.oplus.systemui.statusbar.seeding.anim;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStatusBarViewProvider implements IStatusBarViewProvider {
    private final Lazy endAreaContent$delegate;
    private final Lazy startAreaContent$delegate;
    private final ViewGroup statusBarContent;

    public KeyguardStatusBarViewProvider(ViewGroup viewGroup) {
        this.statusBarContent = viewGroup;
        KeyguardStatusBarViewProvider$$ExternalSyntheticLambda0 keyguardStatusBarViewProvider$$ExternalSyntheticLambda0 = new KeyguardStatusBarViewProvider$$ExternalSyntheticLambda0(0);
        keyguardStatusBarViewProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.startAreaContent$delegate = LazyKt__LazyJVMKt.lazy(keyguardStatusBarViewProvider$$ExternalSyntheticLambda0);
        KeyguardStatusBarViewProvider$$ExternalSyntheticLambda0 keyguardStatusBarViewProvider$$ExternalSyntheticLambda02 = new KeyguardStatusBarViewProvider$$ExternalSyntheticLambda0(1);
        keyguardStatusBarViewProvider$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.endAreaContent$delegate = LazyKt__LazyJVMKt.lazy(keyguardStatusBarViewProvider$$ExternalSyntheticLambda02);
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider
    public /* bridge */ /* synthetic */ List endAreaIcons() {
        return super.endAreaIcons();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider
    public ViewGroup getEndAreaContent() {
        return (ViewGroup) this.endAreaContent$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider
    public ViewGroup getStartAreaContent() {
        return (ViewGroup) this.startAreaContent$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider
    public ViewGroup getStatusBarContent() {
        return this.statusBarContent;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider
    public /* bridge */ /* synthetic */ List startAreaIcons() {
        return super.startAreaIcons();
    }
}
