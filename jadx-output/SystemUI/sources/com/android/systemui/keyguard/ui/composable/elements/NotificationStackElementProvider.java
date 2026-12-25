package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationStackElementProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;
    private final dagger.Lazy stackScrollView;
    private final NotificationsPlaceholderViewModel.Factory viewModelFactory;

    public NotificationStackElementProvider(Context context, dagger.Lazy lazy, NotificationsPlaceholderViewModel.Factory factory, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, NotificationStackScrollLayout notificationStackScrollLayout, SharedNotificationContainerBinder sharedNotificationContainerBinder) {
        this.context = context;
        this.stackScrollView = lazy;
        this.viewModelFactory = factory;
        NotificationStackElementProvider$$ExternalSyntheticLambda0 notificationStackElementProvider$$ExternalSyntheticLambda0 = new NotificationStackElementProvider$$ExternalSyntheticLambda0(0);
        notificationStackElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(notificationStackElementProvider$$ExternalSyntheticLambda0);
        if (!Intrinsics.areEqual(notificationStackScrollLayout.getParent(), sharedNotificationContainer)) {
            ViewParent parent = notificationStackScrollLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(notificationStackScrollLayout);
            }
            sharedNotificationContainer.addNotificationStackScrollLayout(notificationStackScrollLayout);
        }
        sharedNotificationContainerBinder.bind(sharedNotificationContainer, sharedNotificationContainerViewModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NotificationStack(com.android.compose.animation.scene.ContentScope r10, com.android.compose.animation.scene.SceneTransitionLayoutState r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            r9 = this;
            r0 = 185599042(0xb100442, float:2.7736594E-32)
            androidx.compose.runtime.Composer r5 = r13.startRestartGroup(r0)
            boolean r13 = r5.changed(r10)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r14 = r5.changed(r11)
            if (r14 == 0) goto L1a
            r14 = 32
            goto L1c
        L1a:
            r14 = 16
        L1c:
            r13 = r13 | r14
            r13 = r13 | 384(0x180, float:5.38E-43)
            boolean r14 = r5.changedInstance(r9)
            if (r14 == 0) goto L28
            r14 = 2048(0x800, float:2.87E-42)
            goto L2a
        L28:
            r14 = 1024(0x400, float:1.435E-42)
        L2a:
            r13 = r13 | r14
            r14 = r13 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            r8 = 1
            if (r14 == r1) goto L34
            r14 = r8
            goto L35
        L34:
            r14 = 0
        L35:
            r1 = r13 & 1
            boolean r14 = r5.shouldExecute(r14, r1)
            if (r14 == 0) goto La4
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L4b
            r14 = -1
            java.lang.String r1 = "com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationStack (NotificationStackElementProvider.kt:93)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r14, r1)
        L4b:
            dagger.Lazy r14 = r9.stackScrollView
            java.lang.Object r14 = r14.get()
            com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r14 = (com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView) r14
            boolean r0 = r5.changedInstance(r9)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L65
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L72
        L65:
            com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda0 r1 = new com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda0
            r1.<init>(r8)
            r1.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r1)
        L72:
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 6
            r7 = 6
            java.lang.String r1 = "Notifications"
            r2 = 0
            r3 = 0
            java.lang.Object r0 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
            r4 = r0
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r4 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel) r4
            r0 = 0
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r12, r0, r8, r1)
            r1 = r13 & 14
            int r13 = r13 << 3
            r13 = r13 & 896(0x380, float:1.256E-42)
            r7 = r1 | r13
            r8 = 0
            r1 = r10
            r3 = r11
            r2 = r14
            r6 = r5
            r5 = r0
            com.android.systemui.notifications.ui.composable.NotificationsKt.ConstrainedNotificationStack(r1, r2, r3, r4, r5, r6, r7, r8)
            r5 = r6
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La9
        La4:
            r1 = r10
            r3 = r11
            r5.skipToGroupEnd()
        La9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto Lc2
            com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda2 r11 = new com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda2
            r11.<init>()
            r11.f$0 = r9
            r11.f$1 = r1
            r11.f$2 = r3
            r11.f$3 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationStack(com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.SceneTransitionLayoutState, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Notifications.INSTANCE.getStack();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public NotificationElement() {
            this.context = NotificationStackElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(684867818);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(684867818, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationElement.LockscreenElement (NotificationStackElementProvider.kt:66)");
                }
                NotificationStackElementProvider.this.NotificationStack((ContentScope) lockscreenScope.getContentScope(), lockscreenScope.getSceneContainerLayoutState(), null, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                NotificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0 notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0 = new NotificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0();
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0);
            }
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
