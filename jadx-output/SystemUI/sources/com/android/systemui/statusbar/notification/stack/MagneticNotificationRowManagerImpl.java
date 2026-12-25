package com.android.systemui.statusbar.notification.stack;

import android.os.VibrationAttributes;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.statusbar.notification.TopBottomRoundness;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationRowLogger;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MagneticNotificationRowManagerImpl implements MagneticNotificationRowManager {
    public static final Companion Companion = new Companion();
    private static final List<Float> MAGNETIC_TRANSLATION_MULTIPLIERS;
    private static final List<Float> ROUNDNESS_MULTIPLIERS;
    private static final VibrationAttributes VIBRATION_ATTRIBUTES_PIPELINING;
    private final DirectionEstimator detachDirectionEstimator;
    private final List<TopBottomRoundness> detachedRoundnessSet;
    public float dismissVelocity;
    public long lastVibrationTime;
    private final NotificationRowLogger logger;
    public float magneticAttachThreshold;
    private MagneticNotificationRowManager.SwipeInfoProvider magneticSwipeInfoProvider;
    private final MSDLPlayer msdlPlayer;
    private final NotificationRoundnessManager notificationRoundnessManager;
    private final NotificationTargetsHelper notificationTargetsHelper;
    public final float swipedRowMultiplier;
    private final SystemClock systemClock;
    private State currentState = State.IDLE;
    private List<? extends MagneticRowListener> currentMagneticListeners = CollectionsKt__CollectionsKt.emptyList();
    public float magneticDetachThreshold = Float.POSITIVE_INFINITY;
    public final SpringForce detachForce = new SpringForce().setStiffness(800.0f).setDampingRatio(0.95f);
    public final SpringForce snapForce = new SpringForce().setStiffness(550.0f).setDampingRatio(0.6f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DirectionEstimator {
        public static final Companion Companion = new Companion();
        public boolean acceptTranslations;
        public int bufferHead;
        public float direction;
        private final float[] kernel;
        private final float[] translationBuffer = new float[10];

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public DirectionEstimator() {
            float[] fArr = new float[10];
            for (int i = 0; i < 10; i++) {
                fArr[i] = (((float) Math.cos((r3 / 10.0f) * 3.1415927f)) * (-0.45f)) + 0.55f;
            }
            this.kernel = fArr;
            this.acceptTranslations = true;
        }

        public final float getDirection() {
            return this.direction;
        }

        public final void halt() {
            int i = 0;
            this.acceptTranslations = false;
            float[] fArr = this.translationBuffer;
            ArrayList arrayList = new ArrayList();
            int length = this.bufferHead;
            int length2 = fArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList.add(Float.valueOf(this.translationBuffer[length]));
                length = (length + 1) % fArr.length;
            }
            float[] fArr2 = this.kernel;
            int length3 = fArr2.length;
            ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10), length3));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (i >= length3) {
                    break;
                }
                arrayList2.add(Float.valueOf(((Number) obj).floatValue() * fArr2[i]));
                i++;
            }
            this.direction = Math.signum(CollectionsKt___CollectionsKt.sumOfFloat(arrayList2) / fArr.length);
        }

        public final void recordTranslation(float f) {
            if (this.acceptTranslations) {
                float[] fArr = this.translationBuffer;
                int i = this.bufferHead;
                fArr[i] = f;
                this.bufferHead = (i + 1) % 10;
            }
        }

        public final void reset() {
            this.direction = 0.0f;
            float[] fArr = this.translationBuffer;
            ArraysKt___ArraysJvmKt.fill(fArr, 0.0f, 0, fArr.length);
            this.acceptTranslations = true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DETACHED;
        public static final State IDLE;
        public static final State PULLING;
        public static final State TARGETS_SET;

        static {
            State state = new State("IDLE", 0);
            IDLE = state;
            State state2 = new State("TARGETS_SET", 1);
            TARGETS_SET = state2;
            State state3 = new State("PULLING", 2);
            PULLING = state3;
            State state4 = new State("DETACHED", 3);
            DETACHED = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.04f);
        Float fValueOf2 = Float.valueOf(0.12f);
        Float fValueOf3 = Float.valueOf(0.5f);
        MAGNETIC_TRANSLATION_MULTIPLIERS = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf2, fValueOf});
        Float fValueOf4 = Float.valueOf(0.7f);
        Float fValueOf5 = Float.valueOf(0.9f);
        ROUNDNESS_MULTIPLIERS = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf3, fValueOf4, fValueOf5, Float.valueOf(1.0f), fValueOf5, fValueOf4, fValueOf3});
        VIBRATION_ATTRIBUTES_PIPELINING = new VibrationAttributes.Builder().setUsage(18).setFlags(8).build();
    }

    public MagneticNotificationRowManagerImpl(MSDLPlayer mSDLPlayer, NotificationTargetsHelper notificationTargetsHelper, NotificationRoundnessManager notificationRoundnessManager, NotificationRowLogger notificationRowLogger, SystemClock systemClock) {
        this.msdlPlayer = mSDLPlayer;
        this.notificationTargetsHelper = notificationTargetsHelper;
        this.notificationRoundnessManager = notificationRoundnessManager;
        this.logger = notificationRowLogger;
        this.systemClock = systemClock;
        List<Float> list = MAGNETIC_TRANSLATION_MULTIPLIERS;
        this.swipedRowMultiplier = list.get(list.size() / 2).floatValue();
        this.detachDirectionEstimator = new DirectionEstimator();
        int size = ROUNDNESS_MULTIPLIERS.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 0;
        while (i < size) {
            List<Float> list2 = ROUNDNESS_MULTIPLIERS;
            arrayList.add(i == (list2.size() / 2) + (-1) ? new TopBottomRoundness(0.0f, 1.0f) : i == list2.size() / 2 ? new TopBottomRoundness(1.0f, 1.0f) : i == (list2.size() / 2) + 1 ? new TopBottomRoundness(1.0f, 0.0f) : new TopBottomRoundness(0.0f, 0.0f));
            i++;
        }
        this.detachedRoundnessSet = arrayList;
    }

    private final void setCurrentState(State state) {
        MagneticRowListener magneticRowListenerSwipedListener = swipedListener(this.currentMagneticListeners);
        String strValueOf = String.valueOf(magneticRowListenerSwipedListener != null ? ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).getRowLoggingKey() : null);
        boolean zEquals = strValueOf.equals("null");
        NotificationRowLogger notificationRowLogger = this.logger;
        State state2 = this.currentState;
        if (zEquals) {
            notificationRowLogger.logMagneticRowManagerInvalidStateChange(state2, state);
        } else {
            notificationRowLogger.logMagneticRowManagerStateSet(strValueOf, state2, state);
        }
        this.currentState = state;
    }

    public static MagneticRowListener swipedListener(List list) {
        return (MagneticRowListener) CollectionsKt___CollectionsKt.getOrNull(list, list.size() / 2);
    }

    public final List<MagneticRowListener> getCurrentMagneticListeners() {
        return this.currentMagneticListeners;
    }

    public final State getCurrentState() {
        return this.currentState;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public int getDetachDirection(ExpandableNotificationRow expandableNotificationRow) {
        if (Intrinsics.areEqual(expandableNotificationRow.getMagneticRowListener(), swipedListener(this.currentMagneticListeners))) {
            return (int) this.detachDirectionEstimator.getDirection();
        }
        return 0;
    }

    public final float getSwipedRowMultiplier() {
        return this.swipedRowMultiplier;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public boolean isMagneticRowSwipedDismissible(ExpandableNotificationRow expandableNotificationRow, float f) {
        if (Intrinsics.areEqual(expandableNotificationRow.getMagneticRowListener(), swipedListener(this.currentMagneticListeners))) {
            boolean z = Math.abs(f) >= this.dismissVelocity;
            boolean z2 = z && this.detachDirectionEstimator.getDirection() != Math.signum(f);
            int iOrdinal = this.currentState.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void onDensityChange(float f) {
        this.magneticDetachThreshold = 72.0f * f;
        this.magneticAttachThreshold = 56.0f * f;
        this.dismissVelocity = f * 500.0f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public void onMagneticInteractionEnd(ExpandableNotificationRow expandableNotificationRow, boolean z, Float f) {
        this.detachDirectionEstimator.reset();
        Object obj = null;
        if (!Intrinsics.areEqual(expandableNotificationRow.getMagneticRowListener(), swipedListener(this.currentMagneticListeners))) {
            Iterator<T> it = this.currentMagneticListeners.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual((MagneticRowListener) next, expandableNotificationRow.getMagneticRowListener())) {
                    obj = next;
                    break;
                }
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
                return;
            }
            return;
        }
        int iOrdinal = this.currentState.ordinal();
        if (iOrdinal == 1) {
            if (z) {
                MSDLPlayer mSDLPlayer = this.msdlPlayer;
                MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
            }
            setCurrentState(State.IDLE);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            MagneticRowListener magneticRowListenerSwipedListener = swipedListener(this.currentMagneticListeners);
            if (magneticRowListenerSwipedListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).cancelMagneticAnimations();
            }
            setCurrentState(State.IDLE);
            return;
        }
        if (z) {
            MSDLPlayer mSDLPlayer2 = this.msdlPlayer;
            MSDLToken mSDLToken2 = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
            MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
            mSDLPlayer2.playToken(mSDLToken2, null);
        }
        snapNeighborsBack(f);
        setCurrentState(State.IDLE);
    }

    public final void pullTargets(float f, boolean z) {
        int i = 0;
        for (Object obj : this.currentMagneticListeners) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).setMagneticTranslation((z && ((ExpandableView.AnonymousClass2) magneticRowListener).this$0.canExpandableViewBeDismissed()) ? MAGNETIC_TRANSLATION_MULTIPLIERS.get(i).floatValue() * f : MAGNETIC_TRANSLATION_MULTIPLIERS.get(i).floatValue() * f * 0.65f);
            }
            i = i2;
        }
        float f2 = f * this.swipedRowMultiplier;
        ((SystemClockImpl) this.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastVibrationTime < 60) {
            return;
        }
        this.lastVibrationTime = jElapsedRealtime;
        float fPow = (float) Math.pow((z ? 0.2f : 0.4f) * ((float) Math.pow(Math.abs(f2) / this.magneticDetachThreshold, 1.2699999809265137d)), 1.1235954761505127d);
        if (fPow > 1.0f) {
            fPow = 1.0f;
        }
        this.msdlPlayer.playToken(MSDLToken.DRAG_INDICATOR_CONTINUOUS, new InteractionProperties.DynamicVibrationScale(fPow, VIBRATION_ATTRIBUTES_PIPELINING));
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void reset() {
        this.detachDirectionEstimator.reset();
        for (MagneticRowListener magneticRowListener : this.currentMagneticListeners) {
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
            }
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).this$0.cancelTranslationAnimations();
            }
        }
        setCurrentState(State.IDLE);
        this.currentMagneticListeners = CollectionsKt__CollectionsKt.emptyList();
        this.notificationRoundnessManager.setViewsAffectedBySwipe(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void resetRoundness() {
        this.notificationRoundnessManager.setViewsAffectedBySwipe(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public void setInfoProvider(MagneticNotificationRowManager.SwipeInfoProvider swipeInfoProvider) {
        this.magneticSwipeInfoProvider = swipeInfoProvider;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public void setMagneticAndRoundableTargets(ExpandableNotificationRow expandableNotificationRow, NotificationStackScrollLayout notificationStackScrollLayout, NotificationSectionsManager notificationSectionsManager) {
        State state = this.currentState;
        if (state != State.IDLE) {
            this.logger.logMagneticAndRoundableTargetsNotSet(state, expandableNotificationRow.getLoggingKey());
            return;
        }
        this.detachDirectionEstimator.reset();
        List<MagneticRoundableTarget> listFindMagneticRoundableTargets = this.notificationTargetsHelper.findMagneticRoundableTargets(expandableNotificationRow, notificationStackScrollLayout, notificationSectionsManager, MAGNETIC_TRANSLATION_MULTIPLIERS.size());
        this.notificationRoundnessManager.setViewsAffectedBySwipe(CollectionsKt__CollectionsKt.emptyList());
        NotificationRoundnessManager notificationRoundnessManager = this.notificationRoundnessManager;
        List<MagneticRoundableTarget> list = listFindMagneticRoundableTargets;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MagneticRoundableTarget) it.next()).getRoundable());
        }
        notificationRoundnessManager.setViewsAffectedBySwipe(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (i2 > 0 && i2 < listFindMagneticRoundableTargets.size() - 1) {
                arrayList2.add(obj);
            }
            i2 = i3;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            arrayList3.add(((MagneticRoundableTarget) obj2).getMagneticRowListener());
        }
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj3 = arrayList3.get(i);
            i++;
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj3;
            if (this.currentMagneticListeners.contains(magneticRowListener)) {
                if (magneticRowListener != null) {
                    ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
                }
                if (Intrinsics.areEqual(magneticRowListener, swipedListener(this.currentMagneticListeners)) && magneticRowListener != null) {
                    ((ExpandableView.AnonymousClass2) magneticRowListener).this$0.cancelTranslationAnimations();
                }
            }
        }
        this.currentMagneticListeners = arrayList3;
        setCurrentState(State.TARGETS_SET);
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public boolean setMagneticRowTranslation(ExpandableNotificationRow expandableNotificationRow, float f) {
        int i = 0;
        if (!Intrinsics.areEqual(expandableNotificationRow.getMagneticRowListener(), swipedListener(this.currentMagneticListeners))) {
            return false;
        }
        MagneticRowListener magneticRowListenerSwipedListener = swipedListener(this.currentMagneticListeners);
        boolean zCanExpandableViewBeDismissed = magneticRowListenerSwipedListener != null ? ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).this$0.canExpandableViewBeDismissed() : false;
        int iOrdinal = this.currentState.ordinal();
        if (iOrdinal == 0) {
            this.logger.logMagneticRowTranslationNotSet(this.currentState, expandableNotificationRow.getLoggingKey());
            return false;
        }
        if (iOrdinal == 1) {
            this.detachDirectionEstimator.recordTranslation(f);
            pullTargets(f, zCanExpandableViewBeDismissed);
            setCurrentState(State.PULLING);
            return true;
        }
        if (iOrdinal == 2) {
            this.detachDirectionEstimator.recordTranslation(f);
            updateRoundness(f, false);
            if (!zCanExpandableViewBeDismissed) {
                pullTargets(f, false);
                return true;
            }
            if (Math.abs(f) < this.magneticDetachThreshold) {
                pullTargets(f, true);
                return true;
            }
            this.detachDirectionEstimator.halt();
            snapNeighborsBack(null);
            MagneticRowListener magneticRowListenerSwipedListener2 = swipedListener(this.currentMagneticListeners);
            if (magneticRowListenerSwipedListener2 != null) {
                float direction = this.detachDirectionEstimator.getDirection();
                MagneticNotificationRowManager.SwipeInfoProvider swipeInfoProvider = this.magneticSwipeInfoProvider;
                float currentSwipeVelocity = swipeInfoProvider != null ? ((NotificationStackScrollLayoutController.AnonymousClass9) swipeInfoProvider).getCurrentSwipeVelocity() : 0.0f;
                ExpandableView.AnonymousClass2 anonymousClass2 = (ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener2;
                anonymousClass2.cancelMagneticAnimations();
                anonymousClass2.triggerMagneticForce(f, this.detachForce, Math.abs(currentSwipeVelocity) * direction);
                this.notificationRoundnessManager.setRoundnessForAffectedViews(this.detachedRoundnessSet, true);
                MSDLPlayer mSDLPlayer = this.msdlPlayer;
                MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
            }
            setCurrentState(State.DETACHED);
            return true;
        }
        if (iOrdinal != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
        this.detachDirectionEstimator.recordTranslation(f);
        if (Math.abs(f) > this.magneticAttachThreshold) {
            MagneticRowListener magneticRowListenerSwipedListener3 = swipedListener(this.currentMagneticListeners);
            if (magneticRowListenerSwipedListener3 != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener3).setMagneticTranslation(f);
            }
            return true;
        }
        updateRoundness(f, true);
        float direction2 = this.detachDirectionEstimator.getDirection();
        MagneticNotificationRowManager.SwipeInfoProvider swipeInfoProvider2 = this.magneticSwipeInfoProvider;
        float currentSwipeVelocity2 = swipeInfoProvider2 != null ? ((NotificationStackScrollLayoutController.AnonymousClass9) swipeInfoProvider2).getCurrentSwipeVelocity() : 0.0f;
        MSDLPlayer mSDLPlayer2 = this.msdlPlayer;
        MSDLToken mSDLToken2 = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
        mSDLPlayer2.playToken(mSDLToken2, null);
        for (Object obj : this.currentMagneticListeners) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            float fFloatValue = MAGNETIC_TRANSLATION_MULTIPLIERS.get(i).floatValue() * f;
            SpringForce dampingRatio = new SpringForce().setStiffness(850.0f).setDampingRatio(0.95f);
            float fAbs = i == this.currentMagneticListeners.size() / 2 ? Math.abs(currentSwipeVelocity2) * (-direction2) : 0.0f;
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
            }
            if (magneticRowListener != null) {
                dampingRatio.getClass();
                ((ExpandableView.AnonymousClass2) magneticRowListener).triggerMagneticForce(fFloatValue, dampingRatio, fAbs);
            }
            i = i2;
        }
        this.detachDirectionEstimator.reset();
        setCurrentState(State.PULLING);
        return true;
    }

    public final void snapNeighborsBack(Float f) {
        int i = 0;
        for (Object obj : this.currentMagneticListeners) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            if (magneticRowListener != null && i != this.currentMagneticListeners.size() / 2) {
                Float fValueOf = f != null ? Float.valueOf(f.floatValue() * MAGNETIC_TRANSLATION_MULTIPLIERS.get(i).floatValue()) : null;
                ExpandableView.AnonymousClass2 anonymousClass2 = (ExpandableView.AnonymousClass2) magneticRowListener;
                anonymousClass2.cancelMagneticAnimations();
                anonymousClass2.triggerMagneticForce(0.0f, this.snapForce, fValueOf != null ? fValueOf.floatValue() : 0.0f);
            }
            i = i2;
        }
    }

    public final void updateRoundness(float f, boolean z) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(Math.abs(this.swipedRowMultiplier * f) / this.magneticDetachThreshold, 0.0f, 0.8f);
        List<Float> list = ROUNDNESS_MULTIPLIERS;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            float fFloatValue = ((Number) obj).floatValue() * fCoerceIn;
            arrayList.add(i == 0 ? new TopBottomRoundness(0.0f, fFloatValue, 1) : i == ROUNDNESS_MULTIPLIERS.size() - 1 ? new TopBottomRoundness(fFloatValue, 0.0f, 2) : new TopBottomRoundness(fFloatValue, fFloatValue));
            i = i2;
        }
        this.notificationRoundnessManager.setRoundnessForAffectedViews(arrayList, z);
    }
}
