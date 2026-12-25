package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.DeviceSetting;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingAction;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingGroup;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingIntentAction;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingPendingIntentAction;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingActionModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Group;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingLayout;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import com.oplus.base.ocrscanner.oseesdk.api.JumpStatus;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingRepositoryImpl implements DeviceSettingRepository {
    public static final Companion Companion = new Companion();
    private static final List<Integer> EXPANDABLE_SETTING_IDS = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(JumpStatus.JUMP_TO_SCANNER), 3100});
    private final CoroutineContext backgroundCoroutineContext;
    private final LoadingCache connectionCache;
    private final Context context;
    private final CoroutineScope coroutineScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl$getDeviceSettingsConfig$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingRepositoryImpl.this.getDeviceSettingsConfig(null, this);
        }
    }

    public static Unit $r8$lambda$H8o__dQ9233cpAm8Uqg4V4xwZQw(DeviceSettingRepositoryImpl deviceSettingRepositoryImpl, DeviceSettingServiceConnection deviceSettingServiceConnection, DeviceSetting deviceSetting, DeviceSettingStateModel.MultiTogglePreferenceState multiTogglePreferenceState) {
        BuildersKt.launch$default(deviceSettingRepositoryImpl.coroutineScope, deviceSettingRepositoryImpl.backgroundCoroutineContext, null, new DeviceSettingRepositoryImpl$toModel$4$1(deviceSettingServiceConnection, deviceSetting, multiTogglePreferenceState, null), 2);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$erIn5BCjdoeY4bkyC_gcQXn4liU(DeviceSettingRepositoryImpl deviceSettingRepositoryImpl, DeviceSettingServiceConnection deviceSettingServiceConnection, DeviceSetting deviceSetting, DeviceSettingStateModel.ActionSwitchPreferenceState actionSwitchPreferenceState) {
        BuildersKt.launch$default(deviceSettingRepositoryImpl.coroutineScope, deviceSettingRepositoryImpl.backgroundCoroutineContext, null, new DeviceSettingRepositoryImpl$toModel$2$1(deviceSettingServiceConnection, deviceSetting, actionSwitchPreferenceState, null), 2);
        return Unit.INSTANCE;
    }

    public DeviceSettingRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        CacheBuilder cacheBuilderWeakValues = CacheBuilder.newBuilder().weakValues();
        DeviceSettingRepositoryImpl$connectionCache$1 deviceSettingRepositoryImpl$connectionCache$1 = new DeviceSettingRepositoryImpl$connectionCache$1();
        deviceSettingRepositoryImpl$connectionCache$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectionCache = cacheBuilderWeakValues.build(deviceSettingRepositoryImpl$connectionCache$1);
    }

    public static DeviceSettingLayout getDeviceSettingLayout(List list, List list2) {
        List<Pair> listEmptyList;
        Collection collectionListOf;
        DeviceSettingGroup deviceSettingGroup;
        if (list.isEmpty()) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            Integer groupIndex = ((DeviceSettingItem) CollectionsKt___CollectionsKt.first(list)).getGroupIndex();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(CollectionsKt___CollectionsKt.first(list));
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt___CollectionsKt.drop(list, 1)) {
                Integer groupIndex2 = ((DeviceSettingItem) obj).getGroupIndex();
                if (!Intrinsics.areEqual(groupIndex2, groupIndex)) {
                    arrayList.add(new Pair(groupIndex, listMutableListOf));
                    listMutableListOf = new ArrayList();
                    groupIndex = groupIndex2;
                }
                listMutableListOf.add(obj);
            }
            arrayList.add(new Pair(groupIndex, listMutableListOf));
            listEmptyList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : listEmptyList) {
            Integer num = (Integer) pair.component1();
            List list3 = (List) pair.component2();
            if (num == null) {
                collectionListOf = new ArrayList();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(collectionListOf, mayBeExpandItems((DeviceSettingItem) it.next()));
                }
            } else {
                String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(((DeviceSettingItem) CollectionsKt___CollectionsKt.first(list3)).getSettingId(), "GROUP_START_WITH_");
                String preferenceCategoryTitle = (list2 == null || (deviceSettingGroup = (DeviceSettingGroup) CollectionsKt___CollectionsKt.getOrNull(list2, num.intValue())) == null) ? null : deviceSettingGroup.getPreferenceCategoryTitle();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList3, mayBeExpandItems((DeviceSettingItem) it2.next()));
                }
                collectionListOf = CollectionsKt__CollectionsJVMKt.listOf(new DeviceSettingConfigNodeModel$Group(strM, preferenceCategoryTitle, arrayList3));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, collectionListOf);
        }
        return new DeviceSettingLayout(arrayList2);
    }

    public static List mayBeExpandItems(DeviceSettingItem deviceSettingItem) {
        if (!EXPANDABLE_SETTING_IDS.contains(Integer.valueOf(deviceSettingItem.getSettingId()))) {
            return CollectionsKt__CollectionsJVMKt.listOf(toModel(deviceSettingItem, null));
        }
        IntRange intRange = new IntRange(deviceSettingItem.getSettingId(), deviceSettingItem.getSettingId() + 14, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(toModel(deviceSettingItem, Integer.valueOf(it.nextInt())));
        }
        return arrayList;
    }

    public static DeviceSettingConfigNodeModel$Item toModel(DeviceSettingItem deviceSettingItem, Integer num) {
        if (TextUtils.isEmpty(deviceSettingItem.getPreferenceKey())) {
            return new DeviceSettingConfigNodeModel$Item.AppProvidedItem(num != null ? num.intValue() : deviceSettingItem.getSettingId(), deviceSettingItem.getHighlighted());
        }
        if (deviceSettingItem.getSettingId() != 14) {
            int iIntValue = num != null ? num.intValue() : deviceSettingItem.getSettingId();
            boolean highlighted = deviceSettingItem.getHighlighted();
            String preferenceKey = deviceSettingItem.getPreferenceKey();
            preferenceKey.getClass();
            return new DeviceSettingConfigNodeModel$Item.BuiltinItem.CommonBuiltinItem(iIntValue, highlighted, preferenceKey);
        }
        int iIntValue2 = num != null ? num.intValue() : deviceSettingItem.getSettingId();
        boolean highlighted2 = deviceSettingItem.getHighlighted();
        String preferenceKey2 = deviceSettingItem.getPreferenceKey();
        preferenceKey2.getClass();
        List stringArrayList = deviceSettingItem.getExtras().getStringArrayList("INVISIBLE_PROFILES");
        if (stringArrayList == null) {
            stringArrayList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new DeviceSettingConfigNodeModel$Item.BuiltinItem.BluetoothProfilesItem(iIntValue2, highlighted2, preferenceKey2, stringArrayList);
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepository
    public Flow getDeviceSetting(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        DeviceSettingServiceConnection deviceSettingServiceConnection = (DeviceSettingServiceConnection) this.connectionCache.get(cachedBluetoothDevice);
        Flow deviceSetting = deviceSettingServiceConnection.getDeviceSetting(i);
        DeviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1 deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1 = new DeviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1();
        deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = deviceSetting;
        deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1.this$0 = this;
        deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1.$cachedDevice$inlined = cachedBluetoothDevice;
        deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1.$connection$inlined = deviceSettingServiceConnection;
        VarHandle.storeStoreFence();
        return deviceSettingRepositoryImpl$getDeviceSetting$lambda$1$$inlined$map$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getDeviceSettingsConfig(com.android.settingslib.bluetooth.CachedBluetoothDevice r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl$getDeviceSettingsConfig$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl$getDeviceSettingsConfig$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl$getDeviceSettingsConfig$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl r5 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            com.google.common.cache.LoadingCache r7 = r5.connectionCache
            java.lang.Object r6 = r7.get(r6)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection r6 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection) r6
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r6.getDeviceSettingsConfig(r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfig r7 = (com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfig) r7
            if (r7 == 0) goto L79
            r5.getClass()
            com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigModel r5 = new com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigModel
            java.util.List r6 = r7.getMainContentItems()
            java.util.List r0 = r7.getSettingGroups()
            com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingLayout r6 = getDeviceSettingLayout(r6, r0)
            java.util.List r0 = r7.getMoreSettingsItems()
            java.util.List r1 = r7.getSettingGroups()
            com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingLayout r0 = getDeviceSettingLayout(r0, r1)
            com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem r7 = r7.getMoreSettingsHelpItem()
            if (r7 == 0) goto L75
            com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item r3 = toModel(r7, r3)
        L75:
            r5.<init>(r6, r0, r3)
            return r5
        L79:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl.getDeviceSettingsConfig(com.android.settingslib.bluetooth.CachedBluetoothDevice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static DeviceSettingActionModel toModel(DeviceSettingAction deviceSettingAction) {
        if (deviceSettingAction instanceof DeviceSettingIntentAction) {
            return new DeviceSettingActionModel.IntentAction(((DeviceSettingIntentAction) deviceSettingAction).getIntent());
        }
        if (deviceSettingAction instanceof DeviceSettingPendingIntentAction) {
            return new DeviceSettingActionModel.PendingIntentAction(((DeviceSettingPendingIntentAction) deviceSettingAction).getPendingIntent());
        }
        return null;
    }
}
