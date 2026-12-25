package com.coui.animatekit.progressive;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.progressive.internal.AnimationPhase;
import com.coui.animatekit.progressive.internal.AnimationRequest;
import com.coui.animatekit.progressive.internal.ParticipantChanges;
import com.coui.animatekit.progressive.internal.ProgressiveAnimationController;
import com.coui.animatekit.progressive.internal.ProgressiveDebugLog;
import com.coui.animatekit.progressive.internal.ProgressiveGestureSession;
import com.coui.animatekit.progressive.internal.ProgressiveParameterSnapshot;
import com.coui.animatekit.progressive.internal.ProgressiveParticipantState;
import com.coui.animatekit.progressive.internal.ProgressiveProgressDriver;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HorizontalProgressiveAnimHelper implements IProgressiveAnimHelper {
    public static final Companion Companion = new Companion();
    private final ProgressiveAnimationController animationController;
    private HorizontalProgressiveConfig config;
    private List<? extends ViewGroup> containers;
    public boolean logEnabled;
    private final ProgressiveParameterSnapshot parameterSnapshot;
    private final ProgressiveParticipantState participants;
    private final ProgressiveProgressDriver progressDriver;
    private final ProgressiveGestureSession session;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public HorizontalProgressiveAnimHelper(List<? extends ViewGroup> list, HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.containers = CollectionsKt___CollectionsKt.toList(list);
        this.config = horizontalProgressiveConfig;
        ProgressiveGestureSession progressiveGestureSession = new ProgressiveGestureSession();
        this.session = progressiveGestureSession;
        ProgressiveParticipantState progressiveParticipantState = new ProgressiveParticipantState(this.containers, new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper$participants$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.logEnabled);
            }
        });
        this.participants = progressiveParticipantState;
        ProgressiveParameterSnapshot progressiveParameterSnapshot = new ProgressiveParameterSnapshot(new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper$parameterSnapshot$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.logEnabled);
            }
        });
        this.parameterSnapshot = progressiveParameterSnapshot;
        ProgressiveProgressDriver progressiveProgressDriver = new ProgressiveProgressDriver();
        this.progressDriver = progressiveProgressDriver;
        this.animationController = new ProgressiveAnimationController(horizontalProgressiveConfig, progressiveGestureSession, progressiveParameterSnapshot, progressiveProgressDriver, new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper$animationController$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.logEnabled);
            }
        }, new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper$animationController$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                HorizontalProgressiveAnimHelper.access$clearGestureCaches(this.this$0);
                return Unit.INSTANCE;
            }
        });
        progressiveParticipantState.setHasActiveSession(new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.1
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(HorizontalProgressiveAnimHelper.this.session.getHasSession());
            }
        });
        progressiveParticipantState.setOnMarkedDirty(new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProgressiveParticipantState progressiveParticipantState2 = HorizontalProgressiveAnimHelper.this.participants;
                final HorizontalProgressiveAnimHelper horizontalProgressiveAnimHelper = HorizontalProgressiveAnimHelper.this;
                Function0 function0 = new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(horizontalProgressiveAnimHelper.session.getHasSession());
                    }
                };
                long generation = horizontalProgressiveAnimHelper.session.getGeneration();
                final HorizontalProgressiveAnimHelper horizontalProgressiveAnimHelper2 = HorizontalProgressiveAnimHelper.this;
                progressiveParticipantState2.scheduleUpdateIfNeeded(function0, generation, new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.2.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Long invoke() {
                        return Long.valueOf(horizontalProgressiveAnimHelper2.session.getGeneration());
                    }
                });
                return Unit.INSTANCE;
            }
        });
        progressiveParticipantState.setOnParticipantsChanged(new Function0() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParticipantChanges participantChangesAccess$applyParticipantChangesIfDirty = HorizontalProgressiveAnimHelper.access$applyParticipantChangesIfDirty(HorizontalProgressiveAnimHelper.this);
                if (participantChangesAccess$applyParticipantChangesIfDirty.getChanged()) {
                    HorizontalProgressiveAnimHelper.this.animationController.rebuildGroupForCurrentPhase(HorizontalProgressiveAnimHelper.this.participants.getActiveViews());
                }
                List<View> removed = participantChangesAccess$applyParticipantChangesIfDirty.getRemoved();
                HorizontalProgressiveAnimHelper horizontalProgressiveAnimHelper = HorizontalProgressiveAnimHelper.this;
                Iterator<T> it = removed.iterator();
                while (it.hasNext()) {
                    horizontalProgressiveAnimHelper.animationController.removeView((View) it.next());
                }
                return Unit.INSTANCE;
            }
        });
        progressiveParticipantState.watchMainContainers();
    }

    public static final ParticipantChanges access$applyParticipantChangesIfDirty(HorizontalProgressiveAnimHelper horizontalProgressiveAnimHelper) {
        View triggerView = horizontalProgressiveAnimHelper.session.getTriggerView();
        if (triggerView == null) {
            triggerView = horizontalProgressiveAnimHelper.parameterSnapshot.getTriggerView();
        }
        int lastOffsetX = horizontalProgressiveAnimHelper.session.getLastOffsetX();
        float rubberbandOffset = horizontalProgressiveAnimHelper.session.getPhase() == AnimationPhase.RUBBERBAND_DRAG ? horizontalProgressiveAnimHelper.session.getRubberbandOffset() : 0.0f;
        ParticipantChanges participantChangesApplyChangesIfDirty = horizontalProgressiveAnimHelper.participants.applyChangesIfDirty();
        boolean z = true;
        if (participantChangesApplyChangesIfDirty.getChanged()) {
            horizontalProgressiveAnimHelper.parameterSnapshot.rebuildIndices(horizontalProgressiveAnimHelper.participants.getActiveViews(), horizontalProgressiveAnimHelper.session.getTouchY(), triggerView);
            horizontalProgressiveAnimHelper.session.bindTrigger(horizontalProgressiveAnimHelper.parameterSnapshot);
            Iterator<T> it = participantChangesApplyChangesIfDirty.getAdded().iterator();
            while (it.hasNext()) {
                horizontalProgressiveAnimHelper.animationController.prepareAddedView((View) it.next(), lastOffsetX, rubberbandOffset, horizontalProgressiveAnimHelper.participants.getActiveViews());
            }
            if (horizontalProgressiveAnimHelper.logEnabled && !participantChangesApplyChangesIfDirty.getAdded().isEmpty()) {
                for (View view : participantChangesApplyChangesIfDirty.getAdded()) {
                    ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
                    String strViewTag = progressiveDebugLog.viewTag(view);
                    ProgressiveParameterSnapshot progressiveParameterSnapshot = horizontalProgressiveAnimHelper.parameterSnapshot;
                    int iParameterIndexOf = progressiveParameterSnapshot.parameterIndexOf(view, progressiveParameterSnapshot.triggerIndex);
                    AnimationPhase phase = horizontalProgressiveAnimHelper.session.getPhase();
                    StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iParameterIndexOf, "participantAdded ", strViewTag, " index=", " phase=");
                    sbM4621m.append(phase);
                    progressiveDebugLog.d(true, sbM4621m.toString());
                }
            }
        }
        if (horizontalProgressiveAnimHelper.session.getHasSession()) {
            ProgressiveGestureSession progressiveGestureSession = horizontalProgressiveAnimHelper.session;
            if (horizontalProgressiveAnimHelper.participants.getActiveViews().isEmpty() && !horizontalProgressiveAnimHelper.session.getHasSession()) {
                z = false;
            }
            progressiveGestureSession.setHasSession(z);
        }
        return participantChangesApplyChangesIfDirty;
    }

    public static final void access$clearGestureCaches(HorizontalProgressiveAnimHelper horizontalProgressiveAnimHelper) {
        ProgressiveDebugLog.INSTANCE.d(horizontalProgressiveAnimHelper.logEnabled, "clearGestureCaches active=" + horizontalProgressiveAnimHelper.participants.getActiveViews().size() + " gen=" + horizontalProgressiveAnimHelper.session.getGeneration());
        horizontalProgressiveAnimHelper.participants.clearSessionViews();
        horizontalProgressiveAnimHelper.parameterSnapshot.clear();
        horizontalProgressiveAnimHelper.session.clearGestureCaches();
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void addGroup(View view, View... viewArr) {
        if (viewArr.length == 0) {
            Path$$ExternalSyntheticBUOutline0.m("addGroup requires at least one member besides primary");
            return;
        }
        this.parameterSnapshot.addGroup(view, (View[]) Arrays.copyOf(viewArr, viewArr.length));
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        progressiveDebugLog.d(this.logEnabled, KeyguardLogger$$ExternalSyntheticOutline0.m("addGroup primary=", progressiveDebugLog.viewTag(view), " members=", viewArr.length));
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void downTo(MotionEvent motionEvent, int i) {
        AnimateKitLog.INSTANCE.debugCurve(this, "parentOffsetX", i);
        this.session.begin(Float.valueOf(motionEvent.getRawY()), i);
        ParticipantChanges participantChangesRebuildActiveViews = this.participants.rebuildActiveViews();
        this.parameterSnapshot.buildAtDown(this.participants.getActiveViews(), this.session.getTouchY());
        this.session.bindTrigger(this.parameterSnapshot);
        this.animationController.syncOffset(this.participants.getActiveViews(), i);
        Iterator<T> it = participantChangesRebuildActiveViews.getAdded().iterator();
        while (it.hasNext()) {
            this.animationController.prepareAddedView((View) it.next(), i, 0.0f, this.participants.getActiveViews());
        }
        Iterator<T> it2 = participantChangesRebuildActiveViews.getRemoved().iterator();
        while (it2.hasNext()) {
            this.animationController.removeView((View) it2.next());
        }
        this.session.setHasSession(!this.participants.getActiveViews().isEmpty());
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        boolean z = this.logEnabled;
        Float touchY = this.session.getTouchY();
        long generation = this.session.getGeneration();
        int triggerIndex = this.session.getTriggerIndex();
        View triggerView = this.session.getTriggerView();
        String strViewTag = triggerView != null ? progressiveDebugLog.viewTag(triggerView) : null;
        int size = this.participants.getActiveViews().size();
        int size2 = participantChangesRebuildActiveViews.getAdded().size();
        int size3 = participantChangesRebuildActiveViews.getRemoved().size();
        int size4 = this.participants.getRegisteredViews().size();
        boolean hasSession = this.session.getHasSession();
        StringBuilder sb = new StringBuilder("downTo offset=");
        sb.append(i);
        sb.append(" touchY=");
        sb.append(touchY);
        sb.append(" gen=");
        sb.append(generation);
        sb.append(" triggerIndex=");
        sb.append(triggerIndex);
        sb.append(" trigger=");
        sb.append(strViewTag);
        sb.append(" active=");
        sb.append(size);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(size2, size3, " added=", " removed=", sb);
        sb.append(" registered=");
        sb.append(size4);
        sb.append(" hasSession=");
        sb.append(hasSession);
        progressiveDebugLog.d(z, sb.toString());
        this.animationController.dumpViewStates("down", this.participants.getActiveViews());
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void flingTo(int i, final Function1 function1) {
        long generation = this.session.getGeneration();
        int iBeginRelease = this.session.beginRelease(i);
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        boolean z = this.logEnabled;
        float releaseVelocityPxPerSecond = this.session.getReleaseVelocityPxPerSecond();
        int size = this.participants.getActiveViews().size();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("flingTo old=", iBeginRelease, i, " target=", " releaseVelocity=");
        ChildHelper$$ExternalSyntheticOutline0.m(releaseVelocityPxPerSecond, size, " active=", " gen=", sbM);
        sbM.append(generation);
        progressiveDebugLog.d(z, sbM.toString());
        AnimateKitLog.INSTANCE.debugCurve(this, "parentOffsetX", i);
        this.animationController.startGroup(this.participants.getActiveViews(), new AnimationRequest(AnimationPhase.RELEASE, i, 0.0f, true, this.session.getReleaseVelocityPxPerSecond(), iBeginRelease, generation), new Function1() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.flingTo.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void flingToRubberband(final Function1 function1) {
        if (this.session.getRubberbandOffset() == 0.0f && this.session.getPhase() != AnimationPhase.RUBBERBAND_DRAG) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "flingToRubberbandSkip");
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        int iBeginRubberbandRelease = this.session.beginRubberbandRelease();
        long generation = this.session.getGeneration();
        ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "flingToRubberband parentOffset=" + iBeginRubberbandRelease + " gen=" + generation);
        this.animationController.startGroup(this.participants.getActiveViews(), new AnimationRequest(AnimationPhase.RUBBERBAND_RELEASE, iBeginRubberbandRelease, 0.0f, true, this.session.getReleaseVelocityPxPerSecond(), iBeginRubberbandRelease, generation), new Function1() { // from class: com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper.flingToRubberband.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                Function1 function12 = function1;
                if (function12 != null) {
                    function12.invoke(bool);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean isLogicRunning() {
        return !this.session.getPhase().isRubberband() && this.animationController.progressLogicRefCount > 0;
    }

    public final boolean isRubberbandLogicRunning() {
        return this.session.getPhase().isRubberband() && this.animationController.progressLogicRefCount > 0;
    }

    public final boolean isRubberbandRunning() {
        return this.session.getPhase().isRubberband() && this.animationController.isRunning();
    }

    public final boolean isRunning() {
        return !this.session.getPhase().isRubberband() && this.animationController.isRunning();
    }

    public final void moveTo(int i) {
        if (this.participants.getActiveViews().isEmpty()) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.session.getLastOffsetX(), i, "moveToEmpty active=0 old=", " new="));
            this.session.setLastOffsetX(i);
            return;
        }
        ProgressiveParameterSnapshot progressiveParameterSnapshot = this.parameterSnapshot;
        LinkedHashSet<View> activeViews = this.participants.getActiveViews();
        Float touchY = this.session.getTouchY();
        View triggerView = this.session.getTriggerView();
        if (triggerView == null) {
            triggerView = this.parameterSnapshot.getTriggerView();
        }
        if (progressiveParameterSnapshot.maybeRebuildForDrag(activeViews, touchY, triggerView, SystemClock.uptimeMillis())) {
            this.session.bindTrigger(this.parameterSnapshot);
        }
        int lastOffsetX = this.session.getLastOffsetX();
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        boolean z = this.logEnabled;
        AnimationPhase phase = this.session.getPhase();
        int size = this.participants.getActiveViews().size();
        long generation = this.session.getGeneration();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("moveTo old=", lastOffsetX, i, " new=", " delta=");
        sbM.append(i - lastOffsetX);
        sbM.append(" phaseBefore=");
        sbM.append(phase);
        sbM.append(" active=");
        sbM.append(size);
        sbM.append(" gen=");
        sbM.append(generation);
        progressiveDebugLog.d(z, sbM.toString());
        AnimateKitLog.INSTANCE.debugCurve(this, "parentOffsetX", i);
        if (this.session.getPhase().isRubberband()) {
            this.session.setRubberbandOffset(0.0f);
        }
        this.session.onMove(i);
        this.animationController.startGroup(this.participants.getActiveViews(), new AnimationRequest(AnimationPhase.DRAG, i, 0.0f, lastOffsetX, this.session.getGeneration(), 16), null);
    }

    public final void moveToRubberband(float f, int i) {
        if (this.participants.getActiveViews().isEmpty()) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "moveToRubberbandEmpty");
            return;
        }
        float rubberbandOffset = this.session.getRubberbandOffset();
        AnimationPhase animationPhase = AnimationPhase.RUBBERBAND_DRAG;
        if (rubberbandOffset == f && this.session.getLastOffsetX() == i && this.session.getPhase() == animationPhase) {
            return;
        }
        this.session.beginRubberbandDrag(f, i);
        ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "moveToRubberband rubberbandOffset=" + f + " parentOffset=" + i);
        this.animationController.startGroup(this.participants.getActiveViews(), new AnimationRequest(animationPhase, i, f, 0, this.session.getGeneration(), 48), null);
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void register(View... viewArr) {
        if (this.participants.register((View[]) Arrays.copyOf(viewArr, viewArr.length))) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, TextFieldBuffer$$ExternalSyntheticOutline0.m(viewArr.length, this.participants.getRegisteredViews().size(), "register count=", " total="));
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void registerContainer(ViewGroup viewGroup, View view) {
        if (this.participants.registerContainer(viewGroup, view)) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            progressiveDebugLog.d(this.logEnabled, CursorUtil$$ExternalSyntheticOutline0.m("registerContainer container=", progressiveDebugLog.viewTag(viewGroup), " excluded=", view != null ? progressiveDebugLog.viewTag(view) : null));
        }
    }

    public final void release() {
        ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "release gen=" + this.session.getGeneration() + " phase=" + this.session.getPhase() + " running=" + this.animationController.isRunning());
        ProgressiveGestureSession progressiveGestureSession = this.session;
        progressiveGestureSession.generation = progressiveGestureSession.generation + 1;
        this.animationController.cancelAll();
        this.participants.clearSessionViews();
        this.parameterSnapshot.clear();
        this.animationController.clearAllState();
        this.session.reset();
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void removeGroup(View view) {
        if (this.parameterSnapshot.removeGroup(view)) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            progressiveDebugLog.d(this.logEnabled, "removeGroup primary=" + progressiveDebugLog.viewTag(view));
        }
    }

    public final void setLogEnabled(boolean z) {
        this.logEnabled = z;
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void setOnProgressCallback(int i, int i2, Function1 function1) {
        this.progressDriver.configure(i, i2, function1);
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void setOnTranslationChangedCallback(Function2 function2) {
        this.animationController.setOnTranslationXChanged(function2);
    }

    public final void skipRubberbandToEnd() {
        if (this.session.getPhase().isRubberband() || this.session.getRubberbandOffset() != 0.0f) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "skipRubberbandToEnd");
            this.animationController.skipRubberbandToEnd(this.participants.getActiveViews());
        }
    }

    public final void skipToEnd() {
        boolean zIsRubberband = this.session.getPhase().isRubberband();
        boolean z = this.logEnabled;
        if (zIsRubberband) {
            ProgressiveDebugLog.INSTANCE.d(z, "skipToEndIgnoredDuringRubberband");
            return;
        }
        ProgressiveDebugLog.INSTANCE.d(z, "skipToEnd phase=" + this.session.getPhase());
        this.animationController.skipToEnd(this.participants.getActiveViews());
        if (this.session.getPhase() != AnimationPhase.IDLE) {
            this.session.finishPhase();
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void unregister(View... viewArr) {
        if (this.participants.unregister((View[]) Arrays.copyOf(viewArr, viewArr.length))) {
            ProgressiveDebugLog.INSTANCE.d(this.logEnabled, TextFieldBuffer$$ExternalSyntheticOutline0.m(viewArr.length, this.participants.getRegisteredViews().size(), "unregister count=", " total="));
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void unregisterContainer(ViewGroup viewGroup) {
        if (this.participants.unregisterContainer(viewGroup)) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            progressiveDebugLog.d(this.logEnabled, "unregisterContainer container=" + progressiveDebugLog.viewTag(viewGroup));
        }
    }

    public final void update(List<? extends ViewGroup> list, HorizontalProgressiveConfig horizontalProgressiveConfig) {
        boolean z;
        List<? extends ViewGroup> list2 = CollectionsKt___CollectionsKt.toList(list);
        List<? extends ViewGroup> list3 = this.containers;
        if (list3.size() != list2.size()) {
            z = false;
            break;
        }
        Iterable indices = CollectionsKt__CollectionsKt.getIndices(list3);
        if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
            Iterator it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (list3.get(iNextInt) != list2.get(iNextInt)) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        boolean z2 = !z;
        if (!z) {
            release();
            this.containers = list2;
            this.participants.updateMainContainers(list2);
        }
        updateConfig(horizontalProgressiveConfig);
        ProgressiveDebugLog.INSTANCE.d(this.logEnabled, KeyguardLogger$$ExternalSyntheticOutline0.m("update containersChanged=", z2, " containers=", list2.size()));
    }

    public final void updateConfig(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
        this.animationController.updateConfig(horizontalProgressiveConfig);
        ProgressiveDebugLog.INSTANCE.d(this.logEnabled, "updateConfig");
    }

    public final void updateContainers(ViewGroup... viewGroupArr) {
        updateContainers(ArraysKt___ArraysKt.toList(viewGroupArr));
    }

    public final void updateContainers(List<? extends ViewGroup> list) {
        update(list, this.config);
    }

    public HorizontalProgressiveAnimHelper(List<? extends ViewGroup> list) {
        this(list, 0);
    }

    public HorizontalProgressiveAnimHelper(List list, int i) {
        this((List<? extends ViewGroup>) list, new HorizontalProgressiveConfig(0.15f, 0.25f, 0.04f, 5.85f, 0.5f, 0.2f, 0.04f, Float.MAX_VALUE, 12000.0f, 0.1f, 0.25f, 0.25f, 0.25f));
    }

    public HorizontalProgressiveAnimHelper(ViewGroup... viewGroupArr) {
        this(ArraysKt___ArraysKt.toList(viewGroupArr), 0);
    }
}
