package com.android.systemui.statusbar;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Debug;
import android.os.Trace;
import android.text.format.DateFormat;
import android.util.FloatProperty;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StatusBarStateControllerImpl implements SysuiStatusBarStateController, CallbackController {
    public ValueAnimator mDarkAnimator;
    public float mDozeAmount;
    public float mDozeAmountTarget;
    public boolean mIsDozing;
    public boolean mIsDreaming;
    public boolean mIsExpanded;
    public final JavaAdapter mJavaAdapter;
    public boolean mKeepStayOnKeyguard;
    public final Lazy mKeyguardClockInteractorLazy;
    public boolean mKeyguardRequested;
    public final Lazy mKeyguardTransitionInteractorLazy;
    public int mLastState;
    public boolean mLeaveOpenOnKeyguardHide;
    public boolean mLeaveOpenOnKeyguardHideForQS;
    public boolean mPulsing;
    public final Lazy mShadeInteractorLazy;
    public boolean mSkipActionDueToUserSwitch;
    public int mState;
    public final UiEventLogger mUiEventLogger;
    public int mUpcomingState;
    public View mView;
    public static final Comparator sComparator = Comparator.comparingInt(new StatusBarStateControllerImpl$$ExternalSyntheticLambda1());
    public static final AnonymousClass1 SET_DARK_AMOUNT_PROPERTY = new AnonymousClass1("mDozeAmount");
    public final ArrayList mListeners = new ArrayList();
    public int mHistoryIndex = 0;
    public final HistoricalState[] mHistoricalRecords = new HistoricalState[32];
    public Interpolator mDozeInterpolator = Interpolators.FAST_OUT_SLOW_IN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.StatusBarStateControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((StatusBarStateControllerImpl) obj).mDozeAmount);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((StatusBarStateControllerImpl) obj).setDozeAmountInternal(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HistoricalState {
        public int mLastState;
        public int mNewState;
        public long mTimestamp;
        public boolean mUpcoming;

        public final String toString() {
            if (this.mTimestamp == 0) {
                return "Empty ".concat(HistoricalState.class.getSimpleName());
            }
            StringBuilder sb = new StringBuilder();
            if (this.mUpcoming) {
                sb.append("upcoming-");
            }
            sb.append("newState=");
            sb.append(this.mNewState);
            sb.append("(");
            int i = this.mNewState;
            Comparator comparator = StatusBarStateControllerImpl.sComparator;
            sb.append(StatusBarState.toString(i));
            sb.append(") lastState=");
            sb.append(this.mLastState);
            sb.append("(");
            sb.append(StatusBarState.toString(this.mLastState));
            sb.append(") timestamp=");
            sb.append(DateFormat.format("MM-dd HH:mm:ss", this.mTimestamp));
            return sb.toString();
        }
    }

    public StatusBarStateControllerImpl(UiEventLogger uiEventLogger, JavaAdapter javaAdapter, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9) {
        this.mUiEventLogger = uiEventLogger;
        this.mJavaAdapter = javaAdapter;
        this.mKeyguardTransitionInteractorLazy = lazy2;
        this.mShadeInteractorLazy = lazy3;
        this.mKeyguardClockInteractorLazy = lazy6;
        for (int i = 0; i < 32; i++) {
            this.mHistoricalRecords[i] = new HistoricalState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDozeAmountInternal(float f) {
        if (Float.compare(f, this.mDozeAmount) == 0) {
            return;
        }
        this.mDozeAmount = f;
        float interpolation = this.mDozeInterpolator.getInterpolation(f);
        synchronized (this.mListeners) {
            try {
                String strConcat = getClass().getSimpleName().concat("#setDozeAmount");
                DejankUtils.startDetectingBlockingIpcs(strConcat);
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController.RankedListener) obj).mListener.onDozeAmountChanged(this.mDozeAmount, interpolation);
                }
                DejankUtils.stopDetectingBlockingIpcs(strConcat);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(StatusBarStateController.StateListener stateListener) {
        synchronized (this.mListeners) {
            addListenerInternalLocked(stateListener, Integer.MAX_VALUE);
        }
    }

    public final void addListenerInternalLocked(StatusBarStateController.StateListener stateListener, int i) {
        ArrayList arrayList = this.mListeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((SysuiStatusBarStateController.RankedListener) obj).mListener.equals(stateListener)) {
                return;
            }
        }
        SysuiStatusBarStateController.RankedListener rankedListener = new SysuiStatusBarStateController.RankedListener();
        rankedListener.mListener = stateListener;
        rankedListener.mRank = i;
        VarHandle.storeStoreFence();
        this.mListeners.add(rankedListener);
        this.mListeners.sort(sComparator);
    }

    @VisibleForTesting
    public ObjectAnimator createDarkAnimator() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, SET_DARK_AMOUNT_PROPERTY, this.mDozeAmountTarget);
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        HistoricalState[] historicalStateArr;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("StatusBarStateController: ", " mState=", printWriter);
        sbM.append(this.mState);
        sbM.append(" (");
        sbM.append(StatusBarState.toString(this.mState));
        sbM.append(")");
        printWriter.println(sbM.toString());
        printWriter.println(" mLastState=" + this.mLastState + " (" + StatusBarState.toString(this.mLastState) + ")");
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mLeaveOpenOnKeyguardHide="), this.mLeaveOpenOnKeyguardHide, printWriter, " mKeyguardRequested="), this.mKeyguardRequested, printWriter, " mIsDozing="), this.mIsDozing, printWriter, " mIsDreaming="), this.mIsDreaming, printWriter, " mListeners{");
        sbM2.append(this.mListeners.size());
        sbM2.append("}=");
        printWriter.println(sbM2.toString());
        ArrayList arrayList = this.mListeners;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            printWriter.println("    " + ((SysuiStatusBarStateController.RankedListener) obj).mListener);
        }
        printWriter.println(" Historical states:");
        int i3 = 0;
        while (true) {
            historicalStateArr = this.mHistoricalRecords;
            if (i >= 32) {
                break;
            }
            if (historicalStateArr[i].mTimestamp != 0) {
                i3++;
            }
            i++;
        }
        for (int i4 = this.mHistoryIndex + 32; i4 >= ((this.mHistoryIndex + 32) - i3) + 1; i4 += -1) {
            printWriter.println("  (" + (((this.mHistoryIndex + 32) - i4) + 1) + ")" + historicalStateArr[i4 & 31]);
        }
    }

    public String getClockId() {
        return ((KeyguardClockInteractor) this.mKeyguardClockInteractorLazy.get()).getRenderedClockId();
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public int getCurrentOrUpcomingState() {
        return this.mUpcomingState;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public float getDozeAmount() {
        return this.mDozeAmount;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public float getInterpolatedDozeAmount() {
        return this.mDozeInterpolator.getInterpolation(this.mDozeAmount);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public int getState() {
        return this.mState;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isDozing() {
        return this.mIsDozing;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isDreaming() {
        return this.mIsDreaming;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isExpanded() {
        return this.mIsExpanded;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isPulsing() {
        return this.mPulsing;
    }

    public final boolean leaveOpenOnKeyguardHide() {
        return this.mLeaveOpenOnKeyguardHide || this.mLeaveOpenOnKeyguardHideForQS;
    }

    public final void recordHistoricalState(int i, int i2, boolean z) {
        TrackTracer.instantForGroup("statusBar", "state", i);
        int i3 = (this.mHistoryIndex + 1) % 32;
        this.mHistoryIndex = i3;
        HistoricalState historicalState = this.mHistoricalRecords[i3];
        historicalState.mNewState = i;
        historicalState.mLastState = i2;
        historicalState.mTimestamp = System.currentTimeMillis();
        historicalState.mUpcoming = z;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(StatusBarStateController.StateListener stateListener) {
        synchronized (this.mListeners) {
            ArrayList arrayList = this.mListeners;
            StatusBarStateControllerImpl$$ExternalSyntheticLambda0 statusBarStateControllerImpl$$ExternalSyntheticLambda0 = new StatusBarStateControllerImpl$$ExternalSyntheticLambda0();
            statusBarStateControllerImpl$$ExternalSyntheticLambda0.f$0 = stateListener;
            VarHandle.storeStoreFence();
            arrayList.removeIf(statusBarStateControllerImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void setAndInstrumentDozeAmount(View view, float f, boolean z) {
        ValueAnimator valueAnimator = this.mDarkAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            if (z && this.mDozeAmountTarget == f) {
                return;
            } else {
                this.mDarkAnimator.cancel();
            }
        }
        View view2 = this.mView;
        if ((view2 == null || !view2.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
            this.mView = view;
        }
        this.mDozeAmountTarget = f;
        if (!z) {
            setDozeAmountInternal(f);
            return;
        }
        float f2 = this.mDozeAmount;
        if (f2 == 0.0f || f2 == 1.0f) {
            this.mDozeInterpolator = this.mIsDozing ? Interpolators.FAST_OUT_SLOW_IN : Interpolators.TOUCH_RESPONSE_REVERSE;
        }
        if (f2 == 1.0f && !this.mIsDozing) {
            setDozeAmountInternal(0.99f);
        }
        this.mDarkAnimator = createDarkAnimator();
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public boolean setIsDozing(boolean z) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setIsDozing: isDozing = ", " mIsDozing = ", z);
            sbM.append(this.mIsDozing);
            KgdLogUtil.d("SbStateController", sbM.toString());
        }
        int i = 0;
        if (this.mIsDozing == z) {
            return false;
        }
        this.mIsDozing = z;
        synchronized (this.mListeners) {
            try {
                String strConcat = getClass().getSimpleName().concat("#setIsDozing");
                DejankUtils.startDetectingBlockingIpcs(strConcat);
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController.RankedListener) obj).mListener.onDozingChanged(z);
                }
                DejankUtils.stopDetectingBlockingIpcs(strConcat);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public boolean setIsDreaming(boolean z) {
        if (Log.isLoggable("SbStateController", 3)) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("setIsDreaming:", "SbStateController", z);
        }
        int i = 0;
        if (this.mIsDreaming == z) {
            return false;
        }
        this.mIsDreaming = z;
        synchronized (this.mListeners) {
            try {
                String strConcat = getClass().getSimpleName().concat("#setIsDreaming");
                DejankUtils.startDetectingBlockingIpcs(strConcat);
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController.RankedListener) obj).mListener.onDreamingChanged(z);
                }
                DejankUtils.stopDetectingBlockingIpcs(strConcat);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setKeepStayOnKeyguard(boolean z) {
        this.mKeepStayOnKeyguard = z;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setKeyguardRequested(boolean z) {
        this.mKeyguardRequested = z;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setLeaveOpenOnKeyguardHide(boolean z) {
        if (this.mLeaveOpenOnKeyguardHide != z) {
            KgdLogUtil.i("SbStateController", "setLeaveOpenOnKeyguardHide: leaveOpenOnKeyguardHide=" + z + ", caller=" + (LogUtil.panicEnabled ? Debug.getCallers(5) : "***"));
        }
        this.mLeaveOpenOnKeyguardHide = z;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setLeaveOpenOnKeyguardHideForQS(boolean z) {
        if (this.mLeaveOpenOnKeyguardHideForQS != z) {
            KgdLogUtil.i("SbStateController", "mLeaveOpenOnKeyguardHideForQS: leaveOpen=" + z + ", caller=" + (LogUtil.panicEnabled ? Debug.getCallers(5) : "***"));
        }
        this.mLeaveOpenOnKeyguardHideForQS = z;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setPulsing(boolean z) {
        if (this.mPulsing != z) {
            this.mPulsing = z;
            synchronized (this.mListeners) {
                try {
                    ArrayList arrayList = new ArrayList(this.mListeners);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((SysuiStatusBarStateController.RankedListener) obj).mListener.onPulsingChanged(z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setSkipActionDueToUserSwitch(boolean z) {
        this.mSkipActionDueToUserSwitch = z;
    }

    public final boolean setState(int i, boolean z) {
        int i2 = 0;
        if (i > 2 || i < 0) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid state "));
            return false;
        }
        if (!z && i == this.mState && i == this.mUpcomingState) {
            return false;
        }
        if (i != this.mUpcomingState) {
            Log.d("SbStateController", "setState: requested state " + StatusBarState.toString(i) + "!= upcomingState: " + StatusBarState.toString(this.mUpcomingState) + ". This usually means the status bar state transition was interrupted before the upcoming state could be applied.");
        }
        if (this.mState == 0 && i == 2) {
            Log.e("SbStateController", "Invalid state transition: SHADE -> SHADE_LOCKED", new Throwable());
        }
        recordHistoricalState(i, this.mState, false);
        synchronized (this.mListeners) {
            try {
                String str = getClass().getSimpleName() + "#setState(" + i + ")";
                DejankUtils.startDetectingBlockingIpcs(str);
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((SysuiStatusBarStateController.RankedListener) obj).mListener.onStatePreChange(this.mState, i);
                }
                this.mLastState = this.mState;
                this.mState = i;
                updateUpcomingState(i);
                UiEventLogger uiEventLogger = this.mUiEventLogger;
                int i4 = this.mState;
                uiEventLogger.log(i4 != 0 ? i4 != 1 ? i4 != 2 ? StatusBarStateEvent.STATUS_BAR_STATE_UNKNOWN : StatusBarStateEvent.STATUS_BAR_STATE_SHADE_LOCKED : StatusBarStateEvent.STATUS_BAR_STATE_KEYGUARD : StatusBarStateEvent.STATUS_BAR_STATE_SHADE);
                Trace.instantForTrack(4096L, LogBuffer.DEFAULT_LOGBUFFER_TRACK_NAME, "StatusBarState " + str);
                ArrayList arrayList2 = new ArrayList(this.mListeners);
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    ((SysuiStatusBarStateController.RankedListener) obj2).mListener.onStateChanged(this.mState);
                }
                ArrayList arrayList3 = new ArrayList(this.mListeners);
                int size3 = arrayList3.size();
                while (i2 < size3) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    ((SysuiStatusBarStateController.RankedListener) obj3).mListener.onStatePostChange();
                }
                DejankUtils.stopDetectingBlockingIpcs(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public void setUpcomingState(int i) {
        recordHistoricalState(i, this.mState, true);
        updateUpcomingState(i);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow anyExpansion = ((ShadeInteractor) this.mShadeInteractorLazy.get()).getAnyExpansion();
        StatusBarStateControllerImpl$$ExternalSyntheticLambda2 statusBarStateControllerImpl$$ExternalSyntheticLambda2 = new StatusBarStateControllerImpl$$ExternalSyntheticLambda2();
        statusBarStateControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(anyExpansion, statusBarStateControllerImpl$$ExternalSyntheticLambda2);
        javaAdapter.alwaysCollectFlowInBackground(((KeyguardTransitionInteractor) this.mKeyguardTransitionInteractorLazy.get()).isFinishedIn(Scenes.Gone, KeyguardState.GONE), new StatusBarStateControllerImpl$$ExternalSyntheticLambda3());
    }

    public final void updateUpcomingState(int i) {
        if (this.mUpcomingState != i) {
            this.mUpcomingState = i;
            ArrayList arrayList = new ArrayList(this.mListeners);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((SysuiStatusBarStateController.RankedListener) obj).mListener.onUpcomingStateChanged(this.mUpcomingState);
            }
        }
    }

    public final void addCallback(StatusBarStateController.StateListener stateListener, int i) {
        synchronized (this.mListeners) {
            addListenerInternalLocked(stateListener, i);
        }
    }

    @Override // com.android.systemui.statusbar.SysuiStatusBarStateController
    public /* bridge */ /* synthetic */ boolean setState(int i) {
        return super.setState(i);
    }
}
