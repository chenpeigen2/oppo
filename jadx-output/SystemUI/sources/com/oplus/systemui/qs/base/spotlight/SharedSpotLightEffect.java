package com.oplus.systemui.qs.base.spotlight;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.OplusMediaPanelAnimator;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.oplus.graphics.OplusPathAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SharedSpotLightEffect {
    public static final SharedSpotLightEffect INSTANCE = new SharedSpotLightEffect();
    private static final String TAG = "SharedSpotLightEffect";
    public static boolean isOneHandedEnable;
    private static MotionEvent lastSpotLightDownEvent;
    private static final OplusPathAdapter oplusPathAdapter;
    public static int screenHeight;
    private static final int[] spotLightTmpCardLoc;
    private static final Path tempPath;
    private static final Map<Integer, TypeState> typeStates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpotLightSession {
        public int activePointerId;
        public boolean awaitingExtinguishEnd;
        private final Path clipPath;
        private final COUISpotLightEffectDrawable drawable;
        public boolean isSupportSpotLight;
        private COUISpotLightEffect.SpotLightType lastAppliedConfig;
        public boolean layerActive;
        public boolean pausedOutsideBounds;
        public boolean recycling;

        public SpotLightSession(COUISpotLightEffectDrawable cOUISpotLightEffectDrawable, Path path, int i, boolean z, boolean z2, boolean z3, boolean z4, COUISpotLightEffect.SpotLightType spotLightType, boolean z5) {
            this.drawable = cOUISpotLightEffectDrawable;
            this.clipPath = path;
            this.activePointerId = i;
            this.pausedOutsideBounds = z;
            this.layerActive = z2;
            this.awaitingExtinguishEnd = z3;
            this.recycling = z4;
            this.lastAppliedConfig = spotLightType;
            this.isSupportSpotLight = z5;
        }

        public final COUISpotLightEffectDrawable component1() {
            return this.drawable;
        }

        public final Path component2() {
            return this.clipPath;
        }

        public final COUISpotLightEffect.SpotLightType component8() {
            return this.lastAppliedConfig;
        }

        public final SpotLightSession copy(COUISpotLightEffectDrawable cOUISpotLightEffectDrawable, Path path, int i, boolean z, boolean z2, boolean z3, boolean z4, COUISpotLightEffect.SpotLightType spotLightType, boolean z5) {
            return new SpotLightSession(cOUISpotLightEffectDrawable, path, i, z, z2, z3, z4, spotLightType, z5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpotLightSession)) {
                return false;
            }
            SpotLightSession spotLightSession = (SpotLightSession) obj;
            return Intrinsics.areEqual(this.drawable, spotLightSession.drawable) && Intrinsics.areEqual(this.clipPath, spotLightSession.clipPath) && this.activePointerId == spotLightSession.activePointerId && this.pausedOutsideBounds == spotLightSession.pausedOutsideBounds && this.layerActive == spotLightSession.layerActive && this.awaitingExtinguishEnd == spotLightSession.awaitingExtinguishEnd && this.recycling == spotLightSession.recycling && this.lastAppliedConfig == spotLightSession.lastAppliedConfig && this.isSupportSpotLight == spotLightSession.isSupportSpotLight;
        }

        public final int getActivePointerId() {
            return this.activePointerId;
        }

        public final boolean getAwaitingExtinguishEnd() {
            return this.awaitingExtinguishEnd;
        }

        public final Path getClipPath() {
            return this.clipPath;
        }

        public final COUISpotLightEffectDrawable getDrawable() {
            return this.drawable;
        }

        public final COUISpotLightEffect.SpotLightType getLastAppliedConfig() {
            return this.lastAppliedConfig;
        }

        public final boolean getLayerActive() {
            return this.layerActive;
        }

        public final boolean getPausedOutsideBounds() {
            return this.pausedOutsideBounds;
        }

        public final boolean getRecycling() {
            return this.recycling;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.activePointerId, (this.clipPath.hashCode() + (this.drawable.hashCode() * 31)) * 31, 31), 31, this.pausedOutsideBounds), 31, this.layerActive), 31, this.awaitingExtinguishEnd), 31, this.recycling);
            COUISpotLightEffect.SpotLightType spotLightType = this.lastAppliedConfig;
            return Boolean.hashCode(this.isSupportSpotLight) + ((iM + (spotLightType == null ? 0 : spotLightType.hashCode())) * 31);
        }

        public final void setActivePointerId(int i) {
            this.activePointerId = i;
        }

        public final void setAwaitingExtinguishEnd(boolean z) {
            this.awaitingExtinguishEnd = z;
        }

        public final void setLastAppliedConfig(COUISpotLightEffect.SpotLightType spotLightType) {
            this.lastAppliedConfig = spotLightType;
        }

        public final void setLayerActive(boolean z) {
            this.layerActive = z;
        }

        public final void setPausedOutsideBounds(boolean z) {
            this.pausedOutsideBounds = z;
        }

        public final void setRecycling(boolean z) {
            this.recycling = z;
        }

        public final void setSupportSpotLight(boolean z) {
            this.isSupportSpotLight = z;
        }

        public String toString() {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.drawable;
            Path path = this.clipPath;
            int i = this.activePointerId;
            boolean z = this.pausedOutsideBounds;
            boolean z2 = this.layerActive;
            boolean z3 = this.awaitingExtinguishEnd;
            boolean z4 = this.recycling;
            COUISpotLightEffect.SpotLightType spotLightType = this.lastAppliedConfig;
            boolean z5 = this.isSupportSpotLight;
            StringBuilder sb = new StringBuilder("SpotLightSession(drawable=");
            sb.append(cOUISpotLightEffectDrawable);
            sb.append(", clipPath=");
            sb.append(path);
            sb.append(", activePointerId=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ", pausedOutsideBounds=", ", layerActive=", sb, z);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", awaitingExtinguishEnd=", ", recycling=", sb, z2, z3);
            sb.append(z4);
            sb.append(", lastAppliedConfig=");
            sb.append(spotLightType);
            sb.append(", isSupportSpotLight=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z5);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TypeState {
        private final ArrayDeque idleSessions;
        private final SparseArray<SpotLightSession> runningSessions;

        public TypeState(ArrayDeque arrayDeque, SparseArray<SpotLightSession> sparseArray) {
            this.idleSessions = arrayDeque;
            this.runningSessions = sparseArray;
        }

        public final ArrayDeque component1() {
            return this.idleSessions;
        }

        public final SparseArray<SpotLightSession> component2() {
            return this.runningSessions;
        }

        public final TypeState copy(ArrayDeque arrayDeque, SparseArray<SpotLightSession> sparseArray) {
            return new TypeState(arrayDeque, sparseArray);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TypeState)) {
                return false;
            }
            TypeState typeState = (TypeState) obj;
            return Intrinsics.areEqual(this.idleSessions, typeState.idleSessions) && Intrinsics.areEqual(this.runningSessions, typeState.runningSessions);
        }

        public final ArrayDeque getIdleSessions() {
            return this.idleSessions;
        }

        public final SparseArray<SpotLightSession> getRunningSessions() {
            return this.runningSessions;
        }

        public final int hashCode() {
            return this.runningSessions.hashCode() + (this.idleSessions.hashCode() * 31);
        }

        public String toString() {
            return "TypeState(idleSessions=" + this.idleSessions + ", runningSessions=" + this.runningSessions + ")";
        }
    }

    static {
        Path path = new Path();
        tempPath = path;
        oplusPathAdapter = new OplusPathAdapter(path, 1);
        typeStates = new LinkedHashMap();
        spotLightTmpCardLoc = new int[2];
    }

    public static final int access$resolveSessionType(SharedSpotLightEffect sharedSpotLightEffect, TypeState typeState) {
        Object next;
        sharedSpotLightEffect.getClass();
        Iterator<T> it = typeStates.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Map.Entry) next).getValue() == typeState) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return ((Number) entry.getKey()).intValue();
        }
        return -1;
    }

    public static void applySpotLightPosition(COUISpotLightEffectDrawable cOUISpotLightEffectDrawable, float f, float f2, int i, int i2) {
        float f3 = i;
        cOUISpotLightEffectDrawable.setLightPosition(RangesKt___RangesKt.coerceIn(f, 0.0f, f3) / f3, (isOneHandedEnable ? RangesKt___RangesKt.coerceIn(f2 - (screenHeight / 2), 0.0f, i2) : RangesKt___RangesKt.coerceIn(f2, 0.0f, i2)) / i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void detach(View view, String str) {
        TypeState typeState;
        IQSSpotLightConfig iQSSpotLightConfig = view instanceof IQSSpotLightConfig ? (IQSSpotLightConfig) view : null;
        if (iQSSpotLightConfig == null || (typeState = typeStates.get(Integer.valueOf(iQSSpotLightConfig.getSpotLightType()))) == null) {
            return;
        }
        INSTANCE.getClass();
        int iIdentityHashCode = System.identityHashCode(view);
        SpotLightSession spotLightSessionFindRunningSession = findRunningSession(typeState, iIdentityHashCode, view);
        if (spotLightSessionFindRunningSession != null && typeState.getRunningSessions().get(iIdentityHashCode) == spotLightSessionFindRunningSession) {
            typeState.getRunningSessions().remove(iIdentityHashCode);
            if (spotLightSessionFindRunningSession.getRecycling()) {
                return;
            }
            spotLightSessionFindRunningSession.setRecycling(true);
            spotLightSessionFindRunningSession.setAwaitingExtinguishEnd(false);
            spotLightSessionFindRunningSession.setLayerActive(false);
            spotLightSessionFindRunningSession.setActivePointerId(-1);
            spotLightSessionFindRunningSession.setPausedOutsideBounds(false);
            spotLightSessionFindRunningSession.setSupportSpotLight(false);
            spotLightSessionFindRunningSession.getDrawable().invalidateSelf();
            recycleSession(iQSSpotLightConfig.getSpotLightType(), typeState, spotLightSessionFindRunningSession, str);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                String strTypeToString = typeToString(iQSSpotLightConfig.getSpotLightType());
                String strHostLog = hostLog(view);
                String strSessionLog = sessionLog(spotLightSessionFindRunningSession);
                String strTypeStateLog = typeStateLog(iQSSpotLightConfig.getSpotLightType(), typeState);
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("detach ", strTypeToString, " ", strHostLog, " session=");
                sbM.append(strSessionLog);
                sbM.append(" ");
                sbM.append(strTypeStateLog);
                Log.d("SystemUi--QuickSettings", "SharedSpotLightEffect-->".concat(sbM.toString()));
            }
        }
    }

    public static void dispatchSpotLightToCard(SpotLightSession spotLightSession, View view, MotionEvent motionEvent, float f, float f2) {
        if (view == null) {
            return;
        }
        float left = (f - view.getLeft()) - view.getTranslationX();
        float top = (f2 - view.getTop()) - view.getTranslationY();
        int width = view.getWidth();
        int height = view.getHeight();
        SharedSpotLightEffect$$ExternalSyntheticLambda0 sharedSpotLightEffect$$ExternalSyntheticLambda0 = new SharedSpotLightEffect$$ExternalSyntheticLambda0();
        sharedSpotLightEffect$$ExternalSyntheticLambda0.f$0 = spotLightSession;
        sharedSpotLightEffect$$ExternalSyntheticLambda0.f$1 = motionEvent;
        VarHandle.storeStoreFence();
        if (width <= 0 || height <= 0) {
            sharedSpotLightEffect$$ExternalSyntheticLambda0.invoke(Float.valueOf(left), Float.valueOf(top));
            return;
        }
        view.getLocationOnScreen(spotLightTmpCardLoc);
        sharedSpotLightEffect$$ExternalSyntheticLambda0.invoke(Float.valueOf(left + ((motionEvent.getRawX() - r3[0]) - left)), Float.valueOf(top + ((motionEvent.getRawY() - r3[1]) - top)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void draw(View view, Canvas canvas) {
        TypeState typeState;
        IQSSpotLightConfig iQSSpotLightConfig = view instanceof IQSSpotLightConfig ? (IQSSpotLightConfig) view : null;
        if (iQSSpotLightConfig == null || !iQSSpotLightConfig.isViewSupportSpotLight() || (typeState = typeStates.get(Integer.valueOf(iQSSpotLightConfig.getSpotLightType()))) == null) {
            return;
        }
        INSTANCE.getClass();
        SpotLightSession spotLightSessionFindRunningSession = findRunningSession(typeState, System.identityHashCode(view), view);
        if (spotLightSessionFindRunningSession != null && spotLightSessionFindRunningSession.isSupportSpotLight && spotLightSessionFindRunningSession.getLayerActive()) {
            if (spotLightSessionFindRunningSession.getClipPath().isEmpty()) {
                spotLightSessionFindRunningSession.getDrawable().draw(canvas);
                return;
            }
            Path clipPath = spotLightSessionFindRunningSession.getClipPath();
            int iSave = canvas.save();
            canvas.clipPath(clipPath);
            try {
                spotLightSessionFindRunningSession.getDrawable().draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public static SpotLightSession findRunningSession(TypeState typeState, int i, View view) {
        SpotLightSession spotLightSession = typeState.getRunningSessions().get(i);
        if (spotLightSession != null && spotLightSession.getDrawable().getCallback() == view) {
            return spotLightSession;
        }
        return null;
    }

    public static String hostLog(View view) {
        return view == null ? "host=null" : CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(view.getClass().getSimpleName(), " hostKey=0x", Integer.toHexString(System.identityHashCode(view)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onTouchEvent(android.view.View r29, android.view.MotionEvent r30) {
        /*
            Method dump skipped, instructions count: 985
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect.onTouchEvent(android.view.View, android.view.MotionEvent):void");
    }

    public static final void recycleLastTouchEvent() {
        MotionEvent motionEvent = lastSpotLightDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        lastSpotLightDownEvent = null;
    }

    public static void recycleSession(int i, TypeState typeState, SpotLightSession spotLightSession, String str) {
        Drawable.Callback callback = spotLightSession.getDrawable().getCallback();
        String strHostLog = hostLog(callback instanceof View ? (View) callback : null);
        spotLightSession.getDrawable().setCallback(null);
        spotLightSession.getDrawable().cancel();
        resetSessionState(spotLightSession);
        if (typeState.getIdleSessions().getSize() < 1) {
            typeState.getIdleSessions().addLast(spotLightSession);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                INSTANCE.getClass();
                String strTypeToString = typeToString(i);
                String strSessionLog = sessionLog(spotLightSession);
                String strTypeStateLog = typeStateLog(i, typeState);
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("recycleSession keep ", strTypeToString, " reason=", str, " ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strHostLog, " session=", strSessionLog, " ");
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(strTypeStateLog, "SharedSpotLightEffect-->", "SystemUi--QuickSettings", sbM);
                return;
            }
            return;
        }
        spotLightSession.getDrawable().setCallback(null);
        spotLightSession.getDrawable().cancel();
        resetSessionState(spotLightSession);
        spotLightSession.setLastAppliedConfig(null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            INSTANCE.getClass();
            String strTypeToString2 = typeToString(i);
            String strSessionLog2 = sessionLog(spotLightSession);
            String strTypeStateLog2 = typeStateLog(i, typeState);
            StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("recycleSession release ", strTypeToString2, " reason=", str, " ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM2, strHostLog, " session=", strSessionLog2, " ");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(strTypeStateLog2, "SharedSpotLightEffect-->", "SystemUi--QuickSettings", sbM2);
        }
    }

    public static void resetSessionState(SpotLightSession spotLightSession) {
        spotLightSession.setActivePointerId(-1);
        spotLightSession.setPausedOutsideBounds(false);
        spotLightSession.setLayerActive(false);
        spotLightSession.setAwaitingExtinguishEnd(false);
        spotLightSession.getClipPath().rewind();
    }

    public static String sessionLog(SpotLightSession spotLightSession) {
        String hexString = Integer.toHexString(System.identityHashCode(spotLightSession));
        String hexString2 = Integer.toHexString(System.identityHashCode(spotLightSession.getDrawable()));
        boolean layerActive = spotLightSession.getLayerActive();
        boolean awaitingExtinguishEnd = spotLightSession.getAwaitingExtinguishEnd();
        boolean recycling = spotLightSession.getRecycling();
        int activePointerId = spotLightSession.getActivePointerId();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Session@", hexString, "(drawable@", hexString2, ",active=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(",awaiting=", ",recycling=", sbM, layerActive, awaitingExtinguishEnd);
        sbM.append(recycling);
        sbM.append(",ptr=");
        sbM.append(activePointerId);
        sbM.append(")");
        return sbM.toString();
    }

    public static String typeStateLog(int i, TypeState typeState) {
        String strTypeToString = typeToString(i);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(typeState.getRunningSessions().size(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(typeState.getIdleSessions().getSize(), "state(", strTypeToString, " idle=", ", running="));
    }

    public static String typeToString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ActionsConstraints$$ExternalSyntheticOutline0.m(i, "UNKNOWN(", ")") : OplusMediaPanelAnimator.TYPE_SEEKBAR : "TYPE_DETAIL" : "TYPE_HIGHLIGHT" : "TYPE_TILE";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void updateBounds(View view, int i, int i2) {
        TypeState typeState;
        if (i <= 0 || i2 <= 0) {
            detach(view, "view size is invalid");
            return;
        }
        IQSSpotLightConfig iQSSpotLightConfig = view instanceof IQSSpotLightConfig ? (IQSSpotLightConfig) view : null;
        if (iQSSpotLightConfig == null || (typeState = typeStates.get(Integer.valueOf(iQSSpotLightConfig.getSpotLightType()))) == null) {
            return;
        }
        INSTANCE.getClass();
        SpotLightSession spotLightSessionFindRunningSession = findRunningSession(typeState, System.identityHashCode(view), view);
        if (spotLightSessionFindRunningSession != null && spotLightSessionFindRunningSession.getLayerActive() && spotLightSessionFindRunningSession.isSupportSpotLight) {
            Path path = tempPath;
            path.rewind();
            iQSSpotLightConfig.updateSpotLightPath(path, oplusPathAdapter);
            spotLightSessionFindRunningSession.getDrawable().setBounds(0, 0, i, i2);
            spotLightSessionFindRunningSession.getClipPath().rewind();
            spotLightSessionFindRunningSession.getClipPath().addPath(path);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                String strTypeToString = typeToString(iQSSpotLightConfig.getSpotLightType());
                String strHostLog = hostLog(view);
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "updateBounds ", strTypeToString, " ", " x ");
                sbM4621m.append(i2);
                sbM4621m.append(" ");
                sbM4621m.append(strHostLog);
                Log.d("SystemUi--QuickSettings", "SharedSpotLightEffect-->".concat(sbM4621m.toString()));
            }
        }
    }

    public final MotionEvent getLastSpotLightDownEvent() {
        return lastSpotLightDownEvent;
    }

    public final void setLastSpotLightDownEvent(MotionEvent motionEvent) {
        lastSpotLightDownEvent = motionEvent;
    }
}
