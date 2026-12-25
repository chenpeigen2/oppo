package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.content.Context;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackedMobileBindableIcon implements BindableIcon {
    private final ModernStatusBarViewCreator initializer;
    public final boolean shouldBindIcon;
    private final String slot;

    public StackedMobileBindableIcon(Context context, Lazy lazy, Lazy lazy2, StackedMobileIconViewModelImpl.Factory factory, StackedMobileIconViewModelKairos.Factory factory2) {
        this.slot = context.getString(17042164);
        StackedMobileBindableIcon$initializer$1 stackedMobileBindableIcon$initializer$1 = new StackedMobileBindableIcon$initializer$1();
        stackedMobileBindableIcon$initializer$1.this$0 = this;
        stackedMobileBindableIcon$initializer$1.$mobileIconsViewModel = lazy;
        stackedMobileBindableIcon$initializer$1.$mobileIconsViewModelKairos = lazy2;
        stackedMobileBindableIcon$initializer$1.$viewModelFactory = factory;
        stackedMobileBindableIcon$initializer$1.$kairosViewModelFactory = factory2;
        VarHandle.storeStoreFence();
        this.initializer = stackedMobileBindableIcon$initializer$1;
        this.shouldBindIcon = true;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public ModernStatusBarViewCreator getInitializer() {
        return this.initializer;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public boolean getShouldBindIcon() {
        return this.shouldBindIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public String getSlot() {
        return this.slot;
    }
}
