package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsScene extends ExclusiveActivatable implements Scene {
    public static final Companion Companion = new Companion();
    private final Lazy actionsViewModel$delegate;
    private final QuickSettingsUserActionsViewModel.Factory actionsViewModelFactory;
    public final boolean alwaysCompose;
    private final QuickSettingsSceneContentViewModel.Factory contentViewModelFactory;
    private final InteractionJankMonitor jankMonitor;
    private final SceneKey key = Scenes.QuickSettings;
    private final NotificationRulesParentViewModel.Factory notificationRulesParentViewModelFactory;
    private final dagger.Lazy notificationStackScrollView;
    private final NotificationsPlaceholderViewModel.Factory notificationsPlaceholderViewModelFactory;
    private final SaveableSession shadeSession;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class InternalScenes {
            public static final InternalScenes INSTANCE = new InternalScenes();
            private static final SceneKey QS = new SceneKey("QuickSettingsMainPanel");
            private static final SceneKey Edit = new SceneKey("QuickSettingsEditPanel");
            private static final SceneTransitions transitions = TransitionDslKt.transitions(new QuickSettingsScene$Companion$InternalScenes$$ExternalSyntheticLambda0(0));

            public static Unit $r8$lambda$CVvsJhryOmwgMTobIAXUFHEz6kY(PropertyTransformationBuilder propertyTransformationBuilder) {
                propertyTransformationBuilder.fade(Edit.getRootElementKey());
                return Unit.INSTANCE;
            }

            /* renamed from: $r8$lambda$Z_xmPxeHCWWTEpn3-1JfSiVmkmY, reason: not valid java name */
            public static Unit m6547$r8$lambda$Z_xmPxeHCWWTEpn31JfSiVmkmY(SceneTransitionsBuilder sceneTransitionsBuilder) {
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, QS, Edit, null, null, null, null, new QuickSettingsScene$Companion$InternalScenes$$ExternalSyntheticLambda0(1), 124);
                return Unit.INSTANCE;
            }

            public static Unit $r8$lambda$kBW8pz9o9IS6fVPgXKuFPOeJBLk(PropertyTransformationBuilder propertyTransformationBuilder) {
                propertyTransformationBuilder.fade(QS.getRootElementKey());
                return Unit.INSTANCE;
            }

            static {
                SceneTransitions.Companion companion = SceneTransitions.Companion;
            }

            public final SceneKey getEdit() {
                return Edit;
            }

            public final SceneKey getQS() {
                return QS;
            }

            public final SceneTransitions getTransitions() {
                return transitions;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickSettingsScene.this.onActivated(this);
        }
    }

    public QuickSettingsScene(SaveableSession saveableSession, dagger.Lazy lazy, NotificationsPlaceholderViewModel.Factory factory, QuickSettingsUserActionsViewModel.Factory factory2, QuickSettingsSceneContentViewModel.Factory factory3, NotificationRulesParentViewModel.Factory factory4, InteractionJankMonitor interactionJankMonitor) {
        this.shadeSession = saveableSession;
        this.notificationStackScrollView = lazy;
        this.notificationsPlaceholderViewModelFactory = factory;
        this.actionsViewModelFactory = factory2;
        this.contentViewModelFactory = factory3;
        this.notificationRulesParentViewModelFactory = factory4;
        this.jankMonitor = interactionJankMonitor;
        QuickSettingsScene$$ExternalSyntheticLambda0 quickSettingsScene$$ExternalSyntheticLambda0 = new QuickSettingsScene$$ExternalSyntheticLambda0(0);
        quickSettingsScene$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(quickSettingsScene$$ExternalSyntheticLambda0);
        this.userActions = getActionsViewModel().getActions();
        this.alwaysCompose = true;
    }

    private final QuickSettingsUserActionsViewModel getActionsViewModel() {
        return (QuickSettingsUserActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
    @Override // com.android.systemui.scene.ui.composable.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsScene.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public boolean getAlwaysCompose() {
        return this.alwaysCompose;
    }

    @Override // com.android.systemui.scene.ui.composable.Scene
    public SceneKey getKey() {
        return this.key;
    }

    @Override // com.android.systemui.scene.ui.composable.Scene, com.android.systemui.scene.ui.composable.ActionableContent
    public Flow getUserActions() {
        return this.userActions;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.ui.composable.QuickSettingsScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1 r0 = (com.android.systemui.qs.ui.composable.QuickSettingsScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1 r0 = new com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
