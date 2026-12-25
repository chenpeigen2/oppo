package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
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
public final class MediaElementProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardMediaViewModel.Factory mediaViewModelFactory;

    public MediaElementProvider(Context context, KeyguardMediaViewModel.Factory factory) {
        this.context = context;
        this.mediaViewModelFactory = factory;
        MediaElementProvider$$ExternalSyntheticLambda0 mediaElementProvider$$ExternalSyntheticLambda0 = new MediaElementProvider$$ExternalSyntheticLambda0(0);
        mediaElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(mediaElementProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaCarouselElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getMediaCarousel();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public MediaCarouselElement() {
            this.context = MediaElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ElementContentScope> r11, androidx.compose.runtime.Composer r12, int r13) {
            /*
                r10 = this;
                r0 = 1354812529(0x50c0cc71, float:2.587699E10)
                androidx.compose.runtime.Composer r5 = r12.startRestartGroup(r0)
                r12 = r13 & 1
                r8 = 0
                r9 = 1
                if (r12 == 0) goto Lf
                r1 = r9
                goto L10
            Lf:
                r1 = r8
            L10:
                boolean r12 = r5.shouldExecute(r1, r12)
                if (r12 == 0) goto L9d
                boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r12 == 0) goto L22
                r12 = -1
                java.lang.String r1 = "com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement (MediaElementProvider.kt:56)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r12, r1)
            L22:
                com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider r12 = com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.this
                boolean r0 = r5.changedInstance(r12)
                java.lang.Object r1 = r5.rememberedValue()
                if (r0 != 0) goto L36
                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r0 = r0.getEmpty()
                if (r1 != r0) goto L43
            L36:
                com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$$ExternalSyntheticLambda0 r1 = new com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$$ExternalSyntheticLambda0
                r1.<init>(r9)
                r1.f$0 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r5.updateRememberedValue(r1)
            L43:
                r4 = r1
                kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                r6 = 6
                r7 = 6
                java.lang.String r1 = "MediaCarouselElement"
                r2 = 0
                r3 = 0
                java.lang.Object r12 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
                com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel r12 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel) r12
                boolean r0 = r12.isMediaVisible()
                if (r0 == 0) goto L60
                boolean r0 = r12.isDozing()
                if (r0 != 0) goto L60
                r1 = r9
                goto L61
            L60:
                r1 = r8
            L61:
                androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
                androidx.compose.ui.Alignment$Vertical r0 = r0.getTop()
                r2 = 13
                r3 = 0
                androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.expandVertically$default(r3, r0, r3, r2)
                r2 = 3
                androidx.compose.animation.ExitTransition r4 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r3, r2)
                com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda1 r2 = new com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda1
                r2.<init>()
                r2.f$0 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r12 = 54
                r3 = 2023939913(0x78a2df49, float:2.6427527E34)
                androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r9, r2, r5, r12)
                r8 = 200064(0x30d80, float:2.8035E-40)
                r9 = 18
                r2 = 0
                r7 = r5
                r5 = 0
                r3 = r0
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r5 = r7
                boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r12 == 0) goto La0
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto La0
            L9d:
                r5.skipToGroupEnd()
            La0:
                androidx.compose.runtime.ScopeUpdateScope r12 = r5.endRestartGroup()
                if (r12 == 0) goto Lb7
                com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda2 r0 = new com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda2
                r0.<init>()
                r0.f$0 = r10
                r0.f$1 = r11
                r0.f$2 = r13
                java.lang.invoke.VarHandle.storeStoreFence()
                r12.updateScope(r0)
            Lb7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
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
