package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.os.IBinder;
import android.util.ArrayMap;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TransitionDispatchState {
    public static final int CAPTURED_CHANGE_IN_WRONG_TRANSITION = 5;
    public static final int CAPTURED_UNRELATED_CHANGE = 4;
    public static final int CAPTURED_UNRELATED_FLAG = 2;
    public static final int LOST_RELEVANT_CHANGE = 3;
    public static final int LOST_RELEVANT_FLAG = 1;
    public static final int NONE = 0;
    private static DummyTransitionDispatchState sDummyInstance;
    final ArrayMap<Transitions.TransitionHandler, HandlerData> mHandlersData;
    public final TransitionInfo mInfo;
    final IBinder mTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface ErrorCode {
    }

    private TransitionDispatchState() {
        this.mHandlersData = new ArrayMap<>();
        this.mTransition = null;
        this.mInfo = null;
    }

    private HandlerData getDataOrCreate(@NonNull Transitions.TransitionHandler transitionHandler) {
        HandlerData handlerData = this.mHandlersData.get(transitionHandler);
        if (handlerData != null) {
            return handlerData;
        }
        HandlerData handlerData2 = new HandlerData(transitionHandler);
        this.mHandlersData.put(transitionHandler, handlerData2);
        return handlerData2;
    }

    public static TransitionDispatchState getDummyInstance() {
        if (sDummyInstance == null) {
            sDummyInstance = new DummyTransitionDispatchState(0);
        }
        return sDummyInstance;
    }

    public static String toString(@ErrorCode int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN" : "CAPTURED_CHANGE_IN_WRONG_TRANSITION" : "CAPTURED_UNRELATED_CHANGE" : "LOST_RELEVANT_CHANGE" : "CAPTURED_UNRELATED_FLAG" : "LOST_RELEVANT_FLAG" : "NONE";
    }

    public void addError(@NonNull Transitions.TransitionHandler transitionHandler, @NonNull TransitionInfo.Change change, @ErrorCode int i) {
        HandlerData dataOrCreate = getDataOrCreate(transitionHandler);
        dataOrCreate.mErrors.add(new HandlerData.Error(change, i));
    }

    public String getDebugInfo() {
        StringBuilder sb = new StringBuilder("Transition #");
        sb.append(this.mInfo.getDebugId());
        sb.append(": {");
        for (int i = 0; i < this.mHandlersData.size(); i++) {
            HandlerData handlerDataValueAt = this.mHandlersData.valueAt(i);
            if (!handlerDataValueAt.mErrors.isEmpty() || handlerDataValueAt.mHasPlayed) {
                sb.append("\n    ");
                sb.append(handlerDataValueAt.mHandler.getClass().getSimpleName());
                sb.append(": [hasPlayed=");
                sb.append(handlerDataValueAt.mHasPlayed);
                for (int i2 = 0; i2 < handlerDataValueAt.mErrors.size(); i2++) {
                    HandlerData.Error error = handlerDataValueAt.mErrors.get(i2);
                    sb.append(" Errors={");
                    if (error.mChange != null) {
                        sb.append("ChangeError(");
                        sb.append(toString(error.mErrorCode));
                        sb.append(" -- ");
                        sb.append(error.mChange);
                        sb.append("), ");
                    } else if (error.mTransitFlag != 0) {
                        sb.append("FlagError(");
                        sb.append(toString(error.mErrorCode));
                        sb.append(" -- ");
                        sb.append(Transitions.transitTypeToString(error.mTransitFlag));
                        sb.append("}, ");
                    }
                }
                sb.append("]");
            }
        }
        sb.append("\n}");
        return sb.toString();
    }

    public boolean hasErrors(@NonNull Transitions.TransitionHandler transitionHandler) {
        if (this.mHandlersData.get(transitionHandler) == null) {
            return false;
        }
        return !r0.mErrors.isEmpty();
    }

    public boolean hasPlayed(@NonNull Transitions.TransitionHandler transitionHandler) {
        HandlerData handlerData = this.mHandlersData.get(transitionHandler);
        if (handlerData == null) {
            return false;
        }
        return handlerData.mHasPlayed;
    }

    public void reportWarnings() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public void setHasPlayed(@NonNull Transitions.TransitionHandler transitionHandler) {
        getDataOrCreate(transitionHandler).mHasPlayed = true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DummyTransitionDispatchState extends TransitionDispatchState {
        private DummyTransitionDispatchState() {
            super(0);
        }

        @Override // com.android.wm.shell.transition.TransitionDispatchState
        public void addError(@NonNull Transitions.TransitionHandler transitionHandler, int i, @ErrorCode int i2) {
        }

        @Override // com.android.wm.shell.transition.TransitionDispatchState
        public void addError(@NonNull Transitions.TransitionHandler transitionHandler, @NonNull TransitionInfo.Change change, @ErrorCode int i) {
        }

        @Override // com.android.wm.shell.transition.TransitionDispatchState
        public void setHasPlayed(@NonNull Transitions.TransitionHandler transitionHandler) {
        }

        public /* synthetic */ DummyTransitionDispatchState(int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class HandlerData {
        final Transitions.TransitionHandler mHandler;
        final ArrayList<Error> mErrors = new ArrayList<>();
        boolean mHasPlayed = false;

        public HandlerData(Transitions.TransitionHandler transitionHandler) {
            this.mHandler = transitionHandler;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Error {
            final TransitionInfo.Change mChange;

            @ErrorCode
            final int mErrorCode;
            final int mTransitFlag;

            public Error(int i, @ErrorCode int i2) {
                this.mTransitFlag = i;
                this.mErrorCode = i2;
                this.mChange = null;
            }

            public Error(@NonNull TransitionInfo.Change change, @ErrorCode int i) {
                this.mChange = change;
                this.mErrorCode = i;
                this.mTransitFlag = 0;
            }
        }
    }

    public void addError(@NonNull Transitions.TransitionHandler transitionHandler, int i, @ErrorCode int i2) {
        HandlerData dataOrCreate = getDataOrCreate(transitionHandler);
        dataOrCreate.mErrors.add(new HandlerData.Error(i, i2));
    }

    public /* synthetic */ TransitionDispatchState(int i) {
        this();
    }

    public TransitionDispatchState(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
        this.mHandlersData = new ArrayMap<>();
        this.mTransition = iBinder;
        this.mInfo = transitionInfo;
    }
}
