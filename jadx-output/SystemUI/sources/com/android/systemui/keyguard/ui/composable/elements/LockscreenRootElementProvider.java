package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel;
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
public final class LockscreenRootElementProvider implements LockscreenElementProvider {
    private final AodBurnInViewModel aodBurnInViewModel;
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final LockscreenRootViewModel.Factory viewModelFactory;

    public LockscreenRootElementProvider(Context context, LockscreenRootViewModel.Factory factory, AodBurnInViewModel aodBurnInViewModel, KeyguardClockViewModel keyguardClockViewModel) {
        this.context = context;
        this.viewModelFactory = factory;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.keyguardClockViewModel = keyguardClockViewModel;
        LockscreenRootElementProvider$$ExternalSyntheticLambda0 lockscreenRootElementProvider$$ExternalSyntheticLambda0 = new LockscreenRootElementProvider$$ExternalSyntheticLambda0(0);
        lockscreenRootElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(lockscreenRootElementProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RootElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getRoot();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public RootElement() {
            this.context = LockscreenRootElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ElementContentScope> r12, androidx.compose.runtime.Composer r13, int r14) {
            /*
                r11 = this;
                r0 = -879646773(0xffffffffcb91a7cb, float:-1.909135E7)
                androidx.compose.runtime.Composer r4 = r13.startRestartGroup(r0)
                r13 = r14 & 6
                r8 = 2
                if (r13 != 0) goto L17
                boolean r13 = r4.changed(r12)
                if (r13 == 0) goto L14
                r13 = 4
                goto L15
            L14:
                r13 = r8
            L15:
                r13 = r13 | r14
                goto L18
            L17:
                r13 = r14
            L18:
                r1 = r13 & 3
                r9 = 0
                r10 = 1
                if (r1 == r8) goto L20
                r1 = r10
                goto L21
            L20:
                r1 = r9
            L21:
                r2 = r13 & 1
                boolean r1 = r4.shouldExecute(r1, r2)
                if (r1 == 0) goto Lc1
                boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r1 == 0) goto L35
                r1 = -1
                java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.RootElement.LockscreenElement (LockscreenRootElementProvider.kt:78)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r1, r2)
            L35:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider r13 = com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.this
                boolean r0 = r4.changedInstance(r13)
                java.lang.Object r1 = r4.rememberedValue()
                if (r0 != 0) goto L49
                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r0 = r0.getEmpty()
                if (r1 != r0) goto L56
            L49:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$$ExternalSyntheticLambda0 r1 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$$ExternalSyntheticLambda0
                r1.<init>(r10)
                r1.f$0 = r13
                java.lang.invoke.VarHandle.storeStoreFence()
                r4.updateRememberedValue(r1)
            L56:
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                r6 = 6
                r7 = 6
                r5 = r4
                r4 = r1
                java.lang.String r1 = "LockscreenRoot-viewModel"
                r2 = 0
                r3 = 0
                java.lang.Object r0 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
                com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel r0 = (com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel) r0
                com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel r1 = com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.access$getAodBurnInViewModel$p(r13)
                boolean r2 = r5.changedInstance(r0)
                java.lang.Object r3 = r5.rememberedValue()
                if (r2 != 0) goto L7c
                androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r2 = r2.getEmpty()
                if (r3 != r2) goto L89
            L7c:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$$ExternalSyntheticLambda0 r3 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$$ExternalSyntheticLambda0
                r3.<init>(r8)
                r3.f$0 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r5.updateRememberedValue(r3)
            L89:
                kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
                com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel r13 = com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.access$getKeyguardClockViewModel$p(r13)
                com.android.systemui.keyguard.ui.composable.BurnInTracker r13 = com.android.systemui.keyguard.ui.composable.BurnInTrackerKt.trackBurnInParameters(r1, r3, r13, r5, r9)
                com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel$Factory r1 = r0.getTouchHandlingFactory()
                com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda2 r2 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda2
                r2.<init>()
                r2.f$0 = r12
                r2.f$1 = r0
                r2.f$2 = r13
                java.lang.invoke.VarHandle.storeStoreFence()
                r13 = 54
                r0 = -1936270255(0xffffffff8c96dc51, float:-2.3243757E-31)
                androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r10, r2, r5, r13)
                r4 = r5
                r5 = 384(0x180, float:5.38E-43)
                r6 = 2
                r2 = 0
                com.android.systemui.keyguard.ui.composable.LockscreenTouchHandlingKt.LockscreenTouchHandling(r1, r2, r3, r4, r5, r6)
                r5 = r4
                boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r13 == 0) goto Lc5
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto Lc5
            Lc1:
                r5 = r4
                r5.skipToGroupEnd()
            Lc5:
                androidx.compose.runtime.ScopeUpdateScope r13 = r5.endRestartGroup()
                if (r13 == 0) goto Ldc
                com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda3 r0 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda3
                r0.<init>()
                r0.f$0 = r11
                r0.f$1 = r12
                r0.f$2 = r14
                java.lang.invoke.VarHandle.storeStoreFence()
                r13.updateScope(r0)
            Ldc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.RootElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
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
