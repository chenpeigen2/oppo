package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.Context;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDozingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OffToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ToAodEndStateTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ToDozingEndStateTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ToLockscreenEndStateTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.notifications.ui.NotificationPlaceholderStateStorage;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.state.ObservableState;
import com.android.systemui.util.state.SynchronouslyObservableState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.oplus.effectengine.blur.BlurConstantsKt;
import com.oplus.systemui.notification.container.OplusNotificationContainerEx;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainerViewModel extends FlowDumperImpl {
    public static final Companion Companion = new Companion();
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final Flow alphaForShadeAndQsExpansion;
    private final TableLogBuffer alphaTableLogger;
    private final AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel;
    private final AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel;
    private final AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel;
    private final AodToGoneTransitionViewModel aodToGoneTransitionViewModel;
    private final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    private final AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel;
    private final AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel;
    private final Flow availableHeight;
    private final BlurConfig blurConfig;
    private final Flow blurRadius;
    private final Flow bouncerOverlayNotificationAlpha;
    private final Lazy bounds$delegate;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final Flow configurationBasedDimensions;
    private final ObservableState containerScale;
    private final Context context;
    private final DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel;
    private final DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel;
    private final DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel;
    private final DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel;
    private final DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel;
    private final Flow glanceableHubAlpha;
    private final GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel;
    private final GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel;
    private final GoneToAodTransitionViewModel goneToAodTransitionViewModel;
    private final GoneToDozingTransitionViewModel goneToDozingTransitionViewModel;
    private final GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel;
    private final GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel;
    private final SharedNotificationContainerInteractor interactor;
    private final StateFlow isAnyExpanded;
    private final Flow isDreamingWithoutShade;
    private final Flow isOnAnyBouncer;
    private final Flow isOnGlanceableHub;
    private final Flow isOnGlanceableHubWithoutShade;
    private final Flow isOnLockscreen;
    private final StateFlow isOnLockscreenWithoutShade;
    private final Flow isShadeLocked;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final dagger.Lazy largeScreenHeaderHelperLazy;
    private final LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel;
    private final LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel;
    private final LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel;
    private final LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel;
    private final LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel;
    private final MediaDataManager mediaDataManager;
    private final OccludedToAodTransitionViewModel occludedToAodTransitionViewModel;
    private final OccludedToGoneTransitionViewModel occludedToGoneTransitionViewModel;
    private final OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel;
    private final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;
    private final dagger.Lazy oplusNotificationContainerEx;
    private final Flow paddingTopDimen;
    private final StateFlow panelAlpha;
    private final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    private final PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel;
    private final Set<PrimaryBouncerTransition> primaryBouncerTransitions;
    private final SceneInteractor sceneInteractor;
    private final Flow shadeCollapseFadeIn;
    private final ShadeInteractor shadeInteractor;
    private final ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel;
    private final ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel;
    private final ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel;
    private final StateFlow topPosition;
    private final Flow translationX;
    private final Flow translationY;
    private final Flow viewScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getPUSHBACK_SCALE$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ConfigurationBasedDimensions {
        private final HorizontalPosition horizontalPosition;
        public final int marginBottom;
        public final int marginEnd;
        public final int marginStart;
        public final int marginTop;

        public ConfigurationBasedDimensions(HorizontalPosition horizontalPosition, int i, int i2, int i3, int i4) {
            this.horizontalPosition = horizontalPosition;
            this.marginStart = i;
            this.marginTop = i2;
            this.marginEnd = i3;
            this.marginBottom = i4;
        }

        public final HorizontalPosition component1() {
            return this.horizontalPosition;
        }

        public final ConfigurationBasedDimensions copy(HorizontalPosition horizontalPosition, int i, int i2, int i3, int i4) {
            return new ConfigurationBasedDimensions(horizontalPosition, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return Intrinsics.areEqual(this.horizontalPosition, configurationBasedDimensions.horizontalPosition) && this.marginStart == configurationBasedDimensions.marginStart && this.marginTop == configurationBasedDimensions.marginTop && this.marginEnd == configurationBasedDimensions.marginEnd && this.marginBottom == configurationBasedDimensions.marginBottom;
        }

        public final HorizontalPosition getHorizontalPosition() {
            return this.horizontalPosition;
        }

        public final int getMarginBottom() {
            return this.marginBottom;
        }

        public final int getMarginEnd() {
            return this.marginEnd;
        }

        public final int getMarginStart() {
            return this.marginStart;
        }

        public final int getMarginTop() {
            return this.marginTop;
        }

        public final int hashCode() {
            return Integer.hashCode(this.marginBottom) + MonoSpline$$ExternalSyntheticOutline0.m(this.marginEnd, MonoSpline$$ExternalSyntheticOutline0.m(this.marginTop, MonoSpline$$ExternalSyntheticOutline0.m(this.marginStart, this.horizontalPosition.hashCode() * 31, 31), 31), 31);
        }

        public String toString() {
            HorizontalPosition horizontalPosition = this.horizontalPosition;
            StringBuilder sb = new StringBuilder("ConfigurationBasedDimensions(horizontalPosition=");
            sb.append(horizontalPosition);
            sb.append(", marginStart=");
            sb.append(this.marginStart);
            sb.append(", marginTop=");
            RectList$$ExternalSyntheticOutline0.m(this.marginTop, this.marginEnd, ", marginEnd=", ", marginBottom=", sb);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.marginBottom, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DiffableAlpha implements Diffable {
        public final float alpha;
        private final String columnName;
        private final String source;

        public DiffableAlpha(float f, String str, String str2) {
            this.alpha = f;
            this.columnName = str;
            this.source = str2;
        }

        private final String getDescription() {
            boolean zAreEqual = Intrinsics.areEqual(this.source, "");
            float f = this.alpha;
            if (zAreEqual) {
                return String.valueOf(f);
            }
            return f + " [" + this.source + "]";
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final String getColumnName() {
            return this.columnName;
        }

        public final String getSource() {
            return this.source;
        }

        @Override // com.android.systemui.log.table.Diffable
        public void logDiffs(DiffableAlpha diffableAlpha, TableRowLogger tableRowLogger) {
            float f = diffableAlpha.alpha;
            float f2 = this.alpha;
            if ((f2 != f && (f2 == 0.0f || f2 == 1.0f || f == 0.0f || f == 1.0f)) || !Intrinsics.areEqual(this.source, diffableAlpha.source)) {
                tableRowLogger.logChange(this.columnName, getDescription());
            }
        }

        @Override // com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface HorizontalPosition {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class EdgeToEdge implements HorizontalPosition {
            public static final EdgeToEdge INSTANCE = new EdgeToEdge();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof EdgeToEdge);
            }

            public final int hashCode() {
                return 174599778;
            }

            public String toString() {
                return "EdgeToEdge";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MiddleToEdge implements HorizontalPosition {
            public final int maxWidth;

            public MiddleToEdge(int i) {
                this.maxWidth = i;
            }

            public final MiddleToEdge copy(int i) {
                return new MiddleToEdge(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MiddleToEdge) && this.maxWidth == ((MiddleToEdge) obj).maxWidth;
            }

            public final int getMaxWidth() {
                return this.maxWidth;
            }

            public final int hashCode() {
                return Integer.hashCode(this.maxWidth);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.maxWidth, "MiddleToEdge(maxWidth=", ")");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$isOnGlanceableHubWithoutShade$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$isOnLockscreenWithoutShade$1, reason: invalid class name and case insensitive filesystem */
    final class C16481 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C16481 c16481 = new C16481(3, (Continuation) obj3);
            c16481.Z$0 = zBooleanValue;
            c16481.Z$1 = zBooleanValue2;
            return c16481.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SharedNotificationContainerViewModel(SharedNotificationContainerInteractor sharedNotificationContainerInteractor, DumpManager dumpManager, CoroutineScope coroutineScope, Context context, ConfigurationInteractor configurationInteractor, CommunalInteractor communalInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, SceneInteractor sceneInteractor, BouncerInteractor bouncerInteractor, ShadeModeInteractor shadeModeInteractor, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel, AodToGoneTransitionViewModel aodToGoneTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel, AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel, DozingToGlanceableHubTransitionViewModel dozingToGlanceableHubTransitionViewModel, DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToGoneTransitionViewModel occludedToGoneTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel, Set<PrimaryBouncerTransition> set, AodBurnInViewModel aodBurnInViewModel, CommunalSceneInteractor communalSceneInteractor, dagger.Lazy lazy, dagger.Lazy lazy2, UnfoldTransitionInteractor unfoldTransitionInteractor, dagger.Lazy lazy3, ActiveNotificationsInteractor activeNotificationsInteractor, MediaDataManager mediaDataManager, NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, TableLogBuffer tableLogBuffer, WindowRootViewBlurInteractor windowRootViewBlurInteractor, BlurConfig blurConfig) {
        super(dumpManager, null);
        this.interactor = sharedNotificationContainerInteractor;
        this.context = context;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = shadeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.alternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.alternateBouncerToPrimaryBouncerTransitionViewModel = alternateBouncerToPrimaryBouncerTransitionViewModel;
        this.aodToGoneTransitionViewModel = aodToGoneTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.aodToOccludedTransitionViewModel = aodToOccludedTransitionViewModel;
        this.aodToGlanceableHubTransitionViewModel = aodToGlanceableHubTransitionViewModel;
        this.aodToPrimaryBouncerTransitionViewModel = aodToPrimaryBouncerTransitionViewModel;
        this.dozingToGoneTransitionViewModel = dozingToGoneTransitionViewModel;
        this.dozingToLockscreenTransitionViewModel = dozingToLockscreenTransitionViewModel;
        this.dozingToOccludedTransitionViewModel = dozingToOccludedTransitionViewModel;
        this.dozingToPrimaryBouncerTransitionViewModel = dozingToPrimaryBouncerTransitionViewModel;
        this.dreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.glanceableHubToLockscreenTransitionViewModel = glanceableHubToLockscreenTransitionViewModel;
        this.glanceableHubToAodTransitionViewModel = glanceableHubToAodTransitionViewModel;
        this.goneToAodTransitionViewModel = goneToAodTransitionViewModel;
        this.goneToDozingTransitionViewModel = goneToDozingTransitionViewModel;
        this.goneToDreamingTransitionViewModel = goneToDreamingTransitionViewModel;
        this.goneToLockscreenTransitionViewModel = goneToLockscreenTransitionViewModel;
        this.lockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.lockscreenToGlanceableHubTransitionViewModel = lockscreenToGlanceableHubTransitionViewModel;
        this.lockscreenToGoneTransitionViewModel = lockscreenToGoneTransitionViewModel;
        this.lockscreenToPrimaryBouncerTransitionViewModel = lockscreenToPrimaryBouncerTransitionViewModel;
        this.lockscreenToOccludedTransitionViewModel = lockscreenToOccludedTransitionViewModel;
        this.occludedToAodTransitionViewModel = occludedToAodTransitionViewModel;
        this.occludedToGoneTransitionViewModel = occludedToGoneTransitionViewModel;
        this.occludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.primaryBouncerToLockscreenTransitionViewModel = primaryBouncerToLockscreenTransitionViewModel;
        this.toLockscreenEndStateTransitionViewModel = toLockscreenEndStateTransitionViewModel;
        this.toAodEndStateTransitionViewModel = toAodEndStateTransitionViewModel;
        this.toDozingEndStateTransitionViewModel = toDozingEndStateTransitionViewModel;
        this.primaryBouncerTransitions = set;
        this.communalSceneInteractor = communalSceneInteractor;
        this.largeScreenHeaderHelperLazy = lazy2;
        this.oplusNotificationContainerEx = lazy3;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.mediaDataManager = mediaDataManager;
        this.alphaTableLogger = tableLogBuffer;
        this.blurConfig = blurConfig;
        StateFlow shadeExpansion = shadeInteractor.getShadeExpansion();
        int i = 0;
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$1 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i);
        sharedNotificationContainerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$1);
        StateFlow qsExpansion = shadeInteractor.getQsExpansion();
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$12 = new SharedNotificationContainerViewModel$special$$inlined$map$1(4);
        sharedNotificationContainerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = qsExpansion;
        VarHandle.storeStoreFence();
        Flow flowFlowName = FlowExtKt.flowName(FlowKt.combine(flowDistinctUntilChanged, FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$12), new SharedNotificationContainerViewModel$isAnyExpanded$3(3, null)), "isAnyExpanded");
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowName, coroutineScope, eagerly, bool);
        this.isAnyExpanded = stateFlowStateIn;
        StateFlow statusBarState = keyguardInteractor.getStatusBarState();
        int i2 = 5;
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$13 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i2);
        sharedNotificationContainerViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = statusBarState;
        VarHandle.storeStoreFence();
        this.isShadeLocked = dumpWhileCollecting(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(sharedNotificationContainerViewModel$special$$inlined$map$13, stateFlowStateIn, new SharedNotificationContainerViewModel$isShadeLocked$2(3, null)), "isShadeLocked"), coroutineScope, companion.getEagerly(), bool), "isShadeLocked");
        Flow configurationBasedDimensions = sharedNotificationContainerInteractor.getConfigurationBasedDimensions();
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$5 = new SharedNotificationContainerViewModel$special$$inlined$map$5(i);
        sharedNotificationContainerViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = configurationBasedDimensions;
        VarHandle.storeStoreFence();
        this.paddingTopDimen = dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$5), "paddingTopDimen");
        Flow configurationBasedDimensions2 = sharedNotificationContainerInteractor.getConfigurationBasedDimensions();
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$52 = new SharedNotificationContainerViewModel$special$$inlined$map$5(7);
        sharedNotificationContainerViewModel$special$$inlined$map$52.$this_unsafeTransform$inlined = configurationBasedDimensions2;
        VarHandle.storeStoreFence();
        this.configurationBasedDimensions = dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$52), "configurationBasedDimensions");
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.ALTERNATE_BOUNCER);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$53 = new SharedNotificationContainerViewModel$special$$inlined$map$5(8);
        sharedNotificationContainerViewModel$special$$inlined$map$53.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue2 = keyguardTransitionInteractor.transitionValue(Overlays.Bouncer, KeyguardState.PRIMARY_BOUNCER);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$54 = new SharedNotificationContainerViewModel$special$$inlined$map$5(9);
        sharedNotificationContainerViewModel$special$$inlined$map$54.$this_unsafeTransform$inlined = flowTransitionValue2;
        VarHandle.storeStoreFence();
        Flow flowAnyOf = BooleanFlowOperators.anyOf(sharedNotificationContainerViewModel$special$$inlined$map$53, sharedNotificationContainerViewModel$special$$inlined$map$54);
        this.isOnAnyBouncer = flowAnyOf;
        Flow flowTransitionValue3 = keyguardTransitionInteractor.transitionValue(KeyguardState.AOD);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$55 = new SharedNotificationContainerViewModel$special$$inlined$map$5(10);
        sharedNotificationContainerViewModel$special$$inlined$map$55.$this_unsafeTransform$inlined = flowTransitionValue3;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue4 = keyguardTransitionInteractor.transitionValue(KeyguardState.DOZING);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$56 = new SharedNotificationContainerViewModel$special$$inlined$map$5(i2);
        sharedNotificationContainerViewModel$special$$inlined$map$56.$this_unsafeTransform$inlined = flowTransitionValue4;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue5 = keyguardTransitionInteractor.transitionValue(KeyguardState.LOCKSCREEN);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$57 = new SharedNotificationContainerViewModel$special$$inlined$map$5(6);
        sharedNotificationContainerViewModel$special$$inlined$map$57.$this_unsafeTransform$inlined = flowTransitionValue5;
        VarHandle.storeStoreFence();
        StateFlow stateFlowDumpValue = dumpValue(FlowKt.stateIn(FlowExtKt.flowName(BooleanFlowOperators.anyOf(sharedNotificationContainerViewModel$special$$inlined$map$55, sharedNotificationContainerViewModel$special$$inlined$map$56, sharedNotificationContainerViewModel$special$$inlined$map$57, BooleanFlowOperators.allOf(BooleanFlowOperators.not(communalSceneInteractor.isCommunalVisible()), flowAnyOf)), "isOnLockscreen"), coroutineScope, companion.getEagerly(), bool), "isOnLockscreen");
        this.isOnLockscreen = stateFlowDumpValue;
        this.isOnLockscreenWithoutShade = dumpValue(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(stateFlowDumpValue, stateFlowStateIn, new C16481(3, null)), "isOnLockscreenWithoutShade"), coroutineScope, companion.getEagerly(), bool), "isOnLockscreenWithoutShade");
        this.topPosition = sharedNotificationContainerInteractor.getTopPosition();
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.GLANCEABLE_HUB;
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState);
        Edge.Companion companion2 = Edge.Companion;
        int i3 = 2;
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(flowIsFinishedIn, BooleanFlowOperators.anyOf(keyguardTransitionInteractor.isInTransition(companion2.create((KeyguardState) null, sceneKey), Edge.Companion.create$default(companion2, null, keyguardState, 1)), keyguardTransitionInteractor.isInTransition(companion2.create(sceneKey, (KeyguardState) null), Edge.Companion.create$default(companion2, keyguardState, null, 2))), new SharedNotificationContainerViewModel$isOnGlanceableHub$1(3, null))), "isOnGlanceableHub");
        this.isOnGlanceableHub = flowDumpWhileCollecting;
        this.isOnGlanceableHubWithoutShade = dumpValue(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(flowDumpWhileCollecting, stateFlowStateIn, new AnonymousClass1(3, null)), "isOnGlanceableHubWithoutShade"), coroutineScope, companion.getEagerly(), bool), "isOnGlanceableHubWithoutShade");
        this.isDreamingWithoutShade = dumpValue(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(Scenes.Dream, KeyguardState.DREAMING), stateFlowStateIn, new SharedNotificationContainerViewModel$isDreamingWithoutShade$1(3, null)), "isDreamingWithoutShade"), coroutineScope, companion.getEagerly(), bool), "isDreamingWithoutShade");
        this.shadeCollapseFadeIn = dumpValue(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.flow(new SharedNotificationContainerViewModel$shadeCollapseFadeIn$1(this, null)), "shadeCollapseFadeIn"), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool), "shadeCollapseFadeIn");
        SharedNotificationContainerViewModel$$ExternalSyntheticLambda0 sharedNotificationContainerViewModel$$ExternalSyntheticLambda0 = new SharedNotificationContainerViewModel$$ExternalSyntheticLambda0(0);
        sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.bounds$delegate = LazyKt__LazyJVMKt.lazy(sharedNotificationContainerViewModel$$ExternalSyntheticLambda0);
        this.alphaForShadeAndQsExpansion = dumpWhileCollecting(logAlphaForTable(FlowKt.onStart(FlowKt.transformLatest(sharedNotificationContainerInteractor.getConfigurationBasedDimensions(), new SharedNotificationContainerViewModel$special$$inlined$flatMapLatest$2(this, null)), new SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$3(2, null)), "alphaForShadeAndQsExpansion"), "alphaForShadeAndQsExpansion");
        this.panelAlpha = keyguardInteractor.getPanelAlpha();
        this.bouncerOverlayNotificationAlpha = FlowKt.flowOf(Float.valueOf(1.0f));
        Set<PrimaryBouncerTransition> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrimaryBouncerTransition) it.next()).getNotificationBlurRadius());
        }
        this.blurRadius = dumpWhileCollecting(FlowKt.merge(arrayList), BlurConstantsKt.UNIFORM_TEXTURE_BLUR_RADIUS);
        this.viewScale = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(communalInteractor.isCommunalVisible(), new SharedNotificationContainerViewModel$viewScale$1(this, null))), "viewScale");
        this.containerScale = new SynchronouslyObservableState(Scale.Companion.getUnspecified());
        this.glanceableHubAlpha = dumpWhileCollecting(logAlphaForTable(FlowKt.distinctUntilChanged(FlowKt.combineTransform(this.isOnGlanceableHubWithoutShade, this.isOnLockscreen, this.isDreamingWithoutShade, FlowKt.onStart(FlowKt.merge(this.lockscreenToGlanceableHubTransitionViewModel.getNotificationAlpha(), this.glanceableHubToLockscreenTransitionViewModel.getNotificationAlpha(), dozingToGlanceableHubTransitionViewModel.getNotificationAlpha()), new SharedNotificationContainerViewModel$glanceableHubAlpha$1(2, null)), new SharedNotificationContainerViewModel$glanceableHubAlpha$2(null))), "glanceableHubAlpha"), "glanceableHubAlpha");
        StateFlow movement = aodBurnInViewModel.getMovement();
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$14 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i3);
        sharedNotificationContainerViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = movement;
        VarHandle.storeStoreFence();
        this.translationY = dumpWhileCollecting(FlowKt.combine(FlowKt.onStart(sharedNotificationContainerViewModel$special$$inlined$map$14, new SharedNotificationContainerViewModel$translationY$2(2, null)), this.isOnLockscreenWithoutShade, FlowKt.merge(this.keyguardInteractor.getKeyguardTranslationY(), this.occludedToLockscreenTransitionViewModel.getLockscreenTranslationY()), new SharedNotificationContainerViewModel$translationY$3(4, null)), MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
        this.translationX = dumpWhileCollecting(FlowKt.merge(this.lockscreenToGlanceableHubTransitionViewModel.getNotificationTranslationX(), this.glanceableHubToLockscreenTransitionViewModel.getNotificationTranslationX(), FlowKt.emptyFlow()), MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
        StateFlow bounds = getBounds();
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$15 = new SharedNotificationContainerViewModel$special$$inlined$map$1(3);
        sharedNotificationContainerViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = bounds;
        VarHandle.storeStoreFence();
        this.availableHeight = dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$15), "availableHeight");
    }

    public static final Flow access$awaitCollapse(SharedNotificationContainerViewModel sharedNotificationContainerViewModel) {
        sharedNotificationContainerViewModel.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        StateFlow stateFlow = sharedNotificationContainerViewModel.isOnLockscreenWithoutShade;
        KeyguardTransitionInteractor keyguardTransitionInteractor = sharedNotificationContainerViewModel.keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        Edge.StateToState stateToStateCreate = companion.create(keyguardState, KeyguardState.AOD);
        KeyguardTransitionInteractor.Companion companion2 = KeyguardTransitionInteractor.Companion;
        return FlowKt.transformWhile(FlowKt.combine(stateFlow, keyguardTransitionInteractor.isInTransition(stateToStateCreate, null), sharedNotificationContainerViewModel.keyguardTransitionInteractor.isInTransition(companion.create(keyguardState, KeyguardState.DREAMING), null), SharedNotificationContainerViewModel$awaitCollapse$3.INSTANCE), new SharedNotificationContainerViewModel$awaitCollapse$4(ref$BooleanRef, null));
    }

    public static /* synthetic */ void getPaddingTopDimen$annotations() {
    }

    public final ActiveNotificationsInteractor getActiveNotificationsInteractor() {
        return this.activeNotificationsInteractor;
    }

    public final Flow getBlurRadius() {
        return this.blurRadius;
    }

    public final StateFlow getBounds() {
        return (StateFlow) this.bounds$delegate.getValue();
    }

    public final Flow getConfigurationBasedDimensions() {
        return this.configurationBasedDimensions;
    }

    public final ObservableState getContainerScale() {
        return this.containerScale;
    }

    public final Flow getGlanceableHubAlpha() {
        return this.glanceableHubAlpha;
    }

    public final Flow getHasActiveMedia() {
        return FlowConflatedKt.conflatedCallbackFlow(new SharedNotificationContainerViewModel$hasActiveMedia$1(this, null));
    }

    public final Flow getMaxNotifications(Function2 function2) {
        return dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.flow(new SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1(new Flow[]{this.isOnLockscreenWithoutShade, dumpWhileCollecting(FlowKt.combine(this.isOnLockscreen, this.keyguardInteractor.getStatusBarState(), FlowKt.onStart(FlowKt.merge(this.primaryBouncerToGoneTransitionViewModel.getShowAllNotifications(), this.alternateBouncerToGoneTransitionViewModel.getShowAllNotifications()), new SharedNotificationContainerViewModel$getMaxNotifications$showUnlimitedNotifications$1(2, null)), new SharedNotificationContainerViewModel$getMaxNotifications$showUnlimitedNotifications$2(4, null)), "showUnlimitedNotifications"), dumpWhileCollecting(this.shadeInteractor.isUserInteracting(), "isUserInteracting"), this.availableHeight, this.interactor.getUseExtraShelfSpace(), this.interactor.getNotificationStackChanged()}, null, function2))), "getLockscreenDisplayConfig");
    }

    public final Flow getNotificationStackAbsoluteBottomOnLockscreen(Function2 function2, Function1 function1) {
        return FlowKt.transformLatest(FlowKt.combine(this.activeNotificationsInteractor.getAreAnyNotificationsPresent(), this.isOnLockscreen, getHasActiveMedia(), AnonymousClass3.INSTANCE), new SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1(null, this, function2, function1));
    }

    public final Flow getPaddingTopDimen() {
        return this.paddingTopDimen;
    }

    public final StateFlow getPanelAlpha() {
        return this.panelAlpha;
    }

    public final Flow getShadeCollapseFadeIn() {
        return this.shadeCollapseFadeIn;
    }

    public final StateFlow getTopPosition() {
        return this.topPosition;
    }

    public final Flow getTranslationX() {
        return this.translationX;
    }

    public final Flow getTranslationY() {
        return this.translationY;
    }

    public final Flow getViewScale() {
        return this.viewScale;
    }

    public final Flow isOnGlanceableHubWithoutShade() {
        return this.isOnGlanceableHubWithoutShade;
    }

    public final Flow isOnLockscreen() {
        return this.isOnLockscreen;
    }

    public final StateFlow isOnLockscreenWithoutShade() {
        return this.isOnLockscreenWithoutShade;
    }

    public final Flow keyguardAlpha(ViewStateAccessor viewStateAccessor, CoroutineScope coroutineScope) {
        Flow flowTransitionValue = this.keyguardTransitionInteractor.transitionValue(KeyguardState.OCCLUDED);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$5 = new SharedNotificationContainerViewModel$special$$inlined$map$5(1);
        sharedNotificationContainerViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue2 = this.keyguardTransitionInteractor.transitionValue(Scenes.Gone, KeyguardState.GONE);
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$52 = new SharedNotificationContainerViewModel$special$$inlined$map$5(2);
        sharedNotificationContainerViewModel$special$$inlined$map$52.$this_unsafeTransform$inlined = flowTransitionValue2;
        VarHandle.storeStoreFence();
        return dumpWhileCollecting(logAlphaForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(BooleanFlowOperators.anyOf(sharedNotificationContainerViewModel$special$$inlined$map$5, sharedNotificationContainerViewModel$special$$inlined$map$52), this.keyguardInteractor.getStatusBarState(), new SharedNotificationContainerViewModel$keyguardAlpha$isKeyguardNotVisible$1(3, null)), this.alphaTableLogger, "", "isKeyguardNotVisible", false), new SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1(null, this, dumpValue(FlowKt.stateIn(FlowExtKt.flowName(mergeAndLogAlphas("alphaForTransitionsAndShade", TuplesKt.to(mergeAndLogAlphas("alphaForTransitions", TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).bouncerToGoneTransition(dumpWhileCollecting(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.merge(this.primaryBouncerToGoneTransitionViewModel.notificationAlpha(viewStateAccessor), this.alternateBouncerToGoneTransitionViewModel.notificationAlpha(viewStateAccessor)), this.communalSceneInteractor.isCommunalVisible(), new SharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1(3, null)), "bouncerToGoneNotificationAlpha")), "bouncerToGone"), TuplesKt.to(this.bouncerOverlayNotificationAlpha, "bouncerOverlay"), TuplesKt.to(this.aodToGoneTransitionViewModel.notificationAlpha(viewStateAccessor), "aodToGone"), TuplesKt.to(this.aodToLockscreenTransitionViewModel.getNotificationAlpha(), "aodToLockscreen"), TuplesKt.to(this.aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), "aodToOccluded"), TuplesKt.to(this.aodToGlanceableHubTransitionViewModel.lockscreenAlpha(viewStateAccessor), "aodToGlanceableHub"), TuplesKt.to(this.aodToPrimaryBouncerTransitionViewModel.getNotificationAlpha(), "aodToPrimaryBouncer"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).dozingToLockscreenTransition(this.dozingToLockscreenTransitionViewModel.getLockscreenAlpha()), "dozingToLockscreen"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).dozingToOccludedTransition(this.dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor)), "dozingToOccluded"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).dozingToPrimaryBouncerTransition(this.dozingToPrimaryBouncerTransitionViewModel.getNotificationAlpha()), "dozingToPrimaryBouncer"), TuplesKt.to(this.dreamingToLockscreenTransitionViewModel.getLockscreenAlpha(), "bouncerToGone"), TuplesKt.to(this.goneToAodTransitionViewModel.getNotificationAlpha(), "goneToAod"), TuplesKt.to(this.goneToDreamingTransitionViewModel.lockscreenAlpha(), "goneToDreaming"), TuplesKt.to(this.goneToLockscreenTransitionViewModel.getLockscreenAlpha(), "goneToLockscreen"), TuplesKt.to(this.lockscreenToDreamingTransitionViewModel.getLockscreenAlpha(), "lockscreenToDreaming"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).lockscreenToGoneTransition(this.lockscreenToGoneTransitionViewModel.notificationAlpha(viewStateAccessor)), "lockscreenToGone"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).lockscreenToOccludedTransition(this.lockscreenToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor)), "lockscreenToOccluded"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).lockscreenToPrimaryBouncerTransition(this.lockscreenToPrimaryBouncerTransitionViewModel.getNotificationAlpha()), "lockscreenToPrimaryBouncer"), TuplesKt.to(this.alternateBouncerToPrimaryBouncerTransitionViewModel.getNotificationAlpha(), "alternateBouncerToPrimaryBouncer"), TuplesKt.to(this.occludedToAodTransitionViewModel.getLockscreenAlpha(), "occludedToAod"), TuplesKt.to(this.occludedToGoneTransitionViewModel.notificationAlpha(viewStateAccessor), "occludedToGone"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).occludedToLockscreenTransition(this.occludedToLockscreenTransitionViewModel.getLockscreenAlpha()), "occludedToLockscreen"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).offToLockscreenTransition(this.offToLockscreenTransitionViewModel.getLockscreenAlpha()), "offToLockscreen"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).primaryBouncerToLockscreenTransition(this.primaryBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor)), "primaryBouncerToLockscreen"), TuplesKt.to(this.glanceableHubToLockscreenTransitionViewModel.getKeyguardAlpha(), "glanceableHubToLockscreen"), TuplesKt.to(this.glanceableHubToAodTransitionViewModel.getLockscreenAlpha(), "glanceableHubToAod"), TuplesKt.to(this.lockscreenToGlanceableHubTransitionViewModel.getKeyguardAlpha(), "lockscreenToGlanceableHub"), TuplesKt.to(this.toLockscreenEndStateTransitionViewModel.getLockscreenAlpha(), "toLockscreenEndState"), TuplesKt.to(this.toAodEndStateTransitionViewModel.getLockscreenAlpha(), "toAodEndState"), TuplesKt.to(this.toDozingEndStateTransitionViewModel.getNotificationAlpha(), "toDozingEndState"), TuplesKt.to(FlowKt.emptyFlow(), "dozingToGone")), "transitions"), TuplesKt.to(((OplusNotificationContainerEx) this.oplusNotificationContainerEx.get()).alphaForShadeAndQsExpansion(this.alphaForShadeAndQsExpansion), "shadeAndQs")), "alphaForTransitionsAndShade"), coroutineScope, SharingStarted.Companion.getEagerly(), Float.valueOf(1.0f)), "alphaForTransitionsAndShade")))), "keyguardAlpha"), "keyguardAlpha");
    }

    public final SharedNotificationContainerViewModel$special$$inlined$map$5 logAlphaForTable(Flow flow, String str) {
        SharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1 sharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1 = new SharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1();
        sharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        sharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1.$columnName$inlined = str;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(sharedNotificationContainerViewModel$logAlphaForTable$$inlined$map$1, this.alphaTableLogger, "", new DiffableAlpha(1.0f, str, "initial"));
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$5 = new SharedNotificationContainerViewModel$special$$inlined$map$5(3);
        sharedNotificationContainerViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = flowLogDiffsForTable;
        VarHandle.storeStoreFence();
        return sharedNotificationContainerViewModel$special$$inlined$map$5;
    }

    public final SharedNotificationContainerViewModel$special$$inlined$map$5 mergeAndLogAlphas(String str, Pair... pairArr) {
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            Flow flow = (Flow) pair.component1();
            String str2 = (String) pair.component2();
            SharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1 sharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1 = new SharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1();
            sharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1.$this_unsafeTransform$inlined = flow;
            sharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1.$columnName$inlined = str;
            sharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1.$label$inlined = str2;
            VarHandle.storeStoreFence();
            arrayList.add(sharedNotificationContainerViewModel$mergeAndLogAlphas$lambda$39$$inlined$map$1);
        }
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.merge(arrayList), this.alphaTableLogger, "", new DiffableAlpha(1.0f, str, "initial"));
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$5 = new SharedNotificationContainerViewModel$special$$inlined$map$5(4);
        sharedNotificationContainerViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = flowLogDiffsForTable;
        VarHandle.storeStoreFence();
        return sharedNotificationContainerViewModel$special$$inlined$map$5;
    }

    public final void notificationStackChanged() {
        this.interactor.notificationStackChanged();
    }

    public final void notificationStackChangedInstant() {
        this.interactor.notificationsInStackChangedInstant();
    }
}
