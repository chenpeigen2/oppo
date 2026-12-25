package com.android.wm.shell.desktopmode;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpringDragToDesktopTransitionHandler extends DragToDesktopTransitionHandler {
    public static final Companion Companion;
    private static final float FREEFORM_TASKS_ANIM_OFFSET;
    private static final float FREEFORM_TASKS_INITIAL_SCALE;
    private static final float POSITION_SPRING_DAMPING_RATIO;
    private static final float POSITION_SPRING_STIFFNESS;
    private static final float SIZE_SPRING_DAMPING_RATIO;
    private static final float SIZE_SPRING_STIFFNESS;
    public static final String SYSTEM_PROPERTIES_GROUP = "persist.wm.debug.desktop_transitions.drag_to_desktop";
    private static final String TAG = "SpringDragToDesktopTransitionHandler";
    private final PhysicsAnimator.SpringConfig positionSpringConfig;
    private final PhysicsAnimator.SpringConfig sizeSpringConfig;

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        FREEFORM_TASKS_INITIAL_SCALE = companion.propertyValue("freeform_tasks_initial_scale", 100.0f, 0.9f);
        FREEFORM_TASKS_ANIM_OFFSET = companion.propertyValue("freeform_tasks_anim_offset", 100.0f, 0.5f);
        POSITION_SPRING_STIFFNESS = Companion.propertyValue$default(companion, "position_stiffness", 0.0f, 200.0f, 2, null);
        POSITION_SPRING_DAMPING_RATIO = companion.propertyValue("position_damping_ratio", 100.0f, 0.75f);
        SIZE_SPRING_STIFFNESS = Companion.propertyValue$default(companion, "size_stiffness", 0.0f, 200.0f, 2, null);
        SIZE_SPRING_DAMPING_RATIO = companion.propertyValue("size_damping_ratio", 100.0f, 1.0f);
    }

    public SpringDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional<BubbleController> optional, Supplier<SurfaceControl.Transaction> supplier, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController) {
        super(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, supplier, desktopState, desktopConfig, displayController, null);
        this.positionSpringConfig = new PhysicsAnimator.SpringConfig(POSITION_SPRING_STIFFNESS, POSITION_SPRING_DAMPING_RATIO);
        this.sizeSpringConfig = new PhysicsAnimator.SpringConfig(SIZE_SPRING_STIFFNESS, SIZE_SPRING_DAMPING_RATIO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateEndDragToDesktop$lambda$2(SpringDragToDesktopTransitionHandler springDragToDesktopTransitionHandler, DragToDesktopTransitionHandler.TransitionState transitionState, Transitions.TransitionFinishCallback transitionFinishCallback) {
        springDragToDesktopTransitionHandler.getOnTaskResizeAnimationListener().onAnimationEnd(transitionState.getDraggedTaskId());
        transitionFinishCallback.onTransitionFinished(null);
        springDragToDesktopTransitionHandler.clearState();
        springDragToDesktopTransitionHandler.getInteractionJankMonitor().end(116);
        springDragToDesktopTransitionHandler.getInteractionJankMonitor().end(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public void animateEndDragToDesktop(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        final DragToDesktopTransitionHandler.TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null change of dragged task");
            return;
        }
        final SurfaceControl leash = draggedTaskChange.getLeash();
        final List<TransitionInfo.Change> freeformTaskChanges = transitionStateRequireTransitionState.getFreeformTaskChanges();
        final Rect startAbsBounds = draggedTaskChange.getStartAbsBounds();
        final Rect endAbsBounds = draggedTaskChange.getEndAbsBounds();
        PointF pointFComputeCurrentVelocity = transitionStateRequireTransitionState.getDragAnimator().computeCurrentVelocity();
        transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
        final float scale = transitionStateRequireTransitionState.getDragAnimator().getScale();
        PointF position = transitionStateRequireTransitionState.getDragAnimator().getPosition();
        Rect rect = new Rect(startAbsBounds);
        rect.offsetTo((int) position.x, (int) position.y);
        Companion.logV("animateEndDragToDesktop: startBounds=%s, endBounds=%s, startScale=%f, startPosition=%s, startBoundsWithOffset=%s", startAbsBounds, endAbsBounds, Float.valueOf(scale), position, rect);
        DragToDesktopTransitionHandler.DragToDesktopStateListener dragToDesktopStateListener = getDragToDesktopStateListener();
        if (dragToDesktopStateListener != null) {
            dragToDesktopStateListener.onCommitToDesktopAnimationStart();
        }
        if (!getOnTaskResizeAnimationListener().onAnimationStart(transitionStateRequireTransitionState.getDraggedTaskId(), transaction, rect)) {
            transaction.apply();
        }
        final SurfaceControl.Transaction transaction2 = getTransactionSupplier().get();
        PhysicsAnimator physicsAnimatorAddUpdateListener = PhysicsAnimator.Companion.getInstance(rect).spring(FloatProperties.RECT_X, endAbsBounds.left, pointFComputeCurrentVelocity.x, this.positionSpringConfig).spring(FloatProperties.RECT_Y, endAbsBounds.top, pointFComputeCurrentVelocity.y, this.positionSpringConfig).spring(FloatProperties.RECT_WIDTH, endAbsBounds.width(), this.sizeSpringConfig).spring(FloatProperties.RECT_HEIGHT, endAbsBounds.height(), this.sizeSpringConfig).addUpdateListener(new PhysicsAnimator.UpdateListener() { // from class: com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler.animateEndDragToDesktop.1
            public final void onAnimationUpdateForProperty(Rect rect2, ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> arrayMap) {
                float animationFraction = SpringDragToDesktopTransitionHandler.Companion.getAnimationFraction(startAbsBounds, endAbsBounds, rect2);
                float f = scale;
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f, animationFraction, f);
                float fMax = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_ANIM_OFFSET != 1.0f ? Math.max(animationFraction - SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_ANIM_OFFSET, 0.0f) / (1.0f - SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_ANIM_OFFSET) : 0.0f;
                float f2 = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_INITIAL_SCALE;
                float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f2, fMax, f2);
                SurfaceControl.Transaction transaction3 = transaction2;
                SurfaceControl surfaceControl = leash;
                List<TransitionInfo.Change> list = freeformTaskChanges;
                transaction3.setScale(surfaceControl, fM, fM);
                transaction3.setPosition(surfaceControl, rect2.left, rect2.top);
                for (TransitionInfo.Change change : list) {
                    float f3 = 1.0f - fM2;
                    transaction3.setPosition(change.getLeash(), Cam$$ExternalSyntheticOutline0.m$1(change.getEndAbsBounds().width(), f3, 2.0f, change.getEndAbsBounds().left), Cam$$ExternalSyntheticOutline0.m$1(change.getEndAbsBounds().height(), f3, 2.0f, change.getEndAbsBounds().top));
                    transaction3.setScale(change.getLeash(), fM2, fM2);
                    transaction3.setAlpha(change.getLeash(), fMax);
                }
                if (this.getOnTaskResizeAnimationListener().onBoundsChange(transitionStateRequireTransitionState.getDraggedTaskId(), transaction2, rect2)) {
                    return;
                }
                transaction2.apply();
            }

            @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
            public /* bridge */ /* synthetic */ void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
                onAnimationUpdateForProperty((Rect) obj, (ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate>) arrayMap);
            }
        });
        SpringDragToDesktopTransitionHandler$$ExternalSyntheticLambda0 springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0 = new SpringDragToDesktopTransitionHandler$$ExternalSyntheticLambda0();
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$1 = transitionStateRequireTransitionState;
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        physicsAnimatorAddUpdateListener.withEndActions(springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0).start();
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public DragToDesktopTransitionHandler.DragToDesktopLayers calculateStartDragLayersWithDesktop(TransitionInfo transitionInfo) {
        return new DragToDesktopTransitionHandler.DragToDesktopLayers(-1, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1), (transitionInfo.getChanges().size() * 2) - 1, transitionInfo.getChanges().size() * 2);
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public void setupEndDragToDesktop(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        super.setupEndDragToDesktop(transitionInfo, transaction, transaction2);
        DragToDesktopTransitionHandler.TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change homeChange = transitionStateRequireTransitionState.getHomeChange();
        SurfaceControl leash = homeChange != null ? homeChange.getLeash() : null;
        if (leash == null) {
            Companion.logE("home leash is null", new Object[0]);
        } else {
            transaction2.hide(leash);
        }
        for (TransitionInfo.Change change : transitionStateRequireTransitionState.getFreeformTaskChanges()) {
            float f = FREEFORM_TASKS_INITIAL_SCALE;
            float f2 = 1.0f - f;
            transaction.setPosition(change.getLeash(), Cam$$ExternalSyntheticOutline0.m$1(change.getEndAbsBounds().width(), f2, 2.0f, change.getEndAbsBounds().left), Cam$$ExternalSyntheticOutline0.m$1(change.getEndAbsBounds().height(), f2, 2.0f, change.getEndAbsBounds().top));
            transaction.setScale(change.getLeash(), f, f);
            transaction.setAlpha(change.getLeash(), 0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getSYSTEM_PROPERTIES_GROUP$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logE(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, SpringDragToDesktopTransitionHandler.TAG, objArr);
            ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logV(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, SpringDragToDesktopTransitionHandler.TAG, objArr);
            ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        private final void logW(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, SpringDragToDesktopTransitionHandler.TAG, objArr);
            ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public static /* synthetic */ float propertyValue$default(Companion companion, String str, float f, float f2, int i, Object obj) {
            if ((i & 2) != 0) {
                f = 1.0f;
            }
            if ((i & 4) != 0) {
                f2 = 0.0f;
            }
            return companion.propertyValue(str, f, f2);
        }

        public final float getAnimationFraction(Rect rect, Rect rect2, Rect rect3) {
            if (rect.width() != rect2.width()) {
                return (rect3.width() - rect.width()) / (rect2.width() - rect.width());
            }
            if (rect.height() != rect2.height()) {
                return (rect3.height() - rect.height()) / (rect2.height() - rect.height());
            }
            logW("same start and end sizes, returning 0: startBounds=%s, endBounds=%s, animBounds=%s", rect, rect2, rect3);
            return 0.0f;
        }

        public final float getPOSITION_SPRING_DAMPING_RATIO() {
            return SpringDragToDesktopTransitionHandler.POSITION_SPRING_DAMPING_RATIO;
        }

        public final float getPOSITION_SPRING_STIFFNESS() {
            return SpringDragToDesktopTransitionHandler.POSITION_SPRING_STIFFNESS;
        }

        public final float getSIZE_SPRING_DAMPING_RATIO() {
            return SpringDragToDesktopTransitionHandler.SIZE_SPRING_DAMPING_RATIO;
        }

        public final float getSIZE_SPRING_STIFFNESS() {
            return SpringDragToDesktopTransitionHandler.SIZE_SPRING_STIFFNESS;
        }

        @VisibleForTesting
        public final float propertyValue(String str, float f, float f2) {
            return SystemProperties.getInt(FileProvider$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.drag_to_desktop.", str), (int) (f2 * f)) / f;
        }

        private Companion() {
        }
    }

    public /* synthetic */ SpringDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional optional, Supplier supplier, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, (i & 128) != 0 ? new Supplier() { // from class: com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        } : supplier, desktopState, desktopConfig, displayController);
    }

    public SpringDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional<BubbleController> optional, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController) {
        this(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, null, desktopState, desktopConfig, displayController, 128, null);
    }
}
