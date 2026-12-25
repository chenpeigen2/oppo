package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenLowerRegionElementProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardQuickAffordancesCombinedViewModel quickAffordancesCombinedViewModel;
    private final LockscreenLowerRegionViewModel.Factory viewModelFactory;

    public LockscreenLowerRegionElementProvider(Context context, LockscreenLowerRegionViewModel.Factory factory, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel) {
        this.context = context;
        this.viewModelFactory = factory;
        this.quickAffordancesCombinedViewModel = keyguardQuickAffordancesCombinedViewModel;
        LockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0 lockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0 = new LockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0(0);
        lockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(lockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LowerRegionElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Region.INSTANCE.getLower();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public LowerRegionElement() {
            this.context = LockscreenLowerRegionElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ElementContentScope> r24, androidx.compose.runtime.Composer r25, int r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 483
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider.LowerRegionElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x0134  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void ShortcutElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r41, com.android.compose.animation.scene.Key r42, com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel r43, androidx.compose.runtime.Composer r44, int r45) {
            /*
                Method dump skipped, instructions count: 398
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider.LowerRegionElement.ShortcutElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, com.android.compose.animation.scene.Key, com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
