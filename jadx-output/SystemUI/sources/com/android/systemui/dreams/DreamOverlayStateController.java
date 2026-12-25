package com.android.systemui.dreams;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.complication.Complication;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.reference.WeakReferenceFactory;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DreamOverlayStateController implements CallbackController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DreamOverlayStateCtlr";
    public int _availableComplicationTypes;
    public boolean _shouldShowComplications;
    private final Executor executor;
    private final DreamLogger logger;
    public int state;
    public final int supportedTypes;
    private final WeakReferenceFactory weakReferenceFactory;
    private final ArrayList<WeakReference<Callback>> callbacks = new ArrayList<>();
    private final Collection<Complication> _complications = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        default void onAvailableComplicationTypesChanged() {
        }

        default void onComplicationsChanged() {
        }

        default void onExitLowLight() {
        }

        default void onStateChanged() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayStateController$addComplication$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC13181 implements Runnable {
        public /* synthetic */ Object $complication;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DreamOverlayStateController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.dreams.DreamOverlayStateController$addComplication$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01861 implements Consumer {
            public static final C01861 INSTANCE = new C01861();

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Callback) obj).onComplicationsChanged();
            }
        }

        public /* synthetic */ RunnableC13181(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0._complications.add((Complication) this.$complication)) {
                        this.this$0.logger.logAddComplication(((Complication) this.$complication).toString());
                        DreamOverlayStateController.access$notifyCallbacksLocked(this.this$0, C01861.INSTANCE);
                        break;
                    }
                    break;
                case 1:
                    if (this.this$0._complications.remove((Complication) this.$complication)) {
                        this.this$0.logger.logRemoveComplication(((Complication) this.$complication).toString());
                        DreamOverlayStateController.access$notifyCallbacksLocked(this.this$0, DreamOverlayStateController$removeComplication$1$1.INSTANCE);
                        break;
                    }
                    break;
                default:
                    DreamOverlayStateController.access$notifyCallbacksLocked(this.this$0, (Consumer) this.$complication);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayStateController$getComplications$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class C13191 implements Predicate {
        public /* synthetic */ DreamOverlayStateController this$0;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            int requiredTypeAvailability = ((Complication) obj).getRequiredTypeAvailability();
            DreamOverlayStateController dreamOverlayStateController = this.this$0;
            if (dreamOverlayStateController._shouldShowComplications) {
                return (dreamOverlayStateController.getAvailableComplicationTypes() & requiredTypeAvailability) == requiredTypeAvailability;
            }
            return ((dreamOverlayStateController.getAvailableComplicationTypes() & dreamOverlayStateController.supportedTypes) & requiredTypeAvailability) == requiredTypeAvailability;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayStateController$modifyState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C13201 implements Consumer {
        public static final C13201 INSTANCE = new C13201();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((Callback) obj).onStateChanged();
        }
    }

    @VisibleForTesting
    public DreamOverlayStateController(Executor executor, FeatureFlags featureFlags, LogBuffer logBuffer, WeakReferenceFactory weakReferenceFactory) {
        this.executor = executor;
        this.weakReferenceFactory = weakReferenceFactory;
        this.logger = new DreamLogger(logBuffer, TAG);
        this.supportedTypes = featureFlags.isEnabled(Flags.ALWAYS_SHOW_HOME_CONTROLS_ON_DREAMS) ? 32 : 0;
    }

    public static final void access$notifyCallbacksLocked(DreamOverlayStateController dreamOverlayStateController, Consumer consumer) {
        Iterator<WeakReference<Callback>> it = dreamOverlayStateController.callbacks.iterator();
        while (it.hasNext()) {
            Callback callback = it.next().get();
            if (callback == null) {
                it.remove();
            } else {
                consumer.accept(callback);
            }
        }
    }

    private static /* synthetic */ void get_availableComplicationTypes$annotations() {
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(final Callback callback) {
        this.executor.execute(new Runnable() { // from class: com.android.systemui.dreams.DreamOverlayStateController.addCallback.1
            @Override // java.lang.Runnable
            public final void run() {
                Objects.requireNonNull(callback, "Callback must not be null. b/128895449");
                Stream stream = this.callbacks.stream();
                final Callback callback2 = callback;
                if (stream.anyMatch(new Predicate() { // from class: com.android.systemui.dreams.DreamOverlayStateController$addCallback$1$containsCallback$1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((WeakReference) obj).get() == callback2;
                    }
                })) {
                    return;
                }
                this.callbacks.add(this.weakReferenceFactory.create(callback));
                if (this._complications.isEmpty()) {
                    return;
                }
                callback.onComplicationsChanged();
            }
        });
    }

    public final void addComplication(Complication complication) {
        Executor executor = this.executor;
        RunnableC13181 runnableC13181 = new RunnableC13181(0);
        runnableC13181.this$0 = this;
        runnableC13181.$complication = complication;
        VarHandle.storeStoreFence();
        executor.execute(runnableC13181);
    }

    public final boolean containsState(int i) {
        return (this.state & i) != 0;
    }

    public final int getAvailableComplicationTypes() {
        return this._availableComplicationTypes;
    }

    public final Collection<Complication> getComplications(boolean z) {
        if (containsState(2) || containsState(64)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Collection<Complication> collection = this._complications;
        if (z) {
            Stream<Complication> stream = collection.stream();
            C13191 c13191 = new C13191();
            c13191.this$0 = this;
            VarHandle.storeStoreFence();
            collection = (Collection) stream.filter(c13191).collect(Collectors.toSet());
        }
        return Collections.unmodifiableCollection(collection);
    }

    public final boolean getShouldShowComplications() {
        return this._shouldShowComplications;
    }

    public final void modifyState(int i, int i2) {
        int i3 = this.state;
        int i4 = 2;
        if (i == 1) {
            this.state = (~i2) & i3;
        } else if (i == 2) {
            this.state = i3 | i2;
        }
        if (i3 != this.state) {
            C13201 c13201 = C13201.INSTANCE;
            Executor executor = this.executor;
            RunnableC13181 runnableC13181 = new RunnableC13181(i4);
            runnableC13181.this$0 = this;
            runnableC13181.$complication = c13201;
            VarHandle.storeStoreFence();
            executor.execute(runnableC13181);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(final Callback callback) {
        this.executor.execute(new Runnable() { // from class: com.android.systemui.dreams.DreamOverlayStateController.removeCallback.1
            @Override // java.lang.Runnable
            public final void run() {
                Objects.requireNonNull(callback, "Callback must not be null. b/128895449");
                Iterator it = this.callbacks.iterator();
                while (it.hasNext()) {
                    Callback callback2 = (Callback) ((WeakReference) it.next()).get();
                    if (callback2 == null || callback2 == callback) {
                        it.remove();
                    }
                }
            }
        });
    }

    public final void removeComplication(Complication complication) {
        Executor executor = this.executor;
        RunnableC13181 runnableC13181 = new RunnableC13181(1);
        runnableC13181.this$0 = this;
        runnableC13181.$complication = complication;
        VarHandle.storeStoreFence();
        executor.execute(runnableC13181);
    }

    public final void setAvailableComplicationTypes(int i) {
        Executor executor = this.executor;
        DreamOverlayStateController$availableComplicationTypes$1 dreamOverlayStateController$availableComplicationTypes$1 = new DreamOverlayStateController$availableComplicationTypes$1();
        dreamOverlayStateController$availableComplicationTypes$1.this$0 = this;
        dreamOverlayStateController$availableComplicationTypes$1.$types = i;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStateController$availableComplicationTypes$1);
    }

    public final void setDreamOverlayStatusBarVisible(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(9), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        modifyState(z ? 2 : 1, 32);
    }

    public final void setEntryAnimationsFinished(boolean z) {
        modifyState(z ? 2 : 1, 4);
    }

    public final void setExitAnimationsRunning(boolean z) {
        modifyState(z ? 2 : 1, 8);
    }

    public final void setHasAssistantAttention(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(4), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        modifyState(z ? 2 : 1, 16);
    }

    public final void setHomeControlPanelActive(boolean z) {
        modifyState(z ? 2 : 1, 64);
    }

    public final void setLowLightActive(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(3), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        int i = 2;
        if (containsState(2) && !z) {
            DreamOverlayStateController$isLowLightActive$1 dreamOverlayStateController$isLowLightActive$1 = DreamOverlayStateController$isLowLightActive$1.INSTANCE;
            Executor executor = this.executor;
            RunnableC13181 runnableC13181 = new RunnableC13181(i);
            runnableC13181.this$0 = this;
            runnableC13181.$complication = dreamOverlayStateController$isLowLightActive$1;
            VarHandle.storeStoreFence();
            executor.execute(runnableC13181);
        }
        modifyState(z ? 2 : 1, 2);
    }

    public final void setOverlayActive(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(1), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        modifyState(z ? 2 : 1, 1);
    }

    public final void setShouldShowComplications(boolean z) {
        Executor executor = this.executor;
        DreamOverlayStateController$shouldShowComplications$1 dreamOverlayStateController$shouldShowComplications$1 = new DreamOverlayStateController$shouldShowComplications$1();
        dreamOverlayStateController$shouldShowComplications$1.this$0 = this;
        dreamOverlayStateController$shouldShowComplications$1.$shouldShowComplications = z;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStateController$shouldShowComplications$1);
    }

    public final Collection<Complication> getComplications() {
        return getComplications(true);
    }
}
