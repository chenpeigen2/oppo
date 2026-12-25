package com.android.wm.shell.desktopmode;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayTopology;
import android.hardware.display.DisplayTopologyGraph;
import android.util.SparseArray;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VisualIndicatorUpdateScheduler {
    private static final int BOUNDS_CHANGE_THRESHOLD_PX = 5;
    public static final Companion Companion = new Companion(null);
    private static final long DELAY_MILLIS = 800;
    private final CoroutineScope bgScope;
    private final DisplayController displayController;
    private DisplayTopologyGraph displayTopologyGraph;
    private final CoroutineDispatcher mainDispatcher;
    private Job updateJob;
    private final Rect previousBounds = new Rect();
    private DesktopModeVisualIndicator.IndicatorType previousIndicatorType = DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR;
    private final VisualIndicatorUpdateScheduler$displayTopologyListener$1 displayTopologyListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$displayTopologyListener$1
        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onTopologyChanged(DisplayTopology displayTopology) {
            this.this$0.displayTopologyGraph = displayTopology != null ? displayTopology.getGraph() : null;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopModeVisualIndicator.IndicatorType.values().length];
            try {
                iArr[DesktopModeVisualIndicator.IndicatorType.TO_FULLSCREEN_INDICATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_LEFT_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_RIGHT_INDICATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$schedule$1, reason: invalid class name and case insensitive filesystem */
    final class C18401 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        final /* synthetic */ DesktopModeVisualIndicator.IndicatorType $indicatorType;
        final /* synthetic */ DesktopModeVisualIndicator $visualIndicator;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$schedule$1$1, reason: invalid class name and collision with other inner class name */
        final class C06351 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $displayId;
            final /* synthetic */ DesktopModeVisualIndicator.IndicatorType $indicatorType;
            final /* synthetic */ DesktopModeVisualIndicator $visualIndicator;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06351(DesktopModeVisualIndicator desktopModeVisualIndicator, int i, DesktopModeVisualIndicator.IndicatorType indicatorType, Continuation continuation) {
                super(2, continuation);
                this.$visualIndicator = desktopModeVisualIndicator;
                this.$displayId = i;
                this.$indicatorType = indicatorType;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06351 c06351 = new C06351(this.$visualIndicator, this.$displayId, this.$indicatorType, continuation);
                c06351.L$0 = obj;
                return c06351;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C06351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.$visualIndicator;
                if (desktopModeVisualIndicator != null) {
                    desktopModeVisualIndicator.updateIndicatorWithType(this.$displayId, this.$indicatorType);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18401(DesktopModeVisualIndicator desktopModeVisualIndicator, int i, DesktopModeVisualIndicator.IndicatorType indicatorType, Continuation continuation) {
            super(2, continuation);
            this.$visualIndicator = desktopModeVisualIndicator;
            this.$displayId = i;
            this.$indicatorType = indicatorType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18401 c18401 = VisualIndicatorUpdateScheduler.this.new C18401(this.$visualIndicator, this.$displayId, this.$indicatorType, continuation);
            c18401.L$0 = obj;
            return c18401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r9, r2, r8) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r9)
                goto L5f
            L16:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3e
            L21:
                kotlin.ResultKt.throwOnFailure(r9)
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
                if (r9 != 0) goto L2d
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L2d:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r9
                r8.label = r4
                r4 = 800(0x320, double:3.953E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)
                if (r9 != r1) goto L3e
                goto L5e
            L3e:
                com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler r9 = com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler.this
                kotlinx.coroutines.CoroutineDispatcher r9 = com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler.access$getMainDispatcher$p(r9)
                com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$schedule$1$1 r2 = new com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$schedule$1$1
                com.android.wm.shell.desktopmode.DesktopModeVisualIndicator r4 = r8.$visualIndicator
                int r5 = r8.$displayId
                com.android.wm.shell.desktopmode.DesktopModeVisualIndicator$IndicatorType r6 = r8.$indicatorType
                r7 = 0
                r2.<init>(r4, r5, r6, r7)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r0
                r8.label = r3
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r8)
                if (r8 != r1) goto L5f
            L5e:
                return r1
            L5f:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler.C18401.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$displayTopologyListener$1] */
    public VisualIndicatorUpdateScheduler(ShellInit shellInit, @ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellBackgroundThread CoroutineScope coroutineScope, DisplayController displayController) {
        this.mainDispatcher = coroutineDispatcher;
        this.bgScope = coroutineScope;
        this.displayController = displayController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler.1
            @Override // java.lang.Runnable
            public final void run() {
                VisualIndicatorUpdateScheduler.this.onInit();
            }
        }, this);
    }

    private final boolean didBoundsChangeSignificantly(Rect rect) {
        return Math.abs(rect.left - this.previousBounds.left) > 5 || Math.abs(rect.top - this.previousBounds.top) > 5 || Math.abs(rect.right - this.previousBounds.right) > 5 || Math.abs(rect.bottom - this.previousBounds.bottom) > 5;
    }

    private final boolean isCursorNearAdjacentDisplayEdge(int i, int i2, float f, float f2) {
        SparseArray displayNodes;
        DisplayTopologyGraph.DisplayNode displayNode;
        List adjacentEdges;
        Object next;
        DisplayTopologyGraph.DisplayNode displayNode2;
        DisplayLayout displayLayout;
        DisplayTopologyGraph displayTopologyGraph = this.displayTopologyGraph;
        if (displayTopologyGraph != null && (displayNodes = displayTopologyGraph.getDisplayNodes()) != null && (displayNode = (DisplayTopologyGraph.DisplayNode) displayNodes.get(i)) != null && (adjacentEdges = displayNode.getAdjacentEdges()) != null) {
            Iterator it = adjacentEdges.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((DisplayTopologyGraph.AdjacentEdge) next).getPosition() == i2) {
                    break;
                }
            }
            DisplayTopologyGraph.AdjacentEdge adjacentEdge = (DisplayTopologyGraph.AdjacentEdge) next;
            if (adjacentEdge != null && (displayNode2 = adjacentEdge.getDisplayNode()) != null) {
                int displayId = displayNode2.getDisplayId();
                DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
                if (displayLayout2 == null || (displayLayout = this.displayController.getDisplayLayout(displayId)) == null) {
                    return false;
                }
                RectF rectFGlobalBoundsDp = displayLayout2.globalBoundsDp();
                RectF rectFGlobalBoundsDp2 = displayLayout.globalBoundsDp();
                if (i2 == 1) {
                    float fMax = Math.max(rectFGlobalBoundsDp.left, rectFGlobalBoundsDp2.left);
                    float fMin = Math.min(rectFGlobalBoundsDp.right, rectFGlobalBoundsDp2.right);
                    float fPxToDp = displayLayout2.pxToDp(Float.valueOf(f));
                    return fMax <= fPxToDp && fPxToDp <= fMin;
                }
                float fMax2 = Math.max(rectFGlobalBoundsDp.top, rectFGlobalBoundsDp2.top);
                float fMin2 = Math.min(rectFGlobalBoundsDp.bottom, rectFGlobalBoundsDp2.bottom);
                float fPxToDp2 = displayLayout2.pxToDp(Float.valueOf(f2));
                if (fMax2 <= fPxToDp2 && fPxToDp2 <= fMin2) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isPotentialCrossDisplayDrag(int i, DesktopModeVisualIndicator.IndicatorType indicatorType, float f, float f2) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[indicatorType.ordinal()];
        if (i2 == 1) {
            return isCursorNearAdjacentDisplayEdge(i, 1, f, f2);
        }
        if (i2 == 2) {
            return isCursorNearAdjacentDisplayEdge(i, 0, f, f2);
        }
        if (i2 != 3) {
            return false;
        }
        return isCursorNearAdjacentDisplayEdge(i, 2, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.displayController.addDisplayWindowListener(this.displayTopologyListener);
    }

    public final void schedule(int i, DesktopModeVisualIndicator.IndicatorType indicatorType, float f, float f2, Rect rect, DesktopModeVisualIndicator desktopModeVisualIndicator) {
        VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler;
        DesktopModeVisualIndicator.IndicatorType indicatorType2;
        if (!isPotentialCrossDisplayDrag(i, indicatorType, f, f2)) {
            Job job = this.updateJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            if (desktopModeVisualIndicator != null) {
                desktopModeVisualIndicator.updateIndicatorWithType(i, indicatorType);
                return;
            }
            return;
        }
        if (this.previousIndicatorType != indicatorType || didBoundsChangeSignificantly(rect)) {
            Job job2 = this.updateJob;
            if (job2 != null) {
                Job.Key key2 = Job.Key;
                job2.cancel(null);
            }
            visualIndicatorUpdateScheduler = this;
            indicatorType2 = indicatorType;
            visualIndicatorUpdateScheduler.updateJob = BuildersKt.launch$default(this.bgScope, null, null, visualIndicatorUpdateScheduler.new C18401(desktopModeVisualIndicator, i, indicatorType2, null), 3);
        } else {
            visualIndicatorUpdateScheduler = this;
            indicatorType2 = indicatorType;
        }
        visualIndicatorUpdateScheduler.previousIndicatorType = indicatorType2;
        visualIndicatorUpdateScheduler.previousBounds.set(rect);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
