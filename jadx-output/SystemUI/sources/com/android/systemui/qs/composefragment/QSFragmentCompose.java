package com.android.systemui.qs.composefragment;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.spatial.RelativeLayoutBounds;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.composefragment.ui.NotificationScrimClipParams;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.LifecycleFragment;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSFragmentCompose extends LifecycleFragment implements QS, Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final CoroutineDispatcher backgroundDispatcher;
    private final ConfigurationController configurationController;
    private final QSFragmentCompose$configurationListener$1 configurationListener;
    private final DumpManager dumpManager;
    private final TableLogBuffer qsClippingTableLogBuffer;
    private final QSFragmentComposeViewModel.Factory qsFragmentComposeViewModelFactory;
    public QSFragmentComposeViewModel viewModel;
    private final MutableStateFlow scrollListener = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow collapsedMediaVisibilityChangedListener = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow heightListener = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow qqsHeightListener = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow qsContainerController = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow qqsVisible = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    private final Rect qqsPositionOnRoot = new Rect();
    private final Rect composeViewPositionOnScreen = new Rect();
    private final ScrollState scrollState = new ScrollState(0);
    private final int[] locationTemp = new int[2];
    private IntRect bottomBarPositionInRoot = IntRectKt.m4572IntRectar5cAso(0, 0);
    private final MutableIntState bottomContentPadding$delegate = SnapshotIntStateKt.mutableIntStateOf(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSFragmentCompose.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = QSFragmentCompose.this.viewModel;
                if (qSFragmentComposeViewModel == null) {
                    qSFragmentComposeViewModel = null;
                }
                this.label = 1;
                if (qSFragmentComposeViewModel.activate(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* renamed from: $r8$lambda$duYt-CZ2Wu4UoJzHAtDGv5hgjsY, reason: not valid java name */
    public static QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 m6403$r8$lambda$duYtCZ2Wu4UoJzHAtDGv5hgjsY(QSFragmentCompose qSFragmentCompose) {
        qSFragmentCompose.qqsVisible.setValue(Boolean.TRUE);
        QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 = new QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1();
        qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1.this$0 = qSFragmentCompose;
        VarHandle.storeStoreFence();
        return qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1;
    }

    public static Unit $r8$lambda$iQFQjPqFibAQT7OoMT3BYdZmWAQ(QSFragmentCompose qSFragmentCompose, RelativeLayoutBounds relativeLayoutBounds) {
        qSFragmentCompose.bottomBarPositionInRoot = relativeLayoutBounds.getBoundsInRoot();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$pZZqPU13urIYtn7BCyGqS3oYpYs(QSFragmentCompose qSFragmentCompose, State state, LayoutCoordinates layoutCoordinates) {
        long jM4556roundk4lQ0M = IntOffsetKt.m4556roundk4lQ0M(LayoutCoordinatesKt.positionInRoot(layoutCoordinates));
        int i = (int) (jM4556roundk4lQ0M >> 32);
        int i2 = (int) (jM4556roundk4lQ0M & 4294967295L);
        qSFragmentCompose.qqsPositionOnRoot.set(i, i2, ((int) (layoutCoordinates.mo3828getSizeYbymL2g() >> 32)) + i, ((int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L)) + i2);
        if (((Number) state.getValue()).floatValue() == 1.0f) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            qSFragmentComposeViewModel.setQqsHeight((int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$qL0OyDvA0Sgn3z6WE3ql3OX4ho0(com.android.systemui.qs.composefragment.QSFragmentCompose r22, int r23, float r24, com.android.compose.animation.scene.ContentScope r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.$r8$lambda$qL0OyDvA0Sgn3z6WE3ql3OX4ho0(com.android.systemui.qs.composefragment.QSFragmentCompose, int, float, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static boolean $r8$lambda$ubzar1HFHdTxQZTegt5FeefD6tM(QSFragmentCompose qSFragmentCompose, float f, float f2) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        if (qSFragmentComposeViewModel.isEditing()) {
            return qSFragmentCompose.bottomBarPositionInRoot.m4558containsgyyYBs((((long) ((int) f2)) & 4294967295L) | (((long) ((int) f)) << 32));
        }
        return false;
    }

    public QSFragmentCompose(QSFragmentComposeViewModel.Factory factory, TableLogBuffer tableLogBuffer, DumpManager dumpManager, CoroutineDispatcher coroutineDispatcher, ConfigurationController configurationController) {
        this.qsFragmentComposeViewModelFactory = factory;
        this.qsClippingTableLogBuffer = tableLogBuffer;
        this.dumpManager = dumpManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.configurationController = configurationController;
        QSFragmentCompose$configurationListener$1 qSFragmentCompose$configurationListener$1 = new QSFragmentCompose$configurationListener$1();
        qSFragmentCompose$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = qSFragmentCompose$configurationListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBottomContentPadding() {
        return ((SnapshotMutableIntStateImpl) this.bottomContentPadding$delegate).getIntValue();
    }

    private final Pair<Boolean, NotificationScrimClipParams> getClipData() {
        FrameLayoutTouchPassthrough containerView = getContainerView();
        if (containerView != null) {
            return containerView.getClipData();
        }
        return null;
    }

    private final FrameLayoutTouchPassthrough getContainerView() {
        View view = getView();
        if (view instanceof FrameLayoutTouchPassthrough) {
            return (FrameLayoutTouchPassthrough) view;
        }
        return null;
    }

    private final int getQsMinExpansionHeightForSplitShade() {
        View view = getView();
        if (view != null) {
            view.getLocationOnScreen(this.locationTemp);
        }
        float f = this.locationTemp[1];
        View view2 = getView();
        int translationY = (int) (f - (view2 != null ? view2.getTranslationY() : 0.0f));
        View view3 = getView();
        return translationY + (view3 != null ? view3.getHeight() : 0);
    }

    private final void setBottomContentPadding(int i) {
        ((SnapshotMutableIntStateImpl) this.bottomContentPadding$delegate).setIntValue(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CollapsableQuickSettingsSTL(androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.CollapsableQuickSettingsSTL(androidx.compose.runtime.Composer, int):void");
    }

    public final void Content(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-155386605);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-155386605, i2, -1, "com.android.systemui.qs.composefragment.QSFragmentCompose.Content (QSFragmentCompose.kt:273)");
            }
            composerStartRestartGroup.startReplaceGroup(997332264);
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            QSFragmentCompose$$ExternalSyntheticLambda19 qSFragmentCompose$$ExternalSyntheticLambda19 = new QSFragmentCompose$$ExternalSyntheticLambda19(i3);
            qSFragmentCompose$$ExternalSyntheticLambda19.f$0 = modifier;
            qSFragmentCompose$$ExternalSyntheticLambda19.f$1 = this;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(zIsSystemInDarkTheme, ComposableLambdaKt.rememberComposableLambda(-834130851, true, qSFragmentCompose$$ExternalSyntheticLambda19, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QSFragmentCompose$$ExternalSyntheticLambda19 qSFragmentCompose$$ExternalSyntheticLambda192 = new QSFragmentCompose$$ExternalSyntheticLambda19(i4);
            qSFragmentCompose$$ExternalSyntheticLambda192.f$1 = this;
            qSFragmentCompose$$ExternalSyntheticLambda192.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(qSFragmentCompose$$ExternalSyntheticLambda192);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EditModeElement(androidx.compose.ui.Modifier r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r7 = this;
            r0 = 168832265(0xa102d09, float:6.941818E-33)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r1 = 6
            r10 = r10 | r1
            boolean r2 = r9.changedInstance(r7)
            if (r2 == 0) goto L12
            r2 = 32
            goto L14
        L12:
            r2 = 16
        L14:
            r10 = r10 | r2
            r2 = r10 & 19
            r3 = 18
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L1f
            r2 = r5
            goto L20
        L1f:
            r2 = r4
        L20:
            r3 = r10 & 1
            boolean r2 = r9.shouldExecute(r2, r3)
            if (r2 == 0) goto La9
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L36
            r2 = -1
            java.lang.String r3 = "com.android.systemui.qs.composefragment.QSFragmentCompose.EditModeElement (QSFragmentCompose.kt:947)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r2, r3)
        L36:
            com.android.systemui.qs.ui.composable.QuickSettingsShade$Dimensions r10 = com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.INSTANCE
            float r10 = r10.getHorizontalPadding(r9, r1)
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r7.viewModel
            r2 = 0
            if (r0 != 0) goto L42
            r0 = r2
        L42:
            com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel r0 = r0.getContainerViewModel()
            com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel r0 = r0.getEditModeViewModel()
            r3 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r8, r3, r5, r2)
            boolean r5 = r9.changed(r10)
            java.lang.Object r6 = r9.rememberedValue()
            if (r5 != 0) goto L61
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L6e
        L61:
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda39 r6 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda39
            r6.<init>()
            r6.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r6)
        L6e:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r10 = 2
            androidx.compose.ui.Modifier r10 = com.android.compose.modifiers.PaddingKt.padding$default$1(r3, r6, r2, r10)
            boolean r3 = r9.changedInstance(r7)
            java.lang.Object r5 = r9.rememberedValue()
            if (r3 != 0) goto L87
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L94
        L87:
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda5 r5 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda5
            r5.<init>(r1)
            r5.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r5)
        L94:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r1 = 13
            androidx.compose.ui.Modifier r10 = com.android.compose.modifiers.PaddingKt.padding$default(r10, r5, r2, r1)
            com.android.systemui.qs.panels.ui.compose.EditModeKt.EditMode(r0, r10, r9, r4, r4)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lac
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lac
        La9:
            r9.skipToGroupEnd()
        Lac:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lc2
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda19 r10 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda19
            r0 = 3
            r10.<init>(r0)
            r10.f$1 = r7
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.EditModeElement(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void QuickQuickSettingsElement(com.android.compose.animation.scene.ContentScope r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.QuickQuickSettingsElement(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void QuickSettingsElement(com.android.compose.animation.scene.ContentScope r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.QuickSettingsElement(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.getContainerViewModel().getEditModeViewModel().stopEditing();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        closeCustomizer();
    }

    public final Modifier collapseExpandSemanticAction(Modifier modifier, String str) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        Runnable collapseExpandAccessibilityAction = qSFragmentComposeViewModel.getCollapseExpandAccessibilityAction();
        if (collapseExpandAccessibilityAction != null) {
            QSFragmentCompose$$ExternalSyntheticLambda4 qSFragmentCompose$$ExternalSyntheticLambda4 = new QSFragmentCompose$$ExternalSyntheticLambda4(0);
            qSFragmentCompose$$ExternalSyntheticLambda4.f$0 = str;
            qSFragmentCompose$$ExternalSyntheticLambda4.f$1 = collapseExpandAccessibilityAction;
            VarHandle.storeStoreFence();
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier, false, qSFragmentCompose$$ExternalSyntheticLambda4);
            if (modifierSemantics != null) {
                return modifierSemantics;
            }
        }
        return modifier;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("NotificationScrimClippingParams").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        printWriterAsIndenting.increaseIndent();
        try {
            Pair<Boolean, NotificationScrimClipParams> clipData = getClipData();
            QSFragmentComposeViewModel qSFragmentComposeViewModel = null;
            DumpUtilsKt.println(printWriterAsIndenting, "isEnabled", clipData != null ? clipData.getFirst() : null);
            Pair<Boolean, NotificationScrimClipParams> clipData2 = getClipData();
            DumpUtilsKt.println(printWriterAsIndenting, "params", clipData2 != null ? clipData2.getSecond() : null);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("QQS positioning").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriterAsIndenting.increaseIndent();
            try {
                DumpUtilsKt.println(printWriterAsIndenting, "qqsHeight", getHeaderHeight() + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsTop", getHeaderTop() + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsBottom", getHeaderBottom() + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsLeft", getHeaderLeft() + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsPositionOnRoot", this.qqsPositionOnRoot);
                Rect rect = new Rect();
                getHeaderBoundsOnScreen(rect);
                DumpUtilsKt.println(printWriterAsIndenting, "qqsPositionOnScreen", rect);
                printWriterAsIndenting.decreaseIndent();
                DumpUtilsKt.println(printWriterAsIndenting, "QQS visible", this.qqsVisible.getValue());
                DumpUtilsKt.println(printWriterAsIndenting, "bottom QS padding", Integer.valueOf(getBottomContentPadding()));
                if (this.viewModel != null) {
                    printWriterAsIndenting.append("View Model").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    printWriterAsIndenting.increaseIndent();
                    try {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
                        if (qSFragmentComposeViewModel2 != null) {
                            qSFragmentComposeViewModel = qSFragmentComposeViewModel2;
                        }
                        qSFragmentComposeViewModel.dump(printWriterAsIndenting, strArr);
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getDesiredHeight() {
        View view = getView();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderBottom() {
        return this.qqsPositionOnRoot.bottom;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void getHeaderBoundsOnScreen(Rect rect) {
        rect.set(this.qqsPositionOnRoot);
        View view = getView();
        Rect rect2 = this.composeViewPositionOnScreen;
        if (view != null) {
            view.getBoundsOnScreen(rect2);
        } else {
            rect2.setEmpty();
        }
        Rect rect3 = this.composeViewPositionOnScreen;
        rect.offset(rect3.left, rect3.top);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderLeft() {
        return this.qqsPositionOnRoot.left;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderTop() {
        return this.qqsPositionOnRoot.top;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getQsMinExpansionHeight() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        if (qSFragmentComposeViewModel.isInSplitShade()) {
            return getQsMinExpansionHeightForSplitShade();
        }
        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
        return (qSFragmentComposeViewModel2 != null ? qSFragmentComposeViewModel2 : null).getQqsHeight();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        return qSFragmentComposeViewModel.isEditing();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        return qSFragmentComposeViewModel.isQsFullyCollapsed();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        return ((Boolean) this.qqsVisible.getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        return isCustomizing();
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.viewModel = this.qsFragmentComposeViewModelFactory.create(LifecycleOwnerKt.getLifecycleScope(this));
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QSFragmentCompose$setListenerCollections$1(this, null), 3);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        context.getClass();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setId(R.id.quick_settings_container);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new QSFragmentCompose$onCreateView$composeView$1$1(composeView, this, null), 3);
        QSFragmentCompose$onCreateView$canScrollQs$1 qSFragmentCompose$onCreateView$canScrollQs$1 = new QSFragmentCompose$onCreateView$canScrollQs$1();
        qSFragmentCompose$onCreateView$canScrollQs$1.this$0 = this;
        VarHandle.storeStoreFence();
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        QSFragmentCompose$onCreateView$frame$1 qSFragmentCompose$onCreateView$frame$1 = new QSFragmentCompose$onCreateView$frame$1(0, qSFragmentComposeViewModel == null ? null : qSFragmentComposeViewModel, QSFragmentComposeViewModel.class, "emitMotionEventForFalsingSwipeNested", "emitMotionEventForFalsingSwipeNested()V", 0);
        TableLogBuffer tableLogBuffer = this.qsClippingTableLogBuffer;
        CoroutineDispatcher coroutineDispatcher = this.backgroundDispatcher;
        QSFragmentCompose$$ExternalSyntheticLambda0 qSFragmentCompose$$ExternalSyntheticLambda0 = new QSFragmentCompose$$ExternalSyntheticLambda0(0);
        qSFragmentCompose$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = new FrameLayoutTouchPassthrough(context, qSFragmentCompose$onCreateView$canScrollQs$1, qSFragmentCompose$onCreateView$frame$1, tableLogBuffer, coroutineDispatcher, qSFragmentCompose$$ExternalSyntheticLambda0);
        frameLayoutTouchPassthrough.addView(composeView, -1, -1);
        return frameLayoutTouchPassthrough;
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public final void onStart() {
        super.onStart();
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QSFragmentCompose$registerDumpable$1(this, QSFragmentComposeKt.instanceProvider.getNextId() + "-QSFragmentCompose", null), 3);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapseExpandAction(Runnable runnable) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setCollapseExpandAccessibilityAction(runnable);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapsedMediaVisibilityChangedListener(Consumer<Boolean> consumer) {
        this.collapsedMediaVisibilityChangedListener.setValue(consumer);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setContainerController(QSContainerController qSContainerController) {
        this.qsContainerController.setValue(qSContainerController);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setExpanded(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setQsExpanded(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        int i6;
        int i7;
        int i8;
        int i9;
        FrameLayoutTouchPassthrough containerView = getContainerView();
        if (containerView != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            int i10 = z2 ? 0 : i;
            if (z2) {
                i6 = 0;
                i8 = i4;
                i9 = i5;
                i7 = i2;
            } else {
                i6 = i3;
                i7 = i2;
                i8 = i4;
                i9 = i5;
            }
            containerView.setClipData(TuplesKt.to(boolValueOf, new NotificationScrimClipParams(i7, i8, i10, i6, i9)));
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeaderClickable(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeightOverride(int i) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setHeightOverride(i);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setInSplitShade(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setInSplitShade(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setIsNotificationPanelFullWidth(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setSmallScreen(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setListening(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverScrollAmount(int i) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setOverScrollAmount(i);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverscrolling(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setStackScrollerOverscrolling(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setPanelExpanded(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setPanelExpanded(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setPanelView(QS.HeightListener heightListener) {
        this.heightListener.setValue(heightListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQSContentPaddingBottom(int i) {
        setBottomContentPadding(i);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQqsHeightListener(QS.QqsHeightListener qqsHeightListener) {
        this.qqsHeightListener.setValue(qqsHeightListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsExpansion(float f, float f2, float f3, float f4) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setQsExpansionValue(f);
        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
        if (qSFragmentComposeViewModel2 == null) {
            qSFragmentComposeViewModel2 = null;
        }
        qSFragmentComposeViewModel2.setPanelExpansionFraction(f2);
        QSFragmentComposeViewModel qSFragmentComposeViewModel3 = this.viewModel;
        if (qSFragmentComposeViewModel3 == null) {
            qSFragmentComposeViewModel3 = null;
        }
        qSFragmentComposeViewModel3.setSquishinessFraction(f4);
        QSFragmentComposeViewModel qSFragmentComposeViewModel4 = this.viewModel;
        (qSFragmentComposeViewModel4 != null ? qSFragmentComposeViewModel4 : null).setProposedTranslation(f3);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQsVisible(boolean z) {
        FrameLayoutTouchPassthrough containerView = getContainerView();
        if (containerView != null) {
            containerView.setQsVisible(z);
        }
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setQsVisible(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setScrollListener(QS.ScrollListener scrollListener) {
        this.scrollListener.setValue(scrollListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setShouldUpdateSquishinessOnMedia(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setShouldUpdateSquishinessOnMedia(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.setTransitioningToFullShade(z);
        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
        if (qSFragmentComposeViewModel2 == null) {
            qSFragmentComposeViewModel2 = null;
        }
        qSFragmentComposeViewModel2.setLockscreenToShadeProgress(f);
        if (z) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel3 = this.viewModel;
            (qSFragmentComposeViewModel3 != null ? qSFragmentComposeViewModel3 : null).setSquishinessFraction(f2);
        }
    }
}
