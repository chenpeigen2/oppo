package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel;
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
public final class ShadeScene extends ExclusiveActivatable implements Scene {
    public static final Companion Companion = new Companion();
    private final Lazy actionsViewModel$delegate;
    private final ShadeUserActionsViewModel.Factory actionsViewModelFactory;
    public final boolean alwaysCompose;
    private final ShadeSceneContentViewModel.Factory contentViewModelFactory;
    private final InteractionJankMonitor jankMonitor;
    private final SceneKey key = Scenes.Shade;
    private final NotificationRulesParentViewModel.Factory notificationRulesParentViewModelFactory;
    private final dagger.Lazy notificationStackScrollView;
    private final NotificationsPlaceholderViewModel.Factory notificationsPlaceholderViewModelFactory;
    private final SaveableSession shadeSession;
    private final Flow userActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SplitShadeInternalScenes {
            public static final SplitShadeInternalScenes INSTANCE = new SplitShadeInternalScenes();
            private static final SceneKey QS = new SceneKey("QuickSettingsMainPanel");
            private static final SceneKey Edit = new SceneKey("QuickSettingsEditPanel");
            private static final SceneTransitions transitions = TransitionDslKt.transitions(new ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0(0));

            public static Unit $r8$lambda$6Orm49QPr9BegnXPLIbRHK6gorM(PropertyTransformationBuilder propertyTransformationBuilder) {
                propertyTransformationBuilder.fade(QS.getRootElementKey());
                return Unit.INSTANCE;
            }

            public static Unit $r8$lambda$W6vyNOgHAhOKmFw4ySUMNmeQjuM(SceneTransitionsBuilder sceneTransitionsBuilder) {
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, QS, Edit, null, null, null, null, new ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0(1), 124);
                return Unit.INSTANCE;
            }

            public static Unit $r8$lambda$f2FZLyUnzncp9z1L68TaGd4phlI(PropertyTransformationBuilder propertyTransformationBuilder) {
                propertyTransformationBuilder.fade(Edit.getRootElementKey());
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
    /* renamed from: com.android.systemui.shade.ui.composable.ShadeScene$onActivated$1, reason: invalid class name */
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
            return ShadeScene.this.onActivated(this);
        }
    }

    public ShadeScene(SaveableSession saveableSession, dagger.Lazy lazy, ShadeUserActionsViewModel.Factory factory, ShadeSceneContentViewModel.Factory factory2, NotificationsPlaceholderViewModel.Factory factory3, NotificationRulesParentViewModel.Factory factory4, InteractionJankMonitor interactionJankMonitor) {
        this.shadeSession = saveableSession;
        this.notificationStackScrollView = lazy;
        this.actionsViewModelFactory = factory;
        this.contentViewModelFactory = factory2;
        this.notificationsPlaceholderViewModelFactory = factory3;
        this.notificationRulesParentViewModelFactory = factory4;
        this.jankMonitor = interactionJankMonitor;
        ShadeScene$$ExternalSyntheticLambda0 shadeScene$$ExternalSyntheticLambda0 = new ShadeScene$$ExternalSyntheticLambda0(2);
        shadeScene$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.actionsViewModel$delegate = LazyKt__LazyJVMKt.lazy(shadeScene$$ExternalSyntheticLambda0);
        this.userActions = getActionsViewModel().getActions();
        this.alwaysCompose = true;
    }

    private final ShadeUserActionsViewModel getActionsViewModel() {
        return (ShadeUserActionsViewModel) this.actionsViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    @Override // com.android.systemui.scene.ui.composable.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.compose.animation.scene.ContentScope r12, androidx.compose.ui.Modifier r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeScene.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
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
            boolean r0 = r6 instanceof com.android.systemui.shade.ui.composable.ShadeScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shade.ui.composable.ShadeScene$onActivated$1 r0 = (com.android.systemui.shade.ui.composable.ShadeScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.ui.composable.ShadeScene$onActivated$1 r0 = new com.android.systemui.shade.ui.composable.ShadeScene$onActivated$1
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
            com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel r5 = r5.getActionsViewModel()
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
