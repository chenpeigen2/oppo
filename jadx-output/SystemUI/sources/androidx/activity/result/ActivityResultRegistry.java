package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlinx.coroutines.sync.MutexImpl$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ActivityResultRegistry {
    private static final Companion Companion = new Companion();
    private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    private static final String LOG_TAG = "ActivityResultRegistry";
    private final Map<Integer, String> rcToKey = new LinkedHashMap();
    private final Map<String, Integer> keyToRc = new LinkedHashMap();
    private final Map<String, LifecycleContainer> keyToLifecycleContainers = new LinkedHashMap();
    private final List<String> launchedKeys = new ArrayList();
    private final transient Map<String, CallbackAndContract> keyToCallback = new LinkedHashMap();
    private final Map<String, Object> parsedPendingResults = new LinkedHashMap();
    private final Bundle pendingResults = new Bundle();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CallbackAndContract {
        private final ActivityResultCallback callback;
        private final ActivityResultContract contract;

        public CallbackAndContract(ActivityResultCallback activityResultCallback, ActivityResultContract activityResultContract) {
            this.callback = activityResultCallback;
            this.contract = activityResultContract;
        }

        public final ActivityResultCallback getCallback() {
            return this.callback;
        }

        public final ActivityResultContract getContract() {
            return this.contract;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LifecycleContainer {
        private final Lifecycle lifecycle;
        private final List<LifecycleEventObserver> observers = new ArrayList();

        public LifecycleContainer(Lifecycle lifecycle) {
            this.lifecycle = lifecycle;
        }

        public final void addObserver(LifecycleEventObserver lifecycleEventObserver) {
            this.lifecycle.addObserver(lifecycleEventObserver);
            this.observers.add(lifecycleEventObserver);
        }

        public final void clearObservers() {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                this.lifecycle.removeObserver((LifecycleEventObserver) it.next());
            }
            this.observers.clear();
        }

        public final Lifecycle getLifecycle() {
            return this.lifecycle;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.activity.result.ActivityResultRegistry$register$2, reason: invalid class name */
    public final class AnonymousClass2 extends ActivityResultLauncher {
        public /* synthetic */ ActivityResultContract $contract;
        public /* synthetic */ String $key;
        public /* synthetic */ ActivityResultRegistry this$0;

        @Override // androidx.activity.result.ActivityResultLauncher
        public ActivityResultContract getContract() {
            return this.$contract;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public final void launch(Object obj, ActivityOptionsCompat activityOptionsCompat) throws Exception {
            ActivityResultRegistry activityResultRegistry = this.this$0;
            Map map = activityResultRegistry.keyToRc;
            String str = this.$key;
            Object obj2 = map.get(str);
            ActivityResultContract activityResultContract = this.$contract;
            if (obj2 == null) {
                MutexImpl$$ExternalSyntheticBUOutline0.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", activityResultContract, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            int iIntValue = ((Number) obj2).intValue();
            activityResultRegistry.launchedKeys.add(str);
            try {
                activityResultRegistry.onLaunch(iIntValue, activityResultContract, obj, activityOptionsCompat);
            } catch (Exception e) {
                activityResultRegistry.launchedKeys.remove(str);
                throw e;
            }
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public final void unregister() {
            this.this$0.unregister$activity(this.$key);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.activity.result.ActivityResultRegistry$register$3, reason: invalid class name */
    public final class AnonymousClass3 extends ActivityResultLauncher {
        public /* synthetic */ ActivityResultContract $contract;
        public /* synthetic */ String $key;
        public /* synthetic */ ActivityResultRegistry this$0;

        @Override // androidx.activity.result.ActivityResultLauncher
        public ActivityResultContract getContract() {
            return this.$contract;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public final void launch(Object obj, ActivityOptionsCompat activityOptionsCompat) throws Exception {
            ActivityResultRegistry activityResultRegistry = this.this$0;
            Map map = activityResultRegistry.keyToRc;
            String str = this.$key;
            Object obj2 = map.get(str);
            ActivityResultContract activityResultContract = this.$contract;
            if (obj2 == null) {
                MutexImpl$$ExternalSyntheticBUOutline0.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", activityResultContract, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            int iIntValue = ((Number) obj2).intValue();
            activityResultRegistry.launchedKeys.add(str);
            try {
                activityResultRegistry.onLaunch(iIntValue, activityResultContract, obj, activityOptionsCompat);
            } catch (Exception e) {
                activityResultRegistry.launchedKeys.remove(str);
                throw e;
            }
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public final void unregister() {
            this.this$0.unregister$activity(this.$key);
        }
    }

    /* renamed from: $r8$lambda$TWvtyPFk-iHdx0R-btWVLevVLT0, reason: not valid java name */
    public static void m2$r8$lambda$TWvtyPFkiHdx0RbtWVLevVLT0(ActivityResultRegistry activityResultRegistry, String str, ActivityResultCallback activityResultCallback, ActivityResultContract activityResultContract, Lifecycle.Event event) {
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.keyToCallback.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.unregister$activity(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.keyToCallback.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
        if (activityResultRegistry.parsedPendingResults.containsKey(str)) {
            Object obj = activityResultRegistry.parsedPendingResults.get(str);
            activityResultRegistry.parsedPendingResults.remove(str);
            activityResultCallback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) activityResultRegistry.pendingResults.getParcelable(str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.pendingResults.remove(str);
            activityResultCallback.onActivityResult(activityResultContract.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
    }

    public final boolean dispatchResult(int i, int i2, Intent intent) {
        String str = this.rcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        CallbackAndContract callbackAndContract = this.keyToCallback.get(str);
        if ((callbackAndContract != null ? callbackAndContract.getCallback() : null) == null || !this.launchedKeys.contains(str)) {
            this.parsedPendingResults.remove(str);
            this.pendingResults.putParcelable(str, new ActivityResult(i2, intent));
            return true;
        }
        callbackAndContract.getCallback().onActivityResult(callbackAndContract.getContract().parseResult(i2, intent));
        this.launchedKeys.remove(str);
        return true;
    }

    public abstract <I, O> void onLaunch(int i, ActivityResultContract activityResultContract, I i2, ActivityOptionsCompat activityOptionsCompat);

    public final void onRestoreInstanceState(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS);
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS);
        if (stringArrayList2 != null) {
            this.launchedKeys.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS);
        if (bundle2 != null) {
            this.pendingResults.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            if (this.keyToRc.containsKey(str)) {
                Integer numRemove = this.keyToRc.remove(str);
                if (!this.pendingResults.containsKey(str)) {
                    TypeIntrinsics.asMutableMap(this.rcToKey).remove(numRemove);
                }
            }
            int iIntValue = integerArrayList.get(i).intValue();
            String str2 = stringArrayList.get(i);
            this.rcToKey.put(Integer.valueOf(iIntValue), str2);
            this.keyToRc.put(str2, Integer.valueOf(iIntValue));
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, new ArrayList<>(this.keyToRc.values()));
        bundle.putStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, new ArrayList<>(this.keyToRc.keySet()));
        bundle.putStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, new ArrayList<>(this.launchedKeys));
        bundle.putBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS, new Bundle(this.pendingResults));
    }

    public final <I, O> ActivityResultLauncher register(String str, LifecycleOwner lifecycleOwner, ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(lifecycleOwner);
            Lifecycle.State currentState = lifecycle.getCurrentState();
            sb.append(" is attempting to register while current state is ");
            sb.append(currentState);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        registerKey(str);
        LifecycleContainer lifecycleContainer = this.keyToLifecycleContainers.get(str);
        if (lifecycleContainer == null) {
            lifecycleContainer = new LifecycleContainer(lifecycle);
        }
        ActivityResultRegistry$$ExternalSyntheticLambda1 activityResultRegistry$$ExternalSyntheticLambda1 = new ActivityResultRegistry$$ExternalSyntheticLambda1();
        activityResultRegistry$$ExternalSyntheticLambda1.f$0 = this;
        activityResultRegistry$$ExternalSyntheticLambda1.f$1 = str;
        activityResultRegistry$$ExternalSyntheticLambda1.f$2 = activityResultCallback;
        activityResultRegistry$$ExternalSyntheticLambda1.f$3 = activityResultContract;
        VarHandle.storeStoreFence();
        lifecycleContainer.addObserver(activityResultRegistry$$ExternalSyntheticLambda1);
        this.keyToLifecycleContainers.put(str, lifecycleContainer);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$key = str;
        anonymousClass2.$contract = activityResultContract;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public final void registerKey(String str) {
        if (this.keyToRc.get(str) != null) {
            return;
        }
        for (Number number : SequencesKt__SequencesKt.generateSequence(new ActivityResultRegistry$$ExternalSyntheticLambda2())) {
            if (!this.rcToKey.containsKey(Integer.valueOf(number.intValue()))) {
                int iIntValue = number.intValue();
                this.rcToKey.put(Integer.valueOf(iIntValue), str);
                this.keyToRc.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence contains no element matching the predicate.");
    }

    public final void unregister$activity(String str) {
        Integer numRemove;
        if (!this.launchedKeys.contains(str) && (numRemove = this.keyToRc.remove(str)) != null) {
            this.rcToKey.remove(numRemove);
        }
        this.keyToCallback.remove(str);
        if (this.parsedPendingResults.containsKey(str)) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Dropping pending result for request ", str, IssueRecordingState.TAG_TITLE_DELIMITER);
            sbM.append(this.parsedPendingResults.get(str));
            Log.w(LOG_TAG, sbM.toString());
            this.parsedPendingResults.remove(str);
        }
        if (this.pendingResults.containsKey(str)) {
            Log.w(LOG_TAG, "Dropping pending result for request " + str + IssueRecordingState.TAG_TITLE_DELIMITER + ((ActivityResult) this.pendingResults.getParcelable(str, ActivityResult.class)));
            this.pendingResults.remove(str);
        }
        LifecycleContainer lifecycleContainer = this.keyToLifecycleContainers.get(str);
        if (lifecycleContainer != null) {
            lifecycleContainer.clearObservers();
            this.keyToLifecycleContainers.remove(str);
        }
    }

    public final void dispatchResult(int i, Object obj) {
        String str = this.rcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return;
        }
        CallbackAndContract callbackAndContract = this.keyToCallback.get(str);
        if ((callbackAndContract != null ? callbackAndContract.getCallback() : null) == null) {
            this.pendingResults.remove(str);
            this.parsedPendingResults.put(str, obj);
        } else {
            ActivityResultCallback callback = callbackAndContract.getCallback();
            if (this.launchedKeys.remove(str)) {
                callback.onActivityResult(obj);
            }
        }
    }

    public final <I, O> ActivityResultLauncher register(String str, ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        registerKey(str);
        this.keyToCallback.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
        if (this.parsedPendingResults.containsKey(str)) {
            Object obj = this.parsedPendingResults.get(str);
            this.parsedPendingResults.remove(str);
            activityResultCallback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.pendingResults.getParcelable(str, ActivityResult.class);
        if (activityResult != null) {
            this.pendingResults.remove(str);
            activityResultCallback.onActivityResult(activityResultContract.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.$key = str;
        anonymousClass3.$contract = activityResultContract;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }
}
