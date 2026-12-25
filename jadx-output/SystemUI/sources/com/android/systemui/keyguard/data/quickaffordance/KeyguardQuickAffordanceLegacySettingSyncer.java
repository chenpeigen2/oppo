package com.android.systemui.keyguard.data.quickaffordance;

import android.content.res.Resources;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.quickaffordance.OplusKeyguardQuickAffordanceLegacySettingSyncerEx;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardQuickAffordanceLegacySettingSyncer {
    private final CoroutineDispatcher backgroundDispatcher;
    private final GlobalSettings globalSettings;
    private final OplusKeyguardQuickAffordanceLegacySettingSyncerEx oplusAffordanceSettingSyncer;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final KeyguardQuickAffordanceLocalUserSelectionManager selectionsManager;
    public static final Companion Companion = new Companion();
    private static final List<Binding> BINDINGS = CollectionsKt__CollectionsKt.listOf((Object[]) new Binding[]{new Binding("lockscreen_show_controls", "bottom_start", BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN), new Binding("lockscreen_show_wallet", "bottom_end", "wallet"), new Binding("lock_screen_show_qr_code_scanner", "bottom_end", "qr_code_scanner")});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Binding {
        private final String affordanceId;
        private final String settingsKey;
        private final String slotId;

        public Binding(String str, String str2, String str3) {
            this.settingsKey = str;
            this.slotId = str2;
            this.affordanceId = str3;
        }

        public final String component1() {
            return this.settingsKey;
        }

        public final String component2() {
            return this.slotId;
        }

        public final String component3() {
            return this.affordanceId;
        }

        public final Binding copy(String str, String str2, String str3) {
            return new Binding(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Binding)) {
                return false;
            }
            Binding binding = (Binding) obj;
            return Intrinsics.areEqual(this.settingsKey, binding.settingsKey) && Intrinsics.areEqual(this.slotId, binding.slotId) && Intrinsics.areEqual(this.affordanceId, binding.affordanceId);
        }

        public final String getAffordanceId() {
            return this.affordanceId;
        }

        public final String getSettingsKey() {
            return this.settingsKey;
        }

        public final String getSlotId() {
            return this.slotId;
        }

        public final int hashCode() {
            return this.affordanceId.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.settingsKey.hashCode() * 31, 31, this.slotId);
        }

        public String toString() {
            String str = this.settingsKey;
            String str2 = this.slotId;
            return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Binding(settingsKey=", str, ", slotId=", str2, ", affordanceId="), this.affordanceId, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Binding> $bindings;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ KeyguardQuickAffordanceLegacySettingSyncer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, Continuation continuation) {
            super(2, continuation);
            this.$bindings = list;
            this.this$0 = keyguardQuickAffordanceLegacySettingSyncer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bindings, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            List<Binding> list = this.$bindings;
            KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                KeyguardQuickAffordanceLegacySettingSyncer.access$startSyncing(keyguardQuickAffordanceLegacySettingSyncer, coroutineScope, (Binding) it.next());
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Binding $binding;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Binding binding, Continuation continuation) {
            super(2, continuation);
            this.$binding = binding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = KeyguardQuickAffordanceLegacySettingSyncer.this.new AnonymousClass3(this.$binding, continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (KeyguardQuickAffordanceLegacySettingSyncer.access$isSelected(KeyguardQuickAffordanceLegacySettingSyncer.this, this.$binding.getAffordanceId()) != z) {
                KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer = KeyguardQuickAffordanceLegacySettingSyncer.this;
                Binding binding = this.$binding;
                if (z) {
                    KeyguardQuickAffordanceLegacySettingSyncer.access$select(keyguardQuickAffordanceLegacySettingSyncer, binding.getSlotId(), this.$binding.getAffordanceId());
                } else {
                    KeyguardQuickAffordanceLegacySettingSyncer.access$unselect(keyguardQuickAffordanceLegacySettingSyncer, binding.getAffordanceId());
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$6, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Binding $binding;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Binding binding, Continuation continuation) {
            super(2, continuation);
            this.$binding = binding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = KeyguardQuickAffordanceLegacySettingSyncer.this.new AnonymousClass6(this.$binding, continuation);
            anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (KeyguardQuickAffordanceLegacySettingSyncer.access$isSet(KeyguardQuickAffordanceLegacySettingSyncer.this, this.$binding.getSettingsKey()) != z) {
                    KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer = KeyguardQuickAffordanceLegacySettingSyncer.this;
                    String settingsKey = this.$binding.getSettingsKey();
                    this.Z$0 = z;
                    this.label = 1;
                    if (KeyguardQuickAffordanceLegacySettingSyncer.access$set(keyguardQuickAffordanceLegacySettingSyncer, settingsKey, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public KeyguardQuickAffordanceLegacySettingSyncer(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SecureSettings secureSettings, KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager, GlobalSettings globalSettings, OplusKeyguardQuickAffordanceLegacySettingSyncerEx oplusKeyguardQuickAffordanceLegacySettingSyncerEx) {
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.secureSettings = secureSettings;
        this.selectionsManager = keyguardQuickAffordanceLocalUserSelectionManager;
        this.globalSettings = globalSettings;
        this.oplusAffordanceSettingSyncer = oplusKeyguardQuickAffordanceLegacySettingSyncerEx;
    }

    public static final boolean access$isSelected(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, String str) {
        return CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.getSelections().values())).contains(str);
    }

    public static final boolean access$isSet(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, String str) {
        return keyguardQuickAffordanceLegacySettingSyncer.secureSettings.getIntForUser(str, 0, -2) != 0;
    }

    public static final void access$select(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, String str, String str2) {
        List<String> listEmptyList = keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.getSelections().get(str);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.setSelections(str, CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(str2)));
    }

    public static final Object access$set(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, String str, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(keyguardQuickAffordanceLegacySettingSyncer.backgroundDispatcher, new KeyguardQuickAffordanceLegacySettingSyncer$set$2(keyguardQuickAffordanceLegacySettingSyncer, str, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final void access$startSyncing(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, CoroutineScope coroutineScope, Binding binding) {
        Flow flowObserverFlow = SettingsProxyExt.INSTANCE.observerFlow(keyguardQuickAffordanceLegacySettingSyncer.secureSettings, -1, binding.getSettingsKey());
        KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1();
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.$this_unsafeTransform$inlined = flowObserverFlow;
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.this$0 = keyguardQuickAffordanceLegacySettingSyncer;
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.$binding$inlined = binding;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1), keyguardQuickAffordanceLegacySettingSyncer.new AnonymousClass3(binding, null)), keyguardQuickAffordanceLegacySettingSyncer.backgroundDispatcher), coroutineScope);
        Flow flowMo5956getSelections = keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.mo5956getSelections();
        KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2();
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2.$this_unsafeTransform$inlined = flowMo5956getSelections;
        VarHandle.storeStoreFence();
        KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3();
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3.$this_unsafeTransform$inlined = keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2;
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3.$binding$inlined = binding;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3), keyguardQuickAffordanceLegacySettingSyncer.new AnonymousClass6(binding, null)), keyguardQuickAffordanceLegacySettingSyncer.backgroundDispatcher), coroutineScope);
    }

    public static final void access$unselect(KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, String str) throws Resources.NotFoundException {
        Map<String, List<String>> selections = keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.getSelections();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : selections.entrySet()) {
            if (entry.getValue().contains(str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            List<String> listEmptyList = selections.get(str2);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
            mutableList.remove(str);
            keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.setSelections(str2, mutableList);
        }
    }

    public final void startOplusSync() {
        this.oplusAffordanceSettingSyncer.startSyncLegacyData(this.scope, this.backgroundDispatcher, this.globalSettings, this.selectionsManager);
    }

    public final Job startSyncing(List<Binding> list) {
        return CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(list, this, null), 7);
    }
}
